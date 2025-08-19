package com.bytedance.android.xr.xrsdk_api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class BizType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BizType[] $VALUES;
    public static final BizType EFFECT_GAME;
    public static final BizType ITEM_SHARING;
    public static final BizType NOT_USED;
    public final int type;

    public static EnumEntries<BizType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static BizType[] values() {
        return (BizType[]) $VALUES.clone();
    }

    static {
        BizType bizType = new BizType("NOT_USED", 0, 0);
        NOT_USED = bizType;
        BizType bizType2 = new BizType("ITEM_SHARING", 1, 1);
        ITEM_SHARING = bizType2;
        BizType bizType3 = new BizType("EFFECT_GAME", 2, 2);
        EFFECT_GAME = bizType3;
        BizType[] bizTypeArr = {bizType, bizType2, bizType3};
        $VALUES = bizTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(bizTypeArr);
    }

    public static BizType valueOf(String str) {
        return (BizType) Enum.valueOf(BizType.class, str);
    }

    public BizType(String str, int i, int i2) {
        this.type = i2;
    }
}
