package com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed;

import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class HPFreqVisitedFeedParam extends DetailFeedParam {
    public boolean fetchUserRecentVideo;
    public int initialIndex;
    public String latestUid = "";
    public final ConcurrentHashMap<String, Integer> initialUnreadCount = new ConcurrentHashMap<>();
    public String source = "";
    public String title = "";
    public String lastUnreadUserId = "";

    public final boolean getFetchUserRecentVideo() {
        return this.fetchUserRecentVideo;
    }

    public final int getInitialIndex() {
        return this.initialIndex;
    }

    public final ConcurrentHashMap<String, Integer> getInitialUnreadCount() {
        return this.initialUnreadCount;
    }

    public final String getLastUnreadUserId() {
        return this.lastUnreadUserId;
    }

    public final String getLatestUid() {
        return this.latestUid;
    }

    public final String getSource() {
        return this.source;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setFetchUserRecentVideo(boolean z) {
        this.fetchUserRecentVideo = z;
    }

    public final void setInitialIndex(int i) {
        this.initialIndex = i;
    }

    public final void setLastUnreadUserId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.lastUnreadUserId = str;
    }

    public final void setLatestUid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.latestUid = str;
    }

    public final void setSource(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.source = str;
    }

    public final void setTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }
}
