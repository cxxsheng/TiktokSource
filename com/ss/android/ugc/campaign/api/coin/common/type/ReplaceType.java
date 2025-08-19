package com.ss.android.ugc.campaign.api.coin.common.type;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class ReplaceType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ReplaceType[] $VALUES;
    public static final ReplaceType F_COIN_FEED;

    public static EnumEntries<ReplaceType> getEntries() {
        return $ENTRIES;
    }

    public static ReplaceType[] values() {
        return (ReplaceType[]) $VALUES.clone();
    }

    static {
        ReplaceType replaceType = new ReplaceType();
        F_COIN_FEED = replaceType;
        ReplaceType[] replaceTypeArr = {replaceType};
        $VALUES = replaceTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(replaceTypeArr);
    }

    public static ReplaceType valueOf(String str) {
        return (ReplaceType) Enum.valueOf(ReplaceType.class, str);
    }
}
