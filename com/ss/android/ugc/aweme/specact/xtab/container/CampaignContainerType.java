package com.ss.android.ugc.aweme.specact.xtab.container;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class CampaignContainerType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CampaignContainerType[] $VALUES;
    public static final CampaignContainerType TYPE_ANNIE;
    public static final CampaignContainerType TYPE_FLOWER;
    public final String type;

    public static EnumEntries<CampaignContainerType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static CampaignContainerType[] values() {
        return (CampaignContainerType[]) $VALUES.clone();
    }

    static {
        CampaignContainerType campaignContainerType = new CampaignContainerType("TYPE_FLOWER", 0, "activity");
        TYPE_FLOWER = campaignContainerType;
        CampaignContainerType campaignContainerType2 = new CampaignContainerType("TYPE_ANNIE", 1, "live_activity");
        TYPE_ANNIE = campaignContainerType2;
        CampaignContainerType[] campaignContainerTypeArr = {campaignContainerType, campaignContainerType2};
        $VALUES = campaignContainerTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(campaignContainerTypeArr);
    }

    public static CampaignContainerType valueOf(String str) {
        return (CampaignContainerType) Enum.valueOf(CampaignContainerType.class, str);
    }

    public CampaignContainerType(String str, int i, String str2) {
        this.type = str2;
    }
}
