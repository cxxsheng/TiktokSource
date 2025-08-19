package com.bytedance.android.shopping.commentv3.data;

import X.C15RZ;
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
    public static final C15RZ Companion;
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

    /* JADX WARN: Type inference failed for: r0v9, types: [X.15RZ] */
    static {
        InteractionTypeEnum interactionTypeEnum = new InteractionTypeEnum("CLICK_IMPRESSION", 0, "click_impression");
        CLICK_IMPRESSION = interactionTypeEnum;
        InteractionTypeEnum interactionTypeEnum2 = new InteractionTypeEnum("CLICK_SKU", 1, "click_sku");
        CLICK_SKU = interactionTypeEnum2;
        InteractionTypeEnum interactionTypeEnum3 = new InteractionTypeEnum("CLICK_LATEST_BTN", 2, "click_latest_button");
        CLICK_LATEST_BTN = interactionTypeEnum3;
        InteractionTypeEnum interactionTypeEnum4 = new InteractionTypeEnum("CLICK_COMPLEX_BTN", 3, "click_complex_button");
        CLICK_COMPLEX_BTN = interactionTypeEnum4;
        InteractionTypeEnum interactionTypeEnum5 = new InteractionTypeEnum("LOAD_MORE", 4, "load_more");
        LOAD_MORE = interactionTypeEnum5;
        InteractionTypeEnum interactionTypeEnum6 = new InteractionTypeEnum("CLICK_MEANINGLESS", 5, "click_meaningless");
        CLICK_MEANINGLESS = interactionTypeEnum6;
        InteractionTypeEnum[] interactionTypeEnumArr = {interactionTypeEnum, interactionTypeEnum2, interactionTypeEnum3, interactionTypeEnum4, interactionTypeEnum5, interactionTypeEnum6};
        $VALUES = interactionTypeEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(interactionTypeEnumArr);
        Companion = new Object() { // from class: X.15RZ
        };
    }

    public static InteractionTypeEnum valueOf(String str) {
        return (InteractionTypeEnum) Enum.valueOf(InteractionTypeEnum.class, str);
    }

    public InteractionTypeEnum(String str, int i, String str2) {
        this.type = str2;
    }
}
