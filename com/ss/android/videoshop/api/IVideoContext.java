package com.ss.android.videoshop.api;

import X.C1HTI;
import android.content.Context;
import android.graphics.Bitmap;

/* loaded from: classes48.dex */
public interface IVideoContext {
    Context getContext();

    Bitmap getVideoFrame(int i, int i2);

    void getVideoFrame(C1HTI c1hti, int i, int i2);

    Bitmap getVideoFrameMax(int i, int i2, boolean z);

    void getVideoFrameMax(C1HTI c1hti, int i, int i2, boolean z);

    boolean isEnteringFullScreen();

    boolean isExitingFullScreen();

    boolean isFullScreen();

    boolean isFullScreening();

    boolean isHalfScreen();
}
