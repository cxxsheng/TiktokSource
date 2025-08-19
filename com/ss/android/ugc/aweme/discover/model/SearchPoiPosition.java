package com.ss.android.ugc.aweme.discover.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes38.dex */
public class SearchPoiPosition implements Serializable, Parcelable {
    public static final Parcelable.Creator<SearchPoiPosition> CREATOR = new C445510HSg(SearchPoiPosition.class);

    @SerializedName("position")
    public List<Position> position;

    @SerializedName("target")
    public String target;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.target);
        parcel.writeTypedList(this.position);
    }

    public SearchPoiPosition() {
    }

    public boolean isPoiAddress() {
        return "poi_address".endsWith(this.target);
    }

    public boolean isPoiName() {
        return "poi_name".endsWith(this.target);
    }

    public SearchPoiPosition(Parcel parcel) {
        this.target = parcel.readString();
        this.position = parcel.createTypedArrayList(Position.CREATOR);
    }
}
