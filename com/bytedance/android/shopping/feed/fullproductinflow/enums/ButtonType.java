package com.bytedance.android.shopping.feed.fullproductinflow.enums;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class ButtonType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ButtonType[] $VALUES;
    public static final ButtonType ADD_CART;
    public static final ButtonType BUY;
    public static final ButtonType GROUP_BUY;
    public static final ButtonType SINGLE_BUY;
    public static final ButtonType TIMING_APPOINT;
    public static final ButtonType UN_KNOWN;
    public final int type;

    public static EnumEntries<ButtonType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static ButtonType[] values() {
        return (ButtonType[]) $VALUES.clone();
    }

    static {
        ButtonType buttonType = new ButtonType("UN_KNOWN", 0, 0);
        UN_KNOWN = buttonType;
        ButtonType buttonType2 = new ButtonType("BUY", 1, 1);
        BUY = buttonType2;
        ButtonType buttonType3 = new ButtonType("ADD_CART", 2, 2);
        ADD_CART = buttonType3;
        ButtonType buttonType4 = new ButtonType("SINGLE_BUY", 3, 3);
        SINGLE_BUY = buttonType4;
        ButtonType buttonType5 = new ButtonType("GROUP_BUY", 4, 4);
        GROUP_BUY = buttonType5;
        ButtonType buttonType6 = new ButtonType("TIMING_APPOINT", 5, 5);
        TIMING_APPOINT = buttonType6;
        ButtonType[] buttonTypeArr = {buttonType, buttonType2, buttonType3, buttonType4, buttonType5, buttonType6};
        $VALUES = buttonTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(buttonTypeArr);
    }

    public static ButtonType valueOf(String str) {
        return (ButtonType) Enum.valueOf(ButtonType.class, str);
    }

    public ButtonType(String str, int i, int i2) {
        this.type = i2;
    }
}
