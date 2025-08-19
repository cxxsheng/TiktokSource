package com.ss.android.ugc.aweme.live.distribute;

import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;

/* loaded from: classes16.dex */
public interface ILiveDistributePlayerHelper {
    void enterRoom();

    ILivePlayerClient getLivePlayClient();

    void hideCover();

    boolean isVS();

    boolean isVerticalStream();

    void mute(boolean z);

    void onHide();

    void onRelease();

    void onShow();

    void play(boolean z);

    void registerLiveListener(LiveDistributePlayerListener liveDistributePlayerListener);

    void release();

    void showCover();

    void stop();

    void unregisterLiveListener(LiveDistributePlayerListener liveDistributePlayerListener);
}
