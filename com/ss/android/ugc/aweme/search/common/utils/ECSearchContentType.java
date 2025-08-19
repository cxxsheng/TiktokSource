package com.ss.android.ugc.aweme.search.common.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class ECSearchContentType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ECSearchContentType[] $VALUES;
    public static final ECSearchContentType MIDDLE;
    public static final ECSearchContentType RESULT;
    public static final ECSearchContentType SUG;

    public static EnumEntries<ECSearchContentType> getEntries() {
        return $ENTRIES;
    }

    public static ECSearchContentType[] values() {
        return (ECSearchContentType[]) $VALUES.clone();
    }

    static {
        ECSearchContentType eCSearchContentType = new ECSearchContentType("MIDDLE", 0);
        MIDDLE = eCSearchContentType;
        ECSearchContentType eCSearchContentType2 = new ECSearchContentType("RESULT", 1);
        RESULT = eCSearchContentType2;
        ECSearchContentType eCSearchContentType3 = new ECSearchContentType("SUG", 2);
        SUG = eCSearchContentType3;
        ECSearchContentType[] eCSearchContentTypeArr = {eCSearchContentType, eCSearchContentType2, eCSearchContentType3};
        $VALUES = eCSearchContentTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(eCSearchContentTypeArr);
    }

    public static ECSearchContentType valueOf(String str) {
        return (ECSearchContentType) Enum.valueOf(ECSearchContentType.class, str);
    }

    public ECSearchContentType(String str, int i) {
    }
}
