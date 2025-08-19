package com.bytedance.android.livesdkapi.replay;

/* loaded from: classes34.dex */
public interface PaidReplayCallback {

    public static final class DefaultImpls {
        public static void onFreePlayCountDown(PaidReplayCallback paidReplayCallback, long j) {
        }
    }

    void onFreePlayCountDown(long j);

    void onStateUpdate(int i);
}
