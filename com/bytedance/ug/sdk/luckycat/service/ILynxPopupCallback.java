package com.bytedance.ug.sdk.luckycat.service;

/* loaded from: classes19.dex */
public interface ILynxPopupCallback {
    void onClose(int i);

    void onHide();

    void onLoadFailed(int i, String str);

    void onLoadSucceed();

    void onShow();

    void onStartLoad();
}
