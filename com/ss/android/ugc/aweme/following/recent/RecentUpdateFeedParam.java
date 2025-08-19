package com.ss.android.ugc.aweme.following.recent;

import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class RecentUpdateFeedParam extends DetailFeedParam {
    public boolean ignoreUnfollowed;
    public int initialIndex;
    public boolean skipAllUpdateWatchedAuthor;
    public Map<String, String> userRecReason;
    public int fromScene = 2;
    public String latestUid = "";
    public final ConcurrentHashMap<String, Integer> initialUnreadCount = new ConcurrentHashMap<>();

    public static /* synthetic */ void getFromScene$annotations() {
    }

    public final int getFromScene() {
        return this.fromScene;
    }

    public final boolean getIgnoreUnfollowed() {
        return this.ignoreUnfollowed;
    }

    public final int getInitialIndex() {
        return this.initialIndex;
    }

    public final ConcurrentHashMap<String, Integer> getInitialUnreadCount() {
        return this.initialUnreadCount;
    }

    public final String getLatestUid() {
        return this.latestUid;
    }

    public final boolean getSkipAllUpdateWatchedAuthor() {
        return this.skipAllUpdateWatchedAuthor;
    }

    public final Map<String, String> getUserRecReason() {
        return this.userRecReason;
    }

    public final void setFromScene(int i) {
        this.fromScene = i;
    }

    public final void setIgnoreUnfollowed(boolean z) {
        this.ignoreUnfollowed = z;
    }

    public final void setInitialIndex(int i) {
        this.initialIndex = i;
    }

    public final void setSkipAllUpdateWatchedAuthor(boolean z) {
        this.skipAllUpdateWatchedAuthor = z;
    }

    public final void setUserRecReason(Map<String, String> map) {
        this.userRecReason = map;
    }

    public final void setLatestUid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.latestUid = str;
    }
}
