package com.bytedance.caijing.sdk.infra.base.api.env;

/* loaded from: classes35.dex */
public abstract class OnAppBackGroundListener {
    public Object hostOnAppBackGroundListener;

    public abstract void onAppBackground();

    public abstract void onAppForeground();

    public final Object getHostOnAppBackGroundListener() {
        return this.hostOnAppBackGroundListener;
    }

    public final void setHostOnAppBackGroundListener(Object obj) {
        this.hostOnAppBackGroundListener = obj;
    }
}
