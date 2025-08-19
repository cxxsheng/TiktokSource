package com.bytedance.android.livesdkapi.service;

import android.view.View;

/* loaded from: classes34.dex */
public interface IExternalLiveLynxCallback {
    void onFallback();

    void onFirstScreen(View view);

    void onLoadFailed(View view, String str);

    void onLoadSuccess(View view);

    void onPageStart(View view, String str);

    void onReceivedError(View view, String str);

    void onRuntimeReady(View view);
}
