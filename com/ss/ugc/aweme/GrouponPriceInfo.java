package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class GrouponPriceInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<GrouponPriceInfo> CREATOR = new C445510HSg(GrouponPriceInfo.class);
    public GrouponAtmosphereExpression atmosphereExpressionR;

    @SerializedName("atmosphere_expression")
    public final String atmosphereExpressionS;
    public boolean isGet;

    public final GrouponPriceInfo copy(String str) {
        return new GrouponPriceInfo(str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof GrouponPriceInfo) && Intrinsics.areEqual(this.atmosphereExpressionS, ((GrouponPriceInfo) obj).atmosphereExpressionS);
    }

    public int hashCode() {
        String str = this.atmosphereExpressionS;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GrouponPriceInfo(atmosphereExpressionS=");
        sb.append(this.atmosphereExpressionS);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.atmosphereExpressionS);
        parcel.writeParcelable(this.atmosphereExpressionR, i);
        parcel.writeByte(this.isGet ? (byte) 1 : (byte) 0);
    }

    public final GrouponAtmosphereExpression getAtmosphereExpressionR() {
        return this.atmosphereExpressionR;
    }

    public final String getAtmosphereExpressionS() {
        return this.atmosphereExpressionS;
    }

    public final boolean isGet() {
        return this.isGet;
    }

    public GrouponPriceInfo() {
        this((String) null);
    }

    public final void setAtmosphereExpressionR(GrouponAtmosphereExpression grouponAtmosphereExpression) {
        this.atmosphereExpressionR = grouponAtmosphereExpression;
    }

    public final void setGet(boolean z) {
        this.isGet = z;
    }

    public GrouponPriceInfo(String str) {
        this.atmosphereExpressionS = str;
    }

    public GrouponPriceInfo(Parcel parcel) {
        this((String) null);
        this.atmosphereExpressionS = parcel.readString();
        this.atmosphereExpressionR = (GrouponAtmosphereExpression) parcel.readParcelable(GrouponAtmosphereExpression.class.getClassLoader());
        this.isGet = parcel.readByte() != 0;
    }
}
