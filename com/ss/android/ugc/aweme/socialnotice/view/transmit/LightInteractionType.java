package com.ss.android.ugc.aweme.socialnotice.view.transmit;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class LightInteractionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LightInteractionType[] $VALUES;
    public static final LightInteractionType LIGHT;
    public static final LightInteractionType REPLY;

    public static EnumEntries<LightInteractionType> getEntries() {
        return $ENTRIES;
    }

    public static LightInteractionType[] values() {
        return (LightInteractionType[]) $VALUES.clone();
    }

    static {
        LightInteractionType lightInteractionType = new LightInteractionType("LIGHT", 0);
        LIGHT = lightInteractionType;
        LightInteractionType lightInteractionType2 = new LightInteractionType("REPLY", 1);
        REPLY = lightInteractionType2;
        LightInteractionType[] lightInteractionTypeArr = {lightInteractionType, lightInteractionType2};
        $VALUES = lightInteractionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(lightInteractionTypeArr);
    }

    public static LightInteractionType valueOf(String str) {
        return (LightInteractionType) Enum.valueOf(LightInteractionType.class, str);
    }

    public LightInteractionType(String str, int i) {
    }
}
