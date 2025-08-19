package com.ss.android.ugc.aweme.poi.ugc.component;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes32.dex */
public final class RateCard {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RateCard[] $VALUES;
    public static final RateCard ENTRY;
    public static final RateCard NPS;
    public static final RateCard NPS_V2;
    public static final RateCard SCORE;
    public final String bundle;
    public final String channel = "aweme_poi_lynx_poi_ugc";

    public static EnumEntries<RateCard> getEntries() {
        return $ENTRIES;
    }

    public final String getBundle() {
        return this.bundle;
    }

    public final String getChannel() {
        return this.channel;
    }

    public static RateCard[] values() {
        return (RateCard[]) $VALUES.clone();
    }

    static {
        RateCard rateCard = new RateCard("ENTRY", 0, "rate_entry_card/template.js");
        ENTRY = rateCard;
        RateCard rateCard2 = new RateCard("NPS", 1, "nps_survey_card/template.js");
        NPS = rateCard2;
        RateCard rateCard3 = new RateCard("NPS_V2", 2, "nps_survey_card_v2/template.js");
        NPS_V2 = rateCard3;
        RateCard rateCard4 = new RateCard("SCORE", 3, "poi_score/template.js");
        SCORE = rateCard4;
        RateCard[] rateCardArr = {rateCard, rateCard2, rateCard3, rateCard4};
        $VALUES = rateCardArr;
        $ENTRIES = EnumEntriesKt.enumEntries(rateCardArr);
    }

    public static RateCard valueOf(String str) {
        return (RateCard) Enum.valueOf(RateCard.class, str);
    }

    public RateCard(String str, int i, String str2) {
        this.bundle = str2;
    }
}
