package com.ss.android.ugc.pendant.normalize;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes19.dex */
public final class NormalizedConstants$PendantClickArea {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NormalizedConstants$PendantClickArea[] $VALUES;
    public static final NormalizedConstants$PendantClickArea CLICK_AREA_CAPSULE;
    public static final NormalizedConstants$PendantClickArea CLICK_AREA_EXTEND;
    public final String value;

    public static EnumEntries<NormalizedConstants$PendantClickArea> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static NormalizedConstants$PendantClickArea[] values() {
        return (NormalizedConstants$PendantClickArea[]) $VALUES.clone();
    }

    static {
        NormalizedConstants$PendantClickArea normalizedConstants$PendantClickArea = new NormalizedConstants$PendantClickArea("CLICK_AREA_CAPSULE", 0, "capsule");
        CLICK_AREA_CAPSULE = normalizedConstants$PendantClickArea;
        NormalizedConstants$PendantClickArea normalizedConstants$PendantClickArea2 = new NormalizedConstants$PendantClickArea("CLICK_AREA_EXTEND", 1, "extend");
        CLICK_AREA_EXTEND = normalizedConstants$PendantClickArea2;
        NormalizedConstants$PendantClickArea[] normalizedConstants$PendantClickAreaArr = {normalizedConstants$PendantClickArea, normalizedConstants$PendantClickArea2};
        $VALUES = normalizedConstants$PendantClickAreaArr;
        $ENTRIES = EnumEntriesKt.enumEntries(normalizedConstants$PendantClickAreaArr);
    }

    public static NormalizedConstants$PendantClickArea valueOf(String str) {
        return (NormalizedConstants$PendantClickArea) Enum.valueOf(NormalizedConstants$PendantClickArea.class, str);
    }

    public NormalizedConstants$PendantClickArea(String str, int i, String str2) {
        this.value = str2;
    }
}
