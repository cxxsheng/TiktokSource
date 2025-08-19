package com.bytedance.android.window.shop.widget.popup.entity;

import X.C615410NyC;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.ranges.RangesKt___RangesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class WindowPopupActionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WindowPopupActionType[] $VALUES;
    public static final WindowPopupActionType CLOSE_SELF;
    public static final C615410NyC Companion;
    public static final WindowPopupActionType DELAYED_CLOSE_SELF;
    public static final WindowPopupActionType OPEN_SCHEMA;
    public static final Map<String, WindowPopupActionType> mapping;
    public final String desc;

    public static EnumEntries<WindowPopupActionType> getEntries() {
        return $ENTRIES;
    }

    public static WindowPopupActionType[] values() {
        return (WindowPopupActionType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0NyC] */
    static {
        WindowPopupActionType windowPopupActionType = new WindowPopupActionType("OPEN_SCHEMA", 0, "open_schema");
        OPEN_SCHEMA = windowPopupActionType;
        WindowPopupActionType windowPopupActionType2 = new WindowPopupActionType("CLOSE_SELF", 1, "close_self");
        CLOSE_SELF = windowPopupActionType2;
        WindowPopupActionType windowPopupActionType3 = new WindowPopupActionType("DELAYED_CLOSE_SELF", 2, "delayed_close_self");
        DELAYED_CLOSE_SELF = windowPopupActionType3;
        WindowPopupActionType[] windowPopupActionTypeArr = {windowPopupActionType, windowPopupActionType2, windowPopupActionType3};
        $VALUES = windowPopupActionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(windowPopupActionTypeArr);
        Companion = new Object() { // from class: X.0NyC
        };
        WindowPopupActionType[] windowPopupActionTypeArrValues = values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(windowPopupActionTypeArrValues.length), 16));
        for (WindowPopupActionType windowPopupActionType4 : windowPopupActionTypeArrValues) {
            linkedHashMap.put(windowPopupActionType4.desc, windowPopupActionType4);
        }
        mapping = linkedHashMap;
    }

    public static WindowPopupActionType valueOf(String str) {
        return (WindowPopupActionType) Enum.valueOf(WindowPopupActionType.class, str);
    }

    public WindowPopupActionType(String str, int i, String str2) {
        this.desc = str2;
    }
}
