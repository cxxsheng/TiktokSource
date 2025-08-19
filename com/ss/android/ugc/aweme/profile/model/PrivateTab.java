package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes54.dex */
public class PrivateTab implements Serializable, Parcelable {
    public static final Parcelable.Creator<PrivateTab> CREATOR = new C445510HSg(PrivateTab.class);

    @SerializedName("private_tab_style")
    public int privateTabStyle;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.privateTabStyle);
    }

    public int getPrivateTabStyle() {
        return this.privateTabStyle;
    }

    public PrivateTab() {
        this.privateTabStyle = 1;
    }

    public PrivateTab(Parcel parcel) {
        this.privateTabStyle = 1;
        this.privateTabStyle = parcel.readInt();
    }
}
