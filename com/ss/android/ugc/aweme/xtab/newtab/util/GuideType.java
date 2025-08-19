package com.ss.android.ugc.aweme.xtab.newtab.util;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class GuideType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GuideType[] $VALUES;
    public static final GuideType DISCOVER_UNFOLD;
    public static final GuideType REVISIT_UNFOLD;
    public static final GuideType SLIDE_MORE_LIVE;
    public final String desc;

    public static EnumEntries<GuideType> getEntries() {
        return $ENTRIES;
    }

    public final String getDesc() {
        return this.desc;
    }

    public static GuideType[] values() {
        return (GuideType[]) $VALUES.clone();
    }

    static {
        GuideType guideType = new GuideType("SLIDE_MORE_LIVE", 0, "slide_more_live");
        SLIDE_MORE_LIVE = guideType;
        GuideType guideType2 = new GuideType("DISCOVER_UNFOLD", 1, "discover_unfold");
        DISCOVER_UNFOLD = guideType2;
        GuideType guideType3 = new GuideType("REVISIT_UNFOLD", 2, "revisit_unfold");
        REVISIT_UNFOLD = guideType3;
        GuideType[] guideTypeArr = {guideType, guideType2, guideType3};
        $VALUES = guideTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(guideTypeArr);
    }

    public static GuideType valueOf(String str) {
        return (GuideType) Enum.valueOf(GuideType.class, str);
    }

    public GuideType(String str, int i, String str2) {
        this.desc = str2;
    }
}
