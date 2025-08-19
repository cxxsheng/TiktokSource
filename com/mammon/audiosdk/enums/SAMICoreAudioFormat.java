package com.mammon.audiosdk.enums;

import java.util.HashMap;

/* loaded from: classes27.dex */
public enum SAMICoreAudioFormat {
    PCM(0),
    WAV(1),
    AAC(2),
    OPUS(3);

    public static final HashMap<Integer, SAMICoreAudioFormat> intToEnumMap = new HashMap<>();
    public int value;

    public int getValue() {
        return this.value;
    }

    static {
        for (SAMICoreAudioFormat sAMICoreAudioFormat : values()) {
            intToEnumMap.put(Integer.valueOf(sAMICoreAudioFormat.getValue()), sAMICoreAudioFormat);
        }
    }

    public static SAMICoreAudioFormat fromInt(int i) {
        return intToEnumMap.get(Integer.valueOf(i));
    }

    SAMICoreAudioFormat(int i) {
        this.value = i;
    }
}
