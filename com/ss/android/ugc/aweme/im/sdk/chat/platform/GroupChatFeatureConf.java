package com.ss.android.ugc.aweme.im.sdk.chat.platform;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public final class GroupChatFeatureConf implements Serializable, Parcelable {
    public static final Parcelable.Creator<GroupChatFeatureConf> CREATOR = new C445510HSg(GroupChatFeatureConf.class);

    @SerializedName("edit_role_list")
    public final List<Integer> editList;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Map<String, String> ext;

    @SerializedName("show_role_list")
    public final List<Integer> showList;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeList(this.showList);
        parcel.writeList(this.editList);
        parcel.writeMap(this.ext);
    }

    public GroupChatFeatureConf() {
    }

    public final List<Integer> getEditList() {
        return this.editList;
    }

    public final Map<String, String> getExt() {
        return this.ext;
    }

    public final List<Integer> getShowList() {
        return this.showList;
    }

    public GroupChatFeatureConf(Parcel parcel) {
        this.showList = parcel.readArrayList(GroupChatFeatureConf.class.getClassLoader());
        this.editList = parcel.readArrayList(GroupChatFeatureConf.class.getClassLoader());
        this.ext = parcel.readHashMap(GroupChatFeatureConf.class.getClassLoader());
    }
}
