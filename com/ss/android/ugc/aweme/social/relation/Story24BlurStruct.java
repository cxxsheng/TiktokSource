package com.ss.android.ugc.aweme.social.relation;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes32.dex */
public final class Story24BlurStruct implements Serializable {

    @SerializedName("aweme_id")
    public String awemeId;

    @SerializedName("aweme_type")
    public int awemeType;

    @SerializedName("blur_cover")
    public UrlModel blurCover;

    @SerializedName("cover")
    public UrlModel cover;

    @SerializedName("create_time")
    public long createTime;

    @SerializedName("user_id")
    public String uid;

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final int getAwemeType() {
        return this.awemeType;
    }

    public final UrlModel getBlurCover() {
        return this.blurCover;
    }

    public final UrlModel getCover() {
        return this.cover;
    }

    public final long getCreateTime() {
        return this.createTime;
    }

    public final String getUid() {
        return this.uid;
    }

    public final void setAwemeId(String str) {
        this.awemeId = str;
    }

    public final void setAwemeType(int i) {
        this.awemeType = i;
    }

    public final void setBlurCover(UrlModel urlModel) {
        this.blurCover = urlModel;
    }

    public final void setCover(UrlModel urlModel) {
        this.cover = urlModel;
    }

    public final void setCreateTime(long j) {
        this.createTime = j;
    }

    public final void setUid(String str) {
        this.uid = str;
    }
}
