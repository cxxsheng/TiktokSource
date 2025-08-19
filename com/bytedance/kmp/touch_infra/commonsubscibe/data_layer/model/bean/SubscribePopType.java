package com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes54.dex */
public final class SubscribePopType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SubscribePopType[] $VALUES;
    public static final SubscribePopType CARD_POP;
    public static final SubscribePopType NOTICE_POP;
    public static final SubscribePopType NOTICE_X_POP;
    public static final SubscribePopType ONLY_CARD_POP;
    public final int value;

    public static EnumEntries<SubscribePopType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static SubscribePopType[] values() {
        return (SubscribePopType[]) $VALUES.clone();
    }

    static {
        SubscribePopType subscribePopType = new SubscribePopType("NOTICE_POP", 0, 1);
        NOTICE_POP = subscribePopType;
        SubscribePopType subscribePopType2 = new SubscribePopType("NOTICE_X_POP", 1, 2);
        NOTICE_X_POP = subscribePopType2;
        SubscribePopType subscribePopType3 = new SubscribePopType("CARD_POP", 2, 3);
        CARD_POP = subscribePopType3;
        SubscribePopType subscribePopType4 = new SubscribePopType("ONLY_CARD_POP", 3, 4);
        ONLY_CARD_POP = subscribePopType4;
        SubscribePopType[] subscribePopTypeArr = {subscribePopType, subscribePopType2, subscribePopType3, subscribePopType4};
        $VALUES = subscribePopTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(subscribePopTypeArr);
    }

    public static SubscribePopType valueOf(String str) {
        return (SubscribePopType) Enum.valueOf(SubscribePopType.class, str);
    }

    public SubscribePopType(String str, int i, int i2) {
        this.value = i2;
    }
}
