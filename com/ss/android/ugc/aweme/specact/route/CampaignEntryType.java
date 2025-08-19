package com.ss.android.ugc.aweme.specact.route;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class CampaignEntryType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CampaignEntryType[] $VALUES;
    public static final CampaignEntryType INDEPENDENT;
    public static final CampaignEntryType MESSAGE;
    public static final CampaignEntryType XTAB;

    public static EnumEntries<CampaignEntryType> getEntries() {
        return $ENTRIES;
    }

    public static CampaignEntryType[] values() {
        return (CampaignEntryType[]) $VALUES.clone();
    }

    static {
        CampaignEntryType campaignEntryType = new CampaignEntryType("XTAB", 0);
        XTAB = campaignEntryType;
        CampaignEntryType campaignEntryType2 = new CampaignEntryType("INDEPENDENT", 1);
        INDEPENDENT = campaignEntryType2;
        CampaignEntryType campaignEntryType3 = new CampaignEntryType("MESSAGE", 2);
        MESSAGE = campaignEntryType3;
        CampaignEntryType[] campaignEntryTypeArr = {campaignEntryType, campaignEntryType2, campaignEntryType3};
        $VALUES = campaignEntryTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(campaignEntryTypeArr);
    }

    public static CampaignEntryType valueOf(String str) {
        return (CampaignEntryType) Enum.valueOf(CampaignEntryType.class, str);
    }

    public CampaignEntryType(String str, int i) {
    }
}
