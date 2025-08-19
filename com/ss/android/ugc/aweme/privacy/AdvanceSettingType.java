package com.ss.android.ugc.aweme.privacy;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class AdvanceSettingType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AdvanceSettingType[] $VALUES;
    public static final AdvanceSettingType DAILY;
    public static final AdvanceSettingType DOWNLOAD;
    public static final AdvanceSettingType DUET;
    public static final AdvanceSettingType SECRET_ENTER_GUIDE;
    public static final AdvanceSettingType SECRET_PUBLISH_GUIDE;

    public static EnumEntries<AdvanceSettingType> getEntries() {
        return $ENTRIES;
    }

    public static AdvanceSettingType[] values() {
        return (AdvanceSettingType[]) $VALUES.clone();
    }

    static {
        AdvanceSettingType advanceSettingType = new AdvanceSettingType("SECRET_PUBLISH_GUIDE", 0);
        SECRET_PUBLISH_GUIDE = advanceSettingType;
        AdvanceSettingType advanceSettingType2 = new AdvanceSettingType("SECRET_ENTER_GUIDE", 1);
        SECRET_ENTER_GUIDE = advanceSettingType2;
        AdvanceSettingType advanceSettingType3 = new AdvanceSettingType("DUET", 2);
        DUET = advanceSettingType3;
        AdvanceSettingType advanceSettingType4 = new AdvanceSettingType("DAILY", 3);
        DAILY = advanceSettingType4;
        AdvanceSettingType advanceSettingType5 = new AdvanceSettingType("DOWNLOAD", 4);
        DOWNLOAD = advanceSettingType5;
        AdvanceSettingType[] advanceSettingTypeArr = {advanceSettingType, advanceSettingType2, advanceSettingType3, advanceSettingType4, advanceSettingType5};
        $VALUES = advanceSettingTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(advanceSettingTypeArr);
    }

    public static AdvanceSettingType valueOf(String str) {
        return (AdvanceSettingType) Enum.valueOf(AdvanceSettingType.class, str);
    }

    public AdvanceSettingType(String str, int i) {
    }
}
