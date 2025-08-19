package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.effect.CouponInfo;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class SummerCharge implements Serializable, Parcelable {
    public static final Parcelable.Creator<SummerCharge> CREATOR = new C445510HSg(SummerCharge.class);

    @SerializedName("charge_card_info")
    public final SummerChargeCardInfo chargeCardInfo;

    @SerializedName("coupon_info")
    public final CouponInfo couponInfo;

    @SerializedName("long_press_info")
    public final LongClickInfo longClickInfo;

    @SerializedName("preload_resources")
    public final PreloadResources preloadResources;

    @SerializedName("transition_info")
    public final TransferInfo transferInfo;

    public final SummerCharge copy(LongClickInfo longClickInfo, TransferInfo transferInfo, SummerChargeCardInfo summerChargeCardInfo, CouponInfo couponInfo, PreloadResources preloadResources) {
        return new SummerCharge(longClickInfo, transferInfo, summerChargeCardInfo, couponInfo, preloadResources);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SummerCharge)) {
            return false;
        }
        SummerCharge summerCharge = (SummerCharge) obj;
        return Intrinsics.areEqual(this.longClickInfo, summerCharge.longClickInfo) && Intrinsics.areEqual(this.transferInfo, summerCharge.transferInfo) && Intrinsics.areEqual(this.chargeCardInfo, summerCharge.chargeCardInfo) && Intrinsics.areEqual(this.couponInfo, summerCharge.couponInfo) && Intrinsics.areEqual(this.preloadResources, summerCharge.preloadResources);
    }

    public int hashCode() {
        LongClickInfo longClickInfo = this.longClickInfo;
        int iHashCode = (longClickInfo == null ? 0 : longClickInfo.hashCode()) * 31;
        TransferInfo transferInfo = this.transferInfo;
        int iHashCode2 = (iHashCode + (transferInfo == null ? 0 : transferInfo.hashCode())) * 31;
        SummerChargeCardInfo summerChargeCardInfo = this.chargeCardInfo;
        int iHashCode3 = (iHashCode2 + (summerChargeCardInfo == null ? 0 : summerChargeCardInfo.hashCode())) * 31;
        CouponInfo couponInfo = this.couponInfo;
        int iHashCode4 = (iHashCode3 + (couponInfo == null ? 0 : couponInfo.hashCode())) * 31;
        PreloadResources preloadResources = this.preloadResources;
        return iHashCode4 + (preloadResources != null ? preloadResources.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SummerCharge(longClickInfo=");
        sb.append(this.longClickInfo);
        sb.append(", transferInfo=");
        sb.append(this.transferInfo);
        sb.append(", chargeCardInfo=");
        sb.append(this.chargeCardInfo);
        sb.append(", couponInfo=");
        sb.append(this.couponInfo);
        sb.append(", preloadResources=");
        sb.append(this.preloadResources);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.longClickInfo, i);
        parcel.writeParcelable(this.transferInfo, i);
        parcel.writeParcelable(this.chargeCardInfo, i);
        parcel.writeParcelable(this.couponInfo, i);
        parcel.writeParcelable(this.preloadResources, i);
    }

    public final SummerChargeCardInfo getChargeCardInfo() {
        return this.chargeCardInfo;
    }

    public final CouponInfo getCouponInfo() {
        return this.couponInfo;
    }

    public final LongClickInfo getLongClickInfo() {
        return this.longClickInfo;
    }

    public final PreloadResources getPreloadResources() {
        return this.preloadResources;
    }

    public final TransferInfo getTransferInfo() {
        return this.transferInfo;
    }

    public SummerCharge() {
        this(null, null, null, null, null);
    }

    public SummerCharge(Parcel parcel) {
        this(null, null, null, null, null);
        this.longClickInfo = (LongClickInfo) parcel.readParcelable(LongClickInfo.class.getClassLoader());
        this.transferInfo = (TransferInfo) parcel.readParcelable(TransferInfo.class.getClassLoader());
        this.chargeCardInfo = (SummerChargeCardInfo) parcel.readParcelable(SummerChargeCardInfo.class.getClassLoader());
        this.couponInfo = (CouponInfo) parcel.readParcelable(CouponInfo.class.getClassLoader());
        this.preloadResources = (PreloadResources) parcel.readParcelable(PreloadResources.class.getClassLoader());
    }

    public SummerCharge(LongClickInfo longClickInfo, TransferInfo transferInfo, SummerChargeCardInfo summerChargeCardInfo, CouponInfo couponInfo, PreloadResources preloadResources) {
        this.longClickInfo = longClickInfo;
        this.transferInfo = transferInfo;
        this.chargeCardInfo = summerChargeCardInfo;
        this.couponInfo = couponInfo;
        this.preloadResources = preloadResources;
    }
}
