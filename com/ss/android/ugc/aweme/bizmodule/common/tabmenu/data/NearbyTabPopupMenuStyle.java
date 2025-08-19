package com.ss.android.ugc.aweme.bizmodule.common.tabmenu.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class NearbyTabPopupMenuStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NearbyTabPopupMenuStyle[] $VALUES;
    public static final NearbyTabPopupMenuStyle DARK;
    public static final NearbyTabPopupMenuStyle LIGHT;

    public static EnumEntries<NearbyTabPopupMenuStyle> getEntries() {
        return $ENTRIES;
    }

    public static NearbyTabPopupMenuStyle[] values() {
        return (NearbyTabPopupMenuStyle[]) $VALUES.clone();
    }

    static {
        NearbyTabPopupMenuStyle nearbyTabPopupMenuStyle = new NearbyTabPopupMenuStyle("LIGHT", 0);
        LIGHT = nearbyTabPopupMenuStyle;
        NearbyTabPopupMenuStyle nearbyTabPopupMenuStyle2 = new NearbyTabPopupMenuStyle("DARK", 1);
        DARK = nearbyTabPopupMenuStyle2;
        NearbyTabPopupMenuStyle[] nearbyTabPopupMenuStyleArr = {nearbyTabPopupMenuStyle, nearbyTabPopupMenuStyle2};
        $VALUES = nearbyTabPopupMenuStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nearbyTabPopupMenuStyleArr);
    }

    public static NearbyTabPopupMenuStyle valueOf(String str) {
        return (NearbyTabPopupMenuStyle) Enum.valueOf(NearbyTabPopupMenuStyle.class, str);
    }

    public NearbyTabPopupMenuStyle(String str, int i) {
    }
}
