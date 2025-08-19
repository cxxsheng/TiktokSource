package com.ss.android.ugc.aweme.shortvideo.uikit;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class CreativeStyleSnackBarType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CreativeStyleSnackBarType[] $VALUES;
    public static final CreativeStyleSnackBarType DELETE_POST;
    public static final CreativeStyleSnackBarType PUBLISH_SUCCESS_ALTER;
    public static final CreativeStyleSnackBarType RESHOOT;

    public static EnumEntries<CreativeStyleSnackBarType> getEntries() {
        return $ENTRIES;
    }

    public static CreativeStyleSnackBarType[] values() {
        return (CreativeStyleSnackBarType[]) $VALUES.clone();
    }

    static {
        CreativeStyleSnackBarType creativeStyleSnackBarType = new CreativeStyleSnackBarType("DELETE_POST", 0);
        DELETE_POST = creativeStyleSnackBarType;
        CreativeStyleSnackBarType creativeStyleSnackBarType2 = new CreativeStyleSnackBarType("RESHOOT", 1);
        RESHOOT = creativeStyleSnackBarType2;
        CreativeStyleSnackBarType creativeStyleSnackBarType3 = new CreativeStyleSnackBarType("PUBLISH_SUCCESS_ALTER", 2);
        PUBLISH_SUCCESS_ALTER = creativeStyleSnackBarType3;
        CreativeStyleSnackBarType[] creativeStyleSnackBarTypeArr = {creativeStyleSnackBarType, creativeStyleSnackBarType2, creativeStyleSnackBarType3};
        $VALUES = creativeStyleSnackBarTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(creativeStyleSnackBarTypeArr);
    }

    public static CreativeStyleSnackBarType valueOf(String str) {
        return (CreativeStyleSnackBarType) Enum.valueOf(CreativeStyleSnackBarType.class, str);
    }

    public CreativeStyleSnackBarType(String str, int i) {
    }
}
