package com.ss.android.ugc.aweme.aigc.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.aigc.model.AICreationInfiniAvatar;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.tt.miniapphost.AppbrandHostConstants;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AICreationInfiniAvatar implements Parcelable, Serializable {
    public static final Parcelable.Creator<AICreationInfiniAvatar> CREATOR = new Parcelable.Creator<AICreationInfiniAvatar>() { // from class: X.0GJ6
        @Override // android.os.Parcelable.Creator
        public final AICreationInfiniAvatar[] newArray(int i) {
            return new AICreationInfiniAvatar[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AICreationInfiniAvatar createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AICreationInfiniAvatar(parcel.readString(), parcel.readString(), parcel.readInt());
        }
    };

    @SerializedName("gender")
    public final int gender;

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public final String path;

    @SerializedName("url")
    public final String url;

    public final Object[] LIZ() {
        return new Object[]{this.path, this.url, Integer.valueOf(this.gender)};
    }

    public final AICreationInfiniAvatar copy(String path, String url, int i) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(url, "url");
        return new AICreationInfiniAvatar(path, url, i);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AICreationInfiniAvatar) {
            return CheckNpe.checkEqual(((AICreationInfiniAvatar) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AICreationInfiniAvatar:%s,%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.path);
        dest.writeString(this.url);
        dest.writeInt(this.gender);
    }

    public final int getGender() {
        return this.gender;
    }

    public final String getPath() {
        return this.path;
    }

    public final String getUrl() {
        return this.url;
    }

    public AICreationInfiniAvatar(String path, String url, int i) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(url, "url");
        this.path = path;
        this.url = url;
        this.gender = i;
    }
}
