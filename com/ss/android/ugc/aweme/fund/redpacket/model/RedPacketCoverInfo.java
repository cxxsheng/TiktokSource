package com.ss.android.ugc.aweme.fund.redpacket.model;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class RedPacketCoverInfo implements Serializable {

    @SerializedName("amount")
    public final String amount;

    @SerializedName("audit_status")
    public final Integer auditStatus;

    @SerializedName("author_avatar")
    public final String authorAvatar;

    @SerializedName("author_label")
    public final RedPacketUserLabelInfo authorLabel;

    @SerializedName("author_name")
    public final String authorName;

    @SerializedName("author_uid")
    public final String authorUid;

    @SerializedName("btn_addr")
    public final String btnAddr;

    @SerializedName("btn_bubble")
    public final String btnBubble;

    @SerializedName("btn_desc")
    public final String btnDesc;

    @SerializedName("cover_channel")
    public final Integer coverChannel;

    @SerializedName("cover_desc")
    public final String coverDesc;

    @SerializedName("cover_id")
    public final String coverId;

    @SerializedName("cover_type")
    public final Integer coverType;

    @SerializedName("expried_time")
    public final String expriedTime;

    @SerializedName("follow_status")
    public final Integer followStatus;

    @SerializedName("image_addr")
    public final String imageAddr;

    @SerializedName("is_allowed_recv")
    public final Boolean isAllowedRecv;

    @SerializedName("is_brand_cover")
    public final boolean isBrandCover;

    @SerializedName("sec_author_uid")
    public final String secAuthorUid;

    @SerializedName("select_tips")
    public final String selectTips;

    @SerializedName("selected_desc")
    public final String selectedDesc;

    @SerializedName("cover_sticker_id")
    public final String stickerId;

    @SerializedName("video_addr")
    public final String videoAddr;

    public final RedPacketCoverInfo copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, Boolean bool, Integer num, Integer num2, Integer num3, String str8, String str9, String str10, String str11, String str12, Integer num4, RedPacketUserLabelInfo redPacketUserLabelInfo, String str13, String str14, String str15, String stickerId, boolean z) {
        Intrinsics.checkNotNullParameter(stickerId, "stickerId");
        return new RedPacketCoverInfo(str, str2, str3, str4, str5, str6, str7, bool, num, num2, num3, str8, str9, str10, str11, str12, num4, redPacketUserLabelInfo, str13, str14, str15, stickerId, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RedPacketCoverInfo)) {
            return false;
        }
        RedPacketCoverInfo redPacketCoverInfo = (RedPacketCoverInfo) obj;
        return Intrinsics.areEqual(this.coverId, redPacketCoverInfo.coverId) && Intrinsics.areEqual(this.selectedDesc, redPacketCoverInfo.selectedDesc) && Intrinsics.areEqual(this.selectTips, redPacketCoverInfo.selectTips) && Intrinsics.areEqual(this.amount, redPacketCoverInfo.amount) && Intrinsics.areEqual(this.coverDesc, redPacketCoverInfo.coverDesc) && Intrinsics.areEqual(this.authorUid, redPacketCoverInfo.authorUid) && Intrinsics.areEqual(this.secAuthorUid, redPacketCoverInfo.secAuthorUid) && Intrinsics.areEqual(this.isAllowedRecv, redPacketCoverInfo.isAllowedRecv) && Intrinsics.areEqual(this.auditStatus, redPacketCoverInfo.auditStatus) && Intrinsics.areEqual(this.coverChannel, redPacketCoverInfo.coverChannel) && Intrinsics.areEqual(this.coverType, redPacketCoverInfo.coverType) && Intrinsics.areEqual(this.videoAddr, redPacketCoverInfo.videoAddr) && Intrinsics.areEqual(this.imageAddr, redPacketCoverInfo.imageAddr) && Intrinsics.areEqual(this.expriedTime, redPacketCoverInfo.expriedTime) && Intrinsics.areEqual(this.authorAvatar, redPacketCoverInfo.authorAvatar) && Intrinsics.areEqual(this.authorName, redPacketCoverInfo.authorName) && Intrinsics.areEqual(this.followStatus, redPacketCoverInfo.followStatus) && Intrinsics.areEqual(this.authorLabel, redPacketCoverInfo.authorLabel) && Intrinsics.areEqual(this.btnAddr, redPacketCoverInfo.btnAddr) && Intrinsics.areEqual(this.btnDesc, redPacketCoverInfo.btnDesc) && Intrinsics.areEqual(this.btnBubble, redPacketCoverInfo.btnBubble) && Intrinsics.areEqual(this.stickerId, redPacketCoverInfo.stickerId) && this.isBrandCover == redPacketCoverInfo.isBrandCover;
    }

    public int hashCode() {
        String str = this.coverId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.selectedDesc;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.selectTips;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.amount;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.coverDesc;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.authorUid;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.secAuthorUid;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Boolean bool = this.isAllowedRecv;
        int iHashCode8 = (iHashCode7 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num = this.auditStatus;
        int iHashCode9 = (iHashCode8 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.coverChannel;
        int iHashCode10 = (iHashCode9 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.coverType;
        int iHashCode11 = (iHashCode10 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str8 = this.videoAddr;
        int iHashCode12 = (iHashCode11 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.imageAddr;
        int iHashCode13 = (iHashCode12 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.expriedTime;
        int iHashCode14 = (iHashCode13 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.authorAvatar;
        int iHashCode15 = (iHashCode14 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.authorName;
        int iHashCode16 = (iHashCode15 + (str12 == null ? 0 : str12.hashCode())) * 31;
        Integer num4 = this.followStatus;
        int iHashCode17 = (iHashCode16 + (num4 == null ? 0 : num4.hashCode())) * 31;
        RedPacketUserLabelInfo redPacketUserLabelInfo = this.authorLabel;
        int iHashCode18 = (iHashCode17 + (redPacketUserLabelInfo == null ? 0 : redPacketUserLabelInfo.hashCode())) * 31;
        String str13 = this.btnAddr;
        int iHashCode19 = (iHashCode18 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.btnDesc;
        int iHashCode20 = (iHashCode19 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.btnBubble;
        return ((((iHashCode20 + (str15 != null ? str15.hashCode() : 0)) * 31) + this.stickerId.hashCode()) * 31) + (this.isBrandCover ? 1231 : 1237);
    }

    public String toString() {
        return "RedPacketCoverInfo(coverId=" + this.coverId + ", selectedDesc=" + this.selectedDesc + ", selectTips=" + this.selectTips + ", amount=" + this.amount + ", coverDesc=" + this.coverDesc + ", authorUid=" + this.authorUid + ", secAuthorUid=" + this.secAuthorUid + ", isAllowedRecv=" + this.isAllowedRecv + ", auditStatus=" + this.auditStatus + ", coverChannel=" + this.coverChannel + ", coverType=" + this.coverType + ", videoAddr=" + this.videoAddr + ", imageAddr=" + this.imageAddr + ", expriedTime=" + this.expriedTime + ", authorAvatar=" + this.authorAvatar + ", authorName=" + this.authorName + ", followStatus=" + this.followStatus + ", authorLabel=" + this.authorLabel + ", btnAddr=" + this.btnAddr + ", btnDesc=" + this.btnDesc + ", btnBubble=" + this.btnBubble + ", stickerId=" + this.stickerId + ", isBrandCover=" + this.isBrandCover + ')';
    }

    public final String getAmount() {
        return this.amount;
    }

    public final Integer getAuditStatus() {
        return this.auditStatus;
    }

    public final String getAuthorAvatar() {
        return this.authorAvatar;
    }

    public final RedPacketUserLabelInfo getAuthorLabel() {
        return this.authorLabel;
    }

    public final String getAuthorName() {
        return this.authorName;
    }

    public final String getAuthorUid() {
        return this.authorUid;
    }

    public final String getBtnAddr() {
        return this.btnAddr;
    }

    public final String getBtnBubble() {
        return this.btnBubble;
    }

    public final String getBtnDesc() {
        return this.btnDesc;
    }

    public final Integer getCoverChannel() {
        return this.coverChannel;
    }

    public final String getCoverDesc() {
        return this.coverDesc;
    }

    public final String getCoverId() {
        return this.coverId;
    }

    public final Integer getCoverType() {
        return this.coverType;
    }

    public final String getExpriedTime() {
        return this.expriedTime;
    }

    public final Integer getFollowStatus() {
        return this.followStatus;
    }

    public final String getImageAddr() {
        return this.imageAddr;
    }

    public final String getSecAuthorUid() {
        return this.secAuthorUid;
    }

    public final String getSelectTips() {
        return this.selectTips;
    }

    public final String getSelectedDesc() {
        return this.selectedDesc;
    }

    public final String getStickerId() {
        return this.stickerId;
    }

    public final String getVideoAddr() {
        return this.videoAddr;
    }

    public final Boolean isAllowedRecv() {
        return this.isAllowedRecv;
    }

    public final boolean isBrandCover() {
        return this.isBrandCover;
    }

    public RedPacketCoverInfo() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "", false);
    }

    public final String getCoverName() {
        Integer num = this.coverType;
        if (num == null || num.intValue() == 0 || num.intValue() == 7 || num.intValue() == 8) {
            return "fixed";
        }
        if (num.intValue() != 1 && num.intValue() != 2) {
            if (num.intValue() != 1001) {
                return "fixed";
            }
            return "spark";
        }
        return "effect";
    }

    public final JsonObject toJsonWithoutDiyParams() {
        try {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("cover_id", this.coverId);
            jsonObject.addProperty("selected_desc", this.selectedDesc);
            jsonObject.addProperty("select_tips", this.selectTips);
            jsonObject.addProperty("amount", this.amount);
            jsonObject.addProperty("cover_desc", this.coverDesc);
            return jsonObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.red.mo.red32", "tjwitdiyp", "java/lang/Exception", ProfileManager.VERSION);
            return new JsonObject();
        }
    }

    public RedPacketCoverInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, Boolean bool, Integer num, Integer num2, Integer num3, String str8, String str9, String str10, String str11, String str12, Integer num4, RedPacketUserLabelInfo redPacketUserLabelInfo, String str13, String str14, String str15, String stickerId, boolean z) {
        Intrinsics.checkNotNullParameter(stickerId, "stickerId");
        this.coverId = str;
        this.selectedDesc = str2;
        this.selectTips = str3;
        this.amount = str4;
        this.coverDesc = str5;
        this.authorUid = str6;
        this.secAuthorUid = str7;
        this.isAllowedRecv = bool;
        this.auditStatus = num;
        this.coverChannel = num2;
        this.coverType = num3;
        this.videoAddr = str8;
        this.imageAddr = str9;
        this.expriedTime = str10;
        this.authorAvatar = str11;
        this.authorName = str12;
        this.followStatus = num4;
        this.authorLabel = redPacketUserLabelInfo;
        this.btnAddr = str13;
        this.btnDesc = str14;
        this.btnBubble = str15;
        this.stickerId = stickerId;
        this.isBrandCover = z;
    }
}
