package com.ss.android.ugc.aweme.emoji.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes6.dex */
public final class Author implements Serializable, Parcelable {
    public static final Parcelable.Creator<Author> CREATOR = new C445510HSg(Author.class);

    @SerializedName("avatar_url")
    public String avatarUrl;

    @SerializedName(MiPushMessage.KEY_DESC)
    public String description;

    @SerializedName("name")
    public String name;

    @SerializedName("not_from_aweme")
    public boolean notFromAweme;

    @SerializedName("sec_uid")
    public String secUid;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.secUid);
        parcel.writeString(this.name);
        parcel.writeString(this.description);
        parcel.writeString(this.avatarUrl);
        parcel.writeByte(this.notFromAweme ? (byte) 1 : (byte) 0);
    }

    public Author() {
    }

    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getName() {
        return this.name;
    }

    public final boolean getNotFromAweme() {
        return this.notFromAweme;
    }

    public final String getSecUid() {
        return this.secUid;
    }

    public final void setAvatarUrl(String str) {
        this.avatarUrl = str;
    }

    public final void setDescription(String str) {
        this.description = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setNotFromAweme(boolean z) {
        this.notFromAweme = z;
    }

    public final void setSecUid(String str) {
        this.secUid = str;
    }

    public Author(Parcel parcel) {
        boolean z;
        this.secUid = parcel.readString();
        this.name = parcel.readString();
        this.description = parcel.readString();
        this.avatarUrl = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.notFromAweme = z;
    }
}
