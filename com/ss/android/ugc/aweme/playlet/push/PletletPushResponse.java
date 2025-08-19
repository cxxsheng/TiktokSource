package com.ss.android.ugc.aweme.playlet.push;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes42.dex */
public final class PletletPushResponse extends BaseResponse {

    @SerializedName("button_title")
    public final String buttonTitle;

    @SerializedName("episode")
    public final long episode;

    @SerializedName("item_id")
    public final String itemId;

    @SerializedName("push_sub_title")
    public final String pushSubTitle;

    @SerializedName("push_title")
    public final String pushTitle;

    @SerializedName("series_cover_url")
    public final String seriesCoverUrl;

    @SerializedName("series_id")
    public final String seriesId;

    @SerializedName("series_paid_type")
    public final long seriesPaidType;

    @SerializedName("template_type")
    public final long templateType;

    @SerializedName("watched_progress")
    public final long wacthedProgress;

    public final String getButtonTitle() {
        return this.buttonTitle;
    }

    public final long getEpisode() {
        return this.episode;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final String getPushSubTitle() {
        return this.pushSubTitle;
    }

    public final String getPushTitle() {
        return this.pushTitle;
    }

    public final String getSeriesCoverUrl() {
        return this.seriesCoverUrl;
    }

    public final String getSeriesId() {
        return this.seriesId;
    }

    public final long getSeriesPaidType() {
        return this.seriesPaidType;
    }

    public final long getTemplateType() {
        return this.templateType;
    }

    public final long getWacthedProgress() {
        return this.wacthedProgress;
    }

    public PletletPushResponse() {
        this(null, null, 0L, 0L, null, null, null, null, 0L, 0L);
    }

    public final boolean isValid() {
        if (!TextUtils.isEmpty(this.seriesId) && !TextUtils.isEmpty(this.itemId) && !TextUtils.isEmpty(this.pushTitle) && !TextUtils.isEmpty(this.pushSubTitle) && !TextUtils.isEmpty(this.seriesCoverUrl) && !TextUtils.isEmpty(this.buttonTitle)) {
            return true;
        }
        return false;
    }

    public PletletPushResponse(String str, String str2, long j, long j2, String str3, String str4, String str5, String str6, long j3, long j4) {
        this.seriesId = str;
        this.itemId = str2;
        this.episode = j;
        this.wacthedProgress = j2;
        this.pushTitle = str3;
        this.pushSubTitle = str4;
        this.buttonTitle = str5;
        this.seriesCoverUrl = str6;
        this.seriesPaidType = j3;
        this.templateType = j4;
    }
}
