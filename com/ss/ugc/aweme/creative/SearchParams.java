package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.SearchParams;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public class SearchParams implements Parcelable, Serializable {
    public static final Parcelable.Creator<SearchParams> CREATOR = new Parcelable.Creator<SearchParams>() { // from class: X.1DUj
        @Override // android.os.Parcelable.Creator
        public final SearchParams[] newArray(int i) {
            return new SearchParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SearchParams createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new SearchParams(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("enter_from")
    public String enterFrom;

    @SerializedName("list_item_id")
    public String listItemId;

    @SerializedName("search_enter_from")
    public String searchEnterFrom;

    @SerializedName("search_id")
    public String searchId;

    @SerializedName("search_keyword")
    public String searchKeyword;

    @SerializedName("search_result_id")
    public String searchResultId;

    @SerializedName("token_type")
    public String tokenType;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.searchId);
        dest.writeString(this.searchResultId);
        dest.writeString(this.listItemId);
        dest.writeString(this.tokenType);
        dest.writeString(this.searchKeyword);
        dest.writeString(this.searchEnterFrom);
        dest.writeString(this.enterFrom);
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getListItemId() {
        return this.listItemId;
    }

    public final String getSearchEnterFrom() {
        return this.searchEnterFrom;
    }

    public final String getSearchId() {
        return this.searchId;
    }

    public final String getSearchKeyword() {
        return this.searchKeyword;
    }

    public final String getSearchResultId() {
        return this.searchResultId;
    }

    public final String getTokenType() {
        return this.tokenType;
    }

    public SearchParams() {
        this(null, null, null, null, null, null, null);
    }

    public final void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    public final void setListItemId(String str) {
        this.listItemId = str;
    }

    public final void setSearchEnterFrom(String str) {
        this.searchEnterFrom = str;
    }

    public final void setSearchId(String str) {
        this.searchId = str;
    }

    public final void setSearchKeyword(String str) {
        this.searchKeyword = str;
    }

    public final void setSearchResultId(String str) {
        this.searchResultId = str;
    }

    public final void setTokenType(String str) {
        this.tokenType = str;
    }

    public SearchParams(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.searchId = str;
        this.searchResultId = str2;
        this.listItemId = str3;
        this.tokenType = str4;
        this.searchKeyword = str5;
        this.searchEnterFrom = str6;
        this.enterFrom = str7;
    }
}
