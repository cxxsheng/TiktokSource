package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class GrouponAtmosphereExpression implements Serializable, Parcelable {
    public static final Parcelable.Creator<GrouponAtmosphereExpression> CREATOR = new C445510HSg(GrouponAtmosphereExpression.class);
    public final SingleProductExpression single_product_expression;

    public final GrouponAtmosphereExpression copy(SingleProductExpression singleProductExpression) {
        return new GrouponAtmosphereExpression(singleProductExpression);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof GrouponAtmosphereExpression) && Intrinsics.areEqual(this.single_product_expression, ((GrouponAtmosphereExpression) obj).single_product_expression);
    }

    public int hashCode() {
        SingleProductExpression singleProductExpression = this.single_product_expression;
        if (singleProductExpression == null) {
            return 0;
        }
        return singleProductExpression.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GrouponAtmosphereExpression(single_product_expression=");
        sb.append(this.single_product_expression);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.single_product_expression, i);
    }

    public final SingleProductExpression getSingle_product_expression() {
        return this.single_product_expression;
    }

    public GrouponAtmosphereExpression() {
        this((SingleProductExpression) null);
    }

    public GrouponAtmosphereExpression(SingleProductExpression singleProductExpression) {
        this.single_product_expression = singleProductExpression;
    }

    public GrouponAtmosphereExpression(Parcel parcel) {
        this((SingleProductExpression) null);
        this.single_product_expression = (SingleProductExpression) parcel.readParcelable(SingleProductExpression.class.getClassLoader());
    }
}
