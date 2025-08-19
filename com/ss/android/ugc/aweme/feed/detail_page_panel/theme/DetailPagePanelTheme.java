package com.ss.android.ugc.aweme.feed.detail_page_panel.theme;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class DetailPagePanelTheme {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DetailPagePanelTheme[] $VALUES;
    public static final DetailPagePanelTheme DEFAULT;
    public static final DetailPagePanelTheme NIGHT;

    public static EnumEntries<DetailPagePanelTheme> getEntries() {
        return $ENTRIES;
    }

    public static DetailPagePanelTheme[] values() {
        return (DetailPagePanelTheme[]) $VALUES.clone();
    }

    static {
        DetailPagePanelTheme detailPagePanelTheme = new DetailPagePanelTheme("DEFAULT", 0);
        DEFAULT = detailPagePanelTheme;
        DetailPagePanelTheme detailPagePanelTheme2 = new DetailPagePanelTheme("NIGHT", 1);
        NIGHT = detailPagePanelTheme2;
        DetailPagePanelTheme[] detailPagePanelThemeArr = {detailPagePanelTheme, detailPagePanelTheme2};
        $VALUES = detailPagePanelThemeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(detailPagePanelThemeArr);
    }

    public static DetailPagePanelTheme valueOf(String str) {
        return (DetailPagePanelTheme) Enum.valueOf(DetailPagePanelTheme.class, str);
    }

    public DetailPagePanelTheme(String str, int i) {
    }
}
