package com.bytedance.android.xr.xrsdk_api.business.livecore;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class DisplayViewSwitchType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DisplayViewSwitchType[] $VALUES;
    public static final DisplayViewSwitchType both;
    public static final DisplayViewSwitchType localOnly;
    public static final DisplayViewSwitchType remoteOnly;

    public static EnumEntries<DisplayViewSwitchType> getEntries() {
        return $ENTRIES;
    }

    public static DisplayViewSwitchType[] values() {
        return (DisplayViewSwitchType[]) $VALUES.clone();
    }

    static {
        DisplayViewSwitchType displayViewSwitchType = new DisplayViewSwitchType("localOnly", 0);
        localOnly = displayViewSwitchType;
        DisplayViewSwitchType displayViewSwitchType2 = new DisplayViewSwitchType("remoteOnly", 1);
        remoteOnly = displayViewSwitchType2;
        DisplayViewSwitchType displayViewSwitchType3 = new DisplayViewSwitchType("both", 2);
        both = displayViewSwitchType3;
        DisplayViewSwitchType[] displayViewSwitchTypeArr = {displayViewSwitchType, displayViewSwitchType2, displayViewSwitchType3};
        $VALUES = displayViewSwitchTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(displayViewSwitchTypeArr);
    }

    public static DisplayViewSwitchType valueOf(String str) {
        return (DisplayViewSwitchType) Enum.valueOf(DisplayViewSwitchType.class, str);
    }

    public DisplayViewSwitchType(String str, int i) {
    }
}
