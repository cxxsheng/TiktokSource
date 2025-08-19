package com.ss.android.ugc.aweme.homepage.touch;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class DelayRequestType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DelayRequestType[] $VALUES;
    public static final DelayRequestType FROM_CLIENT;
    public static final DelayRequestType FROM_SERVER;
    public final int type;

    public static EnumEntries<DelayRequestType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static DelayRequestType[] values() {
        return (DelayRequestType[]) $VALUES.clone();
    }

    static {
        DelayRequestType delayRequestType = new DelayRequestType("FROM_SERVER", 0, 1);
        FROM_SERVER = delayRequestType;
        DelayRequestType delayRequestType2 = new DelayRequestType("FROM_CLIENT", 1, 2);
        FROM_CLIENT = delayRequestType2;
        DelayRequestType[] delayRequestTypeArr = {delayRequestType, delayRequestType2};
        $VALUES = delayRequestTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(delayRequestTypeArr);
    }

    public static DelayRequestType valueOf(String str) {
        return (DelayRequestType) Enum.valueOf(DelayRequestType.class, str);
    }

    public DelayRequestType(String str, int i, int i2) {
        this.type = i2;
    }
}
