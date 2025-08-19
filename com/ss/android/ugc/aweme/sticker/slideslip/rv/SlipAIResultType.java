package com.ss.android.ugc.aweme.sticker.slideslip.rv;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class SlipAIResultType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SlipAIResultType[] $VALUES;
    public static final SlipAIResultType EFFECT;
    public static final SlipAIResultType ORIGINAL;
    public static final SlipAIResultType PLUS;
    public static final SlipAIResultType STYLE;

    public static EnumEntries<SlipAIResultType> getEntries() {
        return $ENTRIES;
    }

    public static SlipAIResultType[] values() {
        return (SlipAIResultType[]) $VALUES.clone();
    }

    static {
        SlipAIResultType slipAIResultType = new SlipAIResultType("ORIGINAL", 0);
        ORIGINAL = slipAIResultType;
        SlipAIResultType slipAIResultType2 = new SlipAIResultType("EFFECT", 1);
        EFFECT = slipAIResultType2;
        SlipAIResultType slipAIResultType3 = new SlipAIResultType("PLUS", 2);
        PLUS = slipAIResultType3;
        SlipAIResultType slipAIResultType4 = new SlipAIResultType("STYLE", 3);
        STYLE = slipAIResultType4;
        SlipAIResultType[] slipAIResultTypeArr = {slipAIResultType, slipAIResultType2, slipAIResultType3, slipAIResultType4};
        $VALUES = slipAIResultTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(slipAIResultTypeArr);
    }

    public static SlipAIResultType valueOf(String str) {
        return (SlipAIResultType) Enum.valueOf(SlipAIResultType.class, str);
    }

    public SlipAIResultType(String str, int i) {
    }
}
