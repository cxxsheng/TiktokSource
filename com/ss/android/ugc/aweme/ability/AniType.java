package com.ss.android.ugc.aweme.ability;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class AniType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AniType[] $VALUES;
    public static final AniType ALPHA;

    public static EnumEntries<AniType> getEntries() {
        return $ENTRIES;
    }

    public static AniType[] values() {
        return (AniType[]) $VALUES.clone();
    }

    static {
        AniType aniType = new AniType();
        ALPHA = aniType;
        AniType[] aniTypeArr = {aniType};
        $VALUES = aniTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aniTypeArr);
    }

    public static AniType valueOf(String str) {
        return (AniType) Enum.valueOf(AniType.class, str);
    }
}
