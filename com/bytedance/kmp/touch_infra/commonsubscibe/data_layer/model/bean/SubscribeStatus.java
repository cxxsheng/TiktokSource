package com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes54.dex */
public final class SubscribeStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SubscribeStatus[] $VALUES;
    public static final SubscribeStatus SUB;
    public static final SubscribeStatus UN_SUB;
    public final int value;

    public static EnumEntries<SubscribeStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static SubscribeStatus[] values() {
        return (SubscribeStatus[]) $VALUES.clone();
    }

    static {
        SubscribeStatus subscribeStatus = new SubscribeStatus("SUB", 0, 1);
        SUB = subscribeStatus;
        SubscribeStatus subscribeStatus2 = new SubscribeStatus("UN_SUB", 1, 2);
        UN_SUB = subscribeStatus2;
        SubscribeStatus[] subscribeStatusArr = {subscribeStatus, subscribeStatus2};
        $VALUES = subscribeStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(subscribeStatusArr);
    }

    public static SubscribeStatus valueOf(String str) {
        return (SubscribeStatus) Enum.valueOf(SubscribeStatus.class, str);
    }

    public SubscribeStatus(String str, int i, int i2) {
        this.value = i2;
    }
}
