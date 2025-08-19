package com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.data;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class FollowTabModel {

    @SerializedName("bff_data")
    public final FollowTabModelBffModel bff;

    @SerializedName("chunked_section")
    public String chunkedSection;

    @SerializedName("cursor")
    public final int cursor;

    @SerializedName("has_more")
    public final boolean hasMore;

    @SerializedName("log_id")
    public String logId;

    @SerializedName("server_time")
    public Map<String, ? extends Object> serverTiming;

    @SerializedName("status_code")
    public final Integer statusCode;

    @SerializedName("status_message")
    public final String statusMessage;

    public final FollowTabModel copy(FollowTabModelBffModel followTabModelBffModel, boolean z, int i, Integer num, String str, String str2, Map<String, ? extends Object> map, String str3) {
        return new FollowTabModel(followTabModelBffModel, z, i, num, str, str2, map, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FollowTabModel)) {
            return false;
        }
        FollowTabModel followTabModel = (FollowTabModel) obj;
        return Intrinsics.areEqual(this.bff, followTabModel.bff) && this.hasMore == followTabModel.hasMore && this.cursor == followTabModel.cursor && Intrinsics.areEqual(this.statusCode, followTabModel.statusCode) && Intrinsics.areEqual(this.statusMessage, followTabModel.statusMessage) && Intrinsics.areEqual(this.chunkedSection, followTabModel.chunkedSection) && Intrinsics.areEqual(this.serverTiming, followTabModel.serverTiming) && Intrinsics.areEqual(this.logId, followTabModel.logId);
    }

    public int hashCode() {
        FollowTabModelBffModel followTabModelBffModel = this.bff;
        int iHashCode = (((((followTabModelBffModel == null ? 0 : followTabModelBffModel.hashCode()) * 31) + (this.hasMore ? 1231 : 1237)) * 31) + this.cursor) * 31;
        Integer num = this.statusCode;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.statusMessage;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.chunkedSection;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, ? extends Object> map = this.serverTiming;
        int iHashCode5 = (iHashCode4 + (map == null ? 0 : map.hashCode())) * 31;
        String str3 = this.logId;
        return iHashCode5 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FollowTabModel(bff=");
        sb.append(this.bff);
        sb.append(", hasMore=");
        sb.append(this.hasMore);
        sb.append(", cursor=");
        sb.append(this.cursor);
        sb.append(", statusCode=");
        sb.append(this.statusCode);
        sb.append(", statusMessage=");
        sb.append(this.statusMessage);
        sb.append(", chunkedSection=");
        sb.append(this.chunkedSection);
        sb.append(", serverTiming=");
        sb.append(this.serverTiming);
        sb.append(", logId=");
        sb.append(this.logId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final FollowTabModelBffModel getBff() {
        return this.bff;
    }

    public final String getChunkedSection() {
        return this.chunkedSection;
    }

    public final int getCursor() {
        return this.cursor;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final String getLogId() {
        return this.logId;
    }

    public final Map<String, Object> getServerTiming() {
        return this.serverTiming;
    }

    public final Integer getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMessage() {
        return this.statusMessage;
    }

    public FollowTabModel() {
        this(null, true, 0, 0, null, null, null, null);
    }

    public final void setChunkedSection(String str) {
        this.chunkedSection = str;
    }

    public final void setLogId(String str) {
        this.logId = str;
    }

    public final void setServerTiming(Map<String, ? extends Object> map) {
        this.serverTiming = map;
    }

    public FollowTabModel(FollowTabModelBffModel followTabModelBffModel, boolean z, int i, Integer num, String str, String str2, Map<String, ? extends Object> map, String str3) {
        this.bff = followTabModelBffModel;
        this.hasMore = z;
        this.cursor = i;
        this.statusCode = num;
        this.statusMessage = str;
        this.chunkedSection = str2;
        this.serverTiming = map;
        this.logId = str3;
    }
}
