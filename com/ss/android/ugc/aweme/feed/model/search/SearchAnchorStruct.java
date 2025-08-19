package com.ss.android.ugc.aweme.feed.model.search;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class SearchAnchorStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<SearchAnchorStruct> CREATOR = new C445510HSg(SearchAnchorStruct.class);

    @SerializedName("anchor_info")
    public SearchAnchorInfo anchorInfo;

    @SerializedName("anchor_type")
    public String anchorType;

    @SerializedName("clear_foot_corner")
    public boolean clearFootCorner;

    @SerializedName("delay_show_time")
    public float delayShowTime;

    @SerializedName("raw_data")
    public String rawData;

    @SerializedName("schema")
    public String schema;

    @SerializedName("water_fall_layout_schema")
    public String waterfallLayoutSchema;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.clearFootCorner ? (byte) 1 : (byte) 0);
        parcel.writeString(this.rawData);
        parcel.writeString(this.schema);
        parcel.writeString(this.waterfallLayoutSchema);
        parcel.writeFloat(this.delayShowTime);
        parcel.writeString(this.anchorType);
        parcel.writeParcelable(this.anchorInfo, i);
    }

    public final SearchAnchorInfo getAnchorInfo() {
        return this.anchorInfo;
    }

    public final String getAnchorType() {
        return this.anchorType;
    }

    public final boolean getClearFootCorner() {
        return this.clearFootCorner;
    }

    public final float getDelayShowTime() {
        return this.delayShowTime;
    }

    public final String getRawData() {
        return this.rawData;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getWaterfallLayoutSchema() {
        return this.waterfallLayoutSchema;
    }

    public SearchAnchorStruct() {
        this.rawData = "";
        this.schema = "";
        this.waterfallLayoutSchema = "";
        this.delayShowTime = 5.0f;
        this.anchorType = "";
    }

    public final void setAnchorInfo(SearchAnchorInfo searchAnchorInfo) {
        this.anchorInfo = searchAnchorInfo;
    }

    public final void setAnchorType(String str) {
        this.anchorType = str;
    }

    public final void setClearFootCorner(boolean z) {
        this.clearFootCorner = z;
    }

    public final void setDelayShowTime(float f) {
        this.delayShowTime = f;
    }

    public final void setRawData(String str) {
        this.rawData = str;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setWaterfallLayoutSchema(String str) {
        this.waterfallLayoutSchema = str;
    }

    public SearchAnchorStruct(Parcel parcel) {
        boolean z;
        this.rawData = "";
        this.schema = "";
        this.waterfallLayoutSchema = "";
        this.delayShowTime = 5.0f;
        this.anchorType = "";
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.clearFootCorner = z;
        this.rawData = parcel.readString();
        this.schema = parcel.readString();
        this.waterfallLayoutSchema = parcel.readString();
        this.delayShowTime = parcel.readFloat();
        this.anchorType = parcel.readString();
        this.anchorInfo = (SearchAnchorInfo) parcel.readParcelable(SearchAnchorInfo.class.getClassLoader());
    }
}
