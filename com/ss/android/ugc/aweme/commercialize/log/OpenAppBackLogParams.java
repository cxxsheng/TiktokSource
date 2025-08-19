package com.ss.android.ugc.aweme.commercialize.log;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class OpenAppBackLogParams implements Serializable {
    public final AwemeRawAd awemeRawAd;
    public String refer;
    public long startTime;
    public final String tag;

    public final OpenAppBackLogParams copy(String tag, long j, AwemeRawAd awemeRawAd, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return new OpenAppBackLogParams(tag, j, awemeRawAd, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OpenAppBackLogParams)) {
            return false;
        }
        OpenAppBackLogParams openAppBackLogParams = (OpenAppBackLogParams) obj;
        return Intrinsics.areEqual(this.tag, openAppBackLogParams.tag) && this.startTime == openAppBackLogParams.startTime && Intrinsics.areEqual(this.awemeRawAd, openAppBackLogParams.awemeRawAd) && Intrinsics.areEqual(this.refer, openAppBackLogParams.refer);
    }

    public int hashCode() {
        int iHashCode = this.tag.hashCode() * 31;
        long j = this.startTime;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        AwemeRawAd awemeRawAd = this.awemeRawAd;
        int iHashCode2 = (i + (awemeRawAd == null ? 0 : awemeRawAd.hashCode())) * 31;
        String str = this.refer;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final AwemeRawAd getAwemeRawAd() {
        return this.awemeRawAd;
    }

    public final String getRefer() {
        return this.refer;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final String getTag() {
        return this.tag;
    }

    public final String toJson() {
        String json = GsonProtectorUtils.toJson(new Gson(), this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tag=");
        sb.append(this.tag);
        sb.append(", startTime=");
        sb.append(this.startTime);
        sb.append(", awemeRawAd=");
        sb.append(this.awemeRawAd);
        sb.append(", refer=");
        sb.append(this.refer);
        return StringBuilderCache.release(sb);
    }

    public final void setRefer(String str) {
        this.refer = str;
    }

    public final void setStartTime(long j) {
        this.startTime = j;
    }

    public OpenAppBackLogParams(String str, long j, AwemeRawAd awemeRawAd, String str2) {
        this.tag = str;
        this.startTime = j;
        this.awemeRawAd = awemeRawAd;
        this.refer = str2;
    }
}
