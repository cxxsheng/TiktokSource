package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes33.dex */
public class EntShowProfile implements Serializable, Parcelable {
    public static final Parcelable.Creator<EntShowProfile> CREATOR = new C445510HSg(EntShowProfile.class);

    @SerializedName("account_type")
    public int accountType;

    @SerializedName("show_count")
    public int showCount;

    @SerializedName("tab_show_type")
    public int tabShowType;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.accountType);
        parcel.writeInt(this.tabShowType);
        parcel.writeInt(this.showCount);
    }

    public EntShowProfile() {
    }

    public EntShowProfile(Parcel parcel) {
        this.accountType = parcel.readInt();
        this.tabShowType = parcel.readInt();
        this.showCount = parcel.readInt();
    }
}
