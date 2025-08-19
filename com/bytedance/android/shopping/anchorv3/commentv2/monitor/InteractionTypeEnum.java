package com.bytedance.android.shopping.anchorv3.commentv2.monitor;

import X.C15RY;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes38.dex */
public final class InteractionTypeEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InteractionTypeEnum[] $VALUES;
    public static final InteractionTypeEnum CLICK_COMPLEX_BTN;
    public static final InteractionTypeEnum CLICK_IMPRESSION;
    public static final InteractionTypeEnum CLICK_LATEST_BTN;
    public static final InteractionTypeEnum CLICK_MEANINGLESS;
    public static final InteractionTypeEnum CLICK_SKU;
    public static final InteractionTypeEnum CLICK_TAB;
    public static final C15RY Companion;
    public static final InteractionTypeEnum LOAD_MORE;
    public final String type;

    public static EnumEntries<InteractionTypeEnum> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static InteractionTypeEnum[] values() {
        return (InteractionTypeEnum[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.15RY] */
    static {
        InteractionTypeEnum interactionTypeEnum = new InteractionTypeEnum("CLICK_TAB", 0, "click_tab");
        CLICK_TAB = interactionTypeEnum;
        InteractionTypeEnum interactionTypeEnum2 = new InteractionTypeEnum("CLICK_IMPRESSION", 1, "click_impression");
        CLICK_IMPRESSION = interactionTypeEnum2;
        InteractionTypeEnum interactionTypeEnum3 = new InteractionTypeEnum("CLICK_SKU", 2, "click_sku");
        CLICK_SKU = interactionTypeEnum3;
        InteractionTypeEnum interactionTypeEnum4 = new InteractionTypeEnum("CLICK_LATEST_BTN", 3, "click_latest_button");
        CLICK_LATEST_BTN = interactionTypeEnum4;
        InteractionTypeEnum interactionTypeEnum5 = new InteractionTypeEnum("CLICK_COMPLEX_BTN", 4, "click_complex_button");
        CLICK_COMPLEX_BTN = interactionTypeEnum5;
        InteractionTypeEnum interactionTypeEnum6 = new InteractionTypeEnum("LOAD_MORE", 5, "load_more");
        LOAD_MORE = interactionTypeEnum6;
        InteractionTypeEnum interactionTypeEnum7 = new InteractionTypeEnum("CLICK_MEANINGLESS", 6, "click_meaningless");
        CLICK_MEANINGLESS = interactionTypeEnum7;
        InteractionTypeEnum[] interactionTypeEnumArr = {interactionTypeEnum, interactionTypeEnum2, interactionTypeEnum3, interactionTypeEnum4, interactionTypeEnum5, interactionTypeEnum6, interactionTypeEnum7};
        $VALUES = interactionTypeEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(interactionTypeEnumArr);
        Companion = new Object() { // from class: X.15RY
        };
    }

    public static InteractionTypeEnum valueOf(String str) {
        return (InteractionTypeEnum) Enum.valueOf(InteractionTypeEnum.class, str);
    }

    public InteractionTypeEnum(String str, int i, String str2) {
        this.type = str2;
    }
}
