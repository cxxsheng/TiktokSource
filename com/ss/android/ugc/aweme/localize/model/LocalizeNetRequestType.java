package com.ss.android.ugc.aweme.localize.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes54.dex */
public final class LocalizeNetRequestType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LocalizeNetRequestType[] $VALUES;
    public static final LocalizeNetRequestType Get;
    public static final LocalizeNetRequestType Plan;
    public static final LocalizeNetRequestType Report;
    public static final LocalizeNetRequestType Sync;

    public static EnumEntries<LocalizeNetRequestType> getEntries() {
        return $ENTRIES;
    }

    public static LocalizeNetRequestType[] values() {
        return (LocalizeNetRequestType[]) $VALUES.clone();
    }

    static {
        LocalizeNetRequestType localizeNetRequestType = new LocalizeNetRequestType("Sync", 0);
        Sync = localizeNetRequestType;
        LocalizeNetRequestType localizeNetRequestType2 = new LocalizeNetRequestType("Plan", 1);
        Plan = localizeNetRequestType2;
        LocalizeNetRequestType localizeNetRequestType3 = new LocalizeNetRequestType("Get", 2);
        Get = localizeNetRequestType3;
        LocalizeNetRequestType localizeNetRequestType4 = new LocalizeNetRequestType("Report", 3);
        Report = localizeNetRequestType4;
        LocalizeNetRequestType[] localizeNetRequestTypeArr = {localizeNetRequestType, localizeNetRequestType2, localizeNetRequestType3, localizeNetRequestType4};
        $VALUES = localizeNetRequestTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(localizeNetRequestTypeArr);
    }

    public static LocalizeNetRequestType valueOf(String str) {
        return (LocalizeNetRequestType) Enum.valueOf(LocalizeNetRequestType.class, str);
    }

    public LocalizeNetRequestType(String str, int i) {
    }
}
