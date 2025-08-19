package com.ss.android.ugc.aweme.poi.service;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class LifeServiceCardLinkType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LifeServiceCardLinkType[] $VALUES;
    public static final LifeServiceCardLinkType FROM_BYTE_SYNC;
    public static final LifeServiceCardLinkType FROM_FEED;
    public static final LifeServiceCardLinkType FROM_MSG_PULL;
    public final String linkType;

    public static EnumEntries<LifeServiceCardLinkType> getEntries() {
        return $ENTRIES;
    }

    public final String getLinkType() {
        return this.linkType;
    }

    public static LifeServiceCardLinkType[] values() {
        return (LifeServiceCardLinkType[]) $VALUES.clone();
    }

    static {
        LifeServiceCardLinkType lifeServiceCardLinkType = new LifeServiceCardLinkType("FROM_BYTE_SYNC", 0, "byte_sync");
        FROM_BYTE_SYNC = lifeServiceCardLinkType;
        LifeServiceCardLinkType lifeServiceCardLinkType2 = new LifeServiceCardLinkType("FROM_MSG_PULL", 1, "pull");
        FROM_MSG_PULL = lifeServiceCardLinkType2;
        LifeServiceCardLinkType lifeServiceCardLinkType3 = new LifeServiceCardLinkType("FROM_FEED", 2, "feed");
        FROM_FEED = lifeServiceCardLinkType3;
        LifeServiceCardLinkType[] lifeServiceCardLinkTypeArr = {lifeServiceCardLinkType, lifeServiceCardLinkType2, lifeServiceCardLinkType3};
        $VALUES = lifeServiceCardLinkTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(lifeServiceCardLinkTypeArr);
    }

    public static LifeServiceCardLinkType valueOf(String str) {
        return (LifeServiceCardLinkType) Enum.valueOf(LifeServiceCardLinkType.class, str);
    }

    public LifeServiceCardLinkType(String str, int i, String str2) {
        this.linkType = str2;
    }
}
