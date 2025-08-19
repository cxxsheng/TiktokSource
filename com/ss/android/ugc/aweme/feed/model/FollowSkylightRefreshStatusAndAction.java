package com.ss.android.ugc.aweme.feed.model;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes36.dex */
public class FollowSkylightRefreshStatusAndAction {
    public boolean forbidShowSkylightWithPush;
    public boolean forceForbiddenShowSkylight;
    public boolean isRefreshFromOftenWatchPush;
    public boolean isRefreshWithColdStart;
    public boolean isRefreshWithLanding;
    public boolean isRefreshWithOuterPush;
    public int refreshAction;

    public final int LIZ() {
        return this.refreshAction;
    }

    public final boolean LIZIZ() {
        if (this.refreshAction == 4) {
            return true;
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FollowSkylightRefreshStatusAndAction{refreshAction=");
        sb.append(this.refreshAction);
        sb.append(", isRefreshFromOftenWatchPush=");
        sb.append(this.isRefreshFromOftenWatchPush);
        sb.append(", isRefreshWithLanding=");
        sb.append(this.isRefreshWithLanding);
        sb.append(", isRefreshWithColdStart=");
        sb.append(this.isRefreshWithColdStart);
        sb.append(", isRefreshWithOuterPush=");
        sb.append(this.isRefreshWithOuterPush);
        sb.append(", forceForbiddenShowSkylight=");
        sb.append(this.forceForbiddenShowSkylight);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public FollowSkylightRefreshStatusAndAction(int i) {
        this.refreshAction = i;
    }
}
