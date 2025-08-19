package com.ss.android.ugc.aweme.dsp;

import X.C2191281Aih;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class TabInfo {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TabInfo[] $VALUES;
    public static final TabInfo CHAT;
    public static final C2191281Aih Companion;
    public static final TabInfo DSP_GUESS_LIKE;
    public static final TabInfo DSP_MY_COLLECTION;
    public static final TabInfo DSP_OTHER_COLLECTION;
    public static final TabInfo DSP_PLAY_PAGE;
    public static final TabInfo DSP_SONG_LIST;
    public static final TabInfo HOMEPAGE_HOT;
    public final String eventLoggerName;
    public final String hybridPageType;
    public final boolean isNeedLogin;

    public static EnumEntries<TabInfo> getEntries() {
        return $ENTRIES;
    }

    public final String getEventLoggerName() {
        return this.eventLoggerName;
    }

    public final String getHybridPageType() {
        return this.hybridPageType;
    }

    public final boolean isNeedLogin() {
        return this.isNeedLogin;
    }

    public static TabInfo[] values() {
        return (TabInfo[]) $VALUES.clone();
    }

    static {
        TabInfo tabInfo = new TabInfo(0, "DSP_GUESS_LIKE", "dsp_guess_like", "my_music", false);
        DSP_GUESS_LIKE = tabInfo;
        TabInfo tabInfo2 = new TabInfo(1, "DSP_MY_COLLECTION", "dsp_my_collection", "my_music", true);
        DSP_MY_COLLECTION = tabInfo2;
        TabInfo tabInfo3 = new TabInfo(2, "DSP_OTHER_COLLECTION", "dsp_other_collection", "others_music", false);
        DSP_OTHER_COLLECTION = tabInfo3;
        TabInfo tabInfo4 = new TabInfo(3, "DSP_PLAY_PAGE", "dsp_play_page", "w_song_detail", false);
        DSP_PLAY_PAGE = tabInfo4;
        TabInfo tabInfo5 = new TabInfo(4, "DSP_SONG_LIST", "song_list_detail", "song_list_detail", true);
        DSP_SONG_LIST = tabInfo5;
        TabInfo tabInfo6 = new TabInfo(5, "HOMEPAGE_HOT", "homepage_hot", "homepage_hot", false);
        HOMEPAGE_HOT = tabInfo6;
        TabInfo tabInfo7 = new TabInfo(6, "CHAT", "chat", "chat", false);
        CHAT = tabInfo7;
        TabInfo[] tabInfoArr = {tabInfo, tabInfo2, tabInfo3, tabInfo4, tabInfo5, tabInfo6, tabInfo7};
        $VALUES = tabInfoArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tabInfoArr);
        Companion = new C2191281Aih();
    }

    public static TabInfo valueOf(String str) {
        return (TabInfo) Enum.valueOf(TabInfo.class, str);
    }

    public TabInfo(int i, String str, String str2, String str3, boolean z) {
        this.hybridPageType = str2;
        this.eventLoggerName = str3;
        this.isNeedLogin = z;
    }
}
