package com.bytedance.android.shopping.anchorv3.guessulike.model;

import X.C334520CxD;
import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class ItemCardRecommendReasonStruct implements Serializable {
    public static final C334520CxD Companion = new Object() { // from class: X.0CxD
    };

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String content;

    @SerializedName("cover")
    public final ECUrlModel cover;

    @SerializedName("link")
    public final String link;

    @SerializedName("rank_id")
    public final String rankId;

    @SerializedName("rank_no")
    public final Integer rankNo;

    @SerializedName("rank_style")
    public final Integer rankStyle;

    @SerializedName("type")
    public final Integer reasonType;

    public final String getContent() {
        return this.content;
    }

    public final ECUrlModel getCover() {
        return this.cover;
    }

    public final String getLink() {
        return this.link;
    }

    public final String getRankId() {
        return this.rankId;
    }

    public final Integer getRankNo() {
        return this.rankNo;
    }

    public final Integer getRankStyle() {
        return this.rankStyle;
    }

    public final Integer getReasonType() {
        return this.reasonType;
    }
}
