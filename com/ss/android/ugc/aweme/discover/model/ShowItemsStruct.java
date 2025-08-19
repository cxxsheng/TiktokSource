package com.ss.android.ugc.aweme.discover.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ShowItemsStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<ShowItemsStruct> CREATOR = new C445510HSg(ShowItemsStruct.class);

    @SerializedName("desc")
    public final String desc;

    @SerializedName("schema")
    public final String schema;

    @SerializedName("type")
    public final String type;

    public ShowItemsStruct(Parcel parcel) {
        this.desc = parcel.readString();
        this.schema = parcel.readString();
        this.type = parcel.readString();
    }

    public final ShowItemsStruct copy(String str, String str2, String str3) {
        return new ShowItemsStruct(str, str2, str3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShowItemsStruct)) {
            return false;
        }
        ShowItemsStruct showItemsStruct = (ShowItemsStruct) obj;
        return Intrinsics.areEqual(this.desc, showItemsStruct.desc) && Intrinsics.areEqual(this.schema, showItemsStruct.schema) && Intrinsics.areEqual(this.type, showItemsStruct.type);
    }

    public int hashCode() {
        String str = this.desc;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.schema;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.type;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShowItemsStruct(desc=");
        sb.append(this.desc);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.desc);
        parcel.writeString(this.schema);
        parcel.writeString(this.type);
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getType() {
        return this.type;
    }

    public ShowItemsStruct(String str, String str2, String str3) {
        this.desc = str;
        this.schema = str2;
        this.type = str3;
    }
}
