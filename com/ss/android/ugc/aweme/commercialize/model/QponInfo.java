package com.ss.android.ugc.aweme.commercialize.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class QponInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<QponInfo> CREATOR = new C445510HSg(QponInfo.class);

    @SerializedName("event_params")
    public final Map<String, Object> eventParams;

    @SerializedName("product_id")
    public final String productId;

    @SerializedName("qcpx_coupon_info")
    public final QcpxCouponInfo qcpxCouponInfo;

    @SerializedName("qpon_action")
    public final int qponAction;

    public QponInfo(Parcel parcel) {
        this.productId = parcel.readString();
        this.qponAction = parcel.readInt();
        this.qcpxCouponInfo = (QcpxCouponInfo) parcel.readParcelable(QcpxCouponInfo.class.getClassLoader());
        this.eventParams = parcel.readHashMap(QponInfo.class.getClassLoader());
    }

    public final QponInfo copy(String productId, int i, QcpxCouponInfo qcpxCouponInfo, Map<String, ? extends Object> eventParams) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(eventParams, "eventParams");
        return new QponInfo(productId, i, qcpxCouponInfo, eventParams);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QponInfo)) {
            return false;
        }
        QponInfo qponInfo = (QponInfo) obj;
        return Intrinsics.areEqual(this.productId, qponInfo.productId) && this.qponAction == qponInfo.qponAction && Intrinsics.areEqual(this.qcpxCouponInfo, qponInfo.qcpxCouponInfo) && Intrinsics.areEqual(this.eventParams, qponInfo.eventParams);
    }

    public int hashCode() {
        int iHashCode = ((this.productId.hashCode() * 31) + this.qponAction) * 31;
        QcpxCouponInfo qcpxCouponInfo = this.qcpxCouponInfo;
        return ((iHashCode + (qcpxCouponInfo == null ? 0 : qcpxCouponInfo.hashCode())) * 31) + this.eventParams.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QponInfo(productId=");
        sb.append(this.productId);
        sb.append(", qponAction=");
        sb.append(this.qponAction);
        sb.append(", qcpxCouponInfo=");
        sb.append(this.qcpxCouponInfo);
        sb.append(", eventParams=");
        sb.append(this.eventParams);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.productId);
        parcel.writeInt(this.qponAction);
        parcel.writeParcelable(this.qcpxCouponInfo, i);
        parcel.writeMap(this.eventParams);
    }

    public final Map<String, Object> getEventParams() {
        return this.eventParams;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final QcpxCouponInfo getQcpxCouponInfo() {
        return this.qcpxCouponInfo;
    }

    public final int getQponAction() {
        return this.qponAction;
    }

    public QponInfo(String productId, int i, QcpxCouponInfo qcpxCouponInfo, Map<String, ? extends Object> eventParams) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(eventParams, "eventParams");
        this.productId = productId;
        this.qponAction = i;
        this.qcpxCouponInfo = qcpxCouponInfo;
        this.eventParams = eventParams;
    }
}
