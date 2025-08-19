package com.bytedance.classroom.hostapi.dependency.video;

import X.C283600AxH;
import android.graphics.Bitmap;
import android.view.Surface;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes14.dex */
public interface IVideoPlayer {
    void LIZLLL(Function1<? super Bitmap, Unit> function1);

    Callable<C283600AxH> LJ(float f);

    void LJFF();

    void LJIIIIZZ(IEPVideoResolution iEPVideoResolution);

    void LJIIIZ(boolean z);

    void LJIIJ(EPPlayRequest ePPlayRequest);

    void LJIIJJI(FrameLayout frameLayout);

    void LJIIL(ViewGroup viewGroup);

    void clearPreload(List<EPPlayRequest> list);

    long getCurrentPlayPosition();

    IEPVideoResolution getCurrentResolution();

    long getPreCacheSize(EPPlayRequest ePPlayRequest);

    Surface getSurface();

    boolean isUseSurfaceView();

    void pause(boolean z);

    void preload(List<EPPlayRequest> list, int i);

    void release();

    void resume();

    void seek(float f);

    void setHostPlayerListener(IHostVideoPlayerListener iHostVideoPlayerListener);

    void setLoop(boolean z);

    void setRadioPlayMode(boolean z);

    void setSpeed(float f);

    void stop();
}
