package com.ss.android.ugc.aweme.feed.model.search;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class SearchShopStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<SearchShopStruct> CREATOR = new C445510HSg(SearchShopStruct.class);

    @SerializedName("height")
    public int height;

    @SerializedName("rawData")
    public String rawData;

    @SerializedName("scheme")
    public String scheme;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.height);
        parcel.writeString(this.scheme);
        parcel.writeString(this.rawData);
    }

    public SearchShopStruct() {
    }

    public final int getHeight() {
        return this.height;
    }

    public final String getRawData() {
        return this.rawData;
    }

    public final String getScheme() {
        return this.scheme;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setRawData(String str) {
        this.rawData = str;
    }

    public final void setScheme(String str) {
        this.scheme = str;
    }

    public SearchShopStruct(Parcel parcel) {
        this.height = parcel.readInt();
        this.scheme = parcel.readString();
        this.rawData = parcel.readString();
    }
}
