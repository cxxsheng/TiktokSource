package com.ss.android.ugc.aweme.pinch.pip.window;

import X.C1659760tBT;
import X.InterfaceC1657860t8P;
import X.InterfaceC1667990tOk;
import X.InterfaceC1668010tOm;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedFloatWindowConfig {
    public String eventType;
    public C1659760tBT feedPIPViewModel;
    public InterfaceC1667990tOk floatWindowCallback;
    public InterfaceC1668010tOm floatWindowContext;
    public boolean isSlideLoopingOnPause;
    public boolean musicBeatsDriveState;
    public int pageType;
    public IPinchViewModel pinchViewModel;
    public Triple<String, String, Float> playSpeed;
    public IPlayerManager playerManager;
    public String scene;
    public int slidesInitPosition;
    public InterfaceC1657860t8P storyFeedViewModel;
    public int videoInitialStartTimeMs;

    public final String getEventType() {
        return this.eventType;
    }

    public final C1659760tBT getFeedPIPViewModel() {
        return this.feedPIPViewModel;
    }

    public final InterfaceC1667990tOk getFloatWindowCallback() {
        return this.floatWindowCallback;
    }

    public final InterfaceC1668010tOm getFloatWindowContext() {
        return this.floatWindowContext;
    }

    public final boolean getMusicBeatsDriveState() {
        return this.musicBeatsDriveState;
    }

    public final int getPageType() {
        return this.pageType;
    }

    public final IPinchViewModel getPinchViewModel() {
        return this.pinchViewModel;
    }

    public final Triple<String, String, Float> getPlaySpeed() {
        return this.playSpeed;
    }

    public final IPlayerManager getPlayerManager() {
        return this.playerManager;
    }

    public final String getScene() {
        return this.scene;
    }

    public final int getSlidesInitPosition() {
        return this.slidesInitPosition;
    }

    public final InterfaceC1657860t8P getStoryFeedViewModel() {
        return this.storyFeedViewModel;
    }

    public final int getVideoInitialStartTimeMs() {
        return this.videoInitialStartTimeMs;
    }

    public final boolean isSlideLoopingOnPause() {
        return this.isSlideLoopingOnPause;
    }

    public final void setFloatWindowCallback(InterfaceC1667990tOk interfaceC1667990tOk) {
        this.floatWindowCallback = interfaceC1667990tOk;
    }

    public final void setFloatWindowContext(InterfaceC1668010tOm interfaceC1668010tOm) {
        this.floatWindowContext = interfaceC1668010tOm;
    }

    public final void setMusicBeatsDriveState(boolean z) {
        this.musicBeatsDriveState = z;
    }

    public final void setPageType(int i) {
        this.pageType = i;
    }

    public final void setPinchViewModel(IPinchViewModel iPinchViewModel) {
        this.pinchViewModel = iPinchViewModel;
    }

    public final void setPlaySpeed(Triple<String, String, Float> triple) {
        this.playSpeed = triple;
    }

    public final void setPlayerManager(IPlayerManager iPlayerManager) {
        this.playerManager = iPlayerManager;
    }

    public final void setSlideLoopingOnPause(boolean z) {
        this.isSlideLoopingOnPause = z;
    }

    public final void setSlidesInitPosition(int i) {
        this.slidesInitPosition = i;
    }

    public final void setStoryFeedViewModel(InterfaceC1657860t8P interfaceC1657860t8P) {
        this.storyFeedViewModel = interfaceC1657860t8P;
    }

    public final void setVideoInitialStartTimeMs(int i) {
        this.videoInitialStartTimeMs = i;
    }

    public final void setEventType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.eventType = str;
    }

    public final void setFeedPIPViewModel(C1659760tBT c1659760tBT) {
        Intrinsics.checkNotNullParameter(c1659760tBT, "<set-?>");
        this.feedPIPViewModel = c1659760tBT;
    }

    public final void setScene(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.scene = str;
    }

    public FeedFloatWindowConfig(C1659760tBT feedPIPViewModel) {
        Intrinsics.checkNotNullParameter(feedPIPViewModel, "feedPIPViewModel");
        this.feedPIPViewModel = feedPIPViewModel;
        this.eventType = "";
        this.pageType = -1;
        this.scene = "";
        this.isSlideLoopingOnPause = true;
        this.musicBeatsDriveState = true;
    }
}
