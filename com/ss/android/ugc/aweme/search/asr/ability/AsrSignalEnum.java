package com.ss.android.ugc.aweme.search.asr.ability;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class AsrSignalEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AsrSignalEnum[] $VALUES;
    public static final AsrSignalEnum AVAILABLE_INPUT;
    public static final AsrSignalEnum FIRST_VOICE_SEND;
    public static final AsrSignalEnum INPUT_TIMEOUT;
    public static final AsrSignalEnum NETWORK_FAIL;
    public static final AsrSignalEnum NETWORK_NOT_AVAILABLE;
    public static final AsrSignalEnum NOT_FOCUSABLE;
    public static final AsrSignalEnum NULL_INPUT;
    public static final AsrSignalEnum READY;
    public static final AsrSignalEnum RECOGNITION_COMPLETION;
    public static final AsrSignalEnum SILENCE_TIMEOUT;

    public static EnumEntries<AsrSignalEnum> getEntries() {
        return $ENTRIES;
    }

    public static AsrSignalEnum[] values() {
        return (AsrSignalEnum[]) $VALUES.clone();
    }

    static {
        AsrSignalEnum asrSignalEnum = new AsrSignalEnum("READY", 0);
        READY = asrSignalEnum;
        AsrSignalEnum asrSignalEnum2 = new AsrSignalEnum("AVAILABLE_INPUT", 1);
        AVAILABLE_INPUT = asrSignalEnum2;
        AsrSignalEnum asrSignalEnum3 = new AsrSignalEnum("FIRST_VOICE_SEND", 2);
        FIRST_VOICE_SEND = asrSignalEnum3;
        AsrSignalEnum asrSignalEnum4 = new AsrSignalEnum("RECOGNITION_COMPLETION", 3);
        RECOGNITION_COMPLETION = asrSignalEnum4;
        AsrSignalEnum asrSignalEnum5 = new AsrSignalEnum("NULL_INPUT", 4);
        NULL_INPUT = asrSignalEnum5;
        AsrSignalEnum asrSignalEnum6 = new AsrSignalEnum("NOT_FOCUSABLE", 5);
        NOT_FOCUSABLE = asrSignalEnum6;
        AsrSignalEnum asrSignalEnum7 = new AsrSignalEnum("SILENCE_TIMEOUT", 6);
        SILENCE_TIMEOUT = asrSignalEnum7;
        AsrSignalEnum asrSignalEnum8 = new AsrSignalEnum("INPUT_TIMEOUT", 7);
        INPUT_TIMEOUT = asrSignalEnum8;
        AsrSignalEnum asrSignalEnum9 = new AsrSignalEnum("NETWORK_FAIL", 8);
        NETWORK_FAIL = asrSignalEnum9;
        AsrSignalEnum asrSignalEnum10 = new AsrSignalEnum("NETWORK_NOT_AVAILABLE", 9);
        NETWORK_NOT_AVAILABLE = asrSignalEnum10;
        AsrSignalEnum[] asrSignalEnumArr = {asrSignalEnum, asrSignalEnum2, asrSignalEnum3, asrSignalEnum4, asrSignalEnum5, asrSignalEnum6, asrSignalEnum7, asrSignalEnum8, asrSignalEnum9, asrSignalEnum10};
        $VALUES = asrSignalEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(asrSignalEnumArr);
    }

    public static AsrSignalEnum valueOf(String str) {
        return (AsrSignalEnum) Enum.valueOf(AsrSignalEnum.class, str);
    }

    public AsrSignalEnum(String str, int i) {
    }
}
