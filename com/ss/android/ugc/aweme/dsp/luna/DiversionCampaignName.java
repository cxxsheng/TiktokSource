package com.ss.android.ugc.aweme.dsp.luna;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class DiversionCampaignName {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DiversionCampaignName[] $VALUES;
    public static final DiversionCampaignName ARTIST;
    public static final DiversionCampaignName CAMPAIGN_LISTEN_LATER;
    public static final DiversionCampaignName FULL_TRACK;
    public static final DiversionCampaignName MUSIC_CARD;
    public static final DiversionCampaignName MV;
    public static final DiversionCampaignName PLAYLIST;
    public static final DiversionCampaignName PLAYLIST_COLLECT;
    public final String campaignName;

    public static EnumEntries<DiversionCampaignName> getEntries() {
        return $ENTRIES;
    }

    public final String getCampaignName() {
        return this.campaignName;
    }

    public static DiversionCampaignName[] values() {
        return (DiversionCampaignName[]) $VALUES.clone();
    }

    static {
        DiversionCampaignName diversionCampaignName = new DiversionCampaignName("FULL_TRACK", 0, "full_track_diversion");
        FULL_TRACK = diversionCampaignName;
        DiversionCampaignName diversionCampaignName2 = new DiversionCampaignName("MV", 1, "mv_diversion");
        MV = diversionCampaignName2;
        DiversionCampaignName diversionCampaignName3 = new DiversionCampaignName("PLAYLIST", 2, "aweme_manual_playlist");
        PLAYLIST = diversionCampaignName3;
        DiversionCampaignName diversionCampaignName4 = new DiversionCampaignName("PLAYLIST_COLLECT", 3, "aweme_manual_playlist_collect");
        PLAYLIST_COLLECT = diversionCampaignName4;
        DiversionCampaignName diversionCampaignName5 = new DiversionCampaignName("ARTIST", 4, "artist_diversion");
        ARTIST = diversionCampaignName5;
        DiversionCampaignName diversionCampaignName6 = new DiversionCampaignName("CAMPAIGN_LISTEN_LATER", 5, "listen_later_playlist");
        CAMPAIGN_LISTEN_LATER = diversionCampaignName6;
        DiversionCampaignName diversionCampaignName7 = new DiversionCampaignName("MUSIC_CARD", 6, "music_card");
        MUSIC_CARD = diversionCampaignName7;
        DiversionCampaignName[] diversionCampaignNameArr = {diversionCampaignName, diversionCampaignName2, diversionCampaignName3, diversionCampaignName4, diversionCampaignName5, diversionCampaignName6, diversionCampaignName7};
        $VALUES = diversionCampaignNameArr;
        $ENTRIES = EnumEntriesKt.enumEntries(diversionCampaignNameArr);
    }

    public static DiversionCampaignName valueOf(String str) {
        return (DiversionCampaignName) Enum.valueOf(DiversionCampaignName.class, str);
    }

    public DiversionCampaignName(String str, int i, String str2) {
        this.campaignName = str2;
    }
}
