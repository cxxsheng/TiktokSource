package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes42.dex */
public final class UserVirtualCharacterStruct implements Serializable, Parcelable {
    public static final long serialVersionUID = 0;

    @SerializedName("avatar_version")
    public long avatarVersion;

    @SerializedName("update_at")
    public long update_timestamp;

    @SerializedName("use_virtual_avatar")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public boolean useVirtualAvatar;

    @SerializedName("version")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public long version;

    @SerializedName("virtual_anim_avatar")
    @WireField(adapter = "com.ss.ugc.aweme.UserVirtualAnimAvatarStruct#ADAPTER", tag = 1)
    public UserVirtualAnimAvatarStruct virtualAnimAvatar;

    @SerializedName("virtual_avatar")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 2)
    public UrlModel virtualAvatar;
    public static final Parcelable.Creator<UserVirtualCharacterStruct> CREATOR = new C445510HSg(UserVirtualCharacterStruct.class);
    public static final ProtoAdapter<UserVirtualCharacterStruct> ADAPTER = new ProtobufUserVirtualCharacterStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.virtualAnimAvatar, i);
        parcel.writeParcelable(this.virtualAvatar, i);
        parcel.writeLong(this.version);
        parcel.writeByte(this.useVirtualAvatar ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.update_timestamp);
        parcel.writeLong(this.avatarVersion);
    }

    public UserVirtualCharacterStruct() {
    }

    public UserVirtualCharacterStruct(Parcel parcel) {
        boolean z;
        this.virtualAnimAvatar = (UserVirtualAnimAvatarStruct) parcel.readParcelable(UserVirtualAnimAvatarStruct.class.getClassLoader());
        this.virtualAvatar = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.version = parcel.readLong();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.useVirtualAvatar = z;
        this.update_timestamp = parcel.readLong();
        this.avatarVersion = parcel.readLong();
    }
}
