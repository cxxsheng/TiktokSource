package com.bytedance.android.shopping.api.video;

import X.C20180513qy;
import android.os.Bundle;

/* loaded from: classes36.dex */
public interface IECVideoPlayer {

    /* loaded from: classes7.dex */
    public static final class DefaultImpls {
    }

    void LJIIJJI(float f, float f2);

    void LJIIL(C20180513qy c20180513qy, boolean z);

    void LJIILIIL();

    void LJIILJJIL(PlayerActionFactory$ACTION playerActionFactory$ACTION);

    void LJIILL(IECVideoViewHelper iECVideoViewHelper);

    void bindVideoModel(ECVideoModel eCVideoModel);

    void configGaussianParams(Bundle bundle);

    long getCurPosition();

    String getCurrentSimInfo();

    long getDuration();

    int getVideoHeight();

    int getVideoWidth();

    long getWatchedDuration();

    boolean isIdle();

    boolean isLoading();

    boolean isMute();

    boolean isPaused();

    boolean isPlaying();

    boolean isPreparing();

    void loop(boolean z);

    void mergeVideoPlayOptions(ECPlayerOptions eCPlayerOptions);

    void mute(boolean z);

    void pause();

    boolean play();

    void preLoad(int i);

    void preRender();

    void registerPlayerListener(IECPlayListener iECPlayListener);

    void release();

    void removePlayerListener(IECPlayListener iECPlayListener);

    void resume();

    void seekTo(float f);

    void setSpeed(float f);

    void stop();
}
