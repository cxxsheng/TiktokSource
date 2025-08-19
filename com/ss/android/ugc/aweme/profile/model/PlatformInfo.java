package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import java.io.Serializable;

/* loaded from: classes33.dex */
public class PlatformInfo implements Serializable, Parcelable {

    @SerializedName("full_synced")
    public boolean fullSynced;

    @SerializedName("nickname")
    public String nickName;

    @SerializedName("platform_name")
    public String patformName;
    public static final Parcelable.Creator<PlatformInfo> CREATOR = new C445510HSg(PlatformInfo.class);
    public static final ProtoAdapter<PlatformInfo> ADAPTER = new ProtobufPlatformSyncStatusStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.patformName);
        parcel.writeString(this.nickName);
        parcel.writeByte(this.fullSynced ? (byte) 1 : (byte) 0);
    }

    public PlatformInfo() {
    }

    public String getNickName() {
        return this.nickName;
    }

    public String getPatformName() {
        return this.patformName;
    }

    public boolean isFullSynced() {
        return this.fullSynced;
    }

    public void setFullSynced(boolean z) {
        this.fullSynced = z;
    }

    public void setNickName(String str) {
        this.nickName = str;
    }

    public void setPatformName(String str) {
        this.patformName = str;
    }

    public PlatformInfo(Parcel parcel) {
        boolean z;
        this.patformName = parcel.readString();
        this.nickName = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.fullSynced = z;
    }
}
