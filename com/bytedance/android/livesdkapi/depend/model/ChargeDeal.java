package com.bytedance.android.livesdkapi.depend.model;

import X.InterfaceC21248217yn;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.livesdkapi.depend.model.ChargeDeal;
import com.bytedance.android.livesdkapi.depend.model.IChargeDeal;
import com.bytedance.android.livesdkapi.util.KotlinTypeUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class ChargeDeal implements FlexModel.Delegated<IChargeDeal>, IChargeDeal, Parcelable {
    public static final Parcelable.Creator<ChargeDeal> CREATOR = new Parcelable.Creator<ChargeDeal>() { // from class: X.0APK
        @Override // android.os.Parcelable.Creator
        public final ChargeDeal[] newArray(int i) {
            return new ChargeDeal[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ChargeDeal createFromParcel(Parcel parcel) {
            return new ChargeDeal(parcel);
        }
    };
    public final transient FlexModelDelegate<IChargeDeal> delegate;
    public transient boolean mChosen;

    @SerializedName("currency_price")
    public transient List<CurrencyPrice> mCurrencyPrice;

    @SerializedName("describe")
    public String mDescribe;

    @SerializedName("diamond_count")
    public int mDiamondCount;

    @SerializedName("diamond_for_create_order")
    public String mDiamondSignInfo;

    @SerializedName("discount_price")
    public int mDiscountPrice;

    @SerializedName("exchange_price")
    public int mExchangePrice;

    @SerializedName("hide_giving_count")
    public boolean mHideGivingCount;

    @SerializedName("iap_id")
    public String mIapProductId;

    @SerializedName("id")
    public long mId;

    @SerializedName("is_customized_diamond")
    public boolean mIsCustomizedDiamond;

    @SerializedName("price")
    public int mPrice;

    @SerializedName("giving_count")
    public int mRewardDiamondCount;
    public transient int totalDiamond;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class CurrencyPrice extends FlexModelBase<IChargeDeal.ICurrencyPrice> implements IChargeDeal.ICurrencyPrice, Parcelable {
        public static final Parcelable.Creator<CurrencyPrice> CREATOR = new Parcelable.Creator<CurrencyPrice>() { // from class: X.0AOd
            @Override // android.os.Parcelable.Creator
            public final ChargeDeal.CurrencyPrice[] newArray(int i) {
                return new ChargeDeal.CurrencyPrice[i];
            }

            @Override // android.os.Parcelable.Creator
            public final ChargeDeal.CurrencyPrice createFromParcel(Parcel parcel) {
                return new ChargeDeal.CurrencyPrice(parcel);
            }
        };

        @SerializedName("currency")
        public String currency;

        @SerializedName("price")
        public String price;

        @SerializedName("price_show_form")
        public String priceShowForm;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.IChargeDeal.ICurrencyPrice
        public String getCurrency() {
            return this.currency;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.IChargeDeal.ICurrencyPrice
        public String getPrice() {
            return this.price;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.IChargeDeal.ICurrencyPrice
        public String getPriceShowForm() {
            return this.priceShowForm;
        }

        public CurrencyPrice() {
            super(IChargeDeal.ICurrencyPrice.class);
        }

        public CurrencyPrice(Parcel parcel) {
            super(IChargeDeal.ICurrencyPrice.class);
            this.currency = parcel.readString();
            this.price = parcel.readString();
            this.priceShowForm = parcel.readString();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.currency);
            parcel.writeString(this.price);
            parcel.writeString(this.priceShowForm);
        }
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IChargeDeal> getDelegate() {
        return this.delegate;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.IChargeDeal
    public String getDescribe() {
        return this.mDescribe;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.IChargeDeal
    public int getDiamondCount() {
        return this.mDiamondCount;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.IChargeDeal
    public String getDiamondSignInfo() {
        return this.mDiamondSignInfo;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.IChargeDeal
    public int getDiscountPrice() {
        return this.mDiscountPrice;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.IChargeDeal
    public int getExchangePrice() {
        return this.mExchangePrice;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.IChargeDeal
    public boolean getHideGivingCount() {
        return this.mHideGivingCount;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.IChargeDeal
    public String getIapProductId() {
        return this.mIapProductId;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.IChargeDeal
    public long getId() {
        return this.mId;
    }

    public boolean getIsCustomizedDiamond() {
        return this.mIsCustomizedDiamond;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.IChargeDeal
    public int getPrice() {
        return this.mPrice;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.IChargeDeal
    public int getRewardDiamondCount() {
        return this.mRewardDiamondCount;
    }

    public boolean isChosen() {
        return this.mChosen;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.IChargeDeal
    public boolean isCustomizedDiamond() {
        return this.mIsCustomizedDiamond;
    }

    public boolean isHideGivingCount() {
        return this.mHideGivingCount;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.IChargeDeal
    public List<IChargeDeal.ICurrencyPrice> getCurrencyPrice() {
        return KotlinTypeUtilsKt.LIZ(this.mCurrencyPrice);
    }

    public int getRealPrice() {
        int i = this.mDiscountPrice;
        if (i <= 0) {
            return this.mExchangePrice;
        }
        return i;
    }

    public int getTotalDiamond() {
        int i = this.totalDiamond;
        if (i != 0) {
            return i;
        }
        return this.mDiamondCount + this.mRewardDiamondCount;
    }

    public ChargeDeal() {
        this.delegate = new FlexModelDelegate<>(IChargeDeal.class, this);
        this.mDescribe = "";
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChargeDeal{mId=");
        sb.append(this.mId);
        sb.append(", mExchangePrice=");
        sb.append(this.mExchangePrice);
        sb.append(", mPrice=");
        sb.append(this.mPrice);
        sb.append(", mDescribe='");
        sb.append(this.mDescribe);
        sb.append('\'');
        sb.append(", mDiamondCount=");
        sb.append(this.mDiamondCount);
        sb.append(", mRewardDiamondCount=");
        sb.append(this.mRewardDiamondCount);
        sb.append(", mDiscountPrice=");
        sb.append(this.mDiscountPrice);
        sb.append(", mHideGivingCount=");
        sb.append(this.mHideGivingCount);
        sb.append(", mIsCustomizedDiamond=");
        sb.append(this.mIsCustomizedDiamond);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setChosen(boolean z) {
        this.mChosen = z;
    }

    public void setCustomizedDiamond(boolean z) {
        this.mIsCustomizedDiamond = z;
    }

    public void setDescribe(String str) {
        this.mDescribe = str;
    }

    public void setDiamondCount(int i) {
        this.mDiamondCount = i;
    }

    public void setDiscountPrice(int i) {
        this.mDiscountPrice = i;
    }

    public void setExchangePrice(int i) {
        this.mExchangePrice = i;
    }

    public void setId(long j) {
        this.mId = j;
    }

    public void setPrice(int i) {
        this.mPrice = i;
    }

    public void setRewardDiamondCount(int i) {
        this.mRewardDiamondCount = i;
    }

    public void setTotalDiamond(int i) {
        this.totalDiamond = i;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IChargeDeal>> R castTo(Class<R> cls) {
        return (R) this.delegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IChargeDeal>> R castToOrNull(Class<R> cls) {
        return (R) this.delegate.castToOrNull(cls);
    }

    /* loaded from: classes46.dex */
    public static class HsSkuDetail implements Parcelable {
        public static final Parcelable.Creator<HsSkuDetail> CREATOR = new Parcelable.Creator<HsSkuDetail>() { // from class: X.1Dif
            @Override // android.os.Parcelable.Creator
            public final ChargeDeal.HsSkuDetail[] newArray(int i) {
                return new ChargeDeal.HsSkuDetail[i];
            }

            @Override // android.os.Parcelable.Creator
            public final ChargeDeal.HsSkuDetail createFromParcel(Parcel parcel) {
                return new ChargeDeal.HsSkuDetail(parcel);
            }
        };
        public final String a;
        public final String b;
        public final String c;
        public final String d;
        public final String e;
        public final String f;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public HsSkuDetail(Parcel parcel) {
            this.a = parcel.readString();
            this.b = parcel.readString();
            this.c = parcel.readString();
            this.d = parcel.readString();
            this.e = parcel.readString();
            this.f = parcel.readString();
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.a);
            parcel.writeString(this.b);
            parcel.writeString(this.c);
            parcel.writeString(this.d);
            parcel.writeString(this.e);
            parcel.writeString(this.f);
        }
    }

    public ChargeDeal(Parcel parcel) {
        boolean z;
        this.delegate = new FlexModelDelegate<>(IChargeDeal.class, this);
        this.mDescribe = "";
        this.mId = parcel.readLong();
        this.mExchangePrice = parcel.readInt();
        this.mPrice = parcel.readInt();
        this.mDiscountPrice = parcel.readInt();
        this.mDescribe = parcel.readString();
        this.mDiamondCount = parcel.readInt();
        this.mRewardDiamondCount = parcel.readInt();
        this.mCurrencyPrice = parcel.createTypedArrayList(CurrencyPrice.CREATOR);
        this.totalDiamond = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.mChosen = z;
        this.mHideGivingCount = parcel.readByte() != 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.mId);
        parcel.writeInt(this.mExchangePrice);
        parcel.writeInt(this.mPrice);
        parcel.writeInt(this.mDiscountPrice);
        parcel.writeString(this.mDescribe);
        parcel.writeInt(this.mDiamondCount);
        parcel.writeInt(this.mRewardDiamondCount);
        parcel.writeTypedList(this.mCurrencyPrice);
        parcel.writeInt(this.totalDiamond);
        parcel.writeByte(this.mChosen ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mHideGivingCount ? (byte) 1 : (byte) 0);
    }
}
