package com.ss.android.ugc.aweme.bar.skin;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class SkinManagerType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SkinManagerType[] $VALUES;
    public static final SkinManagerType HOME_OPERATION;
    public static final SkinManagerType HUBBLE;
    public static final SkinManagerType NEW;
    public static final SkinManagerType NONE;
    public static final SkinManagerType OLD;

    public static EnumEntries<SkinManagerType> getEntries() {
        return $ENTRIES;
    }

    public static SkinManagerType[] values() {
        return (SkinManagerType[]) $VALUES.clone();
    }

    static {
        SkinManagerType skinManagerType = new SkinManagerType("NONE", 0);
        NONE = skinManagerType;
        SkinManagerType skinManagerType2 = new SkinManagerType("OLD", 1);
        OLD = skinManagerType2;
        SkinManagerType skinManagerType3 = new SkinManagerType("NEW", 2);
        NEW = skinManagerType3;
        SkinManagerType skinManagerType4 = new SkinManagerType("HOME_OPERATION", 3);
        HOME_OPERATION = skinManagerType4;
        SkinManagerType skinManagerType5 = new SkinManagerType("HUBBLE", 4);
        HUBBLE = skinManagerType5;
        SkinManagerType[] skinManagerTypeArr = {skinManagerType, skinManagerType2, skinManagerType3, skinManagerType4, skinManagerType5};
        $VALUES = skinManagerTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(skinManagerTypeArr);
    }

    public static SkinManagerType valueOf(String str) {
        return (SkinManagerType) Enum.valueOf(SkinManagerType.class, str);
    }

    public SkinManagerType(String str, int i) {
    }
}
