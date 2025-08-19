package com.mammon.speechsdk.enums;

/* loaded from: classes20.dex */
public enum SAMICoreIdentify {
    SAMICoreIdentify_Streaming_ASR_Online(650),
    SAMICoreIdentify_Voice_Assistant_Online(656);

    public int value;

    public int getValue() {
        return this.value;
    }

    SAMICoreIdentify(int i) {
        this.value = i;
    }
}
