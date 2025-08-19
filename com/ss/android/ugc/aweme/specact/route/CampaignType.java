package com.ss.android.ugc.aweme.specact.route;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class CampaignType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CampaignType[] $VALUES;
    public static final CampaignType NationalDay;
    public static final CampaignType NotDefined;

    public static EnumEntries<CampaignType> getEntries() {
        return $ENTRIES;
    }

    public static CampaignType[] values() {
        return (CampaignType[]) $VALUES.clone();
    }

    static {
        CampaignType campaignType = new CampaignType("NationalDay", 0);
        NationalDay = campaignType;
        CampaignType campaignType2 = new CampaignType("NotDefined", 1);
        NotDefined = campaignType2;
        CampaignType[] campaignTypeArr = {campaignType, campaignType2};
        $VALUES = campaignTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(campaignTypeArr);
    }

    public static CampaignType valueOf(String str) {
        return (CampaignType) Enum.valueOf(CampaignType.class, str);
    }

    public CampaignType(String str, int i) {
    }
}
