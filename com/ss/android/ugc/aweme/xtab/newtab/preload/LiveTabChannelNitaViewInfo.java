package com.ss.android.ugc.aweme.xtab.newtab.preload;

import X.C933580aID;
import com.ss.android.ugc.aweme.R;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class LiveTabChannelNitaViewInfo {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveTabChannelNitaViewInfo[] $VALUES;
    public static final LiveTabChannelNitaViewInfo LIVE_TAB_FEED_CHANNEL_FRAGMENT_LAYOUT;
    public static final LiveTabChannelNitaViewInfo LIVE_TAB_FEED_SUB_CHANNEL_FRAGMENT_LAYOUT;
    public final String tag;
    public final String viewTag;

    public static EnumEntries<LiveTabChannelNitaViewInfo> getEntries() {
        return $ENTRIES;
    }

    public final String getViewTag() {
        return this.viewTag;
    }

    public static LiveTabChannelNitaViewInfo[] values() {
        return (LiveTabChannelNitaViewInfo[]) $VALUES.clone();
    }

    public final MODE getMode() {
        int i = C933580aID.LIZ[ordinal()];
        if (i != 1) {
            if (i == 2) {
                return MODE.SCENE;
            }
            throw new NoWhenBranchMatchedException();
        }
        return MODE.BOOT;
    }

    public final int getResId() {
        int i = C933580aID.LIZ[ordinal()];
        if (i != 1) {
            if (i == 2) {
                return R.layout.__res_0x7f0d0877;
            }
            throw new NoWhenBranchMatchedException();
        }
        return R.layout.__res_0x7f0d227b;
    }

    public final int getTheme() {
        int i = C933580aID.LIZ[ordinal()];
        if (i != 1 && i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return R.style.__res_0x7f1200b0;
    }

    static {
        LiveTabChannelNitaViewInfo liveTabChannelNitaViewInfo = new LiveTabChannelNitaViewInfo("LIVE_TAB_FEED_CHANNEL_FRAGMENT_LAYOUT", 0, "live_tab_preload_feed_channel_fragment");
        LIVE_TAB_FEED_CHANNEL_FRAGMENT_LAYOUT = liveTabChannelNitaViewInfo;
        LiveTabChannelNitaViewInfo liveTabChannelNitaViewInfo2 = new LiveTabChannelNitaViewInfo("LIVE_TAB_FEED_SUB_CHANNEL_FRAGMENT_LAYOUT", 1, "live_tab_preload_feed_common_feed_fragment");
        LIVE_TAB_FEED_SUB_CHANNEL_FRAGMENT_LAYOUT = liveTabChannelNitaViewInfo2;
        LiveTabChannelNitaViewInfo[] liveTabChannelNitaViewInfoArr = {liveTabChannelNitaViewInfo, liveTabChannelNitaViewInfo2};
        $VALUES = liveTabChannelNitaViewInfoArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveTabChannelNitaViewInfoArr);
    }

    public static LiveTabChannelNitaViewInfo valueOf(String str) {
        return (LiveTabChannelNitaViewInfo) Enum.valueOf(LiveTabChannelNitaViewInfo.class, str);
    }

    public LiveTabChannelNitaViewInfo(String str, int i, String str2) {
        this.tag = str2;
        this.viewTag = str2;
    }
}
