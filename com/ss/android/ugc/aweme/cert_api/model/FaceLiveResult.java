package com.ss.android.ugc.aweme.cert_api.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class FaceLiveResult extends BaseResult {
    public final JSONObject extra;
    public final Integer remainedTimes;
    public final String ticket;
    public final String videoPath;

    public final FaceLiveResult copy(String str, Integer num, String str2, JSONObject jSONObject) {
        return new FaceLiveResult(str, num, str2, jSONObject);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FaceLiveResult)) {
            return false;
        }
        FaceLiveResult faceLiveResult = (FaceLiveResult) obj;
        return Intrinsics.areEqual(this.ticket, faceLiveResult.ticket) && Intrinsics.areEqual(this.remainedTimes, faceLiveResult.remainedTimes) && Intrinsics.areEqual(this.videoPath, faceLiveResult.videoPath) && Intrinsics.areEqual(this.extra, faceLiveResult.extra);
    }

    public int hashCode() {
        String str = this.ticket;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.remainedTimes;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.videoPath;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        JSONObject jSONObject = this.extra;
        return iHashCode3 + (jSONObject != null ? jSONObject.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FaceLiveResult(ticket=");
        sb.append(this.ticket);
        sb.append(", remainedTimes=");
        sb.append(this.remainedTimes);
        sb.append(", videoPath=");
        sb.append(this.videoPath);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final JSONObject getExtra() {
        return this.extra;
    }

    public final Integer getRemainedTimes() {
        return this.remainedTimes;
    }

    public final String getTicket() {
        return this.ticket;
    }

    public final String getVideoPath() {
        return this.videoPath;
    }

    public FaceLiveResult() {
        this(null, 0, null, null);
    }

    public FaceLiveResult(String str, Integer num, String str2, JSONObject jSONObject) {
        this.ticket = str;
        this.remainedTimes = num;
        this.videoPath = str2;
        this.extra = jSONObject;
    }
}
