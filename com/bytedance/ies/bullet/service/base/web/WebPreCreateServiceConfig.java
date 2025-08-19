package com.bytedance.ies.bullet.service.base.web;

import android.content.Context;
import android.webkit.WebView;

/* loaded from: classes26.dex */
public final class WebPreCreateServiceConfig {
    public IWebViewFactory LIZ;
    public final int LIZIZ = 1;

    public interface IWebViewFactory {
        WebView create(Context context);
    }

    public final boolean getPreCreateWebViewWhenRegister() {
        return false;
    }

    public final String getType() {
        return null;
    }

    public final int getSize() {
        return this.LIZIZ;
    }

    public final IWebViewFactory getWebViewFactory() {
        return this.LIZ;
    }

    public final void setWebViewFactory(IWebViewFactory iWebViewFactory) {
        this.LIZ = iWebViewFactory;
    }
}
