package com.ss.android.ugc.aweme.poi.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes38.dex */
public final class GuideViewType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GuideViewType[] $VALUES;
    public static final GuideViewType BOTTOM_BAR;
    public static final GuideViewType DIALOG;
    public static final GuideViewType EMBEDDED_TIP;
    public final String reportName;

    public static EnumEntries<GuideViewType> getEntries() {
        return $ENTRIES;
    }

    public static GuideViewType[] values() {
        return (GuideViewType[]) $VALUES.clone();
    }

    static {
        GuideViewType guideViewType = new GuideViewType("DIALOG", 0, "dialog");
        DIALOG = guideViewType;
        GuideViewType guideViewType2 = new GuideViewType("BOTTOM_BAR", 1, "bottom_bar");
        BOTTOM_BAR = guideViewType2;
        GuideViewType guideViewType3 = new GuideViewType("EMBEDDED_TIP", 2, "embed_tip");
        EMBEDDED_TIP = guideViewType3;
        GuideViewType[] guideViewTypeArr = {guideViewType, guideViewType2, guideViewType3};
        $VALUES = guideViewTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(guideViewTypeArr);
    }

    public static GuideViewType valueOf(String str) {
        return (GuideViewType) Enum.valueOf(GuideViewType.class, str);
    }

    public GuideViewType(String str, int i, String str2) {
        this.reportName = str2;
    }
}
