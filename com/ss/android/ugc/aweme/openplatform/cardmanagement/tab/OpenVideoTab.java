package com.ss.android.ugc.aweme.openplatform.cardmanagement.tab;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes24.dex */
public final class OpenVideoTab {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OpenVideoTab[] $VALUES;
    public static final OpenVideoTab CAN_SELECTED;
    public static final OpenVideoTab NOT_SELECTED;
    public final String key;
    public final String title;

    public static EnumEntries<OpenVideoTab> getEntries() {
        return $ENTRIES;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getTitle() {
        return this.title;
    }

    public static OpenVideoTab[] values() {
        return (OpenVideoTab[]) $VALUES.clone();
    }

    static {
        OpenVideoTab openVideoTab = new OpenVideoTab("CAN_SELECTED", 0, "can_selected", "可选作品");
        CAN_SELECTED = openVideoTab;
        OpenVideoTab openVideoTab2 = new OpenVideoTab("NOT_SELECTED", 1, "not_selected", "不可选择");
        NOT_SELECTED = openVideoTab2;
        OpenVideoTab[] openVideoTabArr = {openVideoTab, openVideoTab2};
        $VALUES = openVideoTabArr;
        $ENTRIES = EnumEntriesKt.enumEntries(openVideoTabArr);
    }

    public static OpenVideoTab valueOf(String str) {
        return (OpenVideoTab) Enum.valueOf(OpenVideoTab.class, str);
    }

    public OpenVideoTab(String str, int i, String str2, String str3) {
        this.key = str2;
        this.title = str3;
    }
}
