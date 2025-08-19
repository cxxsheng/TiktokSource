package com.ss.android.ugc.aweme.album.importpipeline.core;

/* loaded from: classes32.dex */
public interface TaskCallback<T> {
    void onCancel();

    void onFailure(Throwable th);

    void onProgressUpdate(float f);

    void onResult(int i, Object obj);
}
