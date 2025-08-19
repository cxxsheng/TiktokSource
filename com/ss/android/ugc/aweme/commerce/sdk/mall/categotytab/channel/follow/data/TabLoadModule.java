package com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.data;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes7.dex */
public final class TabLoadModule {

    @SerializedName("need_follow_feed")
    public final boolean needFollowFeed;

    @SerializedName("need_recommend_feed")
    public final boolean needRecommendFeed;

    @SerializedName("need_skylight")
    public final boolean needSkylight;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.needSkylight), Boolean.valueOf(this.needFollowFeed), Boolean.valueOf(this.needRecommendFeed)};
    }

    public final TabLoadModule copy(boolean z, boolean z2, boolean z3) {
        return new TabLoadModule(z, z2, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TabLoadModule) {
            return CheckNpe.checkEqual(((TabLoadModule) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("TabLoadModule:%s,%s,%s", getObjects());
    }

    public final boolean getNeedFollowFeed() {
        return this.needFollowFeed;
    }

    public final boolean getNeedRecommendFeed() {
        return this.needRecommendFeed;
    }

    public final boolean getNeedSkylight() {
        return this.needSkylight;
    }

    public TabLoadModule() {
        this(false, false, false);
    }

    public TabLoadModule(boolean z, boolean z2, boolean z3) {
        this.needSkylight = z;
        this.needFollowFeed = z2;
        this.needRecommendFeed = z3;
    }
}
