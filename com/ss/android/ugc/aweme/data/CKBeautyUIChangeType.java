package com.ss.android.ugc.aweme.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes24.dex */
public final class CKBeautyUIChangeType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CKBeautyUIChangeType[] $VALUES;
    public static final CKBeautyUIChangeType GLOBAL_RESET_CHANGE;
    public static final CKBeautyUIChangeType LIST_CHANGE;
    public static final CKBeautyUIChangeType MODE_RESET_CHANGE;
    public static final CKBeautyUIChangeType NONE;
    public static final CKBeautyUIChangeType SELECT_ITEM_CHANGE;

    public static EnumEntries<CKBeautyUIChangeType> getEntries() {
        return $ENTRIES;
    }

    public static CKBeautyUIChangeType[] values() {
        return (CKBeautyUIChangeType[]) $VALUES.clone();
    }

    static {
        CKBeautyUIChangeType cKBeautyUIChangeType = new CKBeautyUIChangeType("NONE", 0);
        NONE = cKBeautyUIChangeType;
        CKBeautyUIChangeType cKBeautyUIChangeType2 = new CKBeautyUIChangeType("LIST_CHANGE", 1);
        LIST_CHANGE = cKBeautyUIChangeType2;
        CKBeautyUIChangeType cKBeautyUIChangeType3 = new CKBeautyUIChangeType("MODE_RESET_CHANGE", 2);
        MODE_RESET_CHANGE = cKBeautyUIChangeType3;
        CKBeautyUIChangeType cKBeautyUIChangeType4 = new CKBeautyUIChangeType("GLOBAL_RESET_CHANGE", 3);
        GLOBAL_RESET_CHANGE = cKBeautyUIChangeType4;
        CKBeautyUIChangeType cKBeautyUIChangeType5 = new CKBeautyUIChangeType("SELECT_ITEM_CHANGE", 4);
        SELECT_ITEM_CHANGE = cKBeautyUIChangeType5;
        CKBeautyUIChangeType[] cKBeautyUIChangeTypeArr = {cKBeautyUIChangeType, cKBeautyUIChangeType2, cKBeautyUIChangeType3, cKBeautyUIChangeType4, cKBeautyUIChangeType5};
        $VALUES = cKBeautyUIChangeTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cKBeautyUIChangeTypeArr);
    }

    public static CKBeautyUIChangeType valueOf(String str) {
        return (CKBeautyUIChangeType) Enum.valueOf(CKBeautyUIChangeType.class, str);
    }

    public CKBeautyUIChangeType(String str, int i) {
    }
}
