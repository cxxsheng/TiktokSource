package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SavedAmountExpression implements Serializable, Parcelable {
    public static final Parcelable.Creator<SavedAmountExpression> CREATOR = new C445510HSg(SavedAmountExpression.class);
    public final Integer amount;
    public final String currency_sign;
    public final String prefix;

    public final SavedAmountExpression copy(Integer num, String str, String str2) {
        return new SavedAmountExpression(num, str, str2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SavedAmountExpression)) {
            return false;
        }
        SavedAmountExpression savedAmountExpression = (SavedAmountExpression) obj;
        return Intrinsics.areEqual(this.amount, savedAmountExpression.amount) && Intrinsics.areEqual(this.currency_sign, savedAmountExpression.currency_sign) && Intrinsics.areEqual(this.prefix, savedAmountExpression.prefix);
    }

    public int hashCode() {
        Integer num = this.amount;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.currency_sign;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.prefix;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SavedAmountExpression(amount=");
        sb.append(this.amount);
        sb.append(", currency_sign=");
        sb.append(this.currency_sign);
        sb.append(", prefix=");
        sb.append(this.prefix);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.amount == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.amount.intValue());
        }
        parcel.writeString(this.currency_sign);
        parcel.writeString(this.prefix);
    }

    public final Integer getAmount() {
        return this.amount;
    }

    public final String getCurrency_sign() {
        return this.currency_sign;
    }

    public final String getPrefix() {
        return this.prefix;
    }

    public SavedAmountExpression() {
        this(null, null, null);
    }

    public SavedAmountExpression(Parcel parcel) {
        Integer numValueOf;
        this(null, null, null);
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.amount = numValueOf;
        this.currency_sign = parcel.readString();
        this.prefix = parcel.readString();
    }

    public SavedAmountExpression(Integer num, String str, String str2) {
        this.amount = num;
        this.currency_sign = str;
        this.prefix = str2;
    }
}
