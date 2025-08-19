package com.ss.android.ugc.aweme.poi.model;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes38.dex */
public class PoiPhoto implements Serializable {

    @SerializedName("highlight")
    public PhotoHighlight highlight;

    @SerializedName("log_params")
    public String logParams;

    @SerializedName("media_type")
    public int mediaType;

    @SerializedName("pic_large")
    public PoiImageUrlModel picLarge;

    @SerializedName("pic_main_color")
    public String picMainColor;

    @SerializedName("pic_medium")
    public PoiImageUrlModel picMedium;

    @SerializedName("pic_quality_confidence")
    public Float picQualityScore;

    @SerializedName("pic_score")
    public Float picScore;

    @SerializedName("pic_source")
    public String picSource;

    @SerializedName("source")
    public int picSourceInt;

    @SerializedName("tab_id")
    public String tabId;

    @SerializedName("tab_name")
    public String tabName;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("uploader_id")
    public String uploaderId;

    @SerializedName("uploader_info")
    public PoiImageUploaderStruct uploaderInfo;

    @SerializedName("uploader_nick_name")
    public String uploaderName;

    @SerializedName("video_cover_url")
    public String videoCoverUrl;

    @SerializedName("video_duration")
    public Float videoDuration;

    @SerializedName("video_height")
    public int videoHeight;

    @SerializedName("video_id")
    public String videoId;

    @SerializedName("video_url")
    public String videoUrl;

    @SerializedName("video_width")
    public int videoWidth;

    public PoiImageUrlModel getPicMedium() {
        return this.picMedium;
    }

    public Float getPicQualityScore() {
        return this.picQualityScore;
    }

    public String getTabId() {
        return this.tabId;
    }

    public String getTabName() {
        return this.tabName;
    }

    public String getUploaderId() {
        return this.uploaderId;
    }

    public String getLarge() {
        return this.picLarge.getUrlList().get(0);
    }

    public String getMedium() {
        return this.picMedium.getUrlList().get(0);
    }
}
