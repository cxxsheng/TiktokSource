package com.ss.android.ugc.aweme.im.sdk.chat.platform;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* loaded from: classes2.dex */
public final class GroupChatFeatureMap implements Parcelable {
    public static final Parcelable.Creator<GroupChatFeatureMap> CREATOR = new C445510HSg(GroupChatFeatureMap.class);

    @SerializedName("feature_map")
    public final Map<String, GroupChatFeatureConf> a;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeMap(this.a);
    }

    public GroupChatFeatureMap() {
    }

    public final Map<String, GroupChatFeatureConf> LIZ() {
        return this.a;
    }

    public GroupChatFeatureMap(Parcel parcel) {
        this.a = parcel.readHashMap(GroupChatFeatureMap.class.getClassLoader());
    }
}
