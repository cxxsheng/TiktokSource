package com.bytedance.dux.token;

import X.C1CMI;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes43.dex */
public final class ButtonShape {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ButtonShape[] $VALUES;
    public static final ButtonShape CAPSULE;
    public static final C1CMI Companion;
    public static final ButtonShape FLOATING;
    public static final ButtonShape RECTANGLE;
    public static final ButtonShape TEXT;
    public final String desc;

    public static EnumEntries<ButtonShape> getEntries() {
        return $ENTRIES;
    }

    public final String getDesc() {
        return this.desc;
    }

    public static ButtonShape[] values() {
        return (ButtonShape[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.1CMI] */
    static {
        ButtonShape buttonShape = new ButtonShape("RECTANGLE", 0, "rectangle");
        RECTANGLE = buttonShape;
        ButtonShape buttonShape2 = new ButtonShape("FLOATING", 1, "floating");
        FLOATING = buttonShape2;
        ButtonShape buttonShape3 = new ButtonShape("CAPSULE", 2, "capsule");
        CAPSULE = buttonShape3;
        ButtonShape buttonShape4 = new ButtonShape("TEXT", 3, "text");
        TEXT = buttonShape4;
        ButtonShape[] buttonShapeArr = {buttonShape, buttonShape2, buttonShape3, buttonShape4};
        $VALUES = buttonShapeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(buttonShapeArr);
        Companion = new Object() { // from class: X.1CMI
        };
    }

    public static ButtonShape valueOf(String str) {
        return (ButtonShape) Enum.valueOf(ButtonShape.class, str);
    }

    public ButtonShape(String str, int i, String str2) {
        this.desc = str2;
    }
}
