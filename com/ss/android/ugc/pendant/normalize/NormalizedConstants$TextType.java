package com.ss.android.ugc.pendant.normalize;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes51.dex */
public final class NormalizedConstants$TextType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NormalizedConstants$TextType[] $VALUES;
    public static final NormalizedConstants$TextType AMOUNT;
    public final String type = "amount";

    public static EnumEntries<NormalizedConstants$TextType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static NormalizedConstants$TextType[] values() {
        return (NormalizedConstants$TextType[]) $VALUES.clone();
    }

    static {
        NormalizedConstants$TextType normalizedConstants$TextType = new NormalizedConstants$TextType();
        AMOUNT = normalizedConstants$TextType;
        NormalizedConstants$TextType[] normalizedConstants$TextTypeArr = {normalizedConstants$TextType};
        $VALUES = normalizedConstants$TextTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(normalizedConstants$TextTypeArr);
    }

    public static NormalizedConstants$TextType valueOf(String str) {
        return (NormalizedConstants$TextType) Enum.valueOf(NormalizedConstants$TextType.class, str);
    }
}
