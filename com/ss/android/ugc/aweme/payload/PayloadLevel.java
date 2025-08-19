package com.ss.android.ugc.aweme.payload;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class PayloadLevel {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PayloadLevel[] $VALUES;
    public static final PayloadLevel LEVEL_HIGH;
    public static final PayloadLevel LEVEL_LOW;
    public static final PayloadLevel LEVEL_MIDDLE;
    public static final PayloadLevel LEVEL_NONE;

    public static EnumEntries<PayloadLevel> getEntries() {
        return $ENTRIES;
    }

    public static PayloadLevel[] values() {
        return (PayloadLevel[]) $VALUES.clone();
    }

    static {
        PayloadLevel payloadLevel = new PayloadLevel("LEVEL_HIGH", 0);
        LEVEL_HIGH = payloadLevel;
        PayloadLevel payloadLevel2 = new PayloadLevel("LEVEL_MIDDLE", 1);
        LEVEL_MIDDLE = payloadLevel2;
        PayloadLevel payloadLevel3 = new PayloadLevel("LEVEL_LOW", 2);
        LEVEL_LOW = payloadLevel3;
        PayloadLevel payloadLevel4 = new PayloadLevel("LEVEL_NONE", 3);
        LEVEL_NONE = payloadLevel4;
        PayloadLevel[] payloadLevelArr = {payloadLevel, payloadLevel2, payloadLevel3, payloadLevel4};
        $VALUES = payloadLevelArr;
        $ENTRIES = EnumEntriesKt.enumEntries(payloadLevelArr);
    }

    public static PayloadLevel valueOf(String str) {
        return (PayloadLevel) Enum.valueOf(PayloadLevel.class, str);
    }

    public PayloadLevel(String str, int i) {
    }
}
