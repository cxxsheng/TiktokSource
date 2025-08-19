package com.ss.android.ugc.aweme.commercialize.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class SearchEnterLiveInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<SearchEnterLiveInfo> CREATOR = new C445510HSg(SearchEnterLiveInfo.class);

    @SerializedName("enter_live_desc")
    public String enterLiveDesc;

    @SerializedName("enter_live_icon_dark")
    public String enterLiveIconDark;

    @SerializedName("enter_live_icon_light")
    public String enterLiveIconLight;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.enterLiveDesc);
        parcel.writeString(this.enterLiveIconLight);
        parcel.writeString(this.enterLiveIconDark);
    }

    public SearchEnterLiveInfo() {
    }

    public final String getEnterLiveDesc() {
        return this.enterLiveDesc;
    }

    public final String getEnterLiveIconDark() {
        return this.enterLiveIconDark;
    }

    public final String getEnterLiveIconLight() {
        return this.enterLiveIconLight;
    }

    public final void setEnterLiveDesc(String str) {
        this.enterLiveDesc = str;
    }

    public final void setEnterLiveIconDark(String str) {
        this.enterLiveIconDark = str;
    }

    public final void setEnterLiveIconLight(String str) {
        this.enterLiveIconLight = str;
    }

    public SearchEnterLiveInfo(Parcel parcel) {
        this.enterLiveDesc = parcel.readString();
        this.enterLiveIconLight = parcel.readString();
        this.enterLiveIconDark = parcel.readString();
    }
}
