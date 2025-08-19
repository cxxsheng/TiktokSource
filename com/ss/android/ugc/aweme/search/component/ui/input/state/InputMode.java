package com.ss.android.ugc.aweme.search.component.ui.input.state;

import X.C1202160hHP;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.ranges.RangesKt___RangesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class InputMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InputMode[] $VALUES;
    public static final C1202160hHP Companion;
    public static final InputMode MANUAL;
    public static final InputMode UNDEFINE;
    public static final InputMode VOICE;
    public static final Map<Integer, InputMode> valueToEnumMap;
    public final int value;

    public static EnumEntries<InputMode> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static InputMode[] values() {
        return (InputMode[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0hHP] */
    static {
        InputMode inputMode = new InputMode("UNDEFINE", 0, -996);
        UNDEFINE = inputMode;
        InputMode inputMode2 = new InputMode("MANUAL", 1, 0);
        MANUAL = inputMode2;
        InputMode inputMode3 = new InputMode("VOICE", 2, 1);
        VOICE = inputMode3;
        InputMode[] inputModeArr = {inputMode, inputMode2, inputMode3};
        $VALUES = inputModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(inputModeArr);
        Companion = new Object() { // from class: X.0hHP
        };
        InputMode[] inputModeArrValues = values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(inputModeArrValues.length), 16));
        for (InputMode inputMode4 : inputModeArrValues) {
            linkedHashMap.put(Integer.valueOf(inputMode4.value), inputMode4);
        }
        valueToEnumMap = linkedHashMap;
    }

    public static InputMode valueOf(String str) {
        return (InputMode) Enum.valueOf(InputMode.class, str);
    }

    public InputMode(String str, int i, int i2) {
        this.value = i2;
    }
}
