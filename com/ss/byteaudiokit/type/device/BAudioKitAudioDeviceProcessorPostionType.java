package com.ss.byteaudiokit.type.device;

/* loaded from: classes.dex */
public enum BAudioKitAudioDeviceProcessorPostionType {
    DEVICE_PROCESSOR_POS_TYPE_NONE(0),
    INPUT_DEVICE_PROCESSOR_POS_TYPE_3A_BEFORE(1),
    INPUT_DEVICE_PROCESSOR_POS_TYPE_3A_AFTER(2),
    INPUT_DEVICE_PROCESSOR_POS_TYPE_EAR_MONITOR(3),
    OUTPUT_DEVICE_PROCESSOR_POS_TYPE_DECODING_AFTER(4),
    OUTPUT_DEVICE_PROCESSOR_POS_TYPE_RENDING_BEFORE(5),
    SCREEN_DEVICE_PROCESSOR_POS_TYPE_3A_AFTER(6);

    public final int value;

    public int value() {
        return this.value;
    }

    public static BAudioKitAudioDeviceProcessorPostionType fromId(int i) {
        for (BAudioKitAudioDeviceProcessorPostionType bAudioKitAudioDeviceProcessorPostionType : values()) {
            if (bAudioKitAudioDeviceProcessorPostionType.value() == i) {
                return bAudioKitAudioDeviceProcessorPostionType;
            }
        }
        return DEVICE_PROCESSOR_POS_TYPE_NONE;
    }

    BAudioKitAudioDeviceProcessorPostionType(int i) {
        this.value = i;
    }
}
