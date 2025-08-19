package com.ss.android.ugc.aweme.feed.model.search;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class SearchLogImpressionStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<SearchLogImpressionStruct> CREATOR = new C445510HSg(SearchLogImpressionStruct.class);

    @SerializedName("search_result_id")
    public String searchResultId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.searchResultId);
    }

    public final String getSearchResultId() {
        return this.searchResultId;
    }

    public SearchLogImpressionStruct() {
        this.searchResultId = "";
    }

    public final void setSearchResultId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.searchResultId = str;
    }

    public SearchLogImpressionStruct(Parcel parcel) {
        this.searchResultId = "";
        this.searchResultId = parcel.readString();
    }
}
