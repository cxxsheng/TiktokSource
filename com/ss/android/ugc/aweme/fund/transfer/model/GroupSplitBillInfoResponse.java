package com.ss.android.ugc.aweme.fund.transfer.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class GroupSplitBillInfoResponse extends BaseResponse implements Serializable {

    @SerializedName("recv_amount")
    public final long amount;

    @SerializedName("biz_code")
    public final String bizCode;

    @SerializedName("biz_msg")
    public final String bizMsg;

    @SerializedName("close_time")
    public final long closeTime;

    @SerializedName("conv_short_id")
    public final String convShortId;

    @SerializedName("create_time")
    public final long createTime;

    @SerializedName("split_bill_order_no")
    public final String orderNo;

    @SerializedName("split_bill_detail")
    public final SplitBillDetailInfo splitBillDetail;

    @SerializedName("succ_time")
    public final long succeedTime;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("user_avatar")
    public final String userAvatar;

    @SerializedName("user_name")
    public final String userName;

    @SerializedName("user_role_amount")
    public final long userRoleAmount;

    @SerializedName("user_id")
    public final long userUid;

    @SerializedName("split_bill_status")
    public final int splitBillStatus = -1;

    @SerializedName("user_role")
    public final long userRole = -1;

    @SerializedName("user_role_status")
    public final int userRoleStatus = -1;

    public final long getAmount() {
        return this.amount;
    }

    public final String getBizCode() {
        return this.bizCode;
    }

    public final String getBizMsg() {
        return this.bizMsg;
    }

    public final long getCloseTime() {
        return this.closeTime;
    }

    public final String getConvShortId() {
        return this.convShortId;
    }

    public final long getCreateTime() {
        return this.createTime;
    }

    public final String getOrderNo() {
        return this.orderNo;
    }

    public final SplitBillDetailInfo getSplitBillDetail() {
        return this.splitBillDetail;
    }

    public final int getSplitBillStatus() {
        return this.splitBillStatus;
    }

    public final long getSucceedTime() {
        return this.succeedTime;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUserAvatar() {
        return this.userAvatar;
    }

    public final String getUserName() {
        return this.userName;
    }

    public final long getUserRole() {
        return this.userRole;
    }

    public final long getUserRoleAmount() {
        return this.userRoleAmount;
    }

    public final int getUserRoleStatus() {
        return this.userRoleStatus;
    }

    public final long getUserUid() {
        return this.userUid;
    }

    public final boolean isSuccess() {
        return Intrinsics.areEqual(this.bizCode, "MT000000");
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        return "GroupSplitBillInfoResponse(orderNo=" + this.orderNo + ", bizCode=" + this.bizCode + ", bizMsg=" + this.bizMsg + ", amount=" + this.amount + ", title=" + this.title + ", splitBillStatus=" + this.splitBillStatus + ", userAvatar=" + this.userAvatar + ", userName=" + this.userName + ", userUid=" + this.userUid + ", splitBillDetail=" + this.splitBillDetail + ", convShortId=" + this.convShortId + ", createTime=" + this.createTime + ", closeTime=" + this.closeTime + ", succeedTime=" + this.succeedTime + ", userRole=" + this.userRole + ", userRoleStatus=" + this.userRoleStatus + ", userRoleAmount=" + this.userRoleAmount + ')';
    }
}
