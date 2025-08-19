package com.ss.android.ugc.aweme.listen.v2.module.root;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes22.dex */
public final class RootType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RootType[] $VALUES;
    public static final RootType COMMON;
    public static final RootType COMPILATION;
    public static final RootType MUSIC_CARD;

    public static EnumEntries<RootType> getEntries() {
        return $ENTRIES;
    }

    public static RootType[] values() {
        return (RootType[]) $VALUES.clone();
    }

    static {
        RootType rootType = new RootType("COMMON", 0);
        COMMON = rootType;
        RootType rootType2 = new RootType("MUSIC_CARD", 1);
        MUSIC_CARD = rootType2;
        RootType rootType3 = new RootType("COMPILATION", 2);
        COMPILATION = rootType3;
        RootType[] rootTypeArr = {rootType, rootType2, rootType3};
        $VALUES = rootTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(rootTypeArr);
    }

    public static RootType valueOf(String str) {
        return (RootType) Enum.valueOf(RootType.class, str);
    }

    public RootType(String str, int i) {
    }
}
