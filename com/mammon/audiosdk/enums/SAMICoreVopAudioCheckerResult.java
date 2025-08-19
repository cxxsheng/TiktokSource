package com.mammon.audiosdk.enums;

/* loaded from: classes13.dex */
public enum SAMICoreVopAudioCheckerResult {
    INTERNAL_ERROR(0),
    NETWORK_ERROR(1),
    PASSED(2),
    SNR_FAILED(3),
    WER_FAILED(4);

    public int value;

    public int getValue() {
        return this.value;
    }

    SAMICoreVopAudioCheckerResult(int i) {
        this.value = i;
    }
}
