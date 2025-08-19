package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class AiQueryVideoBubbleInfo implements Serializable {

    @SerializedName("url_struct")
    public UrlModel videoCoverInfo;

    @SerializedName("id")
    public String videoId;

    public final UrlModel getVideoCoverInfo() {
        return this.videoCoverInfo;
    }

    public final String getVideoId() {
        return this.videoId;
    }

    public final boolean isValidData() {
        if (StringExtKt.isNotNullOrEmpty(this.videoId) && this.videoCoverInfo != null) {
            return true;
        }
        return false;
    }

    public final void setVideoCoverInfo(UrlModel urlModel) {
        this.videoCoverInfo = urlModel;
    }

    public final void setVideoId(String str) {
        this.videoId = str;
    }
}
