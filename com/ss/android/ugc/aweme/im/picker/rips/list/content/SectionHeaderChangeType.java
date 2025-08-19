package com.ss.android.ugc.aweme.im.picker.rips.list.content;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class SectionHeaderChangeType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SectionHeaderChangeType[] $VALUES;
    public static final SectionHeaderChangeType CHANGE_SELECT_ALL;

    public static EnumEntries<SectionHeaderChangeType> getEntries() {
        return $ENTRIES;
    }

    public static SectionHeaderChangeType[] values() {
        return (SectionHeaderChangeType[]) $VALUES.clone();
    }

    static {
        SectionHeaderChangeType sectionHeaderChangeType = new SectionHeaderChangeType();
        CHANGE_SELECT_ALL = sectionHeaderChangeType;
        SectionHeaderChangeType[] sectionHeaderChangeTypeArr = {sectionHeaderChangeType};
        $VALUES = sectionHeaderChangeTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sectionHeaderChangeTypeArr);
    }

    public static SectionHeaderChangeType valueOf(String str) {
        return (SectionHeaderChangeType) Enum.valueOf(SectionHeaderChangeType.class, str);
    }
}
