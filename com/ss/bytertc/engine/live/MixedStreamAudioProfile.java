package com.ss.bytertc.engine.live;

/* loaded from: classes8.dex */
public enum MixedStreamAudioProfile {
    MIXED_STREAM_AUDIO_PROFILE_LC("LC"),
    MIXED_STREAM_AUDIO_PROFILE_HEV1("HEv1"),
    MIXED_STREAM_AUDIO_PROFILE_HEV2("HEv2");

    public String aacProfile;

    public String getValue() {
        return this.aacProfile;
    }

    MixedStreamAudioProfile(String str) {
        this.aacProfile = str;
    }
}
