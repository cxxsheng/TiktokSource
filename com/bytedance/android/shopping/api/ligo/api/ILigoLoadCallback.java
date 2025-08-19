package com.bytedance.android.shopping.api.ligo.api;

/* loaded from: classes43.dex */
public interface ILigoLoadCallback {
    void onFallback(Integer num, String str);

    void onLoadFailed(String str);

    void onLoadSuccess();

    void onReload(String str, int i);
}
