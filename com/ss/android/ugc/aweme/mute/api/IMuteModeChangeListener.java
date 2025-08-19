package com.ss.android.ugc.aweme.mute.api;

/* loaded from: classes37.dex */
public interface IMuteModeChangeListener {

    /* loaded from: classes15.dex */
    public static final class DefaultImpls {
        public static void onMuteModeHearVoiceStatusChanged(IMuteModeChangeListener iMuteModeChangeListener, boolean z) {
        }
    }

    void onMuteModeHearVoiceStatusChanged(boolean z);

    void onMuteModeStatusChanged(int i);
}
