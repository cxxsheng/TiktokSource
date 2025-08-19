package com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.indicatorlyrics.indicator;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class UpdateIndicatorViewType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UpdateIndicatorViewType[] $VALUES;
    public static final UpdateIndicatorViewType CLICK;
    public static final UpdateIndicatorViewType COUNT_DOWN_TIME_UP;
    public static final UpdateIndicatorViewType INIT;
    public static final UpdateIndicatorViewType SCROLL;
    public static final UpdateIndicatorViewType SCROLL_CONTRIBUTOR_SENTENCES;

    public static EnumEntries<UpdateIndicatorViewType> getEntries() {
        return $ENTRIES;
    }

    public static UpdateIndicatorViewType[] values() {
        return (UpdateIndicatorViewType[]) $VALUES.clone();
    }

    static {
        UpdateIndicatorViewType updateIndicatorViewType = new UpdateIndicatorViewType("INIT", 0);
        INIT = updateIndicatorViewType;
        UpdateIndicatorViewType updateIndicatorViewType2 = new UpdateIndicatorViewType("SCROLL", 1);
        SCROLL = updateIndicatorViewType2;
        UpdateIndicatorViewType updateIndicatorViewType3 = new UpdateIndicatorViewType("COUNT_DOWN_TIME_UP", 2);
        COUNT_DOWN_TIME_UP = updateIndicatorViewType3;
        UpdateIndicatorViewType updateIndicatorViewType4 = new UpdateIndicatorViewType("CLICK", 3);
        CLICK = updateIndicatorViewType4;
        UpdateIndicatorViewType updateIndicatorViewType5 = new UpdateIndicatorViewType("SCROLL_CONTRIBUTOR_SENTENCES", 4);
        SCROLL_CONTRIBUTOR_SENTENCES = updateIndicatorViewType5;
        UpdateIndicatorViewType[] updateIndicatorViewTypeArr = {updateIndicatorViewType, updateIndicatorViewType2, updateIndicatorViewType3, updateIndicatorViewType4, updateIndicatorViewType5};
        $VALUES = updateIndicatorViewTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(updateIndicatorViewTypeArr);
    }

    public static UpdateIndicatorViewType valueOf(String str) {
        return (UpdateIndicatorViewType) Enum.valueOf(UpdateIndicatorViewType.class, str);
    }

    public UpdateIndicatorViewType(String str, int i) {
    }
}
