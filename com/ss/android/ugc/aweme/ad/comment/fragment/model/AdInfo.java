package com.ss.android.ugc.aweme.ad.comment.fragment.model;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes18.dex */
public final class AdInfo implements Serializable {

    @SerializedName("ad_id")
    public Long adId;

    @SerializedName("avatar")
    public String avatar;

    @SerializedName("creative_id")
    public Long creativeId;

    @SerializedName("log_extra")
    public String logExtra;

    @SerializedName("negative_rate")
    public double negativeRate;

    @SerializedName("positive_cnt")
    public int positiveCnt;

    @SerializedName("positive_rate")
    public double positiveRate;

    @SerializedName("source")
    public String source;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public final Long getAdId() {
        return this.adId;
    }

    public final String getAvatar() {
        return this.avatar;
    }

    public final Long getCreativeId() {
        return this.creativeId;
    }

    public final String getLogExtra() {
        return this.logExtra;
    }

    public final double getNegativeRate() {
        return this.negativeRate;
    }

    public final int getPositiveCnt() {
        return this.positiveCnt;
    }

    public final double getPositiveRate() {
        return this.positiveRate;
    }

    public final String getSource() {
        return this.source;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setAdId(Long l) {
        this.adId = l;
    }

    public final void setAvatar(String str) {
        this.avatar = str;
    }

    public final void setCreativeId(Long l) {
        this.creativeId = l;
    }

    public final void setLogExtra(String str) {
        this.logExtra = str;
    }

    public final void setNegativeRate(double d) {
        this.negativeRate = d;
    }

    public final void setPositiveCnt(int i) {
        this.positiveCnt = i;
    }

    public final void setPositiveRate(double d) {
        this.positiveRate = d;
    }

    public final void setSource(String str) {
        this.source = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }
}
