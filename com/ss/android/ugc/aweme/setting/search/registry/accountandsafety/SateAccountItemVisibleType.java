package com.ss.android.ugc.aweme.setting.search.registry.accountandsafety;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class SateAccountItemVisibleType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SateAccountItemVisibleType[] $VALUES;
    public static final SateAccountItemVisibleType DECIDE_BY_DEFAULT;
    public static final SateAccountItemVisibleType GONE_BY_SETTINGS;
    public static final SateAccountItemVisibleType VISIBLE_BY_SETTING;
    public final int value;

    public static EnumEntries<SateAccountItemVisibleType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static SateAccountItemVisibleType[] values() {
        return (SateAccountItemVisibleType[]) $VALUES.clone();
    }

    static {
        SateAccountItemVisibleType sateAccountItemVisibleType = new SateAccountItemVisibleType("DECIDE_BY_DEFAULT", 0, 0);
        DECIDE_BY_DEFAULT = sateAccountItemVisibleType;
        SateAccountItemVisibleType sateAccountItemVisibleType2 = new SateAccountItemVisibleType("GONE_BY_SETTINGS", 1, 1);
        GONE_BY_SETTINGS = sateAccountItemVisibleType2;
        SateAccountItemVisibleType sateAccountItemVisibleType3 = new SateAccountItemVisibleType("VISIBLE_BY_SETTING", 2, 2);
        VISIBLE_BY_SETTING = sateAccountItemVisibleType3;
        SateAccountItemVisibleType[] sateAccountItemVisibleTypeArr = {sateAccountItemVisibleType, sateAccountItemVisibleType2, sateAccountItemVisibleType3};
        $VALUES = sateAccountItemVisibleTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sateAccountItemVisibleTypeArr);
    }

    public static SateAccountItemVisibleType valueOf(String str) {
        return (SateAccountItemVisibleType) Enum.valueOf(SateAccountItemVisibleType.class, str);
    }

    public SateAccountItemVisibleType(String str, int i, int i2) {
        this.value = i2;
    }
}
