package com.ss.android.ugc.aweme.shortvideo.payment.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.io.Serializable;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public final class PaymentChargePermissionResponse extends BaseResponse implements Serializable {

    @SerializedName("create")
    public final Integer create;

    @SerializedName("entrance")
    public final Boolean entrance;

    @SerializedName("gif_guide_url")
    public final String gifGuideUrl;

    @SerializedName("help_schema")
    public final String helpSchema;

    @SerializedName("min_charge_video_duration")
    public final long minVideoDuration;

    @SerializedName("paid_agreement_schema")
    public final String paidAgreementSchema;

    @SerializedName("permission_infos")
    public final ArrayList<ChargePermissonInfo> permissionInfos;

    @SerializedName("top_tips_show_times")
    public final Integer topTipsShowTimes;

    @SerializedName("subscribe_member_free_tag")
    public Long vipFeedTag;

    @SerializedName("vip_author_homepage_schema")
    public final String vipSchema;

    public final Integer getCreate() {
        return this.create;
    }

    public final Boolean getEntrance() {
        return this.entrance;
    }

    public final String getGifGuideUrl() {
        return this.gifGuideUrl;
    }

    public final String getHelpSchema() {
        return this.helpSchema;
    }

    public final long getMinVideoDuration() {
        return this.minVideoDuration;
    }

    public final String getPaidAgreementSchema() {
        return this.paidAgreementSchema;
    }

    public final ArrayList<ChargePermissonInfo> getPermissionInfos() {
        return this.permissionInfos;
    }

    public final Integer getTopTipsShowTimes() {
        return this.topTipsShowTimes;
    }

    public final Long getVipFeedTag() {
        return this.vipFeedTag;
    }

    public final String getVipSchema() {
        return this.vipSchema;
    }

    public final void setVipFeedTag(Long l) {
        this.vipFeedTag = l;
    }
}
