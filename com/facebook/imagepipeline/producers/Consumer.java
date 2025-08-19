package com.facebook.imagepipeline.producers;

/* loaded from: classes32.dex */
public interface Consumer<T> {
    void onCancellation();

    void onFailure(Throwable th);

    void onNewResult(T t2, int i);

    void onProgressUpdate(float f);
}
