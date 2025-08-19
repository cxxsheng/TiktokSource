package com.ss.android.ugc.aweme.music.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class LunaUserInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<LunaUserInfo> CREATOR = new C445510HSg(LunaUserInfo.class);

    @SerializedName("is_favorite")
    public boolean isFavorite;

    @SerializedName("is_luna_user")
    public boolean isLunaUser;

    @SerializedName("mapping_song_id_str")
    public String mappingSongIdStr;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.isLunaUser ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isFavorite ? (byte) 1 : (byte) 0);
        parcel.writeString(this.mappingSongIdStr);
    }

    public final String getMappingSongIdStr() {
        return this.mappingSongIdStr;
    }

    public final boolean isFavorite() {
        return this.isFavorite;
    }

    public final boolean isLunaUser() {
        return this.isLunaUser;
    }

    public LunaUserInfo() {
        this.mappingSongIdStr = "";
    }

    public final void setFavorite(boolean z) {
        this.isFavorite = z;
    }

    public final void setLunaUser(boolean z) {
        this.isLunaUser = z;
    }

    public final void setMappingSongIdStr(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mappingSongIdStr = str;
    }

    public LunaUserInfo(Parcel parcel) {
        boolean z;
        this.mappingSongIdStr = "";
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isLunaUser = z;
        this.isFavorite = parcel.readByte() != 0;
        this.mappingSongIdStr = parcel.readString();
    }
}
