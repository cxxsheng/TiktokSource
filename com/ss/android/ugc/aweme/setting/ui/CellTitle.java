package com.ss.android.ugc.aweme.setting.ui;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class CellTitle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CellTitle[] $VALUES;
    public static final CellTitle ABOUT_DOUYIN;
    public final String title = "navigation_setting_about_douyin";

    public static EnumEntries<CellTitle> getEntries() {
        return $ENTRIES;
    }

    public final String getTitle() {
        return this.title;
    }

    public static CellTitle[] values() {
        return (CellTitle[]) $VALUES.clone();
    }

    static {
        CellTitle cellTitle = new CellTitle();
        ABOUT_DOUYIN = cellTitle;
        CellTitle[] cellTitleArr = {cellTitle};
        $VALUES = cellTitleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cellTitleArr);
    }

    public static CellTitle valueOf(String str) {
        return (CellTitle) Enum.valueOf(CellTitle.class, str);
    }
}
