package com.ketapelhero.game;

import android.os.Bundle;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.view.Gravity;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;

public class MainActivity extends AppCompatActivity {
    private static final String TEST_BANNER_ID = "ca-app-pub-3940256099942544/9214589741";
    private static final String TEST_INTERSTITIAL_ID = "ca-app-pub-3940256099942544/1033173712";
    private WebView webView;
    private AdView banner;
    private InterstitialAd interstitial;
    private boolean adsReady = false;

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        RequestConfiguration childSafeConfig = new RequestConfiguration.Builder()
                .setTagForChildDirectedTreatment(RequestConfiguration.TAG_FOR_CHILD_DIRECTED_TREATMENT_TRUE)
                .setMaxAdContentRating(RequestConfiguration.MAX_AD_CONTENT_RATING_G)
                .build();
        MobileAds.setRequestConfiguration(childSafeConfig);
        MobileAds.initialize(this, status -> runOnUiThread(() -> {
            adsReady = true;
            loadInterstitial();
        }));
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(0xFFFFFFFF);
        webView = new WebView(this);
        webView.setBackgroundColor(0xFFEEF2FF);
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setDomStorageEnabled(true);
        webView.setWebChromeClient(new WebChromeClient());
        webView.setWebViewClient(new WebViewClient());
        webView.addJavascriptInterface(new AdsBridge(), "AndroidAds");
        root.addView(webView, new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f));
        banner = new AdView(this);
        banner.setAdUnitId(TEST_BANNER_ID);
        banner.setAdSize(AdSize.BANNER);
        LinearLayout bannerSlot = new LinearLayout(this);
        bannerSlot.setGravity(Gravity.CENTER);
        bannerSlot.setBackgroundColor(0xFFFFFFFF);
        bannerSlot.addView(banner);
        root.addView(bannerSlot, new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));
        setContentView(root);
        banner.loadAd(new AdRequest.Builder().build());
        webView.loadUrl("file:///android_asset/index.html");
    }
    private class AdsBridge {
        @JavascriptInterface public void levelCompleted(int level) {
            if (level > 0 && level % 3 == 0) runOnUiThread(() -> showInterstitialOrContinue());
            else runOnUiThread(() -> loadInterstitial());
        }
    }
    private void loadInterstitial() {
        if (!adsReady || isFinishing()) return;
        InterstitialAd.load(this, TEST_INTERSTITIAL_ID, new AdRequest.Builder().build(), new InterstitialAdLoadCallback() {
            @Override public void onAdLoaded(InterstitialAd ad) { interstitial = ad; }
            @Override public void onAdFailedToLoad(LoadAdError error) { interstitial = null; }
        });
    }
    private void showInterstitialOrContinue() {
        if (interstitial == null) { loadInterstitial(); return; }
        InterstitialAd ad = interstitial;
        interstitial = null;
        ad.setFullScreenContentCallback(new com.google.android.gms.ads.FullScreenContentCallback() {
            @Override public void onAdDismissedFullScreenContent() { loadInterstitial(); }
            @Override public void onAdFailedToShowFullScreenContent(com.google.android.gms.ads.AdError error) { loadInterstitial(); }
        });
        ad.show(this);
    }
    @Override protected void onResume() { super.onResume(); if (banner != null) banner.resume(); }
    @Override protected void onPause() { if (banner != null) banner.pause(); super.onPause(); }
    @Override protected void onDestroy() { if (banner != null) banner.destroy(); if (webView != null) webView.destroy(); super.onDestroy(); }
}