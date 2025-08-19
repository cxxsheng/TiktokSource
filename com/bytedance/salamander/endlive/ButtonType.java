package com.bytedance.salamander.endlive;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ButtonType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ButtonType[] $VALUES;
    public static final ButtonType Capsule;
    public static final ButtonType Normal;
    public final long value;

    public static EnumEntries<ButtonType> getEntries() {
        return $ENTRIES;
    }

    public final long getValue() {
        return this.value;
    }

    public static ButtonType[] values() {
        return (ButtonType[]) $VALUES.clone();
    }

    static {
        ButtonType buttonType = new ButtonType("Normal", 0, 0L);
        Normal = buttonType;
        ButtonType buttonType2 = new ButtonType("Capsule", 1, 1L);
        Capsule = buttonType2;
        ButtonType[] buttonTypeArr = {buttonType, buttonType2};
        $VALUES = buttonTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(buttonTypeArr);
    }

    public static ButtonType valueOf(String str) {
        return (ButtonType) Enum.valueOf(ButtonType.class, str);
    }

    public ButtonType(String str, int i, long j) {
        this.value = j;
    }
}
