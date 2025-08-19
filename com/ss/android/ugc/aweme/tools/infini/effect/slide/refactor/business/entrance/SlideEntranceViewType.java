package com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.entrance;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class SlideEntranceViewType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SlideEntranceViewType[] $VALUES;
    public static final SlideEntranceViewType ENTRANCE;
    public static final SlideEntranceViewType IMAGE_TEMPLATE_ENTRANCE;
    public static final SlideEntranceViewType NONE;
    public static final SlideEntranceViewType POINT_VIEW;

    public static EnumEntries<SlideEntranceViewType> getEntries() {
        return $ENTRIES;
    }

    public static SlideEntranceViewType[] values() {
        return (SlideEntranceViewType[]) $VALUES.clone();
    }

    static {
        SlideEntranceViewType slideEntranceViewType = new SlideEntranceViewType("NONE", 0);
        NONE = slideEntranceViewType;
        SlideEntranceViewType slideEntranceViewType2 = new SlideEntranceViewType("POINT_VIEW", 1);
        POINT_VIEW = slideEntranceViewType2;
        SlideEntranceViewType slideEntranceViewType3 = new SlideEntranceViewType("ENTRANCE", 2);
        ENTRANCE = slideEntranceViewType3;
        SlideEntranceViewType slideEntranceViewType4 = new SlideEntranceViewType("IMAGE_TEMPLATE_ENTRANCE", 3);
        IMAGE_TEMPLATE_ENTRANCE = slideEntranceViewType4;
        SlideEntranceViewType[] slideEntranceViewTypeArr = {slideEntranceViewType, slideEntranceViewType2, slideEntranceViewType3, slideEntranceViewType4};
        $VALUES = slideEntranceViewTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(slideEntranceViewTypeArr);
    }

    public static SlideEntranceViewType valueOf(String str) {
        return (SlideEntranceViewType) Enum.valueOf(SlideEntranceViewType.class, str);
    }

    public SlideEntranceViewType(String str, int i) {
    }
}
