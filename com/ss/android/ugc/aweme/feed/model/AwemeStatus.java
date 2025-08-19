package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import X.C709902j8;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.feed.model.utils.AwemeStatusUtils;
import com.ss.android.ugc.aweme.utils.BooleanAsIntAdapter;
import com.ss.ugc.aweme.EditAwemeBarInfo;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.Arrays;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public class AwemeStatus implements Serializable, Cloneable, Parcelable {

    @SerializedName("aid")
    public String aid;

    @SerializedName("allow_comment")
    public boolean allowComment;

    @SerializedName("allow_friend_recommend")
    public boolean allowFriendRecommend;

    @SerializedName("allow_friend_recommend_guide")
    public boolean allowFriendRecommendGuide;

    @SerializedName("video_hide_search")
    public int allowRecommend;

    @SerializedName("allow_self_recommend_to_friend")
    public boolean allowSelfRecommendToFriend;

    @SerializedName("allow_share")
    public boolean allowShare;

    @SerializedName("aweme_edit_info")
    public EditAwemeBarInfo awemeEditInfo;

    @SerializedName("aweme_id")
    public String awemeId;

    @SerializedName("delete_status")
    public int deleteStatus;

    @SerializedName("disable_soft_recovery")
    public int disableSoftRecovery;

    @SerializedName("downgrade_user_status")
    public volatile Integer downgradeUserStatus;

    @SerializedName("download_status")
    public int downloadStatus;

    @SerializedName("enable_soft_delete")
    public int enableSoftDelete;

    @SerializedName("dont_share_status")
    public int excludeStatus;

    @SerializedName("in_reviewing")
    public boolean inReviewing;

    @SerializedName("is_delete")
    public boolean isDelete;

    @SerializedName("is_private")
    public Boolean isPrivate;

    @SerializedName("is_prohibited")
    public boolean isProhibited;

    @SerializedName("item_version")
    public long itemVersion;

    @SerializedName("listen_video_status")
    public long listenVideoStatus;

    @SerializedName("music_edit_status")
    public int musicEditStatus;

    @SerializedName("part_see")
    @JsonAdapter(BooleanAsIntAdapter.class)
    public int partSee;

    @SerializedName("privacy_panel_version")
    public int privacyPanelVersion;

    @SerializedName("private_status")
    public int privateStatus;
    public volatile Integer realStatus;

    @SerializedName("review_result")
    public ReviewResult reviewResult;

    @SerializedName("reviewed")
    public int reviewed;

    @SerializedName("reviewed_friend_see")
    public Boolean reviewedFriendSee;

    @SerializedName("self_see")
    public boolean selfSee;

    @SerializedName("share_grayed")
    public Boolean shareGrayed;

    @SerializedName("show_good_delay_time")
    public int showGoodDelayTime;

    @SerializedName("soft_expire_time")
    public long softExpireTime;

    @SerializedName("user_status")
    public int userStatus;

    @SerializedName("user_status_filtered")
    public int userStatusFiltered;

    @SerializedName("video_mute")
    public VideoMuteStruct videoMuteStatus;

    @SerializedName("with_fusion_goods")
    public boolean withFusionGoods;

    @SerializedName("with_goods")
    public Boolean withGoods;

    @SerializedName("yumme_hit_n1")
    public boolean yummeHitN1;
    public static final Parcelable.Creator<AwemeStatus> CREATOR = new C445510HSg(AwemeStatus.class);
    public static final ProtoAdapter<AwemeStatus> ADAPTER = new ProtobufAwemeStatusStructV2Adapter();

    /* loaded from: classes2.dex */
    public static class ReviewResult implements Serializable, Parcelable {
        public static final Parcelable.Creator<ReviewResult> CREATOR = new C445510HSg(ReviewResult.class);

        @SerializedName("cover_notice")
        public String coverNotice;

        @SerializedName("detail_url")
        public String detailUrl;
        public transient ExtraEntity extraEntity;

        @SerializedName(MiPushMessage.KEY_EXTRA)
        public String extraStr;

        @SerializedName("review_status")
        public int reviewStatus;

        @SerializedName("should_tell")
        public boolean shouldTell;

        @SerializedName("video_detail_notice")
        public String videoDetailNotice;

        @SerializedName("video_detail_notice_bottom")
        public String videoDetailNoticeBottom;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.reviewStatus);
            parcel.writeByte(this.shouldTell ? (byte) 1 : (byte) 0);
            parcel.writeString(this.detailUrl);
            parcel.writeString(this.videoDetailNoticeBottom);
            parcel.writeString(this.videoDetailNotice);
            parcel.writeString(this.coverNotice);
            parcel.writeString(this.extraStr);
        }

        public class ExtraEntity {
            public String bottomStatusDesc;
            public String bottomStatusDetail;
            public String bottomToolText;
            public String bottomToolUrl;
            public int ignoreStatus;
            public String reasonBrief;
            public int refinedReviewStatusType;
            public String statusDescLabel;
            public String statusDescNotice;

            public final String LIZ() {
                return this.bottomStatusDesc;
            }

            public final String LIZIZ() {
                return this.bottomStatusDetail;
            }

            public final String LIZJ() {
                return this.bottomToolText;
            }

            public final String LIZLLL() {
                return this.bottomToolUrl;
            }

            public final String LJ() {
                return this.reasonBrief;
            }

            public final String LJFF() {
                return this.statusDescLabel;
            }

            public final String LJI() {
                return this.statusDescNotice;
            }

            public ExtraEntity() {
            }
        }

        public ReviewResult() {
        }

        public String getCoverNotice() {
            return this.coverNotice;
        }

        public String getDetailUrl() {
            return this.detailUrl;
        }

        public String getExtraStr() {
            return this.extraStr;
        }

        public int getReviewStatus() {
            return this.reviewStatus;
        }

        public boolean getShouldTell() {
            return this.shouldTell;
        }

        public String getVideoDetailNotice() {
            return this.videoDetailNotice;
        }

        public String getVideoDetailNoticeBottom() {
            return this.videoDetailNoticeBottom;
        }

        public int hashCode() {
            return Arrays.hashCode(new Object[]{Boolean.valueOf(this.shouldTell), this.detailUrl});
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("review_result{review_status=");
            sb.append(this.reviewStatus);
            sb.append("should_tell=");
            sb.append(this.shouldTell);
            sb.append("detail_url=");
            sb.append(this.detailUrl);
            sb.append("}");
            return StringBuilderCache.release(sb);
        }

        public ExtraEntity getExtraEntity() {
            if (this.extraEntity == null && !TextUtils.isEmpty(this.extraStr)) {
                try {
                    this.extraEntity = new ExtraEntity();
                    JSONObject jSONObject = new JSONObject(this.extraStr);
                    this.extraEntity.statusDescLabel = jSONObject.optString("status_desc_label", "");
                    this.extraEntity.statusDescNotice = jSONObject.optString("status_desc_notice", "");
                    this.extraEntity.reasonBrief = jSONObject.optString("reason_brief", "");
                    this.extraEntity.bottomToolText = jSONObject.optString("bottom_tool_text", "");
                    this.extraEntity.bottomToolUrl = jSONObject.optString("bottom_tool_url", "");
                    this.extraEntity.bottomStatusDesc = jSONObject.optString("bottom_status_desc", "");
                    this.extraEntity.bottomStatusDetail = jSONObject.optString("bottom_status_detail", "");
                    this.extraEntity.ignoreStatus = jSONObject.optInt("ignore_status", 0);
                    this.extraEntity.refinedReviewStatusType = jSONObject.optInt("refined_review_status_type", -1);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mo.awe106", "gexent4", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            return this.extraEntity;
        }

        public void setCoverNotice(String str) {
            this.coverNotice = str;
        }

        public void setDetailUrl(String str) {
            this.detailUrl = str;
        }

        public void setExtraEntity(ExtraEntity extraEntity) {
            this.extraEntity = extraEntity;
        }

        public void setExtraStr(String str) {
            this.extraStr = str;
        }

        public void setReviewStatus(int i) {
            this.reviewStatus = i;
        }

        public void setShouldTell(boolean z) {
            this.shouldTell = z;
        }

        public void setVideoDetailNotice(String str) {
            this.videoDetailNotice = str;
        }

        public void setVideoDetailNoticeBottom(String str) {
            this.videoDetailNoticeBottom = str;
        }

        public ReviewResult(Parcel parcel) {
            boolean z;
            this.reviewStatus = parcel.readInt();
            if (parcel.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            this.shouldTell = z;
            this.detailUrl = parcel.readString();
            this.videoDetailNoticeBottom = parcel.readString();
            this.videoDetailNotice = parcel.readString();
            this.coverNotice = parcel.readString();
            this.extraStr = parcel.readString();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ReviewResult)) {
                return false;
            }
            ReviewResult reviewResult = (ReviewResult) obj;
            if (this.reviewStatus == reviewResult.reviewStatus && this.shouldTell == reviewResult.shouldTell && C709902j8.LIZ(this.detailUrl, reviewResult.detailUrl)) {
                return true;
            }
            return false;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.aid);
        parcel.writeByte(this.isDelete ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.allowShare ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.allowComment ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.privateStatus);
        parcel.writeInt(this.partSee);
        parcel.writeInt(this.userStatusFiltered);
        parcel.writeByte(this.withFusionGoods ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.showGoodDelayTime);
        parcel.writeByte(this.inReviewing ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.reviewed);
        parcel.writeByte(this.selfSee ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isProhibited ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.downloadStatus);
        parcel.writeParcelable(this.reviewResult, i);
        parcel.writeInt(this.disableSoftRecovery);
        parcel.writeParcelable(this.videoMuteStatus, i);
        parcel.writeInt(this.musicEditStatus);
        parcel.writeInt(this.excludeStatus);
        parcel.writeInt(this.allowRecommend);
        if (this.realStatus == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.realStatus.intValue());
        }
        parcel.writeString(this.awemeId);
        if (this.isPrivate == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.isPrivate.booleanValue() ? (byte) 1 : (byte) 0);
        }
        if (this.withGoods == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.withGoods.booleanValue() ? (byte) 1 : (byte) 0);
        }
        if (this.shareGrayed == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.shareGrayed.booleanValue() ? (byte) 1 : (byte) 0);
        }
        if (this.reviewedFriendSee == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.reviewedFriendSee.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeParcelable(this.awemeEditInfo, i);
        parcel.writeLong(this.itemVersion);
        parcel.writeLong(this.listenVideoStatus);
        parcel.writeByte(this.allowFriendRecommend ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.allowSelfRecommendToFriend ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.allowFriendRecommendGuide ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.yummeHitN1 ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.userStatus);
        parcel.writeInt(this.privacyPanelVersion);
        if (this.downgradeUserStatus == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.downgradeUserStatus.intValue());
        }
        parcel.writeInt(this.deleteStatus);
        parcel.writeLong(this.softExpireTime);
        parcel.writeInt(this.enableSoftDelete);
    }

    public String getAid() {
        return this.aid;
    }

    public int getAllowRecommend() {
        return this.allowRecommend;
    }

    public int getDisableSoftRecovery() {
        return this.disableSoftRecovery;
    }

    public int getDownloadStatus() {
        return this.downloadStatus;
    }

    public int getEnableSoftDelete() {
        return this.enableSoftDelete;
    }

    public long getListenVideoStatus() {
        return this.listenVideoStatus;
    }

    public int getMusicEditStatus() {
        return this.musicEditStatus;
    }

    public Integer getRealStatus() {
        return this.realStatus;
    }

    public ReviewResult getReviewResult() {
        return this.reviewResult;
    }

    public int getShowGoodDelayTime() {
        return this.showGoodDelayTime;
    }

    public long getSoftExpireTime() {
        return this.softExpireTime;
    }

    public VideoMuteStruct getVideoMuteStatus() {
        return this.videoMuteStatus;
    }

    public boolean isAllowComment() {
        return this.allowComment;
    }

    public boolean isAllowShare() {
        return this.allowShare;
    }

    public boolean isDelete() {
        return this.isDelete;
    }

    public boolean isInReviewing() {
        return this.inReviewing;
    }

    public boolean isProhibited() {
        return this.isProhibited;
    }

    public boolean isSelfSee() {
        return this.selfSee;
    }

    public boolean isWithGoods() {
        return this.withFusionGoods;
    }

    public int getExcludeStatus() {
        LIZ();
        return this.excludeStatus;
    }

    public int getOriginalPrivateStatus() {
        LIZ();
        return this.privateStatus;
    }

    public boolean isReviewed() {
        if (this.reviewed == 1) {
            return true;
        }
        return false;
    }

    public boolean isUserStatusFiltered() {
        if (this.userStatusFiltered == 1) {
            return true;
        }
        return false;
    }

    public void resetUserStatus() {
        setUserStatus(-1);
    }

    public AwemeStatus() {
        this.showGoodDelayTime = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
        this.userStatus = -1;
    }

    public Integer getReviewStatus() {
        ReviewResult reviewResult = this.reviewResult;
        if (reviewResult == null) {
            return null;
        }
        return Integer.valueOf(reviewResult.getReviewStatus());
    }

    public boolean isMusicInvalidAndShouldTell() {
        ReviewResult reviewResult = this.reviewResult;
        if (reviewResult != null && reviewResult.reviewStatus == 21) {
            return true;
        }
        return false;
    }

    public boolean isNoRightAndShouldTell() {
        ReviewResult reviewResult = this.reviewResult;
        if (reviewResult != null && reviewResult.reviewStatus == 5) {
            return true;
        }
        return false;
    }

    public boolean isNotRecommendAndShouldTell() {
        ReviewResult reviewResult = this.reviewResult;
        if (reviewResult != null && reviewResult.reviewStatus == 3) {
            return true;
        }
        return false;
    }

    public boolean isProhibitedAndShouldTell() {
        ReviewResult reviewResult = this.reviewResult;
        if (reviewResult != null && reviewResult.reviewStatus == 1) {
            return true;
        }
        return false;
    }

    public boolean isReviewStatusInReviewing() {
        ReviewResult reviewResult = this.reviewResult;
        if (reviewResult != null && reviewResult.reviewStatus == 4) {
            return true;
        }
        return false;
    }

    public boolean isScopeLimitedAndShouldTell() {
        ReviewResult reviewResult = this.reviewResult;
        if (reviewResult != null && reviewResult.reviewStatus == 6) {
            return true;
        }
        return false;
    }

    public boolean isSelfSeeAndShouldTell() {
        ReviewResult reviewResult = this.reviewResult;
        if (reviewResult != null && reviewResult.reviewStatus == 2) {
            return true;
        }
        return false;
    }

    public boolean needRemoveNormalAwemeSocialPermission() {
        if (this.privacyPanelVersion == 101) {
            return true;
        }
        return false;
    }

    public void setMateExclude() {
        setUserStatus(164);
        setPartSee(false);
    }

    public void setMateSee() {
        setUserStatus(163);
        setPartSee(false);
    }

    public boolean shouldShowReviewStatus() {
        ReviewResult reviewResult = this.reviewResult;
        if (reviewResult != null && reviewResult.reviewStatus != 0) {
            return true;
        }
        return false;
    }

    public String getReviewDetailUrl() {
        ReviewResult reviewResult = this.reviewResult;
        if (reviewResult == null || TextUtils.isEmpty(reviewResult.detailUrl)) {
            return "";
        }
        return this.reviewResult.detailUrl;
    }

    public final void LIZ() {
        int i;
        Integer num = this.downgradeUserStatus;
        if (num == null || this.realStatus != null || (i = this.userStatus) == -1) {
            return;
        }
        AwemeStatusUtils awemeStatusUtils = AwemeStatusUtils.INSTANCE;
        int iIntValue = num.intValue();
        awemeStatusUtils.getClass();
        AwemeStatusUtils.LIZIZ(this, iIntValue);
        this.realStatus = Integer.valueOf(i);
        this.downgradeUserStatus = null;
    }

    public int getPrivateStatus() {
        LIZ();
        int i = this.userStatus;
        if (i != 146 && i != 161 && i != 162 && i != 163 && i != 164) {
            int i2 = this.partSee;
            if (i2 == 1) {
                return 4;
            }
            if (i2 == 2) {
                return 5;
            }
            return this.privateStatus;
        }
        return i;
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public AwemeStatus m840clone() {
        AwemeStatus awemeStatus = new AwemeStatus();
        awemeStatus.aid = this.aid;
        awemeStatus.isDelete = this.isDelete;
        awemeStatus.allowShare = this.allowShare;
        awemeStatus.allowComment = this.allowComment;
        awemeStatus.privateStatus = this.privateStatus;
        awemeStatus.withFusionGoods = this.withFusionGoods;
        awemeStatus.showGoodDelayTime = this.showGoodDelayTime;
        awemeStatus.inReviewing = this.inReviewing;
        awemeStatus.reviewed = this.reviewed;
        awemeStatus.selfSee = this.selfSee;
        awemeStatus.partSee = this.partSee;
        awemeStatus.userStatus = this.userStatus;
        awemeStatus.isProhibited = this.isProhibited;
        awemeStatus.downloadStatus = this.downloadStatus;
        awemeStatus.reviewResult = this.reviewResult;
        awemeStatus.videoMuteStatus = this.videoMuteStatus;
        awemeStatus.musicEditStatus = this.musicEditStatus;
        awemeStatus.excludeStatus = this.excludeStatus;
        awemeStatus.allowSelfRecommendToFriend = this.allowSelfRecommendToFriend;
        awemeStatus.allowFriendRecommend = this.allowFriendRecommend;
        awemeStatus.allowFriendRecommendGuide = this.allowFriendRecommendGuide;
        awemeStatus.allowRecommend = this.allowRecommend;
        awemeStatus.listenVideoStatus = this.listenVideoStatus;
        return awemeStatus;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.aid, Boolean.valueOf(this.isDelete), Boolean.valueOf(this.allowShare), Boolean.valueOf(this.allowComment), Integer.valueOf(this.privateStatus), Boolean.valueOf(this.withFusionGoods), Integer.valueOf(this.showGoodDelayTime), Boolean.valueOf(this.inReviewing), Integer.valueOf(this.reviewed), Boolean.valueOf(this.selfSee), Boolean.valueOf(this.isProhibited), Integer.valueOf(this.downloadStatus), this.reviewResult, Integer.valueOf(this.allowRecommend), Integer.valueOf(this.excludeStatus), Integer.valueOf(this.musicEditStatus), Long.valueOf(this.listenVideoStatus)});
    }

    public String toString() {
        String string;
        ReviewResult reviewResult = this.reviewResult;
        if (reviewResult != null) {
            string = reviewResult.toString();
        } else {
            string = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AwemeStatus{aid='");
        sb.append(this.aid);
        sb.append('\'');
        sb.append(", isDelete=");
        sb.append(this.isDelete);
        sb.append(", allowShare=");
        sb.append(this.allowShare);
        sb.append(", allowComment=");
        sb.append(this.allowComment);
        sb.append(", privateStatus=");
        sb.append(this.privateStatus);
        sb.append(", withFusionGoods=");
        sb.append(this.withFusionGoods);
        sb.append(", showGoodDelayTime=");
        sb.append(this.showGoodDelayTime);
        sb.append(", inReviewing=");
        sb.append(this.inReviewing);
        sb.append(", reviewed=");
        sb.append(this.reviewed);
        sb.append(", selfSee=");
        sb.append(this.selfSee);
        sb.append(", isProhibited=");
        sb.append(this.isProhibited);
        sb.append(", downloadStatus=");
        sb.append(this.downloadStatus);
        sb.append(", reviewStatus=");
        sb.append(string);
        sb.append(", musicEditStatus=");
        sb.append(this.musicEditStatus);
        sb.append(", excludeStatus=");
        sb.append(this.excludeStatus);
        sb.append(", allowRecommend=");
        sb.append(this.allowRecommend);
        sb.append(", listenVideoStatus=");
        sb.append(this.listenVideoStatus);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setAid(String str) {
        this.aid = str;
    }

    public void setAllowComment(boolean z) {
        this.allowComment = z;
    }

    public void setAllowRecommend(int i) {
        this.allowRecommend = i;
    }

    public void setAllowShare(boolean z) {
        this.allowShare = z;
    }

    public void setDelete(boolean z) {
        this.isDelete = z;
    }

    public void setDisableSoftRecovery(int i) {
        this.disableSoftRecovery = i;
    }

    public void setDownloadStatus(int i) {
        this.downloadStatus = i;
    }

    public void setEnableSoftDelete(int i) {
        this.enableSoftDelete = i;
    }

    public void setInReviewing(boolean z) {
        this.inReviewing = z;
    }

    public void setListenVideoStatus(long j) {
        this.listenVideoStatus = j;
    }

    public void setMusicEditStatus(int i) {
        this.musicEditStatus = i;
    }

    public void setProhibited(boolean z) {
        this.isProhibited = z;
    }

    public void setReviewResult(ReviewResult reviewResult) {
        this.reviewResult = reviewResult;
    }

    public void setSelfSee(boolean z) {
        this.selfSee = z;
    }

    public void setSoftExpireTime(long j) {
        this.softExpireTime = j;
    }

    public void setVideoMuteStatus(VideoMuteStruct videoMuteStruct) {
        this.videoMuteStatus = videoMuteStruct;
    }

    public void setWithGoods(boolean z) {
        this.withFusionGoods = z;
    }

    public void setExcludeStatus(int i) {
        this.realStatus = null;
        this.excludeStatus = i;
    }

    public void setPartSee(int i) {
        this.realStatus = null;
        this.partSee = i;
    }

    public void setPrivateStatus(int i) {
        this.realStatus = null;
        this.privateStatus = i;
    }

    public void setUserStatus(int i) {
        this.realStatus = null;
        this.userStatus = i;
    }

    public void setCloseFriends(boolean z) {
        if (z) {
            setPartSee(2);
        } else {
            setPartSee(0);
        }
    }

    public void setFriendAndDontShare(boolean z) {
        if (z) {
            setUserStatus(146);
        } else {
            setUserStatus(-1);
        }
    }

    public void setPartSee(boolean z) {
        if (z) {
            setPartSee(1);
        } else {
            setPartSee(0);
        }
    }

    public void setFriendAndCloseFriends(int i) {
        if (i != 162 && i != 161) {
            setUserStatus(-1);
        } else {
            setUserStatus(i);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AwemeStatus)) {
            return false;
        }
        AwemeStatus awemeStatus = (AwemeStatus) obj;
        if (this.isDelete == awemeStatus.isDelete && this.allowShare == awemeStatus.allowShare && this.allowComment == awemeStatus.allowComment && this.privateStatus == awemeStatus.privateStatus && this.withFusionGoods == awemeStatus.withFusionGoods && this.showGoodDelayTime == awemeStatus.showGoodDelayTime && this.inReviewing == awemeStatus.inReviewing && this.reviewed == awemeStatus.reviewed && this.selfSee == awemeStatus.selfSee && this.isProhibited == awemeStatus.isProhibited && this.downloadStatus == awemeStatus.downloadStatus && C709902j8.LIZ(this.aid, awemeStatus.aid) && C709902j8.LIZ(this.reviewResult, awemeStatus.reviewResult) && C709902j8.LIZ(this.videoMuteStatus, awemeStatus.videoMuteStatus) && this.musicEditStatus == awemeStatus.musicEditStatus && this.allowRecommend == awemeStatus.allowRecommend && this.excludeStatus == awemeStatus.excludeStatus && this.userStatus == awemeStatus.userStatus && this.listenVideoStatus == awemeStatus.listenVideoStatus) {
            return true;
        }
        return false;
    }

    public AwemeStatus(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        this.showGoodDelayTime = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
        this.userStatus = -1;
        this.aid = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isDelete = z;
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.allowShare = z2;
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.allowComment = z3;
        this.privateStatus = parcel.readInt();
        this.partSee = parcel.readInt();
        this.userStatusFiltered = parcel.readInt();
        if (parcel.readByte() != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.withFusionGoods = z4;
        this.showGoodDelayTime = parcel.readInt();
        if (parcel.readByte() != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.inReviewing = z5;
        this.reviewed = parcel.readInt();
        if (parcel.readByte() != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.selfSee = z6;
        if (parcel.readByte() != 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        this.isProhibited = z7;
        this.downloadStatus = parcel.readInt();
        this.reviewResult = (ReviewResult) parcel.readParcelable(ReviewResult.class.getClassLoader());
        this.disableSoftRecovery = parcel.readInt();
        this.videoMuteStatus = (VideoMuteStruct) parcel.readParcelable(VideoMuteStruct.class.getClassLoader());
        this.musicEditStatus = parcel.readInt();
        this.excludeStatus = parcel.readInt();
        this.allowRecommend = parcel.readInt();
        if (parcel.readByte() == 0) {
            this.realStatus = null;
        } else {
            this.realStatus = Integer.valueOf(parcel.readInt());
        }
        this.awemeId = parcel.readString();
        if (parcel.readByte() == 0) {
            this.isPrivate = null;
        } else {
            if (parcel.readByte() != 0) {
                z8 = true;
            } else {
                z8 = false;
            }
            this.isPrivate = Boolean.valueOf(z8);
        }
        if (parcel.readByte() == 0) {
            this.withGoods = null;
        } else {
            if (parcel.readByte() != 0) {
                z9 = true;
            } else {
                z9 = false;
            }
            this.withGoods = Boolean.valueOf(z9);
        }
        if (parcel.readByte() == 0) {
            this.shareGrayed = null;
        } else {
            if (parcel.readByte() != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            this.shareGrayed = Boolean.valueOf(z10);
        }
        if (parcel.readByte() == 0) {
            this.reviewedFriendSee = null;
        } else {
            if (parcel.readByte() != 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            this.reviewedFriendSee = Boolean.valueOf(z11);
        }
        this.awemeEditInfo = (EditAwemeBarInfo) parcel.readParcelable(EditAwemeBarInfo.class.getClassLoader());
        this.itemVersion = parcel.readLong();
        this.listenVideoStatus = parcel.readLong();
        if (parcel.readByte() != 0) {
            z12 = true;
        } else {
            z12 = false;
        }
        this.allowFriendRecommend = z12;
        if (parcel.readByte() != 0) {
            z13 = true;
        } else {
            z13 = false;
        }
        this.allowSelfRecommendToFriend = z13;
        if (parcel.readByte() != 0) {
            z14 = true;
        } else {
            z14 = false;
        }
        this.allowFriendRecommendGuide = z14;
        this.yummeHitN1 = parcel.readByte() != 0;
        this.userStatus = parcel.readInt();
        this.privacyPanelVersion = parcel.readInt();
        if (parcel.readByte() == 0) {
            this.downgradeUserStatus = null;
        } else {
            this.downgradeUserStatus = Integer.valueOf(parcel.readInt());
        }
        this.deleteStatus = parcel.readInt();
        this.softExpireTime = parcel.readLong();
        this.enableSoftDelete = parcel.readInt();
    }
}
