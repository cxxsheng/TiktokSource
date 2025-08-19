package com.ss.android.ugc.aweme.poi.bean;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class PoiCdnFontConfig implements Parcelable {
    public static final Parcelable.Creator<PoiCdnFontConfig> CREATOR = new C445510HSg(PoiCdnFontConfig.class);

    @SerializedName("name")
    public final String a;

    @SerializedName("download_url")
    public final String b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiCdnFontConfig)) {
            return false;
        }
        PoiCdnFontConfig poiCdnFontConfig = (PoiCdnFontConfig) obj;
        return Intrinsics.areEqual(this.a, poiCdnFontConfig.a) && Intrinsics.areEqual(this.b, poiCdnFontConfig.b);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiCdnFontConfig(name=");
        sb.append(this.a);
        sb.append(", downloadUrl=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
    }

    public final String LIZ() {
        return this.b;
    }

    public final String getName() {
        return this.a;
    }

    public PoiCdnFontConfig() {
        this("", "");
    }

    public PoiCdnFontConfig(Parcel parcel) {
        this("", "");
        this.a = parcel.readString();
        this.b = parcel.readString();
    }

    public PoiCdnFontConfig(String str, String str2) {
        this.a = str;
        this.b = str2;
    }
}
