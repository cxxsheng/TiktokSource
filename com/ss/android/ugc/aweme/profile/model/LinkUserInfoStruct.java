package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import java.io.Serializable;

/* loaded from: classes33.dex */
public class LinkUserInfoStruct implements Serializable, Parcelable {

    @SerializedName("auth_status")
    public int authStatus;

    @SerializedName("auth_type")
    public int authType;
    public static final Parcelable.Creator<LinkUserInfoStruct> CREATOR = new C445510HSg(LinkUserInfoStruct.class);
    public static final ProtoAdapter<LinkUserInfoStruct> ADAPTER = new ProtobufLinkUserInfoStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.authStatus);
        parcel.writeInt(this.authType);
    }

    public LinkUserInfoStruct() {
        this.authStatus = -1;
        this.authType = -1;
    }

    public LinkUserInfoStruct(Parcel parcel) {
        this.authStatus = -1;
        this.authType = -1;
        this.authStatus = parcel.readInt();
        this.authType = parcel.readInt();
    }
}
