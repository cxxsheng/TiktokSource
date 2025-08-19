package com.ss.android.ugc.aweme.feed.model.nearby;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class NearbyNameValuePair implements Serializable, Parcelable {
    public static final Parcelable.Creator<NearbyNameValuePair> CREATOR = new C445510HSg(NearbyNameValuePair.class);

    @SerializedName("name")
    public final String name;

    @SerializedName("value")
    public final String value;

    public final NearbyNameValuePair copy(String str, String str2) {
        return new NearbyNameValuePair(str, str2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NearbyNameValuePair)) {
            return false;
        }
        NearbyNameValuePair nearbyNameValuePair = (NearbyNameValuePair) obj;
        return Intrinsics.areEqual(this.name, nearbyNameValuePair.name) && Intrinsics.areEqual(this.value, nearbyNameValuePair.value);
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.value;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyNameValuePair(name=");
        sb.append(this.name);
        sb.append(", value=");
        sb.append(this.value);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.name);
        parcel.writeString(this.value);
    }

    public final String getName() {
        return this.name;
    }

    public final String getValue() {
        return this.value;
    }

    public NearbyNameValuePair() {
        this("NearbyLifeCardType.NOTHING.type", "");
    }

    public NearbyNameValuePair(Parcel parcel) {
        this("NearbyLifeCardType.NOTHING.type", "");
        this.name = parcel.readString();
        this.value = parcel.readString();
    }

    public NearbyNameValuePair(String str, String str2) {
        this.name = str;
        this.value = str2;
    }
}
