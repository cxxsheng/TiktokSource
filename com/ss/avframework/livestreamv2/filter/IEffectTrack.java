package com.ss.avframework.livestreamv2.filter;

import android.view.SurfaceView;

/* loaded from: classes8.dex */
public interface IEffectTrack {

    public interface IEventListener {
        void onEvent(int i, String str);
    }

    void release();

    void setEventListener(IEventListener iEventListener);

    int setStickerPaths(String[] strArr, int[] iArr, String str);

    int setSurfaceView(SurfaceView surfaceView);

    int start();

    int stop();

    int updateStickerIntensity(String str, String str2, float f);
}
