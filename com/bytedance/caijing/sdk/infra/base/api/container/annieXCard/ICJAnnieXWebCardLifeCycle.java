package com.bytedance.caijing.sdk.infra.base.api.container.annieXCard;

import android.webkit.WebView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public interface ICJAnnieXWebCardLifeCycle {

    /* loaded from: classes5.dex */
    public static final class DefaultImpls {
        public static void onLoadFail(ICJAnnieXWebCardLifeCycle iCJAnnieXWebCardLifeCycle, String str, WebView webView, Throwable e) {
            Intrinsics.checkNotNullParameter(e, "e");
        }

        public static void onLoadStart(ICJAnnieXWebCardLifeCycle iCJAnnieXWebCardLifeCycle, String str, WebView webView) {
        }

        public static void onLoadUriSuccess(ICJAnnieXWebCardLifeCycle iCJAnnieXWebCardLifeCycle, String str, WebView webView) {
        }

        public static void onRuntimeReady(ICJAnnieXWebCardLifeCycle iCJAnnieXWebCardLifeCycle, String str, WebView webView) {
        }

        public static void onViewDestroy(ICJAnnieXWebCardLifeCycle iCJAnnieXWebCardLifeCycle, String str, WebView webView, Throwable th) {
        }
    }

    void onLoadFail(String str, WebView webView, Throwable th);

    void onLoadStart(String str, WebView webView);

    void onLoadUriSuccess(String str, WebView webView);

    void onRuntimeReady(String str, WebView webView);

    void onViewDestroy(String str, WebView webView, Throwable th);
}
