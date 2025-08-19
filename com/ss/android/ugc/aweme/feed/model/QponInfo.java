package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes16.dex */
public final class QponInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<QponInfo> CREATOR = new C445510HSg(QponInfo.class);

    @SerializedName("lite_task_award_balance_margin")
    public int balanceMargin;

    @SerializedName("is_coupon_shorten")
    public int couponShorten;

    @SerializedName("coupon_token")
    public String couponToken;

    @SerializedName("ecom_live_params")
    public String ecomLiveParams;

    @SerializedName("exchange_value")
    public int exchangeValue;

    @SerializedName("expire_time")
    public int expireTime;

    @SerializedName("expire_time_str")
    public String expireTimeStr;

    @SerializedName("qpon_action")
    public int qponAction;

    @SerializedName("qpon_threshold")
    public int qponThreshold;

    @SerializedName("qpon_type")
    public int qponType;

    @SerializedName("qpon_value")
    public int qponeValue;

    @SerializedName(Scene.SCENE_SERVICE)
    public String scene;

    @SerializedName("type")
    public int type;

    @SerializedName("valid_scope_text")
    public String validScopeText;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.couponToken);
        parcel.writeInt(this.exchangeValue);
        parcel.writeInt(this.expireTime);
        parcel.writeString(this.expireTimeStr);
        parcel.writeInt(this.qponAction);
        parcel.writeInt(this.qponThreshold);
        parcel.writeInt(this.qponType);
        parcel.writeInt(this.qponeValue);
        parcel.writeString(this.scene);
        parcel.writeInt(this.balanceMargin);
        parcel.writeString(this.ecomLiveParams);
        parcel.writeString(this.validScopeText);
        parcel.writeInt(this.type);
        parcel.writeInt(this.couponShorten);
    }

    public QponInfo() {
    }

    public final int getBalanceMargin() {
        return this.balanceMargin;
    }

    public final int getCouponShorten() {
        return this.couponShorten;
    }

    public final String getCouponToken() {
        return this.couponToken;
    }

    public final String getEcomLiveParams() {
        return this.ecomLiveParams;
    }

    public final int getExchangeValue() {
        return this.exchangeValue;
    }

    public final int getExpireTime() {
        return this.expireTime;
    }

    public final String getExpireTimeStr() {
        return this.expireTimeStr;
    }

    public final int getQponAction() {
        return this.qponAction;
    }

    public final int getQponThreshold() {
        return this.qponThreshold;
    }

    public final int getQponType() {
        return this.qponType;
    }

    public final int getQponeValue() {
        return this.qponeValue;
    }

    public final String getScene() {
        return this.scene;
    }

    public final int getType() {
        return this.type;
    }

    public final String getValidScopeText() {
        return this.validScopeText;
    }

    public final void setBalanceMargin(int i) {
        this.balanceMargin = i;
    }

    public final void setCouponShorten(int i) {
        this.couponShorten = i;
    }

    public final void setCouponToken(String str) {
        this.couponToken = str;
    }

    public final void setEcomLiveParams(String str) {
        this.ecomLiveParams = str;
    }

    public final void setExchangeValue(int i) {
        this.exchangeValue = i;
    }

    public final void setExpireTime(int i) {
        this.expireTime = i;
    }

    public final void setExpireTimeStr(String str) {
        this.expireTimeStr = str;
    }

    public final void setQponAction(int i) {
        this.qponAction = i;
    }

    public final void setQponThreshold(int i) {
        this.qponThreshold = i;
    }

    public final void setQponType(int i) {
        this.qponType = i;
    }

    public final void setQponeValue(int i) {
        this.qponeValue = i;
    }

    public final void setScene(String str) {
        this.scene = str;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final void setValidScopeText(String str) {
        this.validScopeText = str;
    }

    public QponInfo(Parcel parcel) {
        this.couponToken = parcel.readString();
        this.exchangeValue = parcel.readInt();
        this.expireTime = parcel.readInt();
        this.expireTimeStr = parcel.readString();
        this.qponAction = parcel.readInt();
        this.qponThreshold = parcel.readInt();
        this.qponType = parcel.readInt();
        this.qponeValue = parcel.readInt();
        this.scene = parcel.readString();
        this.balanceMargin = parcel.readInt();
        this.ecomLiveParams = parcel.readString();
        this.validScopeText = parcel.readString();
        this.type = parcel.readInt();
        this.couponShorten = parcel.readInt();
    }
}
