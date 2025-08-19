package com.bytedance.android.shopping.feed.fullproductinflow.enums;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class CampaignType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CampaignType[] $VALUES;
    public static final CampaignType GROUP;
    public static final CampaignType PRE_SALE;
    public static final CampaignType SEC_KILL;
    public static final CampaignType UN_KNOWN;
    public final int type;

    public static EnumEntries<CampaignType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static CampaignType[] values() {
        return (CampaignType[]) $VALUES.clone();
    }

    static {
        CampaignType campaignType = new CampaignType("UN_KNOWN", 0, -1);
        UN_KNOWN = campaignType;
        CampaignType campaignType2 = new CampaignType("SEC_KILL", 1, 0);
        SEC_KILL = campaignType2;
        CampaignType campaignType3 = new CampaignType("GROUP", 2, 1);
        GROUP = campaignType3;
        CampaignType campaignType4 = new CampaignType("PRE_SALE", 3, 2);
        PRE_SALE = campaignType4;
        CampaignType[] campaignTypeArr = {campaignType, campaignType2, campaignType3, campaignType4};
        $VALUES = campaignTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(campaignTypeArr);
    }

    public static CampaignType valueOf(String str) {
        return (CampaignType) Enum.valueOf(CampaignType.class, str);
    }

    public CampaignType(String str, int i, int i2) {
        this.type = i2;
    }
}
