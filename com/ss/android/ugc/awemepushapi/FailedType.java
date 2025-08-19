package com.ss.android.ugc.awemepushapi;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes38.dex */
public final class FailedType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FailedType[] $VALUES;
    public static final FailedType EMPTY_DATA;
    public static final FailedType NOTIFICATION_DISABLE;
    public static final FailedType NOTIFICATION_ENABLE;
    public static final FailedType PITAYA_FAILED;
    public static final FailedType REVERSE_EXPERIMENT;
    public static final FailedType SINGLE_SCENE_ENABLE;
    public static final FailedType SINGLE_SCENE_INVALID;
    public static final FailedType TIMES_CONTROL;
    public String reason;

    public static EnumEntries<FailedType> getEntries() {
        return $ENTRIES;
    }

    public final String getReason() {
        return this.reason;
    }

    public static FailedType[] values() {
        return (FailedType[]) $VALUES.clone();
    }

    static {
        FailedType failedType = new FailedType("EMPTY_DATA", 0, "empty data");
        EMPTY_DATA = failedType;
        FailedType failedType2 = new FailedType("TIMES_CONTROL", 1, "may be touch to often");
        TIMES_CONTROL = failedType2;
        FailedType failedType3 = new FailedType("PITAYA_FAILED", 2, "pitaya failed");
        PITAYA_FAILED = failedType3;
        FailedType failedType4 = new FailedType("REVERSE_EXPERIMENT", 3, "in push guide reverse experiment");
        REVERSE_EXPERIMENT = failedType4;
        FailedType failedType5 = new FailedType("NOTIFICATION_ENABLE", 4, "notification has enable");
        NOTIFICATION_ENABLE = failedType5;
        FailedType failedType6 = new FailedType("NOTIFICATION_DISABLE", 5, "notification is disable");
        NOTIFICATION_DISABLE = failedType6;
        FailedType failedType7 = new FailedType("SINGLE_SCENE_ENABLE", 6, "single scene has enable");
        SINGLE_SCENE_ENABLE = failedType7;
        FailedType failedType8 = new FailedType("SINGLE_SCENE_INVALID", 7, "single scene is invalid");
        SINGLE_SCENE_INVALID = failedType8;
        FailedType[] failedTypeArr = {failedType, failedType2, failedType3, failedType4, failedType5, failedType6, failedType7, failedType8};
        $VALUES = failedTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(failedTypeArr);
    }

    public final void setReason(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.reason = str;
    }

    public static FailedType valueOf(String str) {
        return (FailedType) Enum.valueOf(FailedType.class, str);
    }

    public FailedType(String str, int i, String str2) {
        this.reason = str2;
    }
}
