package com.ss.android.ugc.aweme.im.sdk.chat.platform;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes12.dex */
public final class GroupConfig implements Serializable, Parcelable {
    public static final Parcelable.Creator<GroupConfig> CREATOR = new C445510HSg(GroupConfig.class);

    @SerializedName("group_setting_config_map")
    public final Map<String, GroupSettingConfig> groupConfigMap;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeMap(this.groupConfigMap);
    }

    public GroupConfig() {
    }

    public final Map<String, GroupSettingConfig> getGroupConfigMap() {
        return this.groupConfigMap;
    }

    public GroupConfig(Parcel parcel) {
        this.groupConfigMap = parcel.readHashMap(GroupConfig.class.getClassLoader());
    }
}
