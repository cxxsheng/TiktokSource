package com.ss.android.ugc.aweme.poi.bean;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class BackToPoiParam implements Parcelable {
    public static final Parcelable.Creator<BackToPoiParam> CREATOR = new C445510HSg(BackToPoiParam.class);

    @SerializedName("life_tag")
    public final String a;

    @SerializedName("life_page")
    public final List<String> b;

    @SerializedName("schema")
    public final String c;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BackToPoiParam)) {
            return false;
        }
        BackToPoiParam backToPoiParam = (BackToPoiParam) obj;
        return Intrinsics.areEqual(this.a, backToPoiParam.a) && Intrinsics.areEqual(this.b, backToPoiParam.b) && Intrinsics.areEqual(this.c, backToPoiParam.c);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.b;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BackToPoiParam(lifeTag=");
        sb.append(this.a);
        sb.append(", lifePage=");
        sb.append(this.b);
        sb.append(", schema=");
        sb.append(this.c);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeStringList(this.b);
        parcel.writeString(this.c);
    }

    public final List<String> LIZ() {
        return this.b;
    }

    public final String LIZIZ() {
        return this.a;
    }

    public final String LIZJ() {
        return this.c;
    }

    public BackToPoiParam() {
        this(null, null, null);
    }

    public BackToPoiParam(Parcel parcel) {
        this(null, null, null);
        this.a = parcel.readString();
        this.b = parcel.createStringArrayList();
        this.c = parcel.readString();
    }

    public BackToPoiParam(String str, List<String> list, String str2) {
        this.a = str;
        this.b = list;
        this.c = str2;
    }
}
