package com.ss.android.ugc.aweme.poi.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class PoiTagRateTagStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<PoiTagRateTagStruct> CREATOR = new C445510HSg(PoiTagRateTagStruct.class);

    @SerializedName("id")
    public final long id;

    @SerializedName("text")
    public final String text;

    public PoiTagRateTagStruct(Parcel parcel) {
        this.id = parcel.readLong();
        this.text = parcel.readString();
    }

    public final PoiTagRateTagStruct copy(long j, String str) {
        return new PoiTagRateTagStruct(j, str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiTagRateTagStruct)) {
            return false;
        }
        PoiTagRateTagStruct poiTagRateTagStruct = (PoiTagRateTagStruct) obj;
        return this.id == poiTagRateTagStruct.id && Intrinsics.areEqual(this.text, poiTagRateTagStruct.text);
    }

    public int hashCode() {
        long j = this.id;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.text;
        return i + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiTagRateTagStruct(id=");
        sb.append(this.id);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.id);
        parcel.writeString(this.text);
    }

    public final long getId() {
        return this.id;
    }

    public final String getText() {
        return this.text;
    }

    public PoiTagRateTagStruct(long j, String str) {
        this.id = j;
        this.text = str;
    }
}
