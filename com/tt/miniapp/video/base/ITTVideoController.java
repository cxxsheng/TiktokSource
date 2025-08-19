package com.tt.miniapp.video.base;

import com.tt.miniapp.component.nativeview.api.VideoModelWrap;
import com.tt.miniapp.component.nativeview.video.VideoEvents;
import com.tt.miniapp.video.report.VideoReportLogic;
import com.tt.miniapp.video.view.CoreVideoView;

/* loaded from: classes43.dex */
public interface ITTVideoController {
    void changeResolution();

    VideoReportLogic.VideoFormat getContainerFormat();

    int getCurrentPosition();

    int getDuration();

    int getPlayDuration();

    String getVideoFormat();

    CoreVideoView getVideoView();

    boolean hasSurface();

    boolean isFullScreen();

    boolean isVideoLooping();

    boolean isVideoPaused();

    boolean isVideoPausedByAudioFocus();

    boolean isVideoPlaybackCompleted();

    boolean isVideoPlaying();

    boolean isVideoReleased();

    boolean isVideoStarted();

    void pauseVideo(VideoEvents.OnVideoLogicEvent.Action action);

    void play(VideoModelWrap videoModelWrap);

    void releaseMedia();

    void retry();

    void seekTo(int i, Boolean bool, VideoEvents.OnVideoLogicEvent.Action action);

    void setIsMute(boolean z, VideoEvents.OnVideoLogicEvent.Action action);

    void setLooping(boolean z);

    void setUsePreCreateSurface(boolean z);

    void setVideoView(CoreVideoView coreVideoView);

    void startVideo(VideoEvents.OnVideoLogicEvent.Action action);

    void stopVideo(VideoEvents.OnVideoLogicEvent.Action action);

    void updateControlShowState(boolean z);

    void updateShowState(VideoModelWrap videoModelWrap);

    boolean usePreCreateSurface();
}
