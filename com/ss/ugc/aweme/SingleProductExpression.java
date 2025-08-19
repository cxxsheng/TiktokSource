package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SingleProductExpression implements Serializable, Parcelable {
    public static final Parcelable.Creator<SingleProductExpression> CREATOR = new C445510HSg(SingleProductExpression.class);
    public final MarketingExpression marketing_expression;
    public final PriceCalculationExpression price_calculation_expression;

    public final SingleProductExpression copy(MarketingExpression marketingExpression, PriceCalculationExpression priceCalculationExpression) {
        return new SingleProductExpression(marketingExpression, priceCalculationExpression);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SingleProductExpression)) {
            return false;
        }
        SingleProductExpression singleProductExpression = (SingleProductExpression) obj;
        return Intrinsics.areEqual(this.marketing_expression, singleProductExpression.marketing_expression) && Intrinsics.areEqual(this.price_calculation_expression, singleProductExpression.price_calculation_expression);
    }

    public int hashCode() {
        MarketingExpression marketingExpression = this.marketing_expression;
        int iHashCode = (marketingExpression == null ? 0 : marketingExpression.hashCode()) * 31;
        PriceCalculationExpression priceCalculationExpression = this.price_calculation_expression;
        return iHashCode + (priceCalculationExpression != null ? priceCalculationExpression.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SingleProductExpression(marketing_expression=");
        sb.append(this.marketing_expression);
        sb.append(", price_calculation_expression=");
        sb.append(this.price_calculation_expression);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.marketing_expression, i);
        parcel.writeParcelable(this.price_calculation_expression, i);
    }

    public final MarketingExpression getMarketing_expression() {
        return this.marketing_expression;
    }

    public final PriceCalculationExpression getPrice_calculation_expression() {
        return this.price_calculation_expression;
    }

    public SingleProductExpression() {
        this(null, null);
    }

    public SingleProductExpression(Parcel parcel) {
        this(null, null);
        this.marketing_expression = (MarketingExpression) parcel.readParcelable(MarketingExpression.class.getClassLoader());
        this.price_calculation_expression = (PriceCalculationExpression) parcel.readParcelable(PriceCalculationExpression.class.getClassLoader());
    }

    public SingleProductExpression(MarketingExpression marketingExpression, PriceCalculationExpression priceCalculationExpression) {
        this.marketing_expression = marketingExpression;
        this.price_calculation_expression = priceCalculationExpression;
    }
}
