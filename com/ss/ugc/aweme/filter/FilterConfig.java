package com.ss.ugc.aweme.filter;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.filter.FilterConfig;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class FilterConfig implements Parcelable, Serializable {
    public static final Parcelable.Creator<FilterConfig> CREATOR = new Parcelable.Creator<FilterConfig>() { // from class: X.0L7s
        @Override // android.os.Parcelable.Creator
        public final FilterConfig[] newArray(int i) {
            return new FilterConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final FilterConfig createFromParcel(Parcel parcel) {
            Float fValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            if (parcel.readInt() == 0) {
                fValueOf = null;
            } else {
                fValueOf = Float.valueOf(parcel.readFloat());
            }
            return new FilterConfig(string, fValueOf);
        }
    };

    @SerializedName("filter_id")
    public String filterId;

    @SerializedName("filter_intensity")
    public Float filterIntensity;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.filterId);
        Float f = this.filterIntensity;
        if (f == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f.floatValue());
        }
    }

    public final String getFilterId() {
        return this.filterId;
    }

    public final Float getFilterIntensity() {
        return this.filterIntensity;
    }

    public FilterConfig() {
        this("", null);
    }

    public final void setFilterIntensity(Float f) {
        this.filterIntensity = f;
    }

    public final void setFilterId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.filterId = str;
    }

    public FilterConfig(String filterId, Float f) {
        Intrinsics.checkNotNullParameter(filterId, "filterId");
        this.filterId = filterId;
        this.filterIntensity = f;
    }
}
