package com.bytedance.android.xr.xrsdk_api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class RTMClockMsgType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RTMClockMsgType[] $VALUES;
    public static final RTMClockMsgType REQUEST;
    public static final RTMClockMsgType RESPONSE;
    public final int value;

    public static EnumEntries<RTMClockMsgType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static RTMClockMsgType[] values() {
        return (RTMClockMsgType[]) $VALUES.clone();
    }

    static {
        RTMClockMsgType rTMClockMsgType = new RTMClockMsgType("REQUEST", 0, 0);
        REQUEST = rTMClockMsgType;
        RTMClockMsgType rTMClockMsgType2 = new RTMClockMsgType("RESPONSE", 1, 1);
        RESPONSE = rTMClockMsgType2;
        RTMClockMsgType[] rTMClockMsgTypeArr = {rTMClockMsgType, rTMClockMsgType2};
        $VALUES = rTMClockMsgTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(rTMClockMsgTypeArr);
    }

    public static RTMClockMsgType valueOf(String str) {
        return (RTMClockMsgType) Enum.valueOf(RTMClockMsgType.class, str);
    }

    public RTMClockMsgType(String str, int i, int i2) {
        this.value = i2;
    }
}
