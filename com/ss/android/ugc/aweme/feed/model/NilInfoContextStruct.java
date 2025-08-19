package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class NilInfoContextStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<NilInfoContextStruct> CREATOR = new C445510HSg(NilInfoContextStruct.class);

    @SerializedName("search_nil_item")
    public String searchNilItem;

    @SerializedName("search_nil_type")
    public String searchNilType;

    public final NilInfoContextStruct copy(String str, String str2) {
        return new NilInfoContextStruct(str, str2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NilInfoContextStruct)) {
            return false;
        }
        NilInfoContextStruct nilInfoContextStruct = (NilInfoContextStruct) obj;
        return Intrinsics.areEqual(this.searchNilType, nilInfoContextStruct.searchNilType) && Intrinsics.areEqual(this.searchNilItem, nilInfoContextStruct.searchNilItem);
    }

    public int hashCode() {
        String str = this.searchNilType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.searchNilItem;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NilInfoContextStruct(searchNilType=");
        sb.append(this.searchNilType);
        sb.append(", searchNilItem=");
        sb.append(this.searchNilItem);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.searchNilType);
        parcel.writeString(this.searchNilItem);
    }

    public final String getSearchNilItem() {
        return this.searchNilItem;
    }

    public final String getSearchNilType() {
        return this.searchNilType;
    }

    public NilInfoContextStruct() {
        this(null, null);
    }

    public final void setSearchNilItem(String str) {
        this.searchNilItem = str;
    }

    public final void setSearchNilType(String str) {
        this.searchNilType = str;
    }

    public NilInfoContextStruct(Parcel parcel) {
        this(null, null);
        this.searchNilType = parcel.readString();
        this.searchNilItem = parcel.readString();
    }

    public NilInfoContextStruct(String str, String str2) {
        this.searchNilType = str;
        this.searchNilItem = str2;
    }
}
