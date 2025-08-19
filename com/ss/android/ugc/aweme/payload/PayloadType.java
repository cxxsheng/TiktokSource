package com.ss.android.ugc.aweme.payload;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes24.dex */
public final class PayloadType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PayloadType[] $VALUES;
    public static final PayloadType TYPE_INSTANT;
    public static final PayloadType TYPE_RECENT;
    public static final PayloadType TYPE_STABLE;

    public static EnumEntries<PayloadType> getEntries() {
        return $ENTRIES;
    }

    public static PayloadType[] values() {
        return (PayloadType[]) $VALUES.clone();
    }

    static {
        PayloadType payloadType = new PayloadType("TYPE_INSTANT", 0);
        TYPE_INSTANT = payloadType;
        PayloadType payloadType2 = new PayloadType("TYPE_RECENT", 1);
        TYPE_RECENT = payloadType2;
        PayloadType payloadType3 = new PayloadType("TYPE_STABLE", 2);
        TYPE_STABLE = payloadType3;
        PayloadType[] payloadTypeArr = {payloadType, payloadType2, payloadType3};
        $VALUES = payloadTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(payloadTypeArr);
    }

    public static PayloadType valueOf(String str) {
        return (PayloadType) Enum.valueOf(PayloadType.class, str);
    }

    public PayloadType(String str, int i) {
    }
}
