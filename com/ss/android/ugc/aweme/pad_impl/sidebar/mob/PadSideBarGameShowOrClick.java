package com.ss.android.ugc.aweme.pad_impl.sidebar.mob;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PadSideBarGameShowOrClick {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PadSideBarGameShowOrClick[] $VALUES;
    public static final PadSideBarGameShowOrClick MP_CLICK;
    public static final PadSideBarGameShowOrClick MP_SHOW;

    public static EnumEntries<PadSideBarGameShowOrClick> getEntries() {
        return $ENTRIES;
    }

    public static PadSideBarGameShowOrClick[] values() {
        return (PadSideBarGameShowOrClick[]) $VALUES.clone();
    }

    static {
        PadSideBarGameShowOrClick padSideBarGameShowOrClick = new PadSideBarGameShowOrClick("MP_SHOW", 0);
        MP_SHOW = padSideBarGameShowOrClick;
        PadSideBarGameShowOrClick padSideBarGameShowOrClick2 = new PadSideBarGameShowOrClick("MP_CLICK", 1);
        MP_CLICK = padSideBarGameShowOrClick2;
        PadSideBarGameShowOrClick[] padSideBarGameShowOrClickArr = {padSideBarGameShowOrClick, padSideBarGameShowOrClick2};
        $VALUES = padSideBarGameShowOrClickArr;
        $ENTRIES = EnumEntriesKt.enumEntries(padSideBarGameShowOrClickArr);
    }

    public static PadSideBarGameShowOrClick valueOf(String str) {
        return (PadSideBarGameShowOrClick) Enum.valueOf(PadSideBarGameShowOrClick.class, str);
    }

    public PadSideBarGameShowOrClick(String str, int i) {
    }
}
