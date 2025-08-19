package com.ss.android.videoshop.api;

import X.C1HTI;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.SparseArray;
import com.ss.ttm.player.PlaybackParams;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineInfos;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoModel;
import java.util.List;

/* loaded from: classes34.dex */
public interface VideoStateInquirer {
    List<VideoInfo> getAllVideoInfoList();

    Resolution getAutoResolution();

    Bitmap getBitmap(int i, int i2);

    void getBitmap(C1HTI c1hti, int i, int i2);

    Bitmap getBitmapMax(int i, int i2, boolean z);

    void getBitmapMax(C1HTI c1hti, int i, int i2, boolean z);

    Context getContext();

    int getCurrentPosition();

    int getCurrentPosition(boolean z);

    String getCurrentQualityDesc();

    VideoInfo getCurrentVideoInfo();

    int getDuration();

    int getEarDurationForLastLoop();

    Object getEngineLongOptionValue(int i);

    float getMaxVolume();

    int getPlayStartType();

    PlaybackParams getPlaybackParams();

    Resolution getResolution();

    int getResolutionCount();

    long getStartPlayPosition();

    Resolution getTargetResolutionByQuality(String str);

    IVideoContext getVideoContext();

    TTVideoEngine getVideoEngine();

    VideoEngineInfos getVideoEngineInfos(String str);

    SparseArray<VideoInfo> getVideoInfos();

    VideoModel getVideoModel();

    float getVolume();

    int getWatchedDuration();

    int getWatchedDurationForLastLoop();

    boolean isCurrentAutoQuality();

    boolean isDashSource();

    boolean isEnteringFullScreen();

    boolean isError();

    boolean isExitingFullScreen();

    boolean isFullScreen();

    boolean isFullScreening();

    boolean isHalfScreen();

    boolean isLoading();

    boolean isLoop();

    boolean isOpenSR();

    boolean isPaused();

    boolean isPlayed();

    boolean isPlaying();

    boolean isPrepared();

    boolean isReleaseEngineEnabled();

    boolean isReleased();

    boolean isRenderStarted();

    boolean isShouldPlay();

    boolean isStarted();

    boolean isSupportRealAbr();

    boolean isSystemPlayer();

    boolean isUseSurfaceView();

    boolean isVideoPlayCompleted();

    List<String> supportedQualityInfoList();
}
