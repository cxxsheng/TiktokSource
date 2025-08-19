package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PriceDiffExpression implements Serializable, Parcelable {
    public static final Parcelable.Creator<PriceDiffExpression> CREATOR = new C445510HSg(PriceDiffExpression.class);
    public final SavedAmountExpression saved_amount_expression;

    public final PriceDiffExpression copy(SavedAmountExpression savedAmountExpression) {
        return new PriceDiffExpression(savedAmountExpression);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PriceDiffExpression) && Intrinsics.areEqual(this.saved_amount_expression, ((PriceDiffExpression) obj).saved_amount_expression);
    }

    public int hashCode() {
        SavedAmountExpression savedAmountExpression = this.saved_amount_expression;
        if (savedAmountExpression == null) {
            return 0;
        }
        return savedAmountExpression.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PriceDiffExpression(saved_amount_expression=");
        sb.append(this.saved_amount_expression);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.saved_amount_expression, i);
    }

    public final SavedAmountExpression getSaved_amount_expression() {
        return this.saved_amount_expression;
    }

    public PriceDiffExpression() {
        this((SavedAmountExpression) null);
    }

    public PriceDiffExpression(SavedAmountExpression savedAmountExpression) {
        this.saved_amount_expression = savedAmountExpression;
    }

    public PriceDiffExpression(Parcel parcel) {
        this((SavedAmountExpression) null);
        this.saved_amount_expression = (SavedAmountExpression) parcel.readParcelable(SavedAmountExpression.class.getClassLoader());
    }
}
