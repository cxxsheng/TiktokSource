package com.bytedance.android.shopping.store.home.entity;

import X.C601330NbU;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class ToolType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ToolType[] $VALUES;
    public static final ToolType CART;
    public static final ToolType COUPON_RED_PACK;
    public static final ToolType CUSTOM_SERVICE;
    public static final C601330NbU Companion;
    public static final ToolType ORDER;
    public static final ToolType SHARE;
    public static final ToolType UNKNOWN;
    public final int type;

    public static EnumEntries<ToolType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static ToolType[] values() {
        return (ToolType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.0NbU] */
    static {
        ToolType toolType = new ToolType("UNKNOWN", 0, 0);
        UNKNOWN = toolType;
        ToolType toolType2 = new ToolType("CUSTOM_SERVICE", 1, 1);
        CUSTOM_SERVICE = toolType2;
        ToolType toolType3 = new ToolType("SHARE", 2, 2);
        SHARE = toolType3;
        ToolType toolType4 = new ToolType("CART", 3, 3);
        CART = toolType4;
        ToolType toolType5 = new ToolType("ORDER", 4, 4);
        ORDER = toolType5;
        ToolType toolType6 = new ToolType("COUPON_RED_PACK", 5, 5);
        COUPON_RED_PACK = toolType6;
        ToolType[] toolTypeArr = {toolType, toolType2, toolType3, toolType4, toolType5, toolType6};
        $VALUES = toolTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(toolTypeArr);
        Companion = new Object() { // from class: X.0NbU
        };
    }

    public static ToolType valueOf(String str) {
        return (ToolType) Enum.valueOf(ToolType.class, str);
    }

    public ToolType(String str, int i, int i2) {
        this.type = i2;
    }
}
