package com.ss.android.ugc.aweme.feed.model.poi;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class PoiEntryStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<PoiEntryStruct> CREATOR = new C445510HSg(PoiEntryStruct.class);

    @SerializedName("entry_type")
    public final int entryType;

    @SerializedName("schema_type")
    public final int poiSchemaType;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("url")
    public final String url;

    public final PoiEntryStruct copy(int i, String str, String str2, int i2) {
        return new PoiEntryStruct(i, str, str2, i2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiEntryStruct)) {
            return false;
        }
        PoiEntryStruct poiEntryStruct = (PoiEntryStruct) obj;
        return this.poiSchemaType == poiEntryStruct.poiSchemaType && Intrinsics.areEqual(this.url, poiEntryStruct.url) && Intrinsics.areEqual(this.title, poiEntryStruct.title) && this.entryType == poiEntryStruct.entryType;
    }

    public int hashCode() {
        int i = this.poiSchemaType * 31;
        String str = this.url;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.title;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.entryType;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiEntryStruct(poiSchemaType=");
        sb.append(this.poiSchemaType);
        sb.append(", url=");
        sb.append(this.url);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", entryType=");
        sb.append(this.entryType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.poiSchemaType);
        parcel.writeString(this.url);
        parcel.writeString(this.title);
        parcel.writeInt(this.entryType);
    }

    public final int getEntryType() {
        return this.entryType;
    }

    public final int getPoiSchemaType() {
        return this.poiSchemaType;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUrl() {
        return this.url;
    }

    public PoiEntryStruct() {
        this(1, "", "", PoiEntryType.ENTRY_TYPE_UNKNOWN.getType());
    }

    public PoiEntryStruct(Parcel parcel) {
        this(1, "", "", PoiEntryType.ENTRY_TYPE_UNKNOWN.getType());
        this.poiSchemaType = parcel.readInt();
        this.url = parcel.readString();
        this.title = parcel.readString();
        this.entryType = parcel.readInt();
    }

    public PoiEntryStruct(int i, String str, String str2, int i2) {
        this.poiSchemaType = i;
        this.url = str;
        this.title = str2;
        this.entryType = i2;
    }
}
