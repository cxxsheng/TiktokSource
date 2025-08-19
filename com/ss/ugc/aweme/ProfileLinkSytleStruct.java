package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes12.dex */
public final class ProfileLinkSytleStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<ProfileLinkSytleStruct> CREATOR = new C445510HSg(ProfileLinkSytleStruct.class);

    @SerializedName("sec_uid")
    public final String secUid;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.secUid);
    }

    public ProfileLinkSytleStruct() {
    }

    public final String getSecUid() {
        return this.secUid;
    }

    public ProfileLinkSytleStruct(Parcel parcel) {
        this.secUid = parcel.readString();
    }
}
