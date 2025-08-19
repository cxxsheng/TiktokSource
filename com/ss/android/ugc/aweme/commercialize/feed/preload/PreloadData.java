package com.ss.android.ugc.aweme.commercialize.feed.preload;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes26.dex */
public final class PreloadData implements Serializable, Parcelable {
    public static final Parcelable.Creator<PreloadData> CREATOR = new C445510HSg(PreloadData.class);

    @SerializedName("site_id")
    public String siteId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.siteId);
    }

    public final String getSiteId() {
        return this.siteId;
    }

    public PreloadData() {
        this.siteId = "";
    }

    public final void setSiteId(String str) {
        this.siteId = str;
    }

    public PreloadData(Parcel parcel) {
        this.siteId = "";
        this.siteId = parcel.readString();
    }
}
