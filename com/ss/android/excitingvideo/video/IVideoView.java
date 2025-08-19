package com.ss.android.excitingvideo.video;

import X.InterfaceC21434118ng;
import android.content.Context;
import android.view.Surface;

/* loaded from: classes40.dex */
public interface IVideoView {
    void dismissLoading();

    Context getApplicationContext();

    Surface getSurface();

    void releaseSurface(boolean z);

    void setSize(int i, int i2);

    void setSurface(Surface surface);

    void setVideoViewCallback(InterfaceC21434118ng interfaceC21434118ng);

    void showLoading();
}
