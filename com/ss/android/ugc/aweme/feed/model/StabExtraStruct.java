package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class StabExtraStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<StabExtraStruct> CREATOR = new C445510HSg(StabExtraStruct.class);

    @SerializedName("NilInfoContext")
    public NilInfoContextStruct nilInfoContext;

    @SerializedName("traffic_identification")
    public String trafficIdentification;

    public final StabExtraStruct copy(String str, NilInfoContextStruct nilInfoContextStruct) {
        return new StabExtraStruct(str, nilInfoContextStruct);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StabExtraStruct)) {
            return false;
        }
        StabExtraStruct stabExtraStruct = (StabExtraStruct) obj;
        return Intrinsics.areEqual(this.trafficIdentification, stabExtraStruct.trafficIdentification) && Intrinsics.areEqual(this.nilInfoContext, stabExtraStruct.nilInfoContext);
    }

    public int hashCode() {
        String str = this.trafficIdentification;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        NilInfoContextStruct nilInfoContextStruct = this.nilInfoContext;
        return iHashCode + (nilInfoContextStruct != null ? nilInfoContextStruct.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StabExtraStruct(trafficIdentification=");
        sb.append(this.trafficIdentification);
        sb.append(", nilInfoContext=");
        sb.append(this.nilInfoContext);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.trafficIdentification);
        parcel.writeParcelable(this.nilInfoContext, i);
    }

    public final NilInfoContextStruct getNilInfoContext() {
        return this.nilInfoContext;
    }

    public final String getTrafficIdentification() {
        return this.trafficIdentification;
    }

    public StabExtraStruct() {
        this(null, null);
    }

    public final void setNilInfoContext(NilInfoContextStruct nilInfoContextStruct) {
        this.nilInfoContext = nilInfoContextStruct;
    }

    public final void setTrafficIdentification(String str) {
        this.trafficIdentification = str;
    }

    public StabExtraStruct(Parcel parcel) {
        this(null, null);
        this.trafficIdentification = parcel.readString();
        this.nilInfoContext = (NilInfoContextStruct) parcel.readParcelable(NilInfoContextStruct.class.getClassLoader());
    }

    public StabExtraStruct(String str, NilInfoContextStruct nilInfoContextStruct) {
        this.trafficIdentification = str;
        this.nilInfoContext = nilInfoContextStruct;
    }
}
