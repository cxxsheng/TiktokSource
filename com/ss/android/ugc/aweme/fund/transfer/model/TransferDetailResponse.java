package com.ss.android.ugc.aweme.fund.transfer.model;

import O.O;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.fund.transfer.def.TransferDetailStatus;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes42.dex */
public final class TransferDetailResponse extends BaseResponse implements Serializable {

    @SerializedName("amount")
    public final long amount;

    @SerializedName("biz_code")
    public final String bizCode;

    @SerializedName("biz_msg")
    public final String bizMsg;

    @SerializedName("create_time")
    public final long createTime;

    @SerializedName("create_id")
    public final long createUid;

    @SerializedName("expire_time")
    public final long expireTime;

    @SerializedName("is_group")
    public final boolean isGroup;

    @SerializedName("refund_desc")
    public final String refundDesc;

    @SerializedName("refuse_time")
    public final long refuseTime;

    @SerializedName("succ_time")
    public final long succeedTime;

    @SerializedName("target_user_id")
    public final long targetUid;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("transfer_order_no")
    public final String transferOrderNo;

    @SerializedName("user_avatar")
    public final String userAvatar;

    @SerializedName("user_name")
    public final String userName;

    @SerializedName("user_id")
    public final long userUid;

    @SerializedName("transfer_status")
    public final int transferStatus = -1;

    @SerializedName("tea_source")
    public final String teaSource = "";

    public final long getAmount() {
        return this.amount;
    }

    public final String getBizCode() {
        return this.bizCode;
    }

    public final String getBizMsg() {
        return this.bizMsg;
    }

    public final long getCreateTime() {
        return this.createTime;
    }

    public final long getCreateUid() {
        return this.createUid;
    }

    public final long getExpireTime() {
        return this.expireTime;
    }

    public final String getRefundDesc() {
        return this.refundDesc;
    }

    public final long getRefuseTime() {
        return this.refuseTime;
    }

    public final long getSucceedTime() {
        return this.succeedTime;
    }

    public final long getTargetUid() {
        return this.targetUid;
    }

    public final String getTeaSource() {
        return this.teaSource;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTransferOrderNo() {
        return this.transferOrderNo;
    }

    public final int getTransferStatus() {
        return this.transferStatus;
    }

    public final String getUserAvatar() {
        return this.userAvatar;
    }

    public final String getUserName() {
        return this.userName;
    }

    public final long getUserUid() {
        return this.userUid;
    }

    public final boolean isGroup() {
        return this.isGroup;
    }

    public final boolean isValid() {
        if (this.amount > 0 && StringExtKt.isNotNullOrEmpty(this.transferOrderNo)) {
            return true;
        }
        return false;
    }

    public final boolean isNotUnReceiveState() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(TransferDetailStatus.STATUS_SUCCESS.getValue()), Integer.valueOf(TransferDetailStatus.STATUS_REFUSED.getValue()), Integer.valueOf(TransferDetailStatus.STATUS_OVERDUE.getValue())}).contains(Integer.valueOf(this.transferStatus));
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        return O.C("TransferDetailResponse(transferOrderNo=", this.transferOrderNo, ", bizCode=", this.bizCode, ", bizMsg=", this.bizMsg, ", amount=", Long.valueOf(this.amount), ", title=", this.title, ", transferStatus=", Integer.valueOf(this.transferStatus), ", createTime=", Long.valueOf(this.createTime), ", refuseTime=", Long.valueOf(this.refuseTime), ", expireTime=", Long.valueOf(this.expireTime), ", succeedTime=", Long.valueOf(this.succeedTime), ", refundDesc=", this.refundDesc, ", userAvatar=", this.userAvatar, ", userName=", this.userName, ", userUid=", Long.valueOf(this.userUid), ", createUid=", Long.valueOf(this.createUid), ", receiverUid=", Long.valueOf(this.targetUid), ", teaSource=", this.teaSource, ')');
    }
}
