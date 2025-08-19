package com.ss.android.ugc.aweme.search.visualsearch.model;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes20.dex */
public final class DeconstructEntity implements Serializable {
    public transient boolean a;

    @SerializedName("bbox")
    public BBox bbox;

    @SerializedName("entity")
    public String entity;

    @SerializedName("entity_index")
    public Integer entityIndex;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;

    @SerializedName("image_height")
    public int imageHeight;

    @SerializedName("image_link")
    public String imageLink;

    @SerializedName("image_tpl")
    public String imageTpl;

    @SerializedName("image_url")
    public String imageUrl;

    @SerializedName("image_width")
    public int imageWidth;

    @SerializedName("query")
    public String query;

    @SerializedName("suggest_query_id")
    public String queryId;

    @SerializedName("query_type")
    public String queryType;

    @SerializedName(MiPushCommandMessage.KEY_REASON)
    public String reason;

    @SerializedName("reason_explain")
    public String reasonExplain;

    @SerializedName("search_channel")
    public String searchChannel;

    @SerializedName("show_scope")
    public List<String> showScope;

    @SerializedName("suggest_query")
    public String suggestQuery;

    @SerializedName("target_channel")
    public String targetChannel;

    public final BBox getBbox() {
        return this.bbox;
    }

    public final String getEntity() {
        return this.entity;
    }

    public final Integer getEntityIndex() {
        return this.entityIndex;
    }

    public final String getExtra() {
        return this.extra;
    }

    public final int getImageHeight() {
        return this.imageHeight;
    }

    public final String getImageLink() {
        return this.imageLink;
    }

    public final String getImageTpl() {
        return this.imageTpl;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final int getImageWidth() {
        return this.imageWidth;
    }

    public final String getQuery() {
        return this.query;
    }

    public final String getQueryId() {
        return this.queryId;
    }

    public final String getQueryType() {
        return this.queryType;
    }

    public final String getReason() {
        return this.reason;
    }

    public final String getReasonExplain() {
        return this.reasonExplain;
    }

    public final String getSearchChannel() {
        return this.searchChannel;
    }

    public final boolean getSelected() {
        return this.a;
    }

    public final List<String> getShowScope() {
        return this.showScope;
    }

    public final String getSuggestQuery() {
        return this.suggestQuery;
    }

    public final String getTargetChannel() {
        return this.targetChannel;
    }

    public final void setBbox(BBox bBox) {
        this.bbox = bBox;
    }

    public final void setEntity(String str) {
        this.entity = str;
    }

    public final void setEntityIndex(Integer num) {
        this.entityIndex = num;
    }

    public final void setExtra(String str) {
        this.extra = str;
    }

    public final void setImageHeight(int i) {
        this.imageHeight = i;
    }

    public final void setImageLink(String str) {
        this.imageLink = str;
    }

    public final void setImageTpl(String str) {
        this.imageTpl = str;
    }

    public final void setImageUrl(String str) {
        this.imageUrl = str;
    }

    public final void setImageWidth(int i) {
        this.imageWidth = i;
    }

    public final void setQuery(String str) {
        this.query = str;
    }

    public final void setQueryId(String str) {
        this.queryId = str;
    }

    public final void setQueryType(String str) {
        this.queryType = str;
    }

    public final void setReason(String str) {
        this.reason = str;
    }

    public final void setReasonExplain(String str) {
        this.reasonExplain = str;
    }

    public final void setSearchChannel(String str) {
        this.searchChannel = str;
    }

    public final void setSelected(boolean z) {
        this.a = z;
    }

    public final void setShowScope(List<String> list) {
        this.showScope = list;
    }

    public final void setSuggestQuery(String str) {
        this.suggestQuery = str;
    }

    public final void setTargetChannel(String str) {
        this.targetChannel = str;
    }
}
