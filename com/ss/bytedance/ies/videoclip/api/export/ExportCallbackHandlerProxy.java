package com.ss.bytedance.ies.videoclip.api.export;

/* loaded from: classes32.dex */
public interface ExportCallbackHandlerProxy {
    void onCanceled();

    void onCompleted();

    void onFailed(int i, String str, Throwable th);

    void onProgress(int i);
}
