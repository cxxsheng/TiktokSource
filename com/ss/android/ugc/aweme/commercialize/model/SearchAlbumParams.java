package com.ss.android.ugc.aweme.commercialize.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class SearchAlbumParams implements Serializable, Parcelable {
    public static final Parcelable.Creator<SearchAlbumParams> CREATOR = new C445510HSg(SearchAlbumParams.class);

    @SerializedName("search_album_click_region")
    public int searchAlbumClickRegion;

    @SerializedName("search_album_desc_click_style")
    public int searchAlbumDescClickStyle;

    @SerializedName("search_album_desc_style")
    public int searchAlbumDescStyle;

    @SerializedName("search_album_double_column_click_style")
    public int searchAlbumDoubleColumnClickStyle;

    @SerializedName("search_album_image_click_style")
    public int searchAlbumImageClickStyle;

    @SerializedName("search_album_landing_style")
    public int searchAlbumLandingStyle;

    @SerializedName("search_album_should_open_page")
    public boolean searchAlbumShouldOpenPage;

    @SerializedName("search_album_showcase_mode")
    public int searchAlbumShowcaseMode;

    @SerializedName("search_album_showcase_style")
    public int searchAlbumShowcaseStyle;

    @SerializedName("search_album_style")
    public int searchAlbumStyle;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.searchAlbumStyle);
        parcel.writeInt(this.searchAlbumDescStyle);
        parcel.writeInt(this.searchAlbumClickRegion);
        parcel.writeByte(this.searchAlbumShouldOpenPage ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.searchAlbumDescClickStyle);
        parcel.writeInt(this.searchAlbumImageClickStyle);
        parcel.writeInt(this.searchAlbumLandingStyle);
        parcel.writeInt(this.searchAlbumDoubleColumnClickStyle);
        parcel.writeInt(this.searchAlbumShowcaseMode);
        parcel.writeInt(this.searchAlbumShowcaseStyle);
    }

    public SearchAlbumParams() {
    }

    public final int getSearchAlbumClickRegion() {
        return this.searchAlbumClickRegion;
    }

    public final int getSearchAlbumDescClickStyle() {
        return this.searchAlbumDescClickStyle;
    }

    public final int getSearchAlbumDescStyle() {
        return this.searchAlbumDescStyle;
    }

    public final int getSearchAlbumDoubleColumnClickStyle() {
        return this.searchAlbumDoubleColumnClickStyle;
    }

    public final int getSearchAlbumImageClickStyle() {
        return this.searchAlbumImageClickStyle;
    }

    public final int getSearchAlbumLandingStyle() {
        return this.searchAlbumLandingStyle;
    }

    public final boolean getSearchAlbumShouldOpenPage() {
        return this.searchAlbumShouldOpenPage;
    }

    public final int getSearchAlbumShowcaseMode() {
        return this.searchAlbumShowcaseMode;
    }

    public final int getSearchAlbumShowcaseStyle() {
        return this.searchAlbumShowcaseStyle;
    }

    public final int getSearchAlbumStyle() {
        return this.searchAlbumStyle;
    }

    public final void setSearchAlbumClickRegion(int i) {
        this.searchAlbumClickRegion = i;
    }

    public final void setSearchAlbumDescClickStyle(int i) {
        this.searchAlbumDescClickStyle = i;
    }

    public final void setSearchAlbumDescStyle(int i) {
        this.searchAlbumDescStyle = i;
    }

    public final void setSearchAlbumDoubleColumnClickStyle(int i) {
        this.searchAlbumDoubleColumnClickStyle = i;
    }

    public final void setSearchAlbumImageClickStyle(int i) {
        this.searchAlbumImageClickStyle = i;
    }

    public final void setSearchAlbumLandingStyle(int i) {
        this.searchAlbumLandingStyle = i;
    }

    public final void setSearchAlbumShouldOpenPage(boolean z) {
        this.searchAlbumShouldOpenPage = z;
    }

    public final void setSearchAlbumShowcaseMode(int i) {
        this.searchAlbumShowcaseMode = i;
    }

    public final void setSearchAlbumShowcaseStyle(int i) {
        this.searchAlbumShowcaseStyle = i;
    }

    public final void setSearchAlbumStyle(int i) {
        this.searchAlbumStyle = i;
    }

    public SearchAlbumParams(Parcel parcel) {
        boolean z;
        this.searchAlbumStyle = parcel.readInt();
        this.searchAlbumDescStyle = parcel.readInt();
        this.searchAlbumClickRegion = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.searchAlbumShouldOpenPage = z;
        this.searchAlbumDescClickStyle = parcel.readInt();
        this.searchAlbumImageClickStyle = parcel.readInt();
        this.searchAlbumLandingStyle = parcel.readInt();
        this.searchAlbumDoubleColumnClickStyle = parcel.readInt();
        this.searchAlbumShowcaseMode = parcel.readInt();
        this.searchAlbumShowcaseStyle = parcel.readInt();
    }
}
