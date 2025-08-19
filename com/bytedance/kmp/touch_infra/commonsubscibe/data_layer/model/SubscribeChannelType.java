package com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes51.dex */
public final class SubscribeChannelType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SubscribeChannelType[] $VALUES;
    public static final SubscribeChannelType CARD;
    public static final SubscribeChannelType NOTICE;
    public final String value;

    public static EnumEntries<SubscribeChannelType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static SubscribeChannelType[] values() {
        return (SubscribeChannelType[]) $VALUES.clone();
    }

    static {
        SubscribeChannelType subscribeChannelType = new SubscribeChannelType("NOTICE", 0, "notice");
        NOTICE = subscribeChannelType;
        SubscribeChannelType subscribeChannelType2 = new SubscribeChannelType("CARD", 1, "card");
        CARD = subscribeChannelType2;
        SubscribeChannelType[] subscribeChannelTypeArr = {subscribeChannelType, subscribeChannelType2};
        $VALUES = subscribeChannelTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(subscribeChannelTypeArr);
    }

    public static SubscribeChannelType valueOf(String str) {
        return (SubscribeChannelType) Enum.valueOf(SubscribeChannelType.class, str);
    }

    public SubscribeChannelType(String str, int i, String str2) {
        this.value = str2;
    }
}
