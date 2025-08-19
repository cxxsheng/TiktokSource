package com.ss.android.ugc.aweme.commercialize.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class QcpxCouponInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<QcpxCouponInfo> CREATOR = new C445510HSg(QcpxCouponInfo.class);

    @SerializedName("AdID")
    public final long adId;

    @SerializedName("AppID")
    public final int appId;

    @SerializedName("ApplyTime")
    public final int applyTime;

    @SerializedName("Cid")
    public final long cid;

    @SerializedName("CouponID")
    public final String couponId;

    @SerializedName("CouponMetaID")
    public final String couponMetaId;

    @SerializedName("CouponMetaName")
    public final String couponMetaName;

    @SerializedName("CouponMetaType")
    public final String couponMetaType;

    @SerializedName("CouponType")
    public final String couponType;

    @SerializedName("ExpireTime")
    public final int expireTime;

    @SerializedName("ExpireTimeStr")
    public final String expireTimeStr;

    @SerializedName("Extra")
    public final String extra;

    @SerializedName("LifeUGCouponTag")
    public final boolean lifeUGCouponTag;

    @SerializedName("OrderID")
    public final int orderId;

    @SerializedName("OrderStatus")
    public final String orderStatus;

    @SerializedName("OrderTime")
    public final int orderTime;

    @SerializedName("QponThreshold")
    public final int qponThreshold;

    @SerializedName("QponValue")
    public final int qponValue;

    @SerializedName("ReceiveNumber")
    public final int receiveNumber;

    @SerializedName("ReceiveUserList")
    public final List<ReceiveUser> receiveUserList;

    @SerializedName("ReqID")
    public final String reqId;

    @SerializedName("RoomID")
    public final int roomId;

    @SerializedName("Scene")
    public final String scene;

    @SerializedName("Token")
    public final String token;

    @SerializedName("UserId")
    public final long userId;

    public final Object[] LIZ() {
        return new Object[]{this.scene, Long.valueOf(this.userId), Integer.valueOf(this.applyTime), this.couponId, this.couponMetaId, this.couponMetaType, this.couponType, Integer.valueOf(this.appId), this.reqId, this.token, Long.valueOf(this.cid), Long.valueOf(this.adId), Integer.valueOf(this.roomId), Integer.valueOf(this.qponValue), Integer.valueOf(this.qponThreshold), Integer.valueOf(this.orderId), this.orderStatus, Integer.valueOf(this.orderTime), this.extra, this.couponMetaName, Boolean.valueOf(this.lifeUGCouponTag), Integer.valueOf(this.expireTime), this.expireTimeStr, Integer.valueOf(this.receiveNumber), this.receiveUserList};
    }

    public final QcpxCouponInfo copy(String scene, long j, int i, String couponId, String couponMetaId, String couponMetaType, String couponType, int i2, String reqId, String token, long j2, long j3, int i3, int i4, int i5, int i6, String orderStatus, int i7, String extra, String couponMetaName, boolean z, int i8, String expireTimeStr, int i9, List<ReceiveUser> receiveUserList) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(couponId, "couponId");
        Intrinsics.checkNotNullParameter(couponMetaId, "couponMetaId");
        Intrinsics.checkNotNullParameter(couponMetaType, "couponMetaType");
        Intrinsics.checkNotNullParameter(couponType, "couponType");
        Intrinsics.checkNotNullParameter(reqId, "reqId");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(orderStatus, "orderStatus");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(couponMetaName, "couponMetaName");
        Intrinsics.checkNotNullParameter(expireTimeStr, "expireTimeStr");
        Intrinsics.checkNotNullParameter(receiveUserList, "receiveUserList");
        return new QcpxCouponInfo(scene, j, i, couponId, couponMetaId, couponMetaType, couponType, i2, reqId, token, j2, j3, i3, i4, i5, i6, orderStatus, i7, extra, couponMetaName, z, i8, expireTimeStr, i9, receiveUserList);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof QcpxCouponInfo) {
            return CheckNpe.checkEqual(((QcpxCouponInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("QcpxCouponInfo:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.scene);
        parcel.writeLong(this.userId);
        parcel.writeInt(this.applyTime);
        parcel.writeString(this.couponId);
        parcel.writeString(this.couponMetaId);
        parcel.writeString(this.couponMetaType);
        parcel.writeString(this.couponType);
        parcel.writeInt(this.appId);
        parcel.writeString(this.reqId);
        parcel.writeString(this.token);
        parcel.writeLong(this.cid);
        parcel.writeLong(this.adId);
        parcel.writeInt(this.roomId);
        parcel.writeInt(this.qponValue);
        parcel.writeInt(this.qponThreshold);
        parcel.writeInt(this.orderId);
        parcel.writeString(this.orderStatus);
        parcel.writeInt(this.orderTime);
        parcel.writeString(this.extra);
        parcel.writeString(this.couponMetaName);
        parcel.writeByte(this.lifeUGCouponTag ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.expireTime);
        parcel.writeString(this.expireTimeStr);
        parcel.writeInt(this.receiveNumber);
        parcel.writeTypedList(this.receiveUserList);
    }

    public final long getAdId() {
        return this.adId;
    }

    public final int getAppId() {
        return this.appId;
    }

    public final int getApplyTime() {
        return this.applyTime;
    }

    public final long getCid() {
        return this.cid;
    }

    public final String getCouponId() {
        return this.couponId;
    }

    public final String getCouponMetaId() {
        return this.couponMetaId;
    }

    public final String getCouponMetaName() {
        return this.couponMetaName;
    }

    public final String getCouponMetaType() {
        return this.couponMetaType;
    }

    public final String getCouponType() {
        return this.couponType;
    }

    public final int getExpireTime() {
        return this.expireTime;
    }

    public final String getExpireTimeStr() {
        return this.expireTimeStr;
    }

    public final String getExtra() {
        return this.extra;
    }

    public final boolean getLifeUGCouponTag() {
        return this.lifeUGCouponTag;
    }

    public final int getOrderId() {
        return this.orderId;
    }

    public final String getOrderStatus() {
        return this.orderStatus;
    }

    public final int getOrderTime() {
        return this.orderTime;
    }

    public final int getQponThreshold() {
        return this.qponThreshold;
    }

    public final int getQponValue() {
        return this.qponValue;
    }

    public final int getReceiveNumber() {
        return this.receiveNumber;
    }

    public final List<ReceiveUser> getReceiveUserList() {
        return this.receiveUserList;
    }

    public final String getReqId() {
        return this.reqId;
    }

    public final int getRoomId() {
        return this.roomId;
    }

    public final String getScene() {
        return this.scene;
    }

    public final String getToken() {
        return this.token;
    }

    public final long getUserId() {
        return this.userId;
    }

    public QcpxCouponInfo() {
        this("", 0L, 0, "", "", "", "", 0, "", "", 0L, 0L, 0, 0, 0, 0, "", 0, "", "", false, 0, "", 0, CollectionsKt__CollectionsKt.emptyList());
    }

    public QcpxCouponInfo(Parcel parcel) {
        boolean z;
        this("", 0L, 0, "", "", "", "", 0, "", "", 0L, 0L, 0, 0, 0, 0, "", 0, "", "", false, 0, "", 0, CollectionsKt__CollectionsKt.emptyList());
        this.scene = parcel.readString();
        this.userId = parcel.readLong();
        this.applyTime = parcel.readInt();
        this.couponId = parcel.readString();
        this.couponMetaId = parcel.readString();
        this.couponMetaType = parcel.readString();
        this.couponType = parcel.readString();
        this.appId = parcel.readInt();
        this.reqId = parcel.readString();
        this.token = parcel.readString();
        this.cid = parcel.readLong();
        this.adId = parcel.readLong();
        this.roomId = parcel.readInt();
        this.qponValue = parcel.readInt();
        this.qponThreshold = parcel.readInt();
        this.orderId = parcel.readInt();
        this.orderStatus = parcel.readString();
        this.orderTime = parcel.readInt();
        this.extra = parcel.readString();
        this.couponMetaName = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.lifeUGCouponTag = z;
        this.expireTime = parcel.readInt();
        this.expireTimeStr = parcel.readString();
        this.receiveNumber = parcel.readInt();
        this.receiveUserList = parcel.createTypedArrayList(ReceiveUser.CREATOR);
    }

    public QcpxCouponInfo(String scene, long j, int i, String couponId, String couponMetaId, String couponMetaType, String couponType, int i2, String reqId, String token, long j2, long j3, int i3, int i4, int i5, int i6, String orderStatus, int i7, String extra, String couponMetaName, boolean z, int i8, String expireTimeStr, int i9, List<ReceiveUser> receiveUserList) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(couponId, "couponId");
        Intrinsics.checkNotNullParameter(couponMetaId, "couponMetaId");
        Intrinsics.checkNotNullParameter(couponMetaType, "couponMetaType");
        Intrinsics.checkNotNullParameter(couponType, "couponType");
        Intrinsics.checkNotNullParameter(reqId, "reqId");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(orderStatus, "orderStatus");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(couponMetaName, "couponMetaName");
        Intrinsics.checkNotNullParameter(expireTimeStr, "expireTimeStr");
        Intrinsics.checkNotNullParameter(receiveUserList, "receiveUserList");
        this.scene = scene;
        this.userId = j;
        this.applyTime = i;
        this.couponId = couponId;
        this.couponMetaId = couponMetaId;
        this.couponMetaType = couponMetaType;
        this.couponType = couponType;
        this.appId = i2;
        this.reqId = reqId;
        this.token = token;
        this.cid = j2;
        this.adId = j3;
        this.roomId = i3;
        this.qponValue = i4;
        this.qponThreshold = i5;
        this.orderId = i6;
        this.orderStatus = orderStatus;
        this.orderTime = i7;
        this.extra = extra;
        this.couponMetaName = couponMetaName;
        this.lifeUGCouponTag = z;
        this.expireTime = i8;
        this.expireTimeStr = expireTimeStr;
        this.receiveNumber = i9;
        this.receiveUserList = receiveUserList;
    }
}
