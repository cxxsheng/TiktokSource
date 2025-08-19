package com.ss.android.ugc.aweme.live.distribute;

/* loaded from: classes16.dex */
public interface IReplayDistributePlayerHelper {
    void enterRoom();

    void hideCover();

    boolean isVS();

    boolean isVerticalStream();

    void mute(boolean z);

    void onHide();

    void onRelease();

    void onShow();

    void play(boolean z);

    void registerReplayListener(LiveDistributePlayerListener liveDistributePlayerListener);

    void release();

    void showCover();

    void stop();

    void unregisterReplayListener(LiveDistributePlayerListener liveDistributePlayerListener);
}
