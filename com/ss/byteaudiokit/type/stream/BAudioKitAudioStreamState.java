package com.ss.byteaudiokit.type.stream;

import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;

/* loaded from: classes.dex */
public enum BAudioKitAudioStreamState {
    DEFAULT(0),
    INPUT_STREAM_STATE_INIT(100),
    INPUT_STREAM_STATE_START(101),
    INPUT_STREAM_STATE_STOP(102),
    INPUT_STREAM_STATE_RELEASE(103),
    OUTPUT_STREAM_STATE_INIT(CameraPositionSearchWaitTime.DEFAULT),
    OUTPUT_STREAM_STATE_START(201),
    OUTPUT_STREAM_STATE_STOP(202),
    OUTPUT_STREAM_STATE_RELEASE(203),
    AUX_STREAM_STATE_INIT(300),
    AUX_STREAM_STATE_START(301),
    AUX_STREAM_STATE_STOP(302),
    AUX_STREAM_STATE_RELEASE(301);

    public int value;

    public int value() {
        return this.value;
    }

    public static BAudioKitAudioStreamState fromId(int i) {
        for (BAudioKitAudioStreamState bAudioKitAudioStreamState : values()) {
            if (bAudioKitAudioStreamState.value() == i) {
                return bAudioKitAudioStreamState;
            }
        }
        return DEFAULT;
    }

    BAudioKitAudioStreamState(int i) {
        this.value = i;
    }
}
