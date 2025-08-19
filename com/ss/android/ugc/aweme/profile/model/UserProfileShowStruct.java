package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class UserProfileShowStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<UserProfileShowStruct> CREATOR = new C445510HSg(UserProfileShowStruct.class);

    @SerializedName("before_douyin_id_identify_auth_info")
    public final ShowIdentifyAuthInfo identifyAuthInfoBeforeDouyinId;

    @SerializedName("identify_auth_infos")
    public final List<ShowIdentifyAuthInfo> identifyAuthInfos;

    public final UserProfileShowStruct copy(List<ShowIdentifyAuthInfo> list, ShowIdentifyAuthInfo showIdentifyAuthInfo) {
        return new UserProfileShowStruct(list, showIdentifyAuthInfo);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserProfileShowStruct)) {
            return false;
        }
        UserProfileShowStruct userProfileShowStruct = (UserProfileShowStruct) obj;
        return Intrinsics.areEqual(this.identifyAuthInfos, userProfileShowStruct.identifyAuthInfos) && Intrinsics.areEqual(this.identifyAuthInfoBeforeDouyinId, userProfileShowStruct.identifyAuthInfoBeforeDouyinId);
    }

    public int hashCode() {
        List<ShowIdentifyAuthInfo> list = this.identifyAuthInfos;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        ShowIdentifyAuthInfo showIdentifyAuthInfo = this.identifyAuthInfoBeforeDouyinId;
        return iHashCode + (showIdentifyAuthInfo != null ? showIdentifyAuthInfo.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserProfileShowStruct(identifyAuthInfos=");
        sb.append(this.identifyAuthInfos);
        sb.append(", identifyAuthInfoBeforeDouyinId=");
        sb.append(this.identifyAuthInfoBeforeDouyinId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.identifyAuthInfos);
        parcel.writeParcelable(this.identifyAuthInfoBeforeDouyinId, i);
    }

    public final ShowIdentifyAuthInfo getIdentifyAuthInfoBeforeDouyinId() {
        return this.identifyAuthInfoBeforeDouyinId;
    }

    public final List<ShowIdentifyAuthInfo> getIdentifyAuthInfos() {
        return this.identifyAuthInfos;
    }

    public UserProfileShowStruct() {
        this(null, null);
    }

    public UserProfileShowStruct(Parcel parcel) {
        this(null, null);
        this.identifyAuthInfos = parcel.createTypedArrayList(ShowIdentifyAuthInfo.CREATOR);
        this.identifyAuthInfoBeforeDouyinId = (ShowIdentifyAuthInfo) parcel.readParcelable(ShowIdentifyAuthInfo.class.getClassLoader());
    }

    public UserProfileShowStruct(List<ShowIdentifyAuthInfo> list, ShowIdentifyAuthInfo showIdentifyAuthInfo) {
        this.identifyAuthInfos = list;
        this.identifyAuthInfoBeforeDouyinId = showIdentifyAuthInfo;
    }
}
