package com.ss.android.ugc.aweme.music.detail;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ViewType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ViewType[] $VALUES;
    public static final ViewType Collect;
    public static final ViewType LeftButton;
    public static final ViewType Unknown;

    public static EnumEntries<ViewType> getEntries() {
        return $ENTRIES;
    }

    public static ViewType[] values() {
        return (ViewType[]) $VALUES.clone();
    }

    static {
        ViewType viewType = new ViewType("Collect", 0);
        Collect = viewType;
        ViewType viewType2 = new ViewType("Unknown", 1);
        Unknown = viewType2;
        ViewType viewType3 = new ViewType("LeftButton", 2);
        LeftButton = viewType3;
        ViewType[] viewTypeArr = {viewType, viewType2, viewType3};
        $VALUES = viewTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(viewTypeArr);
    }

    public static ViewType valueOf(String str) {
        return (ViewType) Enum.valueOf(ViewType.class, str);
    }

    public ViewType(String str, int i) {
    }
}
