package com.tt.miniapp.component.nativeview.api;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class VideoModel {
    public final VideoModelWrap mVideoModelWrap;

    public final VideoModelWrap getVideoModelWrap() {
        return this.mVideoModelWrap;
    }

    public VideoModel(VideoModelWrap mVideoModelWrap) {
        Intrinsics.checkNotNullParameter(mVideoModelWrap, "mVideoModelWrap");
        this.mVideoModelWrap = mVideoModelWrap;
    }

    public final void updateVideoModel(VideoModelWrap videoModelWrap) {
        Intrinsics.checkNotNullParameter(videoModelWrap, "videoModelWrap");
        if (videoModelWrap.hasEnablePlayGesture) {
            this.mVideoModelWrap.enablePlayGesture = videoModelWrap.enablePlayGesture;
        }
        if (videoModelWrap.hasSrc) {
            this.mVideoModelWrap.src = videoModelWrap.src;
        }
        if (videoModelWrap.hasHidden) {
            this.mVideoModelWrap.hidden = videoModelWrap.hidden;
        }
        if (videoModelWrap.hasNeedEvent) {
            this.mVideoModelWrap.needEvent = videoModelWrap.needEvent;
        }
        if (videoModelWrap.hasAutoPlay) {
            this.mVideoModelWrap.autoplay = videoModelWrap.autoplay;
        }
        if (videoModelWrap.hasPoster) {
            this.mVideoModelWrap.poster = videoModelWrap.poster;
        }
        if (videoModelWrap.hasControls) {
            this.mVideoModelWrap.controls = videoModelWrap.controls;
        }
        if (videoModelWrap.hasLive) {
            this.mVideoModelWrap.live = videoModelWrap.live;
        }
        if (videoModelWrap.hasMuted) {
            this.mVideoModelWrap.muted = videoModelWrap.muted;
        }
        if (videoModelWrap.hasShowMuteBtn) {
            this.mVideoModelWrap.showMuteBtn = videoModelWrap.showMuteBtn;
        }
        if (videoModelWrap.hasLoop) {
            this.mVideoModelWrap.loop = videoModelWrap.loop;
        }
        if (videoModelWrap.hasXToutiaoToken) {
            this.mVideoModelWrap.xToutiaoToken = videoModelWrap.xToutiaoToken;
        }
        if (videoModelWrap.hasXToutiaoVideoModel) {
            this.mVideoModelWrap.xToutiaoVideoModel = videoModelWrap.xToutiaoVideoModel;
        }
        if (videoModelWrap.hasXToutiaoEncryptToken) {
            this.mVideoModelWrap.xToutiaoEncryptToken = videoModelWrap.xToutiaoEncryptToken;
        }
        if (videoModelWrap.hasXToutiaoVid) {
            this.mVideoModelWrap.xToutiaoVid = videoModelWrap.xToutiaoVid;
        }
        if (videoModelWrap.hasXToutiaoFetcher) {
            this.mVideoModelWrap.xToutiaoFetcher = videoModelWrap.xToutiaoFetcher;
        }
        if (videoModelWrap.hasXToutiaoApiVersion) {
            this.mVideoModelWrap.xToutiaoApiVersion = videoModelWrap.xToutiaoApiVersion;
        }
        if (videoModelWrap.hasXToutiaoAuthToken) {
            this.mVideoModelWrap.xToutiaoAuthToken = videoModelWrap.xToutiaoAuthToken;
        }
        if (videoModelWrap.hasXToutiaoResolution) {
            this.mVideoModelWrap.xToutiaoResolution = videoModelWrap.xToutiaoResolution;
        }
        if (videoModelWrap.hasShowFullscreenBtn) {
            this.mVideoModelWrap.showFullscreenBtn = videoModelWrap.showFullscreenBtn;
        }
        if (videoModelWrap.hasShowPlayBtn) {
            this.mVideoModelWrap.showPlayBtn = videoModelWrap.showPlayBtn;
        }
        if (videoModelWrap.hasShowPlaybackRateBtn) {
            this.mVideoModelWrap.showPlaybackRateBtn = videoModelWrap.showPlaybackRateBtn;
        }
        if (videoModelWrap.hasEnablePlayInBackground) {
            this.mVideoModelWrap.enablePlayInBackground = videoModelWrap.enablePlayInBackground;
        }
        if (videoModelWrap.hasObjectFit) {
            this.mVideoModelWrap.objectFit = videoModelWrap.objectFit;
        }
        if (videoModelWrap.hasPlayBtnPosition) {
            this.mVideoModelWrap.playBtnPosition = videoModelWrap.playBtnPosition;
        }
        if (videoModelWrap.hasVslideGesture) {
            this.mVideoModelWrap.vslideGesture = videoModelWrap.vslideGesture;
        }
        if (videoModelWrap.hasVslideGestureInFullscreen) {
            this.mVideoModelWrap.vslideGestureInFullscreen = videoModelWrap.vslideGestureInFullscreen;
        }
        if (videoModelWrap.hasEnableProgressGesture) {
            this.mVideoModelWrap.enableProgressGesture = videoModelWrap.enableProgressGesture;
        }
        if (videoModelWrap.hasPosition) {
            this.mVideoModelWrap.position = videoModelWrap.position;
        }
        if (videoModelWrap.hasPreRollUnitId) {
            this.mVideoModelWrap.preRollUnitId = videoModelWrap.preRollUnitId;
        }
        boolean z = videoModelWrap.hasPostRollUnitId;
        if (z) {
            this.mVideoModelWrap.hasPostRollUnitId = z;
        }
        if (videoModelWrap.hasDirection) {
            this.mVideoModelWrap.direction = videoModelWrap.direction;
        }
        if (videoModelWrap.hasFixed) {
            this.mVideoModelWrap.fixed = videoModelWrap.fixed;
        }
        if (videoModelWrap.hasShowCastingButton) {
            this.mVideoModelWrap.showCastingButton = videoModelWrap.showCastingButton;
        }
        if (videoModelWrap.hasInitialTime) {
            this.mVideoModelWrap.initialTime = videoModelWrap.initialTime;
        }
        if (videoModelWrap.hasShowScreenLockButton) {
            this.mVideoModelWrap.showScreenLockButton = videoModelWrap.showScreenLockButton;
        }
        if (videoModelWrap.hasDefinition) {
            this.mVideoModelWrap.definition = videoModelWrap.definition;
        }
        if (videoModelWrap.hasDurationLimit) {
            this.mVideoModelWrap.durationLimit = videoModelWrap.durationLimit;
        }
        if (videoModelWrap.hasShowProgress) {
            this.mVideoModelWrap.showProgress = videoModelWrap.showProgress;
        }
        if (videoModelWrap.hasShowBottomProgress) {
            this.mVideoModelWrap.showBottomProgress = videoModelWrap.showBottomProgress;
        }
        if (videoModelWrap.hasPosterSize) {
            this.mVideoModelWrap.posterSize = videoModelWrap.posterSize;
        }
        if (videoModelWrap.hasEnableDarkWaterMark) {
            this.mVideoModelWrap.enableDarkWaterMark = videoModelWrap.enableDarkWaterMark;
        }
        if (videoModelWrap.hasWaitingServiceEventReady) {
            this.mVideoModelWrap.waitingServiceEventReady = videoModelWrap.waitingServiceEventReady;
        }
        if (videoModelWrap.hasPlaybackRateList) {
            this.mVideoModelWrap.playbackRateList = videoModelWrap.playbackRateList;
        }
        if (videoModelWrap.hasPreRenderMode) {
            this.mVideoModelWrap.preRenderMode = videoModelWrap.preRenderMode;
        }
        if (videoModelWrap.hasEnableSuperResolution) {
            this.mVideoModelWrap.enableSuperResolution = videoModelWrap.enableSuperResolution;
        }
        VideoModelWrap videoModelWrap2 = this.mVideoModelWrap;
        videoModelWrap2.hasSignature = videoModelWrap.hasSignature;
        videoModelWrap2.signature = videoModelWrap.signature;
        videoModelWrap2.data = videoModelWrap.data;
        videoModelWrap2.drmType = videoModelWrap.drmType;
        videoModelWrap2.drmTokenUrlTemplate = videoModelWrap.drmTokenUrlTemplate;
        videoModelWrap2.prerender = videoModelWrap.prerender;
        videoModelWrap2.size = videoModelWrap.size;
        videoModelWrap2.videoId = videoModelWrap.videoId;
        videoModelWrap2.videoControlId = videoModelWrap.videoControlId;
        videoModelWrap2.usePrerender = videoModelWrap.usePrerender;
        videoModelWrap2.prerenderStatus = videoModelWrap.prerenderStatus;
        videoModelWrap2.routeId = videoModelWrap.routeId;
    }
}
