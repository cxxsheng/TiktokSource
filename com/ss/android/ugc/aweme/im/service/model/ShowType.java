package com.ss.android.ugc.aweme.im.service.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class ShowType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ShowType[] $VALUES;
    public static final ShowType HIGH;
    public static final ShowType SHORT;
    public static final ShowType SHORT_NEW;
    public final int type;

    public static EnumEntries<ShowType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static ShowType[] values() {
        return (ShowType[]) $VALUES.clone();
    }

    static {
        ShowType showType = new ShowType("HIGH", 0, 0);
        HIGH = showType;
        ShowType showType2 = new ShowType("SHORT", 1, 1);
        SHORT = showType2;
        ShowType showType3 = new ShowType("SHORT_NEW", 2, 2);
        SHORT_NEW = showType3;
        ShowType[] showTypeArr = {showType, showType2, showType3};
        $VALUES = showTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(showTypeArr);
    }

    public static ShowType valueOf(String str) {
        return (ShowType) Enum.valueOf(ShowType.class, str);
    }

    public ShowType(String str, int i, int i2) {
        this.type = i2;
    }
}
