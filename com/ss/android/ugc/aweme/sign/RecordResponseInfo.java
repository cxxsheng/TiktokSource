package com.ss.android.ugc.aweme.sign;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.model.UrlModel;

/* loaded from: classes12.dex */
public class RecordResponseInfo extends BaseResponse {

    @SerializedName("cover")
    public UrlModel cover;

    @SerializedName(UGCMonitor.TYPE_VIDEO)
    public UrlModel video;
    public String videoId;

    public UrlModel getCover() {
        return this.cover;
    }

    public UrlModel getVideo() {
        return this.video;
    }

    public String getVideoId() {
        return this.videoId;
    }

    public void setCover(UrlModel urlModel) {
        this.cover = urlModel;
    }

    public void setVideo(UrlModel urlModel) {
        this.video = urlModel;
    }

    public void setVideoId(String str) {
        this.videoId = str;
    }
}
