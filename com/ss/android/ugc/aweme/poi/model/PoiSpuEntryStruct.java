package com.ss.android.ugc.aweme.poi.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class PoiSpuEntryStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<PoiSpuEntryStruct> CREATOR = new C445510HSg(PoiSpuEntryStruct.class);

    @SerializedName("schema_type")
    public final Integer schemaType;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("url")
    public final String url;

    public final PoiSpuEntryStruct copy(Integer num, String str, String str2) {
        return new PoiSpuEntryStruct(num, str, str2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiSpuEntryStruct)) {
            return false;
        }
        PoiSpuEntryStruct poiSpuEntryStruct = (PoiSpuEntryStruct) obj;
        return Intrinsics.areEqual(this.schemaType, poiSpuEntryStruct.schemaType) && Intrinsics.areEqual(this.url, poiSpuEntryStruct.url) && Intrinsics.areEqual(this.title, poiSpuEntryStruct.title);
    }

    public int hashCode() {
        Integer num = this.schemaType;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.url;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.title;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiSpuEntryStruct(schemaType=");
        sb.append(this.schemaType);
        sb.append(", url=");
        sb.append(this.url);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.schemaType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.schemaType.intValue());
        }
        parcel.writeString(this.url);
        parcel.writeString(this.title);
    }

    public final Integer getSchemaType() {
        return this.schemaType;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUrl() {
        return this.url;
    }

    public PoiSpuEntryStruct() {
        this(null, null, null);
    }

    public PoiSpuEntryStruct(Parcel parcel) {
        Integer numValueOf;
        this(null, null, null);
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.schemaType = numValueOf;
        this.url = parcel.readString();
        this.title = parcel.readString();
    }

    public PoiSpuEntryStruct(Integer num, String str, String str2) {
        this.schemaType = num;
        this.url = str;
        this.title = str2;
    }
}
