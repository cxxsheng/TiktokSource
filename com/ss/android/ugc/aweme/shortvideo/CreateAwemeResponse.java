package com.ss.android.ugc.aweme.shortvideo;

import X.C619602Nb;
import X.InterfaceC1331780keT;
import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.share.ShareInfo;
import com.ss.android.ugc.aweme.commercialize.coupon.model.CouponInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.profile.model.SchoolLifePostResultStruct;
import com.ss.android.ugc.aweme.shortvideo.model.MatchDonateResult;
import com.ss.ugc.aweme.LynxCardStruct;
import java.io.Serializable;

/* loaded from: classes38.dex */
public final class CreateAwemeResponse extends CreateBaseAwemeResponse implements Serializable, InterfaceC1331780keT {

    @SerializedName("add_avatar_decoration")
    public boolean addAvatarDecoration;

    @SerializedName("after_publish_alert_tip")
    public AfterPublishAlertTip afterPublishAlertTip;

    @SerializedName("auto_gen_images_status")
    public int autoGenImagesStatus;

    @SerializedName("aweme")
    public Aweme aweme;

    @SerializedName("comment_info")
    public CommentPublishInfo commentPublishInfo;

    @SerializedName("coupon_info")
    public CouponInfo couponInfo;

    @SerializedName("has_sticker_red_packet")
    public boolean hasStickerRedPacket;

    @SerializedName("is_review_video")
    public int isReviewVideo;

    @SerializedName("log_pb")
    public LogPbBean logPbBean;

    @SerializedName("match_donate_result")
    public MatchDonateResult matchDonateResult;

    @SerializedName("notify")
    public String[] notify;

    @SerializedName("notify_extra")
    public NotifyExtra notifyExtra;
    public String requestId;

    @SerializedName("school_life_post_result")
    public SchoolLifePostResultStruct schoolLifeInfo;

    @SerializedName("second_verify_type")
    public String secondVerifyType;

    @SerializedName("share_tip_duration")
    public int shareTipDuration;

    @SerializedName("token")
    public String stickerToken;

    /* loaded from: classes11.dex */
    public static final class AfterPublishAlertTip implements Serializable {

        @SerializedName("button_text")
        public String btnText;

        @SerializedName("button_schema")
        public String linkUrl;

        @SerializedName("text")
        public String text;
    }

    /* loaded from: classes33.dex */
    public static final class NotifyExtra implements Serializable {

        @SerializedName("button_text")
        public String btnText;

        @SerializedName("text")
        public String text;

        @SerializedName("type")
        public int type;
    }

    public LogPbBean getLogPbBean() {
        return this.logPbBean;
    }

    @Override // X.InterfaceC1331780keT
    public String getRequestId() {
        return this.requestId;
    }

    public boolean isAddAvatarDecoration() {
        return this.addAvatarDecoration;
    }

    public boolean checkArgs() {
        Aweme aweme = this.aweme;
        if (aweme == null || TextUtils.isEmpty(aweme.getAid())) {
            return false;
        }
        ShareInfo shareInfo = this.aweme.getShareInfo();
        if (shareInfo != null && TextUtils.isEmpty(shareInfo.getShareTitle())) {
            return false;
        }
        PoiStruct poiStruct = this.aweme.getPoiStruct();
        if (poiStruct != null && TextUtils.isEmpty(poiStruct.getPoiLatitude())) {
            return false;
        }
        Aweme aweme2 = this.aweme;
        LynxCardStruct lynxCardStruct = aweme2.lynxCardStruct;
        if ((lynxCardStruct == null || !lynxCardStruct.isLynxCard || lynxCardStruct.cardType != 1) && aweme2.getVideo() != null && this.aweme.getVideo().getDownloadAddr() != null && C619602Nb.LIZ(this.aweme.getVideo().getDownloadAddr().getUrlList())) {
            return false;
        }
        return true;
    }

    public void setLogPbBean(LogPbBean logPbBean) {
        this.logPbBean = logPbBean;
    }

    @Override // X.InterfaceC1331780keT
    public void setRequestId(String str) {
        this.requestId = str;
    }
}
