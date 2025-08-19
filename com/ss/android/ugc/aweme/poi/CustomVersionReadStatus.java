package com.ss.android.ugc.aweme.poi;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CustomVersionReadStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CustomVersionReadStatus[] $VALUES;
    public static final CustomVersionReadStatus DEFAULT;
    public static final CustomVersionReadStatus EXIST;
    public static final CustomVersionReadStatus NOT_EXIST;
    public final int status;

    public static EnumEntries<CustomVersionReadStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getStatus() {
        return this.status;
    }

    public static CustomVersionReadStatus[] values() {
        return (CustomVersionReadStatus[]) $VALUES.clone();
    }

    static {
        CustomVersionReadStatus customVersionReadStatus = new CustomVersionReadStatus("DEFAULT", 0, 0);
        DEFAULT = customVersionReadStatus;
        CustomVersionReadStatus customVersionReadStatus2 = new CustomVersionReadStatus("EXIST", 1, 1);
        EXIST = customVersionReadStatus2;
        CustomVersionReadStatus customVersionReadStatus3 = new CustomVersionReadStatus("NOT_EXIST", 2, 2);
        NOT_EXIST = customVersionReadStatus3;
        CustomVersionReadStatus[] customVersionReadStatusArr = {customVersionReadStatus, customVersionReadStatus2, customVersionReadStatus3};
        $VALUES = customVersionReadStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(customVersionReadStatusArr);
    }

    public static CustomVersionReadStatus valueOf(String str) {
        return (CustomVersionReadStatus) Enum.valueOf(CustomVersionReadStatus.class, str);
    }

    public CustomVersionReadStatus(String str, int i, int i2) {
        this.status = i2;
    }
}
