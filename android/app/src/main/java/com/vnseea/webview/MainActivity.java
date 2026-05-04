package com.vnseea.webview;

import android.os.Bundle;
import android.webkit.WebSettings;
import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        if (bridge == null || bridge.getWebView() == null) {
            return;
        }

        WebSettings webSettings = bridge.getWebView().getSettings();
        String currentUserAgent = webSettings.getUserAgentString();
        if (currentUserAgent == null) {
            currentUserAgent = "";
        }

        if (!currentUserAgent.contains("vnseea-webview")) {
            webSettings.setUserAgentString((currentUserAgent + " vnseea-webview").trim());
        }
    }
}
