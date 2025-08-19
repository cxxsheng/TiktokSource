package com.ss.android.ugc.aweme.dsp.luna;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class DiversionCampaignScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DiversionCampaignScene[] $VALUES;
    public static final DiversionCampaignScene ALBUM;
    public static final DiversionCampaignScene MUSICIAN_HOMEPAGE;
    public static final DiversionCampaignScene MV;
    public static final DiversionCampaignScene PLAYLIST;
    public static final DiversionCampaignScene TRACK;
    public static final DiversionCampaignScene TRACKS;
    public static final DiversionCampaignScene UGC_VIDEO;
    public final String campaignScene;

    public static EnumEntries<DiversionCampaignScene> getEntries() {
        return $ENTRIES;
    }

    public final String getCampaignScene() {
        return this.campaignScene;
    }

    public static DiversionCampaignScene[] values() {
        return (DiversionCampaignScene[]) $VALUES.clone();
    }

    static {
        DiversionCampaignScene diversionCampaignScene = new DiversionCampaignScene("TRACK", 0, "track");
        TRACK = diversionCampaignScene;
        DiversionCampaignScene diversionCampaignScene2 = new DiversionCampaignScene("MV", 1, "mv");
        MV = diversionCampaignScene2;
        DiversionCampaignScene diversionCampaignScene3 = new DiversionCampaignScene("UGC_VIDEO", 2, "ugc_video");
        UGC_VIDEO = diversionCampaignScene3;
        DiversionCampaignScene diversionCampaignScene4 = new DiversionCampaignScene("PLAYLIST", 3, "playlist");
        PLAYLIST = diversionCampaignScene4;
        DiversionCampaignScene diversionCampaignScene5 = new DiversionCampaignScene("MUSICIAN_HOMEPAGE", 4, "musician_homepage");
        MUSICIAN_HOMEPAGE = diversionCampaignScene5;
        DiversionCampaignScene diversionCampaignScene6 = new DiversionCampaignScene("TRACKS", 5, "tracks");
        TRACKS = diversionCampaignScene6;
        DiversionCampaignScene diversionCampaignScene7 = new DiversionCampaignScene("ALBUM", 6, "album");
        ALBUM = diversionCampaignScene7;
        DiversionCampaignScene[] diversionCampaignSceneArr = {diversionCampaignScene, diversionCampaignScene2, diversionCampaignScene3, diversionCampaignScene4, diversionCampaignScene5, diversionCampaignScene6, diversionCampaignScene7};
        $VALUES = diversionCampaignSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(diversionCampaignSceneArr);
    }

    public static DiversionCampaignScene valueOf(String str) {
        return (DiversionCampaignScene) Enum.valueOf(DiversionCampaignScene.class, str);
    }

    public DiversionCampaignScene(String str, int i, String str2) {
        this.campaignScene = str2;
    }
}
