package com.bytedance.livesdk.preview.base;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class VHWidgetGroup {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VHWidgetGroup[] $VALUES;
    public static final VHWidgetGroup BOTTOM_BAR_AREA;
    public static final VHWidgetGroup EXTEND_BOTTOM_AREA;
    public static final VHWidgetGroup NO_GROUP_ID;

    public static EnumEntries<VHWidgetGroup> getEntries() {
        return $ENTRIES;
    }

    public static VHWidgetGroup[] values() {
        return (VHWidgetGroup[]) $VALUES.clone();
    }

    static {
        VHWidgetGroup vHWidgetGroup = new VHWidgetGroup("NO_GROUP_ID", 0);
        NO_GROUP_ID = vHWidgetGroup;
        VHWidgetGroup vHWidgetGroup2 = new VHWidgetGroup("EXTEND_BOTTOM_AREA", 1);
        EXTEND_BOTTOM_AREA = vHWidgetGroup2;
        VHWidgetGroup vHWidgetGroup3 = new VHWidgetGroup("BOTTOM_BAR_AREA", 2);
        BOTTOM_BAR_AREA = vHWidgetGroup3;
        VHWidgetGroup[] vHWidgetGroupArr = {vHWidgetGroup, vHWidgetGroup2, vHWidgetGroup3};
        $VALUES = vHWidgetGroupArr;
        $ENTRIES = EnumEntriesKt.enumEntries(vHWidgetGroupArr);
    }

    public static VHWidgetGroup valueOf(String str) {
        return (VHWidgetGroup) Enum.valueOf(VHWidgetGroup.class, str);
    }

    public VHWidgetGroup(String str, int i) {
    }
}
