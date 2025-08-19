package com.ss.android.ugc.aweme.feed.model.live.vs;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes51.dex */
public class StartLocation implements Serializable, Parcelable {
    public static final Parcelable.Creator<StartLocation> CREATOR = new C445510HSg(StartLocation.class);

    @SerializedName("loc")
    public long loc;

    @SerializedName("time")
    public long time;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.loc);
        parcel.writeLong(this.time);
    }

    public StartLocation() {
    }

    public StartLocation(Parcel parcel) {
        this.loc = parcel.readLong();
        this.time = parcel.readLong();
    }
}
