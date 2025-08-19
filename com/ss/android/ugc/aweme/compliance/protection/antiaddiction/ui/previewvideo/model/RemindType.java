package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes22.dex */
public final class RemindType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RemindType[] $VALUES;
    public static final RemindType Rest;
    public static final RemindType Sleep;
    public static final RemindType Unknown;
    public final String type;

    public static EnumEntries<RemindType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static RemindType[] values() {
        return (RemindType[]) $VALUES.clone();
    }

    static {
        RemindType remindType = new RemindType("Unknown", 0, "unknown");
        Unknown = remindType;
        RemindType remindType2 = new RemindType("Sleep", 1, "sleep");
        Sleep = remindType2;
        RemindType remindType3 = new RemindType("Rest", 2, "rest");
        Rest = remindType3;
        RemindType[] remindTypeArr = {remindType, remindType2, remindType3};
        $VALUES = remindTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(remindTypeArr);
    }

    public static RemindType valueOf(String str) {
        return (RemindType) Enum.valueOf(RemindType.class, str);
    }

    public RemindType(String str, int i, String str2) {
        this.type = str2;
    }
}
