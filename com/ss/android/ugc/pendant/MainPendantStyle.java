package com.ss.android.ugc.pendant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class MainPendantStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MainPendantStyle[] $VALUES;
    public static final MainPendantStyle ECOM;
    public static final MainPendantStyle WATCH_VIDEO;

    public static EnumEntries<MainPendantStyle> getEntries() {
        return $ENTRIES;
    }

    public static MainPendantStyle[] values() {
        return (MainPendantStyle[]) $VALUES.clone();
    }

    static {
        MainPendantStyle mainPendantStyle = new MainPendantStyle("WATCH_VIDEO", 0);
        WATCH_VIDEO = mainPendantStyle;
        MainPendantStyle mainPendantStyle2 = new MainPendantStyle("ECOM", 1);
        ECOM = mainPendantStyle2;
        MainPendantStyle[] mainPendantStyleArr = {mainPendantStyle, mainPendantStyle2};
        $VALUES = mainPendantStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mainPendantStyleArr);
    }

    public static MainPendantStyle valueOf(String str) {
        return (MainPendantStyle) Enum.valueOf(MainPendantStyle.class, str);
    }

    public MainPendantStyle(String str, int i) {
    }
}
