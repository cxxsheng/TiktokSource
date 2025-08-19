package com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.UserVirtualAnimAvatarStruct;
import com.ss.ugc.aweme.UserVirtualCharacterStruct;
import com.ss.ugc.aweme.UserVirtualEmotionStruct;

/* loaded from: classes31.dex */
public final class VirtualAvatarGuest implements Parcelable {
    public static final Parcelable.Creator<VirtualAvatarGuest> CREATOR = new C445510HSg(VirtualAvatarGuest.class);

    @SerializedName("virtual_avatar")
    public UserVirtualCharacterStruct a;

    @SerializedName("virtual_emotion")
    public UserVirtualEmotionStruct b;

    @SerializedName("virtual_avatar_without_emotion")
    public UserVirtualAnimAvatarStruct c;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.a, i);
        parcel.writeParcelable(this.b, i);
        parcel.writeParcelable(this.c, i);
    }

    public VirtualAvatarGuest() {
    }

    public final UserVirtualCharacterStruct LIZ() {
        return this.a;
    }

    public final UserVirtualEmotionStruct LIZIZ() {
        return this.b;
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public final void LIZJ(UserVirtualCharacterStruct userVirtualCharacterStruct) {
        this.a = userVirtualCharacterStruct;
    }

    public final void LIZLLL(UserVirtualEmotionStruct userVirtualEmotionStruct) {
        this.b = userVirtualEmotionStruct;
    }

    public VirtualAvatarGuest(Parcel parcel) {
        this.a = (UserVirtualCharacterStruct) parcel.readParcelable(UserVirtualCharacterStruct.class.getClassLoader());
        this.b = (UserVirtualEmotionStruct) parcel.readParcelable(UserVirtualEmotionStruct.class.getClassLoader());
        this.c = (UserVirtualAnimAvatarStruct) parcel.readParcelable(UserVirtualAnimAvatarStruct.class.getClassLoader());
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof VirtualAvatarGuest)) {
            return false;
        }
        VirtualAvatarGuest virtualAvatarGuest = (VirtualAvatarGuest) obj;
        UserVirtualCharacterStruct userVirtualCharacterStruct = virtualAvatarGuest.a;
        UserVirtualCharacterStruct userVirtualCharacterStruct2 = this.a;
        if (userVirtualCharacterStruct == null) {
            if (userVirtualCharacterStruct2 != null) {
                return false;
            }
        } else if (!userVirtualCharacterStruct.equals(userVirtualCharacterStruct2)) {
            return false;
        }
        UserVirtualEmotionStruct userVirtualEmotionStruct = virtualAvatarGuest.b;
        UserVirtualEmotionStruct userVirtualEmotionStruct2 = this.b;
        if (userVirtualEmotionStruct == null) {
            if (userVirtualEmotionStruct2 != null) {
                return false;
            }
        } else if (!userVirtualEmotionStruct.equals(userVirtualEmotionStruct2)) {
            return false;
        }
        UserVirtualAnimAvatarStruct userVirtualAnimAvatarStruct = virtualAvatarGuest.c;
        UserVirtualAnimAvatarStruct userVirtualAnimAvatarStruct2 = this.c;
        if (userVirtualAnimAvatarStruct == null) {
            if (userVirtualAnimAvatarStruct2 != null) {
                return false;
            }
        } else if (!userVirtualAnimAvatarStruct.equals(userVirtualAnimAvatarStruct2)) {
            return false;
        }
        return true;
    }
}
