package com.ss.android.ugc.aweme.o.oplayer.modules.physical;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class OPhysicalArea {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OPhysicalArea[] $VALUES;
    public static final OPhysicalArea ALL;
    public static final OPhysicalArea BRIGHTNESS;
    public static final OPhysicalArea VOLUME;

    public static EnumEntries<OPhysicalArea> getEntries() {
        return $ENTRIES;
    }

    public final boolean allArea() {
        if (this == ALL) {
            return true;
        }
        return false;
    }

    public final boolean isBrightness() {
        if (this == BRIGHTNESS) {
            return true;
        }
        return false;
    }

    public final boolean isVolume() {
        if (this == VOLUME) {
            return true;
        }
        return false;
    }

    public static OPhysicalArea[] values() {
        return (OPhysicalArea[]) $VALUES.clone();
    }

    static {
        OPhysicalArea oPhysicalArea = new OPhysicalArea("ALL", 0);
        ALL = oPhysicalArea;
        OPhysicalArea oPhysicalArea2 = new OPhysicalArea("BRIGHTNESS", 1);
        BRIGHTNESS = oPhysicalArea2;
        OPhysicalArea oPhysicalArea3 = new OPhysicalArea("VOLUME", 2);
        VOLUME = oPhysicalArea3;
        OPhysicalArea[] oPhysicalAreaArr = {oPhysicalArea, oPhysicalArea2, oPhysicalArea3};
        $VALUES = oPhysicalAreaArr;
        $ENTRIES = EnumEntriesKt.enumEntries(oPhysicalAreaArr);
    }

    public static OPhysicalArea valueOf(String str) {
        return (OPhysicalArea) Enum.valueOf(OPhysicalArea.class, str);
    }

    public OPhysicalArea(String str, int i) {
    }
}
