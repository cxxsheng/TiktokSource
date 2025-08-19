package com.ss.android.ugc.aweme.commercialize.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class AdPopConfig implements Serializable {
    public String biz;

    @SerializedName("click_track_url_list")
    public UrlModel clickTrackUrlList;

    @SerializedName("conflict_with")
    public String conflictWith;

    @SerializedName("countdown_secs")
    public int countdownSecs;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Object extra;
    public int height;

    @SerializedName("image_url")
    public UrlModel imageUrl;

    @SerializedName("log_extra")
    public String logExtra;

    @SerializedName("schema")
    public String schema = "";

    @SerializedName("type")
    public String type;
    public UrlConfig url;
    public int width;

    public final String getBiz() {
        return this.biz;
    }

    public final UrlModel getClickTrackUrlList() {
        return this.clickTrackUrlList;
    }

    public final String getConflictWith() {
        return this.conflictWith;
    }

    public final int getCountdownSecs() {
        return this.countdownSecs;
    }

    public final Object getExtra() {
        return this.extra;
    }

    public final int getHeight() {
        return this.height;
    }

    public final UrlModel getImageUrl() {
        return this.imageUrl;
    }

    public final String getLogExtra() {
        return this.logExtra;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getType() {
        return this.type;
    }

    public final UrlConfig getUrl() {
        return this.url;
    }

    public final int getWidth() {
        return this.width;
    }

    public final void setBiz(String str) {
        this.biz = str;
    }

    public final void setClickTrackUrlList(UrlModel urlModel) {
        this.clickTrackUrlList = urlModel;
    }

    public final void setConflictWith(String str) {
        this.conflictWith = str;
    }

    public final void setCountdownSecs(int i) {
        this.countdownSecs = i;
    }

    public final void setExtra(Object obj) {
        this.extra = obj;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setImageUrl(UrlModel urlModel) {
        this.imageUrl = urlModel;
    }

    public final void setLogExtra(String str) {
        this.logExtra = str;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public final void setUrl(UrlConfig urlConfig) {
        this.url = urlConfig;
    }

    public final void setWidth(int i) {
        this.width = i;
    }
}
