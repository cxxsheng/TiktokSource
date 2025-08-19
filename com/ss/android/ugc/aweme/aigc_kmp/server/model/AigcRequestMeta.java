package com.ss.android.ugc.aweme.aigc_kmp.server.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcRequestMeta;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AigcRequestMeta implements Parcelable, Serializable {
    public static final Parcelable.Creator<AigcRequestMeta> CREATOR = new Parcelable.Creator<AigcRequestMeta>() { // from class: X.0GFH
        @Override // android.os.Parcelable.Creator
        public final AigcRequestMeta[] newArray(int i) {
            return new AigcRequestMeta[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AigcRequestMeta createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AigcRequestMeta(parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("aigc_business_param")
    public final String aigcBusinessParam;

    @SerializedName("aigc_performance_param")
    public final String aigcPerformanceParam;

    public final AigcRequestMeta copy(String str, String str2) {
        return new AigcRequestMeta(str, str2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AigcRequestMeta)) {
            return false;
        }
        AigcRequestMeta aigcRequestMeta = (AigcRequestMeta) obj;
        return Intrinsics.areEqual(this.aigcBusinessParam, aigcRequestMeta.aigcBusinessParam) && Intrinsics.areEqual(this.aigcPerformanceParam, aigcRequestMeta.aigcPerformanceParam);
    }

    public int hashCode() {
        String str = this.aigcBusinessParam;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.aigcPerformanceParam;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AigcRequestMeta(aigcBusinessParam=");
        sb.append(this.aigcBusinessParam);
        sb.append(", aigcPerformanceParam=");
        sb.append(this.aigcPerformanceParam);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.aigcBusinessParam);
        dest.writeString(this.aigcPerformanceParam);
    }

    public final String getAigcBusinessParam() {
        return this.aigcBusinessParam;
    }

    public final String getAigcBusinessParamImpl() {
        return this.aigcBusinessParam;
    }

    public final String getAigcPerformanceParam() {
        return this.aigcPerformanceParam;
    }

    public final String getAigcPerformanceParamImpl() {
        return this.aigcPerformanceParam;
    }

    public AigcRequestMeta() {
        this(null, null);
    }

    public AigcRequestMeta(String str, String str2) {
        this.aigcBusinessParam = str;
        this.aigcPerformanceParam = str2;
    }
}
