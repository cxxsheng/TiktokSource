package com.ss.android.ugc.aweme.feed.model.search;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class RateLevelIcon implements Serializable, Parcelable {
    public static final Parcelable.Creator<RateLevelIcon> CREATOR = new C445510HSg(RateLevelIcon.class);

    @SerializedName("uri")
    public final String uri;

    @SerializedName("url_list")
    public final String[] uriList;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.uri);
        parcel.writeStringArray(this.uriList);
    }

    public final String getUri() {
        return this.uri;
    }

    public final String[] getUriList() {
        return this.uriList;
    }

    public RateLevelIcon() {
        this(null, null);
    }

    public RateLevelIcon(Parcel parcel) {
        this(null, null);
        this.uri = parcel.readString();
        this.uriList = parcel.createStringArray();
    }

    public RateLevelIcon(String str, String[] strArr) {
        this.uri = str;
        this.uriList = strArr;
    }
}
