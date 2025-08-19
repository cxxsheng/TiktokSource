package com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes54.dex */
public final class DisturbStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DisturbStatus[] $VALUES;
    public static final DisturbStatus DISTURB;
    public static final DisturbStatus UN_DISTURB;
    public final int value;

    public static EnumEntries<DisturbStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static DisturbStatus[] values() {
        return (DisturbStatus[]) $VALUES.clone();
    }

    static {
        DisturbStatus disturbStatus = new DisturbStatus("DISTURB", 0, 0);
        DISTURB = disturbStatus;
        DisturbStatus disturbStatus2 = new DisturbStatus("UN_DISTURB", 1, 1);
        UN_DISTURB = disturbStatus2;
        DisturbStatus[] disturbStatusArr = {disturbStatus, disturbStatus2};
        $VALUES = disturbStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(disturbStatusArr);
    }

    public static DisturbStatus valueOf(String str) {
        return (DisturbStatus) Enum.valueOf(DisturbStatus.class, str);
    }

    public DisturbStatus(String str, int i, int i2) {
        this.value = i2;
    }
}
