package com.ss.android.ugc.aweme.search.model.hubble;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class HubbleNewFrameworkSessionHistoryParam implements Serializable {

    @SerializedName("conversation_id")
    public final String conversationId;

    @SerializedName("image_info")
    public final UrlModel imageInfo;

    @SerializedName("query")
    public final String query;

    @SerializedName("queryTimestamp")
    public final Long queryTimestamp;

    @SerializedName("scene_type")
    public final int sceneType;

    @SerializedName("search_id")
    public final String searchId;

    public final HubbleNewFrameworkSessionHistoryParam copy(int i, String query, String str, String str2, Long l, UrlModel urlModel) {
        Intrinsics.checkNotNullParameter(query, "query");
        return new HubbleNewFrameworkSessionHistoryParam(i, query, str, str2, l, urlModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HubbleNewFrameworkSessionHistoryParam)) {
            return false;
        }
        HubbleNewFrameworkSessionHistoryParam hubbleNewFrameworkSessionHistoryParam = (HubbleNewFrameworkSessionHistoryParam) obj;
        return this.sceneType == hubbleNewFrameworkSessionHistoryParam.sceneType && Intrinsics.areEqual(this.query, hubbleNewFrameworkSessionHistoryParam.query) && Intrinsics.areEqual(this.conversationId, hubbleNewFrameworkSessionHistoryParam.conversationId) && Intrinsics.areEqual(this.searchId, hubbleNewFrameworkSessionHistoryParam.searchId) && Intrinsics.areEqual(this.queryTimestamp, hubbleNewFrameworkSessionHistoryParam.queryTimestamp) && Intrinsics.areEqual(this.imageInfo, hubbleNewFrameworkSessionHistoryParam.imageInfo);
    }

    public int hashCode() {
        int iHashCode = ((this.sceneType * 31) + this.query.hashCode()) * 31;
        String str = this.conversationId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.searchId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.queryTimestamp;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        UrlModel urlModel = this.imageInfo;
        return iHashCode4 + (urlModel != null ? urlModel.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HubbleNewFrameworkSessionHistoryParam(sceneType=");
        sb.append(this.sceneType);
        sb.append(", query=");
        sb.append(this.query);
        sb.append(", conversationId=");
        sb.append(this.conversationId);
        sb.append(", searchId=");
        sb.append(this.searchId);
        sb.append(", queryTimestamp=");
        sb.append(this.queryTimestamp);
        sb.append(", imageInfo=");
        sb.append(this.imageInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final UrlModel getImageInfo() {
        return this.imageInfo;
    }

    public final String getQuery() {
        return this.query;
    }

    public final Long getQueryTimestamp() {
        return this.queryTimestamp;
    }

    public final int getSceneType() {
        return this.sceneType;
    }

    public final String getSearchId() {
        return this.searchId;
    }

    public HubbleNewFrameworkSessionHistoryParam() {
        this(0, "", null, null, null, null);
    }

    public HubbleNewFrameworkSessionHistoryParam(int i, String query, String str, String str2, Long l, UrlModel urlModel) {
        Intrinsics.checkNotNullParameter(query, "query");
        this.sceneType = i;
        this.query = query;
        this.conversationId = str;
        this.searchId = str2;
        this.queryTimestamp = l;
        this.imageInfo = urlModel;
    }
}
