package com.ss.android.ugc.aweme.poi.rate;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class PoiPopupConfig implements Parcelable {
    public static final Parcelable.Creator<PoiPopupConfig> CREATOR = new C445510HSg(PoiPopupConfig.class);

    @SerializedName("config_name")
    public final String a;

    @SerializedName("send_event_name")
    public final String b;

    @SerializedName("receive_event_name")
    public final String c;

    @SerializedName("type")
    public final String d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiPopupConfig)) {
            return false;
        }
        PoiPopupConfig poiPopupConfig = (PoiPopupConfig) obj;
        return Intrinsics.areEqual(this.a, poiPopupConfig.a) && Intrinsics.areEqual(this.b, poiPopupConfig.b) && Intrinsics.areEqual(this.c, poiPopupConfig.c) && Intrinsics.areEqual(this.d, poiPopupConfig.d);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.d;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiPopupConfig(configName=");
        sb.append(this.a);
        sb.append(", sendEventName=");
        sb.append(this.b);
        sb.append(", receiveEventName=");
        sb.append(this.c);
        sb.append(", type=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeString(this.d);
    }

    public final String LIZ() {
        return this.a;
    }

    public final String LIZIZ() {
        return this.c;
    }

    public final String LIZJ() {
        return this.b;
    }

    public final String getType() {
        return this.d;
    }

    public PoiPopupConfig() {
        this(null, null, null, null);
    }

    public PoiPopupConfig(Parcel parcel) {
        this(null, null, null, null);
        this.a = parcel.readString();
        this.b = parcel.readString();
        this.c = parcel.readString();
        this.d = parcel.readString();
    }

    public PoiPopupConfig(String str, String str2, String str3, String str4) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
    }
}
