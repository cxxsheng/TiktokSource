package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PriceExpression implements Serializable, Parcelable {
    public static final Parcelable.Creator<PriceExpression> CREATOR = new C445510HSg(PriceExpression.class);
    public final String currency_sign;
    public final Integer final_price;
    public final String final_price_postfix;
    public final SecondPrice second_price;

    public final PriceExpression copy(String str, Integer num, SecondPrice secondPrice, String str2) {
        return new PriceExpression(str, num, secondPrice, str2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PriceExpression)) {
            return false;
        }
        PriceExpression priceExpression = (PriceExpression) obj;
        return Intrinsics.areEqual(this.currency_sign, priceExpression.currency_sign) && Intrinsics.areEqual(this.final_price, priceExpression.final_price) && Intrinsics.areEqual(this.second_price, priceExpression.second_price) && Intrinsics.areEqual(this.final_price_postfix, priceExpression.final_price_postfix);
    }

    public int hashCode() {
        String str = this.currency_sign;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.final_price;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        SecondPrice secondPrice = this.second_price;
        int iHashCode3 = (iHashCode2 + (secondPrice == null ? 0 : secondPrice.hashCode())) * 31;
        String str2 = this.final_price_postfix;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PriceExpression(currency_sign=");
        sb.append(this.currency_sign);
        sb.append(", final_price=");
        sb.append(this.final_price);
        sb.append(", second_price=");
        sb.append(this.second_price);
        sb.append(", final_price_postfix=");
        sb.append(this.final_price_postfix);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.currency_sign);
        if (this.final_price == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.final_price.intValue());
        }
        parcel.writeParcelable(this.second_price, i);
        parcel.writeString(this.final_price_postfix);
    }

    public final String getCurrency_sign() {
        return this.currency_sign;
    }

    public final Integer getFinal_price() {
        return this.final_price;
    }

    public final String getFinal_price_postfix() {
        return this.final_price_postfix;
    }

    public final SecondPrice getSecond_price() {
        return this.second_price;
    }

    public PriceExpression() {
        this(null, null, null, null);
    }

    public PriceExpression(Parcel parcel) {
        Integer numValueOf;
        this(null, null, null, null);
        this.currency_sign = parcel.readString();
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.final_price = numValueOf;
        this.second_price = (SecondPrice) parcel.readParcelable(SecondPrice.class.getClassLoader());
        this.final_price_postfix = parcel.readString();
    }

    public PriceExpression(String str, Integer num, SecondPrice secondPrice, String str2) {
        this.currency_sign = str;
        this.final_price = num;
        this.second_price = secondPrice;
        this.final_price_postfix = str2;
    }
}
