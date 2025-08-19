package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes9.dex */
public class AppPkgInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<AppPkgInfo> CREATOR = new C445510HSg(AppPkgInfo.class);

    @SerializedName("show_type")
    public int showType;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.showType);
    }

    public AppPkgInfo() {
    }

    public boolean shouldShow() {
        if (this.showType == 2) {
            return true;
        }
        return false;
    }

    public AppPkgInfo(Parcel parcel) {
        this.showType = parcel.readInt();
    }
}
