package com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.UserVirtualAnimAvatarStruct;
import com.ss.ugc.aweme.UserVirtualCharacterStruct;
import com.ss.ugc.aweme.UserVirtualEmotionStruct;

/* loaded from: classes31.dex */
public final class VirtualAvatarHost implements Parcelable {
    public static final Parcelable.Creator<VirtualAvatarHost> CREATOR = new C445510HSg(VirtualAvatarHost.class);

    @SerializedName("has_virtual_avatar_entrance")
    public boolean a;

    @SerializedName("entrance_url")
    public String b;

    @SerializedName("virtual_avatar")
    public UserVirtualCharacterStruct c;

    @SerializedName("virtual_emotion")
    public UserVirtualEmotionStruct d;

    @SerializedName("virtual_avatar_without_emotion")
    public UserVirtualAnimAvatarStruct e;

    public final void LIZLLL() {
        this.a = false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.a ? (byte) 1 : (byte) 0);
        parcel.writeString(this.b);
        parcel.writeParcelable(this.c, i);
        parcel.writeParcelable(this.d, i);
        parcel.writeParcelable(this.e, i);
    }

    public final boolean LIZ() {
        return this.a;
    }

    public final UserVirtualCharacterStruct LIZIZ() {
        return this.c;
    }

    public final UserVirtualEmotionStruct LIZJ() {
        return this.d;
    }

    public VirtualAvatarHost() {
        this.b = "";
    }

    public VirtualAvatarHost(Parcel parcel) {
        boolean z;
        this.b = "";
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.a = z;
        this.b = parcel.readString();
        this.c = (UserVirtualCharacterStruct) parcel.readParcelable(UserVirtualCharacterStruct.class.getClassLoader());
        this.d = (UserVirtualEmotionStruct) parcel.readParcelable(UserVirtualEmotionStruct.class.getClassLoader());
        this.e = (UserVirtualAnimAvatarStruct) parcel.readParcelable(UserVirtualAnimAvatarStruct.class.getClassLoader());
    }
}
