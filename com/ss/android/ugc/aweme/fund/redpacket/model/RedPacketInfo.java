package com.ss.android.ugc.aweme.fund.redpacket.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.fund.redpacket.videoredpacket.model.RedPacketRecvCondition;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class RedPacketInfo implements Serializable {

    @SerializedName("all_recv_cost_time")
    public final String allReceivedCostTime;

    @SerializedName("all_recv_time")
    public final long allReceivedTime;

    @SerializedName("amount")
    public final long amount;

    @SerializedName("condition_check_info")
    public RedPacketReceiveConditionCheckInfo conditionCheckInfo;

    @SerializedName("count")
    public final int count;

    @SerializedName("cover_id")
    public final String coverId;

    @SerializedName("cover_type")
    public final int coverType;

    @SerializedName("cover_url")
    public final String coverUrl;

    @SerializedName("cur_user_deduction_amount")
    public final long curUserDeductionAmount;

    @SerializedName("cur_user_recv_amount")
    public final long curUserReceivedAmount;

    @SerializedName("cur_user_result_text")
    public final String curUserResultText;

    @SerializedName("cur_user_result_url")
    public final String curUserResultUrl;

    @SerializedName("cur_user_reward_amount")
    public final long curUserRewardAmount;

    @SerializedName("due_time")
    public final long dueTime;

    @SerializedName("favour_rp_effect_info")
    public FavourRpEffectInfo favourRpEmojiInfo;

    @SerializedName("is_all_recv")
    public final boolean isAllReceived;

    @SerializedName("enable_cur_user_recv")
    public final boolean isCurUserCanReceive;

    @SerializedName("is_over_due")
    public final boolean isOverDue;

    @SerializedName("is_show_recv_btn")
    public final boolean isShowRecvBtn;

    @SerializedName("reach_recv_limit_text")
    public final String limitText;

    @SerializedName("open_command")
    public final String openCommand;

    @SerializedName("open_mode")
    public final String openMode;

    @SerializedName("open_title")
    public final String openTitle;

    @SerializedName("order_no")
    public final String orderNumber;

    @SerializedName("recv_amount")
    public final long receivedAmount;

    @SerializedName("recv_count")
    public final int receivedCount;

    @SerializedName("recv_status")
    public final int receivedStatus;

    @SerializedName("recv_time")
    public final long receivedTime;

    @SerializedName("all_recv_expire_card_action")
    public final int recvCardAction;

    @SerializedName("favour_rp_recv_condition")
    public final int recvCondition;

    @SerializedName("recv_user_ids")
    public String[] recvUserIds;

    @SerializedName("redpacket_type")
    public final int redPacketType;

    @SerializedName("refund_addr")
    public final String refundAddr;

    @SerializedName("favour_rp_refund_desc")
    public final String refundDesc;

    @SerializedName("reward_strategy")
    public final boolean rewardStrategy;

    @SerializedName("send_time")
    public final long sendTime;

    @SerializedName("single_amount")
    public final long singleAmount;

    @SerializedName("status_desc")
    public final String statusDesc;

    @SerializedName("sub_title")
    public final String subTitleTips;

    @SerializedName("tea_source")
    public final String teaSource;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("title_mid")
    public final String titleMid;

    @SerializedName("title_prefix")
    public final String titlePrefix;

    @SerializedName("title_suffix")
    public final String titleSuffix;

    @SerializedName("total_amount")
    public final long totalAmount;

    public final RedPacketInfo copy(String str, long j, long j2, long j3, String str2, String str3, int i, int i2, long j4, String str4, String str5, boolean z, boolean z2, int i3, int i4, long j5, long j6, long j7, boolean z3, String str6, String str7, String str8, String str9, String str10, String str11, String coverId, int i5, String coverUrl, String openMode, String openCommand, String str12, long j8, String limitText, int i6, long j9, long j10, long j11, boolean z4, String str13, String str14, RedPacketReceiveConditionCheckInfo redPacketReceiveConditionCheckInfo, FavourRpEffectInfo favourRpEffectInfo, boolean z5, String[] strArr, int i7) {
        Intrinsics.checkNotNullParameter(coverId, "coverId");
        Intrinsics.checkNotNullParameter(coverUrl, "coverUrl");
        Intrinsics.checkNotNullParameter(openMode, "openMode");
        Intrinsics.checkNotNullParameter(openCommand, "openCommand");
        Intrinsics.checkNotNullParameter(limitText, "limitText");
        return new RedPacketInfo(str, j, j2, j3, str2, str3, i, i2, j4, str4, str5, z, z2, i3, i4, j5, j6, j7, z3, str6, str7, str8, str9, str10, str11, coverId, i5, coverUrl, openMode, openCommand, str12, j8, limitText, i6, j9, j10, j11, z4, str13, str14, redPacketReceiveConditionCheckInfo, favourRpEffectInfo, z5, strArr, i7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RedPacketInfo)) {
            return false;
        }
        RedPacketInfo redPacketInfo = (RedPacketInfo) obj;
        return Intrinsics.areEqual(this.orderNumber, redPacketInfo.orderNumber) && this.amount == redPacketInfo.amount && this.singleAmount == redPacketInfo.singleAmount && this.receivedAmount == redPacketInfo.receivedAmount && Intrinsics.areEqual(this.title, redPacketInfo.title) && Intrinsics.areEqual(this.openTitle, redPacketInfo.openTitle) && this.count == redPacketInfo.count && this.receivedCount == redPacketInfo.receivedCount && this.curUserReceivedAmount == redPacketInfo.curUserReceivedAmount && Intrinsics.areEqual(this.curUserResultText, redPacketInfo.curUserResultText) && Intrinsics.areEqual(this.curUserResultUrl, redPacketInfo.curUserResultUrl) && this.isOverDue == redPacketInfo.isOverDue && this.isAllReceived == redPacketInfo.isAllReceived && this.receivedStatus == redPacketInfo.receivedStatus && this.redPacketType == redPacketInfo.redPacketType && this.sendTime == redPacketInfo.sendTime && this.receivedTime == redPacketInfo.receivedTime && this.dueTime == redPacketInfo.dueTime && this.isCurUserCanReceive == redPacketInfo.isCurUserCanReceive && Intrinsics.areEqual(this.statusDesc, redPacketInfo.statusDesc) && Intrinsics.areEqual(this.allReceivedCostTime, redPacketInfo.allReceivedCostTime) && Intrinsics.areEqual(this.refundAddr, redPacketInfo.refundAddr) && Intrinsics.areEqual(this.titlePrefix, redPacketInfo.titlePrefix) && Intrinsics.areEqual(this.titleMid, redPacketInfo.titleMid) && Intrinsics.areEqual(this.titleSuffix, redPacketInfo.titleSuffix) && Intrinsics.areEqual(this.coverId, redPacketInfo.coverId) && this.coverType == redPacketInfo.coverType && Intrinsics.areEqual(this.coverUrl, redPacketInfo.coverUrl) && Intrinsics.areEqual(this.openMode, redPacketInfo.openMode) && Intrinsics.areEqual(this.openCommand, redPacketInfo.openCommand) && Intrinsics.areEqual(this.subTitleTips, redPacketInfo.subTitleTips) && this.allReceivedTime == redPacketInfo.allReceivedTime && Intrinsics.areEqual(this.limitText, redPacketInfo.limitText) && this.recvCondition == redPacketInfo.recvCondition && this.curUserRewardAmount == redPacketInfo.curUserRewardAmount && this.curUserDeductionAmount == redPacketInfo.curUserDeductionAmount && this.totalAmount == redPacketInfo.totalAmount && this.rewardStrategy == redPacketInfo.rewardStrategy && Intrinsics.areEqual(this.teaSource, redPacketInfo.teaSource) && Intrinsics.areEqual(this.refundDesc, redPacketInfo.refundDesc) && Intrinsics.areEqual(this.conditionCheckInfo, redPacketInfo.conditionCheckInfo) && Intrinsics.areEqual(this.favourRpEmojiInfo, redPacketInfo.favourRpEmojiInfo) && this.isShowRecvBtn == redPacketInfo.isShowRecvBtn && Intrinsics.areEqual(this.recvUserIds, redPacketInfo.recvUserIds) && this.recvCardAction == redPacketInfo.recvCardAction;
    }

    public int hashCode() {
        String str = this.orderNumber;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.amount;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.singleAmount;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.receivedAmount;
        int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        String str2 = this.title;
        int iHashCode2 = (i3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.openTitle;
        int iHashCode3 = (((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.count) * 31) + this.receivedCount) * 31;
        long j4 = this.curUserReceivedAmount;
        int i4 = (iHashCode3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        String str4 = this.curUserResultText;
        int iHashCode4 = (i4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.curUserResultUrl;
        int iHashCode5 = (((((((((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31) + (this.isOverDue ? 1231 : 1237)) * 31) + (this.isAllReceived ? 1231 : 1237)) * 31) + this.receivedStatus) * 31) + this.redPacketType) * 31;
        long j5 = this.sendTime;
        int i5 = (iHashCode5 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        long j6 = this.receivedTime;
        int i6 = (i5 + ((int) (j6 ^ (j6 >>> 32)))) * 31;
        long j7 = this.dueTime;
        int i7 = (((i6 + ((int) (j7 ^ (j7 >>> 32)))) * 31) + (this.isCurUserCanReceive ? 1231 : 1237)) * 31;
        String str6 = this.statusDesc;
        int iHashCode6 = (i7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.allReceivedCostTime;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.refundAddr;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.titlePrefix;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.titleMid;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.titleSuffix;
        int iHashCode11 = (((((((((((iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31) + this.coverId.hashCode()) * 31) + this.coverType) * 31) + this.coverUrl.hashCode()) * 31) + this.openMode.hashCode()) * 31) + this.openCommand.hashCode()) * 31;
        String str12 = this.subTitleTips;
        int iHashCode12 = str12 == null ? 0 : str12.hashCode();
        long j8 = this.allReceivedTime;
        int iHashCode13 = (((((((iHashCode11 + iHashCode12) * 31) + ((int) (j8 ^ (j8 >>> 32)))) * 31) + this.limitText.hashCode()) * 31) + this.recvCondition) * 31;
        long j9 = this.curUserRewardAmount;
        int i8 = (iHashCode13 + ((int) (j9 ^ (j9 >>> 32)))) * 31;
        long j10 = this.curUserDeductionAmount;
        int i9 = (i8 + ((int) (j10 ^ (j10 >>> 32)))) * 31;
        long j11 = this.totalAmount;
        int i10 = (((i9 + ((int) (j11 ^ (j11 >>> 32)))) * 31) + (this.rewardStrategy ? 1231 : 1237)) * 31;
        String str13 = this.teaSource;
        int iHashCode14 = (i10 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.refundDesc;
        int iHashCode15 = (iHashCode14 + (str14 == null ? 0 : str14.hashCode())) * 31;
        RedPacketReceiveConditionCheckInfo redPacketReceiveConditionCheckInfo = this.conditionCheckInfo;
        int iHashCode16 = (iHashCode15 + (redPacketReceiveConditionCheckInfo == null ? 0 : redPacketReceiveConditionCheckInfo.hashCode())) * 31;
        FavourRpEffectInfo favourRpEffectInfo = this.favourRpEmojiInfo;
        int iHashCode17 = (((iHashCode16 + (favourRpEffectInfo == null ? 0 : favourRpEffectInfo.hashCode())) * 31) + (this.isShowRecvBtn ? 1231 : 1237)) * 31;
        String[] strArr = this.recvUserIds;
        return ((iHashCode17 + (strArr != null ? Arrays.hashCode(strArr) : 0)) * 31) + this.recvCardAction;
    }

    public String toString() {
        return "RedPacketInfo(orderNumber=" + this.orderNumber + ", amount=" + this.amount + ", singleAmount=" + this.singleAmount + ", receivedAmount=" + this.receivedAmount + ", title=" + this.title + ", openTitle=" + this.openTitle + ", count=" + this.count + ", receivedCount=" + this.receivedCount + ", curUserReceivedAmount=" + this.curUserReceivedAmount + ", curUserResultText=" + this.curUserResultText + ", curUserResultUrl=" + this.curUserResultUrl + ", isOverDue=" + this.isOverDue + ", isAllReceived=" + this.isAllReceived + ", receivedStatus=" + this.receivedStatus + ", redPacketType=" + this.redPacketType + ", sendTime=" + this.sendTime + ", receivedTime=" + this.receivedTime + ", dueTime=" + this.dueTime + ", isCurUserCanReceive=" + this.isCurUserCanReceive + ", statusDesc=" + this.statusDesc + ", allReceivedCostTime=" + this.allReceivedCostTime + ", refundAddr=" + this.refundAddr + ", titlePrefix=" + this.titlePrefix + ", titleMid=" + this.titleMid + ", titleSuffix=" + this.titleSuffix + ", coverId=" + this.coverId + ", coverType=" + this.coverType + ", coverUrl=" + this.coverUrl + ", openMode=" + this.openMode + ", openCommand=" + this.openCommand + ", subTitleTips=" + this.subTitleTips + ", allReceivedTime=" + this.allReceivedTime + ", limitText=" + this.limitText + ", recvCondition=" + this.recvCondition + ", curUserRewardAmount=" + this.curUserRewardAmount + ", curUserDeductionAmount=" + this.curUserDeductionAmount + ", totalAmount=" + this.totalAmount + ", rewardStrategy=" + this.rewardStrategy + ", teaSource=" + this.teaSource + ", refundDesc=" + this.refundDesc + ", conditionCheckInfo=" + this.conditionCheckInfo + ", favourRpEmojiInfo=" + this.favourRpEmojiInfo + ", isShowRecvBtn=" + this.isShowRecvBtn + ", recvUserIds=" + Arrays.toString(this.recvUserIds) + ", recvCardAction=" + this.recvCardAction + ')';
    }

    public final String getAllReceivedCostTime() {
        return this.allReceivedCostTime;
    }

    public final long getAllReceivedTime() {
        return this.allReceivedTime;
    }

    public final long getAmount() {
        return this.amount;
    }

    public final RedPacketReceiveConditionCheckInfo getConditionCheckInfo() {
        return this.conditionCheckInfo;
    }

    public final int getCount() {
        return this.count;
    }

    public final String getCoverId() {
        return this.coverId;
    }

    public final int getCoverType() {
        return this.coverType;
    }

    public final String getCoverUrl() {
        return this.coverUrl;
    }

    public final long getCurUserDeductionAmount() {
        return this.curUserDeductionAmount;
    }

    public final long getCurUserReceivedAmount() {
        return this.curUserReceivedAmount;
    }

    public final String getCurUserResultText() {
        return this.curUserResultText;
    }

    public final String getCurUserResultUrl() {
        return this.curUserResultUrl;
    }

    public final long getCurUserRewardAmount() {
        return this.curUserRewardAmount;
    }

    public final long getDueTime() {
        return this.dueTime;
    }

    public final FavourRpEffectInfo getFavourRpEmojiInfo() {
        return this.favourRpEmojiInfo;
    }

    public final String getLimitText() {
        return this.limitText;
    }

    public final String getOpenCommand() {
        return this.openCommand;
    }

    public final String getOpenMode() {
        return this.openMode;
    }

    public final String getOpenTitle() {
        return this.openTitle;
    }

    public final String getOrderNumber() {
        return this.orderNumber;
    }

    public final long getReceivedAmount() {
        return this.receivedAmount;
    }

    public final int getReceivedCount() {
        return this.receivedCount;
    }

    public final int getReceivedStatus() {
        return this.receivedStatus;
    }

    public final long getReceivedTime() {
        return this.receivedTime;
    }

    public final int getRecvCardAction() {
        return this.recvCardAction;
    }

    public final int getRecvCondition() {
        return this.recvCondition;
    }

    public final String[] getRecvUserIds() {
        return this.recvUserIds;
    }

    public final int getRedPacketType() {
        return this.redPacketType;
    }

    public final String getRefundAddr() {
        return this.refundAddr;
    }

    public final String getRefundDesc() {
        return this.refundDesc;
    }

    public final boolean getRewardStrategy() {
        return this.rewardStrategy;
    }

    public final long getSendTime() {
        return this.sendTime;
    }

    public final long getSingleAmount() {
        return this.singleAmount;
    }

    public final String getStatusDesc() {
        return this.statusDesc;
    }

    public final String getSubTitleTips() {
        return this.subTitleTips;
    }

    public final String getTeaSource() {
        return this.teaSource;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTitleMid() {
        return this.titleMid;
    }

    public final String getTitlePrefix() {
        return this.titlePrefix;
    }

    public final String getTitleSuffix() {
        return this.titleSuffix;
    }

    public final long getTotalAmount() {
        return this.totalAmount;
    }

    public final boolean isAllReceived() {
        return this.isAllReceived;
    }

    public final boolean isCurUserCanReceive() {
        return this.isCurUserCanReceive;
    }

    public final boolean isOverDue() {
        return this.isOverDue;
    }

    public final boolean isShowRecvBtn() {
        return this.isShowRecvBtn;
    }

    public final boolean isNotVideoCover() {
        if (this.coverType != 1) {
            return true;
        }
        return false;
    }

    public final boolean isNormalType() {
        return Intrinsics.areEqual(this.openMode, RedPacketOpenMode.NORMAL.getValue());
    }

    public final boolean isVideoOrPictureCover() {
        int i = this.coverType;
        if (i == 1 || i == 2) {
            return true;
        }
        return false;
    }

    public final boolean isWordCommandType() {
        return Intrinsics.areEqual(this.openMode, RedPacketOpenMode.WORD_COMMAND.getValue());
    }

    public final boolean isOverDueOrReceived() {
        if (this.curUserReceivedAmount <= 0 && !this.isOverDue && !this.isAllReceived) {
            return false;
        }
        return true;
    }

    public final boolean isValid() {
        String str = this.orderNumber;
        if (str == null || str.length() == 0 || this.amount <= 0 || this.count <= 0) {
            return false;
        }
        return true;
    }

    public final String toDebugString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RedPacketInfo{amount=");
        sb.append(this.amount);
        sb.append(", count=");
        sb.append(this.count);
        sb.append(", isOverDue=");
        sb.append(this.isOverDue);
        sb.append(", isAllReceived=");
        sb.append(this.isAllReceived);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public RedPacketInfo() {
        this(null, 0L, 0L, 0L, null, null, 0, 0, 0L, null, null, false, false, 0, -1, 0L, 0L, 0L, false, null, "", null, "", "", "", "", 0, "", "0", "", "", 0L, "", RedPacketRecvCondition.ONLY_FANS.getValue(), 0L, 0L, 0L, false, "", null, null, null, true, null, 0);
    }

    public final void setConditionCheckInfo(RedPacketReceiveConditionCheckInfo redPacketReceiveConditionCheckInfo) {
        this.conditionCheckInfo = redPacketReceiveConditionCheckInfo;
    }

    public final void setFavourRpEmojiInfo(FavourRpEffectInfo favourRpEffectInfo) {
        this.favourRpEmojiInfo = favourRpEffectInfo;
    }

    public final void setRecvUserIds(String[] strArr) {
        this.recvUserIds = strArr;
    }

    public RedPacketInfo(String str, long j, long j2, long j3, String str2, String str3, int i, int i2, long j4, String str4, String str5, boolean z, boolean z2, int i3, int i4, long j5, long j6, long j7, boolean z3, String str6, String str7, String str8, String str9, String str10, String str11, String coverId, int i5, String coverUrl, String openMode, String openCommand, String str12, long j8, String limitText, int i6, long j9, long j10, long j11, boolean z4, String str13, String str14, RedPacketReceiveConditionCheckInfo redPacketReceiveConditionCheckInfo, FavourRpEffectInfo favourRpEffectInfo, boolean z5, String[] strArr, int i7) {
        Intrinsics.checkNotNullParameter(coverId, "coverId");
        Intrinsics.checkNotNullParameter(coverUrl, "coverUrl");
        Intrinsics.checkNotNullParameter(openMode, "openMode");
        Intrinsics.checkNotNullParameter(openCommand, "openCommand");
        Intrinsics.checkNotNullParameter(limitText, "limitText");
        this.orderNumber = str;
        this.amount = j;
        this.singleAmount = j2;
        this.receivedAmount = j3;
        this.title = str2;
        this.openTitle = str3;
        this.count = i;
        this.receivedCount = i2;
        this.curUserReceivedAmount = j4;
        this.curUserResultText = str4;
        this.curUserResultUrl = str5;
        this.isOverDue = z;
        this.isAllReceived = z2;
        this.receivedStatus = i3;
        this.redPacketType = i4;
        this.sendTime = j5;
        this.receivedTime = j6;
        this.dueTime = j7;
        this.isCurUserCanReceive = z3;
        this.statusDesc = str6;
        this.allReceivedCostTime = str7;
        this.refundAddr = str8;
        this.titlePrefix = str9;
        this.titleMid = str10;
        this.titleSuffix = str11;
        this.coverId = coverId;
        this.coverType = i5;
        this.coverUrl = coverUrl;
        this.openMode = openMode;
        this.openCommand = openCommand;
        this.subTitleTips = str12;
        this.allReceivedTime = j8;
        this.limitText = limitText;
        this.recvCondition = i6;
        this.curUserRewardAmount = j9;
        this.curUserDeductionAmount = j10;
        this.totalAmount = j11;
        this.rewardStrategy = z4;
        this.teaSource = str13;
        this.refundDesc = str14;
        this.conditionCheckInfo = redPacketReceiveConditionCheckInfo;
        this.favourRpEmojiInfo = favourRpEffectInfo;
        this.isShowRecvBtn = z5;
        this.recvUserIds = strArr;
        this.recvCardAction = i7;
    }
}
