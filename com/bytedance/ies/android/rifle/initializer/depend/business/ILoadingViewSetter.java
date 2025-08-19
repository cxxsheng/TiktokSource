package com.bytedance.ies.android.rifle.initializer.depend.business;

import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import android.widget.FrameLayout;

/* loaded from: classes26.dex */
public interface ILoadingViewSetter {

    public static final class DefaultImpls {
        public static int getGravity(ILoadingViewSetter iLoadingViewSetter) {
            return 17;
        }

        public static FrameLayout.LayoutParams getLayoutParams(ILoadingViewSetter iLoadingViewSetter) {
            return null;
        }

        public static View getLoadingView(ILoadingViewSetter iLoadingViewSetter, Context context) {
            return null;
        }

        public static int[] getMargin(ILoadingViewSetter iLoadingViewSetter) {
            return null;
        }

        public static void onLoadStart(ILoadingViewSetter iLoadingViewSetter) {
        }

        public static void onWebProgressUpdate(ILoadingViewSetter iLoadingViewSetter, WebView webView, int i) {
        }
    }

    int getGravity();

    FrameLayout.LayoutParams getLayoutParams();

    View getLoadingView(Context context);

    int[] getMargin();

    void onLoadStart();

    void onWebProgressUpdate(WebView webView, int i);
}
