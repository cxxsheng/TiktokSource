package com.ss.android.ugc.aweme.feedliveshare.screen.fragment;

import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes33.dex */
public final class FlsFragmentTab {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FlsFragmentTab[] $VALUES;
    public static final FlsFragmentTab Favorite;
    public static final FlsFragmentTab Live;
    public static final FlsFragmentTab None;
    public static final FlsFragmentTab PlayGame;
    public static final FlsFragmentTab Publish;
    public static final FlsFragmentTab Recommend;
    public static final FlsFragmentTab SearchLive;
    public static final FlsFragmentTab SearchUser;
    public static final FlsFragmentTab SearchVideo;
    public static final FlsFragmentTab Theater;
    public static final FlsFragmentTab WatchVideo;
    public final long id;
    public final String title;

    public static EnumEntries<FlsFragmentTab> getEntries() {
        return $ENTRIES;
    }

    public final long getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public static FlsFragmentTab[] values() {
        return (FlsFragmentTab[]) $VALUES.clone();
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        FlsFragmentTab flsFragmentTab = new FlsFragmentTab("None", 0, 0L, "");
        None = flsFragmentTab;
        FlsFragmentTab flsFragmentTab2 = new FlsFragmentTab("Recommend", 1, 1L, "推荐");
        Recommend = flsFragmentTab2;
        FlsFragmentTab flsFragmentTab3 = new FlsFragmentTab("Publish", 2, 2L, "作品");
        Publish = flsFragmentTab3;
        FlsFragmentTab flsFragmentTab4 = new FlsFragmentTab("Favorite", 3, 3L, "喜欢");
        Favorite = flsFragmentTab4;
        FlsFragmentTab flsFragmentTab5 = new FlsFragmentTab("Live", 4, 6L, "直播");
        Live = flsFragmentTab5;
        FlsFragmentTab flsFragmentTab6 = new FlsFragmentTab("SearchVideo", 5, 4L, "视频");
        SearchVideo = flsFragmentTab6;
        FlsFragmentTab flsFragmentTab7 = new FlsFragmentTab("SearchUser", 6, 5L, "用户");
        SearchUser = flsFragmentTab7;
        FlsFragmentTab flsFragmentTab8 = new FlsFragmentTab("SearchLive", 7, 7L, "直播");
        SearchLive = flsFragmentTab8;
        FlsFragmentTab flsFragmentTab9 = new FlsFragmentTab("WatchVideo", 8, 8L, "看视频");
        WatchVideo = flsFragmentTab9;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = "放映厅";
        }
        FlsFragmentTab flsFragmentTab10 = new FlsFragmentTab("Theater", 9, 9L, (String) callScope.getCallResult().value);
        Theater = flsFragmentTab10;
        FlsFragmentTab flsFragmentTab11 = new FlsFragmentTab("PlayGame", 10, 10L, "玩游戏");
        PlayGame = flsFragmentTab11;
        FlsFragmentTab[] flsFragmentTabArr = {flsFragmentTab, flsFragmentTab2, flsFragmentTab3, flsFragmentTab4, flsFragmentTab5, flsFragmentTab6, flsFragmentTab7, flsFragmentTab8, flsFragmentTab9, flsFragmentTab10, flsFragmentTab11};
        $VALUES = flsFragmentTabArr;
        $ENTRIES = EnumEntriesKt.enumEntries(flsFragmentTabArr);
    }

    public static FlsFragmentTab valueOf(String str) {
        return (FlsFragmentTab) Enum.valueOf(FlsFragmentTab.class, str);
    }

    public FlsFragmentTab(String str, int i, long j, String str2) {
        this.id = j;
        this.title = str2;
    }
}
