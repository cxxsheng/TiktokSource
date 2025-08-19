package com.bytedance.android.shopping.order.dto;

import X.C2574309wA;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes51.dex */
public final class MotivateInfo implements Serializable {

    @SerializedName("action")
    public final C2574309wA action;

    @SerializedName("additional_coupon_info")
    public final CouponInfo additionalCouponInfo;

    @SerializedName("amount")
    public final long amount;

    @SerializedName("coupon_info")
    public final CouponInfo couponInfo;

    @SerializedName("desc")
    public final String desc;

    @SerializedName("ret")
    public final long ret;

    @SerializedName("rule_page")
    public final String rulePage;

    @SerializedName("to_comment_order")
    public final ToCommentOrder toCommentOrder;

    @SerializedName("typ")
    public final long typ;

    @SerializedName("type")
    public final long type;

    public final C2574309wA getAction() {
        return this.action;
    }

    public final CouponInfo getAdditionalCouponInfo() {
        return this.additionalCouponInfo;
    }

    public final long getAmount() {
        return this.amount;
    }

    public final CouponInfo getCouponInfo() {
        return this.couponInfo;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final long getRet() {
        return this.ret;
    }

    public final String getRulePage() {
        return this.rulePage;
    }

    public final ToCommentOrder getToCommentOrder() {
        return this.toCommentOrder;
    }

    public final long getTyp() {
        return this.typ;
    }

    public final long getType() {
        return this.type;
    }

    public MotivateInfo() {
        this(null, 0L, 0L, 0L, "", 0L, "", null, null, null);
    }

    public MotivateInfo(ToCommentOrder toCommentOrder, long j, long j2, long j3, String str, long j4, String str2, CouponInfo couponInfo, CouponInfo couponInfo2, C2574309wA c2574309wA) {
        this.toCommentOrder = toCommentOrder;
        this.ret = j;
        this.typ = j2;
        this.amount = j3;
        this.desc = str;
        this.type = j4;
        this.rulePage = str2;
        this.additionalCouponInfo = couponInfo;
        this.couponInfo = couponInfo2;
        this.action = c2574309wA;
    }
}
