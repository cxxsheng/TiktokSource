package com.bytedance.dux.token;

import X.C1CMJ;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes43.dex */
public final class ButtonSize {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ButtonSize[] $VALUES;
    public static final C1CMJ Companion;
    public static final ButtonSize LARGE;
    public static final ButtonSize MIDDLE;
    public static final ButtonSize SMALL;
    public static final ButtonSize TINY;
    public final String desc;

    public static EnumEntries<ButtonSize> getEntries() {
        return $ENTRIES;
    }

    public final String getDesc() {
        return this.desc;
    }

    public static ButtonSize[] values() {
        return (ButtonSize[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.1CMJ] */
    static {
        ButtonSize buttonSize = new ButtonSize("LARGE", 0, "large");
        LARGE = buttonSize;
        ButtonSize buttonSize2 = new ButtonSize("MIDDLE", 1, "middle");
        MIDDLE = buttonSize2;
        ButtonSize buttonSize3 = new ButtonSize("SMALL", 2, "small");
        SMALL = buttonSize3;
        ButtonSize buttonSize4 = new ButtonSize("TINY", 3, "tiny");
        TINY = buttonSize4;
        ButtonSize[] buttonSizeArr = {buttonSize, buttonSize2, buttonSize3, buttonSize4};
        $VALUES = buttonSizeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(buttonSizeArr);
        Companion = new Object() { // from class: X.1CMJ
        };
    }

    public static ButtonSize valueOf(String str) {
        return (ButtonSize) Enum.valueOf(ButtonSize.class, str);
    }

    public ButtonSize(String str, int i, String str2) {
        this.desc = str2;
    }
}
