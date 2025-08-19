package com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.model;

import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes38.dex */
public final class TrendCardStruct implements Serializable {

    @SerializedName("copywriting")
    public final String copywriting;

    @SerializedName("cover_url")
    public final ECUrlModel coverUrl;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("trend_id")
    public final Long trendId;

    public final String getCopywriting() {
        return this.copywriting;
    }

    public final ECUrlModel getCoverUrl() {
        return this.coverUrl;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Long getTrendId() {
        return this.trendId;
    }
}
