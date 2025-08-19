package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ProfileComponentPunishInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<ProfileComponentPunishInfo> CREATOR = new C445510HSg(ProfileComponentPunishInfo.class);

    @SerializedName("component_type")
    public final int componentType;

    @SerializedName("disable")
    public final Boolean disable;

    public ProfileComponentPunishInfo(Parcel parcel) {
        Boolean boolValueOf;
        this.componentType = parcel.readInt();
        if (parcel.readByte() == 0) {
            boolValueOf = null;
        } else {
            boolValueOf = Boolean.valueOf(parcel.readByte() != 0);
        }
        this.disable = boolValueOf;
    }

    public final ProfileComponentPunishInfo copy(int i, Boolean bool) {
        return new ProfileComponentPunishInfo(i, bool);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProfileComponentPunishInfo)) {
            return false;
        }
        ProfileComponentPunishInfo profileComponentPunishInfo = (ProfileComponentPunishInfo) obj;
        return this.componentType == profileComponentPunishInfo.componentType && Intrinsics.areEqual(this.disable, profileComponentPunishInfo.disable);
    }

    public int hashCode() {
        int i = this.componentType * 31;
        Boolean bool = this.disable;
        return i + (bool == null ? 0 : bool.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProfileComponentPunishInfo(componentType=");
        sb.append(this.componentType);
        sb.append(", disable=");
        sb.append(this.disable);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        byte b;
        parcel.writeInt(this.componentType);
        if (this.disable == null) {
            b = 0;
        } else {
            parcel.writeByte((byte) 1);
            b = this.disable.booleanValue() ? (byte) 1 : (byte) 0;
        }
        parcel.writeByte(b);
    }

    public final int getComponentType() {
        return this.componentType;
    }

    public final Boolean getDisable() {
        return this.disable;
    }

    public ProfileComponentPunishInfo(int i, Boolean bool) {
        this.componentType = i;
        this.disable = bool;
    }
}
