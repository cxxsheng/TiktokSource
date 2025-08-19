package com.bytedance.common.util;

import android.view.Window;
import android.webkit.WebSettings;
import android.webkit.WebView;

/* loaded from: classes14.dex */
public class IceCreamSandwichV14Compat {
    public static final BaseImpl IMPL = new IceCreamSandwichImpl();

    public static class BaseImpl {
        public void setUiOptions(Window window, int i) {
        }

        public void setUiOptions(Window window, int i, int i2) {
        }

        public BaseImpl() {
        }

        public void setWebViewTextSize(WebView webView, int i) {
            WebSettings.TextSize textSize = WebSettings.TextSize.NORMAL;
            if (i == 3) {
                textSize = WebSettings.TextSize.LARGER;
            } else if (i == 1) {
                textSize = WebSettings.TextSize.SMALLER;
            } else if (i == 4) {
                textSize = WebSettings.TextSize.LARGEST;
            }
            webView.getSettings().setTextSize(textSize);
        }
    }

    public static class IceCreamSandwichImpl extends BaseImpl {
        public IceCreamSandwichImpl() {
            super();
        }

        @Override // com.bytedance.common.util.IceCreamSandwichV14Compat.BaseImpl
        public void setUiOptions(Window window, int i) {
            window.setUiOptions(i);
        }

        @Override // com.bytedance.common.util.IceCreamSandwichV14Compat.BaseImpl
        public void setWebViewTextSize(WebView webView, int i) {
            int i2;
            if (i == 1) {
                i2 = 75;
            } else {
                i2 = 100;
                if (i == 3) {
                    i2 = 125;
                } else if (i == 4) {
                    i2 = 150;
                }
            }
            webView.getSettings().setTextZoom(i2);
        }

        @Override // com.bytedance.common.util.IceCreamSandwichV14Compat.BaseImpl
        public void setUiOptions(Window window, int i, int i2) {
            window.setUiOptions(i, i2);
        }
    }

    public static void setWebViewTextSize(WebView webView, int i) {
        IMPL.setWebViewTextSize(webView, i);
    }

    public static void setUiOptions(Window window, int i) {
        IMPL.setUiOptions(window, i);
    }

    public static void setUiOptions(Window window, int i, int i2) {
        IMPL.setUiOptions(window, i, i2);
    }
}
