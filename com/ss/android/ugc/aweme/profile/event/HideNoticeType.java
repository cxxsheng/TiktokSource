package com.ss.android.ugc.aweme.profile.event;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class HideNoticeType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ HideNoticeType[] $VALUES;
    public static final HideNoticeType ALL;
    public static final HideNoticeType COMMENT;
    public static final HideNoticeType DIGG;
    public final int value;

    public static EnumEntries<HideNoticeType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static HideNoticeType[] values() {
        return (HideNoticeType[]) $VALUES.clone();
    }

    static {
        HideNoticeType hideNoticeType = new HideNoticeType("ALL", 0, 0);
        ALL = hideNoticeType;
        HideNoticeType hideNoticeType2 = new HideNoticeType("COMMENT", 1, 1);
        COMMENT = hideNoticeType2;
        HideNoticeType hideNoticeType3 = new HideNoticeType("DIGG", 2, 2);
        DIGG = hideNoticeType3;
        HideNoticeType[] hideNoticeTypeArr = {hideNoticeType, hideNoticeType2, hideNoticeType3};
        $VALUES = hideNoticeTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(hideNoticeTypeArr);
    }

    public static HideNoticeType valueOf(String str) {
        return (HideNoticeType) Enum.valueOf(HideNoticeType.class, str);
    }

    public HideNoticeType(String str, int i, int i2) {
        this.value = i2;
    }
}
