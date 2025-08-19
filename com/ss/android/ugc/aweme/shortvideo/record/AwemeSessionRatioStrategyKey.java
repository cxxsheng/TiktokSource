package com.ss.android.ugc.aweme.shortvideo.record;

import X.InterfaceC704930ReC;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class AwemeSessionRatioStrategyKey implements InterfaceC704930ReC {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AwemeSessionRatioStrategyKey[] $VALUES;
    public static final AwemeSessionRatioStrategyKey RATIO_1_TO_1;
    public static final AwemeSessionRatioStrategyKey RATIO_3_TO_4;
    public static final AwemeSessionRatioStrategyKey RATIO_9_TO_16;

    public static EnumEntries<AwemeSessionRatioStrategyKey> getEntries() {
        return $ENTRIES;
    }

    public static AwemeSessionRatioStrategyKey[] values() {
        return (AwemeSessionRatioStrategyKey[]) $VALUES.clone();
    }

    static {
        AwemeSessionRatioStrategyKey awemeSessionRatioStrategyKey = new AwemeSessionRatioStrategyKey("RATIO_1_TO_1", 0);
        RATIO_1_TO_1 = awemeSessionRatioStrategyKey;
        AwemeSessionRatioStrategyKey awemeSessionRatioStrategyKey2 = new AwemeSessionRatioStrategyKey("RATIO_3_TO_4", 1);
        RATIO_3_TO_4 = awemeSessionRatioStrategyKey2;
        AwemeSessionRatioStrategyKey awemeSessionRatioStrategyKey3 = new AwemeSessionRatioStrategyKey("RATIO_9_TO_16", 2);
        RATIO_9_TO_16 = awemeSessionRatioStrategyKey3;
        AwemeSessionRatioStrategyKey[] awemeSessionRatioStrategyKeyArr = {awemeSessionRatioStrategyKey, awemeSessionRatioStrategyKey2, awemeSessionRatioStrategyKey3};
        $VALUES = awemeSessionRatioStrategyKeyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(awemeSessionRatioStrategyKeyArr);
    }

    public static AwemeSessionRatioStrategyKey valueOf(String str) {
        return (AwemeSessionRatioStrategyKey) Enum.valueOf(AwemeSessionRatioStrategyKey.class, str);
    }

    public AwemeSessionRatioStrategyKey(String str, int i) {
    }
}
