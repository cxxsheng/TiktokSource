package com.ss.android.ugc.aweme.commerce.sdk.anchor.instant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class BizType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BizType[] $VALUES;
    public static final BizType FoodTakeout;
    public static final BizType HourArrived;
    public final int scene;

    public static EnumEntries<BizType> getEntries() {
        return $ENTRIES;
    }

    public final int getScene() {
        return this.scene;
    }

    public static BizType[] values() {
        return (BizType[]) $VALUES.clone();
    }

    static {
        BizType bizType = new BizType("HourArrived", 0, 0);
        HourArrived = bizType;
        BizType bizType2 = new BizType("FoodTakeout", 1, 1);
        FoodTakeout = bizType2;
        BizType[] bizTypeArr = {bizType, bizType2};
        $VALUES = bizTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(bizTypeArr);
    }

    public static BizType valueOf(String str) {
        return (BizType) Enum.valueOf(BizType.class, str);
    }

    public BizType(String str, int i, int i2) {
        this.scene = i2;
    }
}
