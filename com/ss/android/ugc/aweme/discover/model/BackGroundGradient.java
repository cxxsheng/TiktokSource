package com.ss.android.ugc.aweme.discover.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class BackGroundGradient implements Serializable, Parcelable {
    public static final Parcelable.Creator<BackGroundGradient> CREATOR = new C445510HSg(BackGroundGradient.class);

    @SerializedName("center_color")
    public final String centerColor;

    @SerializedName("end_color")
    public final String endColor;

    @SerializedName("start_color")
    public final String startColor;

    public final BackGroundGradient copy(String str, String str2, String str3) {
        return new BackGroundGradient(str, str2, str3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BackGroundGradient)) {
            return false;
        }
        BackGroundGradient backGroundGradient = (BackGroundGradient) obj;
        return Intrinsics.areEqual(this.startColor, backGroundGradient.startColor) && Intrinsics.areEqual(this.centerColor, backGroundGradient.centerColor) && Intrinsics.areEqual(this.endColor, backGroundGradient.endColor);
    }

    public int hashCode() {
        String str = this.startColor;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.centerColor;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.endColor;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BackGroundGradient(startColor=");
        sb.append(this.startColor);
        sb.append(", centerColor=");
        sb.append(this.centerColor);
        sb.append(", endColor=");
        sb.append(this.endColor);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.startColor);
        parcel.writeString(this.centerColor);
        parcel.writeString(this.endColor);
    }

    public final String getCenterColor() {
        return this.centerColor;
    }

    public final String getEndColor() {
        return this.endColor;
    }

    public final String getStartColor() {
        return this.startColor;
    }

    public BackGroundGradient() {
        this(null, null, null);
    }

    public BackGroundGradient(Parcel parcel) {
        this(null, null, null);
        this.startColor = parcel.readString();
        this.centerColor = parcel.readString();
        this.endColor = parcel.readString();
    }

    public BackGroundGradient(String str, String str2, String str3) {
        this.startColor = str;
        this.centerColor = str2;
        this.endColor = str3;
    }
}
