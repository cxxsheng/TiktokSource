package com.ss.android.ugc.aweme.feed.model.search;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public class SearchExtraDynamicStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<SearchExtraDynamicStruct> CREATOR = new C445510HSg(SearchExtraDynamicStruct.class);

    @SerializedName("height")
    public int height;

    @SerializedName("raw_data")
    public String rawData;

    @SerializedName("schema")
    public String schema;

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.schema);
        parcel.writeInt(this.height);
        parcel.writeString(this.rawData);
    }

    public final int getHeight() {
        return this.height;
    }

    public final String getRawData() {
        return this.rawData;
    }

    public final String getSchema() {
        return this.schema;
    }

    public SearchExtraDynamicStruct() {
        this.schema = "";
        this.rawData = "";
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setRawData(String str) {
        this.rawData = str;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public SearchExtraDynamicStruct(Parcel parcel) {
        this.schema = "";
        this.rawData = "";
        this.schema = parcel.readString();
        this.height = parcel.readInt();
        this.rawData = parcel.readString();
    }
}
