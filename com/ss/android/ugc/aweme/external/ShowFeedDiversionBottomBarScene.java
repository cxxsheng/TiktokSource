package com.ss.android.ugc.aweme.external;

import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class ShowFeedDiversionBottomBarScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ShowFeedDiversionBottomBarScene[] $VALUES;
    public static final ShowFeedDiversionBottomBarScene DAILY_PLAYLIST;
    public static final ShowFeedDiversionBottomBarScene EXCITATION;
    public static final ShowFeedDiversionBottomBarScene FEED_SOCIAL_RELATION_PLAYLIST;
    public static final ShowFeedDiversionBottomBarScene FOLLOW_MUSICIAN;
    public static final ShowFeedDiversionBottomBarScene NORMAL;
    public static final ShowFeedDiversionBottomBarScene PROMOTION;
    public static final ShowFeedDiversionBottomBarScene RECOMMEND;
    public final String value;

    public static EnumEntries<ShowFeedDiversionBottomBarScene> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static ShowFeedDiversionBottomBarScene[] values() {
        return (ShowFeedDiversionBottomBarScene[]) $VALUES.clone();
    }

    static {
        ShowFeedDiversionBottomBarScene showFeedDiversionBottomBarScene = new ShowFeedDiversionBottomBarScene("NORMAL", 0, LiveAudienceAvatarConfig.DEFAULT);
        NORMAL = showFeedDiversionBottomBarScene;
        ShowFeedDiversionBottomBarScene showFeedDiversionBottomBarScene2 = new ShowFeedDiversionBottomBarScene("RECOMMEND", 1, "recommend");
        RECOMMEND = showFeedDiversionBottomBarScene2;
        ShowFeedDiversionBottomBarScene showFeedDiversionBottomBarScene3 = new ShowFeedDiversionBottomBarScene("FOLLOW_MUSICIAN", 2, "follow_musician");
        FOLLOW_MUSICIAN = showFeedDiversionBottomBarScene3;
        ShowFeedDiversionBottomBarScene showFeedDiversionBottomBarScene4 = new ShowFeedDiversionBottomBarScene("PROMOTION", 3, "promotion");
        PROMOTION = showFeedDiversionBottomBarScene4;
        ShowFeedDiversionBottomBarScene showFeedDiversionBottomBarScene5 = new ShowFeedDiversionBottomBarScene("DAILY_PLAYLIST", 4, "daily_playlist");
        DAILY_PLAYLIST = showFeedDiversionBottomBarScene5;
        ShowFeedDiversionBottomBarScene showFeedDiversionBottomBarScene6 = new ShowFeedDiversionBottomBarScene("FEED_SOCIAL_RELATION_PLAYLIST", 5, "feed_friend_playlist");
        FEED_SOCIAL_RELATION_PLAYLIST = showFeedDiversionBottomBarScene6;
        ShowFeedDiversionBottomBarScene showFeedDiversionBottomBarScene7 = new ShowFeedDiversionBottomBarScene("EXCITATION", 6, "excitation");
        EXCITATION = showFeedDiversionBottomBarScene7;
        ShowFeedDiversionBottomBarScene[] showFeedDiversionBottomBarSceneArr = {showFeedDiversionBottomBarScene, showFeedDiversionBottomBarScene2, showFeedDiversionBottomBarScene3, showFeedDiversionBottomBarScene4, showFeedDiversionBottomBarScene5, showFeedDiversionBottomBarScene6, showFeedDiversionBottomBarScene7};
        $VALUES = showFeedDiversionBottomBarSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(showFeedDiversionBottomBarSceneArr);
    }

    public static ShowFeedDiversionBottomBarScene valueOf(String str) {
        return (ShowFeedDiversionBottomBarScene) Enum.valueOf(ShowFeedDiversionBottomBarScene.class, str);
    }

    public ShowFeedDiversionBottomBarScene(String str, int i, String str2) {
        this.value = str2;
    }
}
