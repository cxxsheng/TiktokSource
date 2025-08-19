package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model;

import android.graphics.Bitmap;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import java.lang.ref.SoftReference;

/* loaded from: classes20.dex */
public final class AiQueryBubbleInfo implements Serializable {
    public transient SoftReference<Bitmap> a;
    public transient AiQueryAppendInfo b;

    @SerializedName("bounding_box")
    public AiQueryBoundingBox boundingBox;
    public transient boolean c;

    @SerializedName("conversation_id")
    public String conversationId;

    @SerializedName("conversation_rank")
    public Integer conversationRank;

    @SerializedName("image_info")
    public UrlModel imageInfo;

    @SerializedName("query")
    public String query;

    @SerializedName("search_id")
    public String searchId;

    @SerializedName("ts")
    public Long ts;

    @SerializedName("video_info")
    public AiQueryVideoBubbleInfo videoInfo;

    public final AiQueryAppendInfo getAppendQueryInfo() {
        return this.b;
    }

    public final AiQueryBoundingBox getBoundingBox() {
        return this.boundingBox;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final Integer getConversationRank() {
        return this.conversationRank;
    }

    public final SoftReference<Bitmap> getImageBitmapRef() {
        return this.a;
    }

    public final UrlModel getImageInfo() {
        return this.imageInfo;
    }

    public final boolean getNeedImageAnimation() {
        return this.c;
    }

    public final String getQuery() {
        return this.query;
    }

    public final String getSearchId() {
        return this.searchId;
    }

    public final Long getTs() {
        return this.ts;
    }

    public final AiQueryVideoBubbleInfo getVideoInfo() {
        return this.videoInfo;
    }

    public final void setAppendQueryInfo(AiQueryAppendInfo aiQueryAppendInfo) {
        this.b = aiQueryAppendInfo;
    }

    public final void setBoundingBox(AiQueryBoundingBox aiQueryBoundingBox) {
        this.boundingBox = aiQueryBoundingBox;
    }

    public final void setConversationId(String str) {
        this.conversationId = str;
    }

    public final void setConversationRank(Integer num) {
        this.conversationRank = num;
    }

    public final void setImageBitmapRef(SoftReference<Bitmap> softReference) {
        this.a = softReference;
    }

    public final void setImageInfo(UrlModel urlModel) {
        this.imageInfo = urlModel;
    }

    public final void setNeedImageAnimation(boolean z) {
        this.c = z;
    }

    public final void setQuery(String str) {
        this.query = str;
    }

    public final void setSearchId(String str) {
        this.searchId = str;
    }

    public final void setTs(Long l) {
        this.ts = l;
    }

    public final void setVideoInfo(AiQueryVideoBubbleInfo aiQueryVideoBubbleInfo) {
        this.videoInfo = aiQueryVideoBubbleInfo;
    }
}
