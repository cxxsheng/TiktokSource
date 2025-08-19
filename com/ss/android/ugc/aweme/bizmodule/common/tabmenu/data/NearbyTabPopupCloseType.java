package com.ss.android.ugc.aweme.bizmodule.common.tabmenu.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class NearbyTabPopupCloseType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NearbyTabPopupCloseType[] $VALUES;
    public static final NearbyTabPopupCloseType LEAVE_FRESH;
    public static final NearbyTabPopupCloseType NEARBY_TAB_CLICK;
    public static final NearbyTabPopupCloseType PANEL_INNER;
    public static final NearbyTabPopupCloseType PANEL_OUTER;

    public static EnumEntries<NearbyTabPopupCloseType> getEntries() {
        return $ENTRIES;
    }

    public static NearbyTabPopupCloseType[] values() {
        return (NearbyTabPopupCloseType[]) $VALUES.clone();
    }

    static {
        NearbyTabPopupCloseType nearbyTabPopupCloseType = new NearbyTabPopupCloseType("NEARBY_TAB_CLICK", 0);
        NEARBY_TAB_CLICK = nearbyTabPopupCloseType;
        NearbyTabPopupCloseType nearbyTabPopupCloseType2 = new NearbyTabPopupCloseType("PANEL_OUTER", 1);
        PANEL_OUTER = nearbyTabPopupCloseType2;
        NearbyTabPopupCloseType nearbyTabPopupCloseType3 = new NearbyTabPopupCloseType("PANEL_INNER", 2);
        PANEL_INNER = nearbyTabPopupCloseType3;
        NearbyTabPopupCloseType nearbyTabPopupCloseType4 = new NearbyTabPopupCloseType("LEAVE_FRESH", 3);
        LEAVE_FRESH = nearbyTabPopupCloseType4;
        NearbyTabPopupCloseType[] nearbyTabPopupCloseTypeArr = {nearbyTabPopupCloseType, nearbyTabPopupCloseType2, nearbyTabPopupCloseType3, nearbyTabPopupCloseType4};
        $VALUES = nearbyTabPopupCloseTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nearbyTabPopupCloseTypeArr);
    }

    public static NearbyTabPopupCloseType valueOf(String str) {
        return (NearbyTabPopupCloseType) Enum.valueOf(NearbyTabPopupCloseType.class, str);
    }

    public NearbyTabPopupCloseType(String str, int i) {
    }
}
