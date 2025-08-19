package com.ss.android.ad.lynx.api;

/* loaded from: classes40.dex */
public interface ILynxVideoStatusListener {
    void onComplete();

    void onError(String str);

    void onPause();

    void onPlay();

    void onProgress(long j, long j2);

    void onRelease();

    void onRenderFirstFrame(int i);

    void onReplay();

    void onResume();
}
