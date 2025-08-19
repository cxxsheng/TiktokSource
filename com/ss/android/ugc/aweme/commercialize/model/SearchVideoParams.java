package com.ss.android.ugc.aweme.commercialize.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes12.dex */
public final class SearchVideoParams implements Serializable, Parcelable {
    public static final Parcelable.Creator<SearchVideoParams> CREATOR = new C445510HSg(SearchVideoParams.class);

    @SerializedName("search_video_click_style")
    public int searchVideoClickStyle;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.searchVideoClickStyle);
    }

    public SearchVideoParams() {
    }

    public final int getSearchVideoClickStyle() {
        return this.searchVideoClickStyle;
    }

    public final void setSearchVideoClickStyle(int i) {
        this.searchVideoClickStyle = i;
    }

    public SearchVideoParams(Parcel parcel) {
        this.searchVideoClickStyle = parcel.readInt();
    }
}
