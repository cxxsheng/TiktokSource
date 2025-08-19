package com.bytedance.bdp.serviceapi.hostimpl.ad;

/* loaded from: classes40.dex */
public abstract class AdSiteCallback<T> {
    public abstract void onFailure(int i, String str, Throwable th);

    public abstract void onSuccess(T t2);

    public final void onSuccess() {
        onSuccess(null);
    }

    public final void onFailure(int i, String str) {
        onFailure(i, str, null);
    }
}
