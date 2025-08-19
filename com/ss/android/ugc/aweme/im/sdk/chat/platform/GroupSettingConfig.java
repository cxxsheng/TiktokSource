package com.ss.android.ugc.aweme.im.sdk.chat.platform;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes12.dex */
public final class GroupSettingConfig implements Serializable, Parcelable {
    public static final Parcelable.Creator<GroupSettingConfig> CREATOR = new C445510HSg(GroupSettingConfig.class);

    @SerializedName("group_setting_item_map")
    public final Map<String, GroupSettingItem> configItemMap;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeMap(this.configItemMap);
    }

    public GroupSettingConfig() {
    }

    public final Map<String, GroupSettingItem> getConfigItemMap() {
        return this.configItemMap;
    }

    public GroupSettingConfig(Parcel parcel) {
        this.configItemMap = parcel.readHashMap(GroupSettingConfig.class.getClassLoader());
    }
}
