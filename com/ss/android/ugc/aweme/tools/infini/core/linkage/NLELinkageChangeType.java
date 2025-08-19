package com.ss.android.ugc.aweme.tools.infini.core.linkage;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class NLELinkageChangeType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NLELinkageChangeType[] $VALUES;
    public static final NLELinkageChangeType ADD;
    public static final NLELinkageChangeType REMOVE;
    public static final NLELinkageChangeType UPDATE;

    public static EnumEntries<NLELinkageChangeType> getEntries() {
        return $ENTRIES;
    }

    public static NLELinkageChangeType[] values() {
        return (NLELinkageChangeType[]) $VALUES.clone();
    }

    static {
        NLELinkageChangeType nLELinkageChangeType = new NLELinkageChangeType("ADD", 0);
        ADD = nLELinkageChangeType;
        NLELinkageChangeType nLELinkageChangeType2 = new NLELinkageChangeType("UPDATE", 1);
        UPDATE = nLELinkageChangeType2;
        NLELinkageChangeType nLELinkageChangeType3 = new NLELinkageChangeType("REMOVE", 2);
        REMOVE = nLELinkageChangeType3;
        NLELinkageChangeType[] nLELinkageChangeTypeArr = {nLELinkageChangeType, nLELinkageChangeType2, nLELinkageChangeType3};
        $VALUES = nLELinkageChangeTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nLELinkageChangeTypeArr);
    }

    public static NLELinkageChangeType valueOf(String str) {
        return (NLELinkageChangeType) Enum.valueOf(NLELinkageChangeType.class, str);
    }

    public NLELinkageChangeType(String str, int i) {
    }
}
