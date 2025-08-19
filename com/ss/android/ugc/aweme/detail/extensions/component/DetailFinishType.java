package com.ss.android.ugc.aweme.detail.extensions.component;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes22.dex */
public final class DetailFinishType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DetailFinishType[] $VALUES;
    public static final DetailFinishType CLICK_BACK;
    public static final DetailFinishType DRAG_BACK;
    public static final DetailFinishType PULL_UP_BACK;
    public static final DetailFinishType SLIDE_BACK;
    public static final DetailFinishType SYSTEM_BACK;

    public static EnumEntries<DetailFinishType> getEntries() {
        return $ENTRIES;
    }

    public static DetailFinishType[] values() {
        return (DetailFinishType[]) $VALUES.clone();
    }

    static {
        DetailFinishType detailFinishType = new DetailFinishType("SYSTEM_BACK", 0);
        SYSTEM_BACK = detailFinishType;
        DetailFinishType detailFinishType2 = new DetailFinishType("CLICK_BACK", 1);
        CLICK_BACK = detailFinishType2;
        DetailFinishType detailFinishType3 = new DetailFinishType("DRAG_BACK", 2);
        DRAG_BACK = detailFinishType3;
        DetailFinishType detailFinishType4 = new DetailFinishType("SLIDE_BACK", 3);
        SLIDE_BACK = detailFinishType4;
        DetailFinishType detailFinishType5 = new DetailFinishType("PULL_UP_BACK", 4);
        PULL_UP_BACK = detailFinishType5;
        DetailFinishType[] detailFinishTypeArr = {detailFinishType, detailFinishType2, detailFinishType3, detailFinishType4, detailFinishType5};
        $VALUES = detailFinishTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(detailFinishTypeArr);
    }

    public static DetailFinishType valueOf(String str) {
        return (DetailFinishType) Enum.valueOf(DetailFinishType.class, str);
    }

    public DetailFinishType(String str, int i) {
    }
}
