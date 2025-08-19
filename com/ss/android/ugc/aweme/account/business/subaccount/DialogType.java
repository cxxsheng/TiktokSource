package com.ss.android.ugc.aweme.account.business.subaccount;

import X.C0VKH;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.ranges.RangesKt___RangesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class DialogType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DialogType[] $VALUES;
    public static final DialogType CREATE_THREE_BUTTONS;
    public static final DialogType CREATE_WITH_SWITCH;
    public static final DialogType CREATE_WITH_SWITCH_VERTICALLY;
    public static final C0VKH Companion;
    public static final DialogType JUST_CREATE;
    public static final Map<Integer, DialogType> map;
    public final int value;

    public static EnumEntries<DialogType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static DialogType[] values() {
        return (DialogType[]) $VALUES.clone();
    }

    static {
        DialogType dialogType = new DialogType("CREATE_WITH_SWITCH", 0, 0);
        CREATE_WITH_SWITCH = dialogType;
        DialogType dialogType2 = new DialogType("JUST_CREATE", 1, 1);
        JUST_CREATE = dialogType2;
        DialogType dialogType3 = new DialogType("CREATE_WITH_SWITCH_VERTICALLY", 2, 2);
        CREATE_WITH_SWITCH_VERTICALLY = dialogType3;
        DialogType dialogType4 = new DialogType("CREATE_THREE_BUTTONS", 3, 3);
        CREATE_THREE_BUTTONS = dialogType4;
        DialogType[] dialogTypeArr = {dialogType, dialogType2, dialogType3, dialogType4};
        $VALUES = dialogTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dialogTypeArr);
        Companion = new C0VKH();
        DialogType[] dialogTypeArrValues = values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(dialogTypeArrValues.length), 16));
        for (DialogType dialogType5 : dialogTypeArrValues) {
            linkedHashMap.put(Integer.valueOf(dialogType5.value), dialogType5);
        }
        map = linkedHashMap;
    }

    public static DialogType valueOf(String str) {
        return (DialogType) Enum.valueOf(DialogType.class, str);
    }

    public DialogType(String str, int i, int i2) {
        this.value = i2;
    }
}
