package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ProfileComponentInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<ProfileComponentInfo> CREATOR = new C445510HSg(ProfileComponentInfo.class);

    @SerializedName("component_punish_info_list")
    public final List<ProfileComponentPunishInfo> punishInfo;

    public ProfileComponentInfo(Parcel parcel) {
        this.punishInfo = parcel.createTypedArrayList(ProfileComponentPunishInfo.CREATOR);
    }

    public final ProfileComponentInfo copy(List<ProfileComponentPunishInfo> list) {
        return new ProfileComponentInfo(list);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ProfileComponentInfo) && Intrinsics.areEqual(this.punishInfo, ((ProfileComponentInfo) obj).punishInfo);
    }

    public int hashCode() {
        List<ProfileComponentPunishInfo> list = this.punishInfo;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProfileComponentInfo(punishInfo=");
        sb.append(this.punishInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.punishInfo);
    }

    public final List<ProfileComponentPunishInfo> getPunishInfo() {
        return this.punishInfo;
    }

    public ProfileComponentInfo(List<ProfileComponentPunishInfo> list) {
        this.punishInfo = list;
    }
}
