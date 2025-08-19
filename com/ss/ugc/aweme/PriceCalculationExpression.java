package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PriceCalculationExpression implements Serializable, Parcelable {
    public static final Parcelable.Creator<PriceCalculationExpression> CREATOR = new C445510HSg(PriceCalculationExpression.class);
    public final PriceDiffExpression price_diff_expression;
    public final PriceExpression price_expression;

    public final PriceCalculationExpression copy(PriceDiffExpression priceDiffExpression, PriceExpression priceExpression) {
        return new PriceCalculationExpression(priceDiffExpression, priceExpression);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PriceCalculationExpression)) {
            return false;
        }
        PriceCalculationExpression priceCalculationExpression = (PriceCalculationExpression) obj;
        return Intrinsics.areEqual(this.price_diff_expression, priceCalculationExpression.price_diff_expression) && Intrinsics.areEqual(this.price_expression, priceCalculationExpression.price_expression);
    }

    public int hashCode() {
        PriceDiffExpression priceDiffExpression = this.price_diff_expression;
        int iHashCode = (priceDiffExpression == null ? 0 : priceDiffExpression.hashCode()) * 31;
        PriceExpression priceExpression = this.price_expression;
        return iHashCode + (priceExpression != null ? priceExpression.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PriceCalculationExpression(price_diff_expression=");
        sb.append(this.price_diff_expression);
        sb.append(", price_expression=");
        sb.append(this.price_expression);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.price_diff_expression, i);
        parcel.writeParcelable(this.price_expression, i);
    }

    public final PriceDiffExpression getPrice_diff_expression() {
        return this.price_diff_expression;
    }

    public final PriceExpression getPrice_expression() {
        return this.price_expression;
    }

    public PriceCalculationExpression() {
        this(null, null);
    }

    public PriceCalculationExpression(Parcel parcel) {
        this(null, null);
        this.price_diff_expression = (PriceDiffExpression) parcel.readParcelable(PriceDiffExpression.class.getClassLoader());
        this.price_expression = (PriceExpression) parcel.readParcelable(PriceExpression.class.getClassLoader());
    }

    public PriceCalculationExpression(PriceDiffExpression priceDiffExpression, PriceExpression priceExpression) {
        this.price_diff_expression = priceDiffExpression;
        this.price_expression = priceExpression;
    }
}
