package com.ss.android.ugc.aweme.miniluna.idl.base;

import X.C19815512Yc;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniluna.idl.base.DigitalAssetInfo;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class DigitalAssetInfo implements Parcelable {

    @SerializedName("amount")
    public Long amount;

    @SerializedName("count_purchased")
    public Integer countPurchased;

    @SerializedName("online_date")
    public Long onlineDate;

    @SerializedName("payment_item_id")
    public String paymentItemId;

    @SerializedName("payment_item_type")
    public Integer paymentItemType;

    @SerializedName("purchase_cnt_limit")
    public Integer purchaseCntLimit;

    @SerializedName("sale_period")
    public Integer salePeriod;
    public static final C19815512Yc Companion = new Object() { // from class: X.12Yc
    };
    public static final Parcelable.Creator<DigitalAssetInfo> CREATOR = new Parcelable.Creator<DigitalAssetInfo>() { // from class: X.12Yb
        @Override // android.os.Parcelable.Creator
        public final DigitalAssetInfo[] newArray(int i) {
            return new DigitalAssetInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final DigitalAssetInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new DigitalAssetInfo();
        }
    };

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final Long getAmount() {
        return this.amount;
    }

    public final Integer getCountPurchased() {
        return this.countPurchased;
    }

    public final Long getOnlineDate() {
        return this.onlineDate;
    }

    public final String getPaymentItemId() {
        return this.paymentItemId;
    }

    public final Integer getPaymentItemType() {
        return this.paymentItemType;
    }

    public final Integer getPurchaseCntLimit() {
        return this.purchaseCntLimit;
    }

    public final Integer getSalePeriod() {
        return this.salePeriod;
    }

    public final String getFormatAmountString() {
        try {
            if (this.amount == null) {
                return "0.00";
            }
            String str = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(r0.longValue() / 1000000.0f)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min4.idl3.ba.dig10", "gforamstr", "java/lang/Exception", ProfileManager.VERSION);
            return "0.00";
        }
    }

    public final void setAmount(Long l) {
        this.amount = l;
    }

    public final void setCountPurchased(Integer num) {
        this.countPurchased = num;
    }

    public final void setOnlineDate(Long l) {
        this.onlineDate = l;
    }

    public final void setPaymentItemId(String str) {
        this.paymentItemId = str;
    }

    public final void setPaymentItemType(Integer num) {
        this.paymentItemType = num;
    }

    public final void setPurchaseCntLimit(Integer num) {
        this.purchaseCntLimit = num;
    }

    public final void setSalePeriod(Integer num) {
        this.salePeriod = num;
    }
}
