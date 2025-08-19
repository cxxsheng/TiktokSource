package com.ss.android.ugc.aweme.closefriends.moment3.db.bean;

import X.InterfaceC1788490wX6;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class AwemeCacheBean implements Serializable {

    @SerializedName("aid")
    public String aid;

    @SerializedName("author_uid")
    public String authorUid;

    @SerializedName("aweme")
    public Aweme aweme;

    @SerializedName("sources")
    public List<InterfaceC1788490wX6> sources;

    @SerializedName("update_time_stamp")
    public long updateTimeStamp;

    public final AwemeCacheBean copy(String str, String str2, Aweme aweme, long j, List<InterfaceC1788490wX6> sources) {
        Intrinsics.checkNotNullParameter(sources, "sources");
        return new AwemeCacheBean(str, str2, aweme, j, sources);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AwemeCacheBean)) {
            return false;
        }
        AwemeCacheBean awemeCacheBean = (AwemeCacheBean) obj;
        return Intrinsics.areEqual(this.aid, awemeCacheBean.aid) && Intrinsics.areEqual(this.authorUid, awemeCacheBean.authorUid) && Intrinsics.areEqual(this.aweme, awemeCacheBean.aweme) && this.updateTimeStamp == awemeCacheBean.updateTimeStamp && Intrinsics.areEqual(this.sources, awemeCacheBean.sources);
    }

    public int hashCode() {
        String str = this.aid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.authorUid;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Aweme aweme = this.aweme;
        int iHashCode3 = (iHashCode2 + (aweme != null ? aweme.hashCode() : 0)) * 31;
        long j = this.updateTimeStamp;
        return ((iHashCode3 + ((int) (j ^ (j >>> 32)))) * 31) + this.sources.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AwemeCacheBean(aid=");
        sb.append(this.aid);
        sb.append(", authorUid=");
        sb.append(this.authorUid);
        sb.append(", aweme=");
        sb.append(this.aweme);
        sb.append(", updateTimeStamp=");
        sb.append(this.updateTimeStamp);
        sb.append(", sources=");
        sb.append(this.sources);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAid() {
        return this.aid;
    }

    public final String getAuthorUid() {
        return this.authorUid;
    }

    public final Aweme getAweme() {
        return this.aweme;
    }

    public final List<InterfaceC1788490wX6> getSources() {
        return this.sources;
    }

    public final long getUpdateTimeStamp() {
        return this.updateTimeStamp;
    }

    public AwemeCacheBean() {
        this("", null, null, NetworkUtils.getServerTime(), new ArrayList());
    }

    public final void setAid(String str) {
        this.aid = str;
    }

    public final void setAuthorUid(String str) {
        this.authorUid = str;
    }

    public final void setAweme(Aweme aweme) {
        this.aweme = aweme;
    }

    public final void setUpdateTimeStamp(long j) {
        this.updateTimeStamp = j;
    }

    public final void setSources(List<InterfaceC1788490wX6> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.sources = list;
    }

    public AwemeCacheBean(String str, String str2, Aweme aweme, long j, List<InterfaceC1788490wX6> sources) {
        Intrinsics.checkNotNullParameter(sources, "sources");
        this.aid = str;
        this.authorUid = str2;
        this.aweme = aweme;
        this.updateTimeStamp = j;
        this.sources = sources;
    }
}
