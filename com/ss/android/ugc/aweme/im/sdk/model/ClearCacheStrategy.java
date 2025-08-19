package com.ss.android.ugc.aweme.im.sdk.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes2.dex */
public final class ClearCacheStrategy implements Serializable, Parcelable {
    public static final Parcelable.Creator<ClearCacheStrategy> CREATOR = new C445510HSg(ClearCacheStrategy.class);

    @SerializedName("clear_mode")
    public int clearMode;

    @SerializedName("clear_timestamp")
    public long clearTimeStamp;

    @SerializedName("specified_queries")
    public List<String> specifiedQueries;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.clearMode);
        parcel.writeLong(this.clearTimeStamp);
        parcel.writeStringList(this.specifiedQueries);
    }

    public final int getClearMode() {
        return this.clearMode;
    }

    public final long getClearTimeStamp() {
        return this.clearTimeStamp;
    }

    public final List<String> getSpecifiedQueries() {
        return this.specifiedQueries;
    }

    public ClearCacheStrategy() {
        this.clearMode = -1;
        this.clearTimeStamp = -1L;
    }

    public final void setClearMode(int i) {
        this.clearMode = i;
    }

    public final void setClearTimeStamp(long j) {
        this.clearTimeStamp = j;
    }

    public final void setSpecifiedQueries(List<String> list) {
        this.specifiedQueries = list;
    }

    public ClearCacheStrategy(Parcel parcel) {
        this.clearMode = -1;
        this.clearTimeStamp = -1L;
        this.clearMode = parcel.readInt();
        this.clearTimeStamp = parcel.readLong();
        this.specifiedQueries = parcel.createStringArrayList();
    }
}
