package com.ss.android.ugc.aweme.live.distribute;

/* loaded from: classes16.dex */
public interface LiveDistributePlayerListener {
    void onFirstFrame();

    void onMute(boolean z);

    void onPlayEnd();

    void onPlayFailed(String str);

    void onReplayFreePlayCountDown(long j);

    void onReplayFreePlayEnd();

    void onReplayFreePlayStart();

    void onReplayHasFullRight();
}
