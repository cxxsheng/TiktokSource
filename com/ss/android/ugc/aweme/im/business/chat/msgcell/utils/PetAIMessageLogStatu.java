package com.ss.android.ugc.aweme.im.business.chat.msgcell.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PetAIMessageLogStatu {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PetAIMessageLogStatu[] $VALUES;
    public static final PetAIMessageLogStatu NOT_SHOW;
    public static final PetAIMessageLogStatu SHOW_FIRST_FRAME;
    public final int value;

    public static EnumEntries<PetAIMessageLogStatu> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static PetAIMessageLogStatu[] values() {
        return (PetAIMessageLogStatu[]) $VALUES.clone();
    }

    static {
        PetAIMessageLogStatu petAIMessageLogStatu = new PetAIMessageLogStatu("SHOW_FIRST_FRAME", 0, 1);
        SHOW_FIRST_FRAME = petAIMessageLogStatu;
        PetAIMessageLogStatu petAIMessageLogStatu2 = new PetAIMessageLogStatu("NOT_SHOW", 1, 0);
        NOT_SHOW = petAIMessageLogStatu2;
        PetAIMessageLogStatu[] petAIMessageLogStatuArr = {petAIMessageLogStatu, petAIMessageLogStatu2};
        $VALUES = petAIMessageLogStatuArr;
        $ENTRIES = EnumEntriesKt.enumEntries(petAIMessageLogStatuArr);
    }

    public static PetAIMessageLogStatu valueOf(String str) {
        return (PetAIMessageLogStatu) Enum.valueOf(PetAIMessageLogStatu.class, str);
    }

    public PetAIMessageLogStatu(String str, int i, int i2) {
        this.value = i2;
    }
}
