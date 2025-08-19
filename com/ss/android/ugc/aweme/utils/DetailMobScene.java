package com.ss.android.ugc.aweme.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes22.dex */
public final class DetailMobScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DetailMobScene[] $VALUES;
    public static final DetailMobScene MUSIC_DETAIL;
    public static final DetailMobScene TRENDS_DETAIL;
    public final String pageName;

    public static EnumEntries<DetailMobScene> getEntries() {
        return $ENTRIES;
    }

    public final String getPageName() {
        return this.pageName;
    }

    public static DetailMobScene[] values() {
        return (DetailMobScene[]) $VALUES.clone();
    }

    static {
        DetailMobScene detailMobScene = new DetailMobScene("MUSIC_DETAIL", 0, "music");
        MUSIC_DETAIL = detailMobScene;
        DetailMobScene detailMobScene2 = new DetailMobScene("TRENDS_DETAIL", 1, "trends");
        TRENDS_DETAIL = detailMobScene2;
        DetailMobScene[] detailMobSceneArr = {detailMobScene, detailMobScene2};
        $VALUES = detailMobSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(detailMobSceneArr);
    }

    public static DetailMobScene valueOf(String str) {
        return (DetailMobScene) Enum.valueOf(DetailMobScene.class, str);
    }

    public DetailMobScene(String str, int i, String str2) {
        this.pageName = str2;
    }
}
