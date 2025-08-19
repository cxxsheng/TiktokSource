package com.ss.android.ugc.aweme.feed.model.search;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes54.dex */
public final class SearchViewControlStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<SearchViewControlStruct> CREATOR = new C445510HSg(SearchViewControlStruct.class);

    @SerializedName("hide_all_anchor")
    public boolean hideAllAnchor;

    @SerializedName("hide_mix_bar")
    public boolean hideMixBar;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.hideAllAnchor ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.hideMixBar ? (byte) 1 : (byte) 0);
    }

    public SearchViewControlStruct() {
    }

    public final boolean getHideAllAnchor() {
        return this.hideAllAnchor;
    }

    public final boolean getHideMixBar() {
        return this.hideMixBar;
    }

    public final void setHideAllAnchor(boolean z) {
        this.hideAllAnchor = z;
    }

    public final void setHideMixBar(boolean z) {
        this.hideMixBar = z;
    }

    public SearchViewControlStruct(Parcel parcel) {
        boolean z;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.hideAllAnchor = z;
        this.hideMixBar = parcel.readByte() != 0;
    }
}
