package com.ss.android.ugc.aweme.comment.input;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class TransformerType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TransformerType[] $VALUES;
    public static final TransformerType DEFAULT;

    public static EnumEntries<TransformerType> getEntries() {
        return $ENTRIES;
    }

    public static TransformerType[] values() {
        return (TransformerType[]) $VALUES.clone();
    }

    static {
        TransformerType transformerType = new TransformerType();
        DEFAULT = transformerType;
        TransformerType[] transformerTypeArr = {transformerType};
        $VALUES = transformerTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(transformerTypeArr);
    }

    public static TransformerType valueOf(String str) {
        return (TransformerType) Enum.valueOf(TransformerType.class, str);
    }
}
