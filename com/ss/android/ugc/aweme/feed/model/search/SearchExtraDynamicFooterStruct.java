package com.ss.android.ugc.aweme.feed.model.search;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes15.dex */
public final class SearchExtraDynamicFooterStruct extends SearchExtraDynamicStruct {
    public static final Parcelable.Creator<SearchExtraDynamicFooterStruct> CREATOR = new C445510HSg(SearchExtraDynamicFooterStruct.class);

    @SerializedName("clear_foot_corner")
    public boolean clearFootCorner;

    public SearchExtraDynamicFooterStruct(Parcel parcel) {
        super(parcel);
        this.clearFootCorner = parcel.readByte() != 0;
    }

    @Override // com.ss.android.ugc.aweme.feed.model.search.SearchExtraDynamicStruct, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.ss.android.ugc.aweme.feed.model.search.SearchExtraDynamicStruct, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.clearFootCorner ? (byte) 1 : (byte) 0);
    }

    public SearchExtraDynamicFooterStruct() {
    }

    public final boolean getClearFootCorner() {
        return this.clearFootCorner;
    }

    public final void setClearFootCorner(boolean z) {
        this.clearFootCorner = z;
    }
}
