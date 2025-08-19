package com.bytedance.android.xr.xrsdk_api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class CallType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CallType[] $VALUES;
    public static final CallType Call_TYPE_1V1;
    public static final CallType Call_TYPE_ALL;
    public static final CallType Call_TYPE_MULT;
    public static final CallType Call_TYPE_NOT_USED;
    public final int value;

    public static EnumEntries<CallType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static CallType[] values() {
        return (CallType[]) $VALUES.clone();
    }

    static {
        CallType callType = new CallType("Call_TYPE_NOT_USED", 0, 0);
        Call_TYPE_NOT_USED = callType;
        CallType callType2 = new CallType("Call_TYPE_1V1", 1, 1);
        Call_TYPE_1V1 = callType2;
        CallType callType3 = new CallType("Call_TYPE_MULT", 2, 2);
        Call_TYPE_MULT = callType3;
        CallType callType4 = new CallType("Call_TYPE_ALL", 3, 3);
        Call_TYPE_ALL = callType4;
        CallType[] callTypeArr = {callType, callType2, callType3, callType4};
        $VALUES = callTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(callTypeArr);
    }

    public static CallType valueOf(String str) {
        return (CallType) Enum.valueOf(CallType.class, str);
    }

    public CallType(String str, int i, int i2) {
        this.value = i2;
    }
}
