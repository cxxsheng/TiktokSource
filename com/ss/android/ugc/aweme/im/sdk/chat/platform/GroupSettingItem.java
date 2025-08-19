package com.ss.android.ugc.aweme.im.sdk.chat.platform;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* loaded from: classes33.dex */
public final class GroupSettingItem implements Serializable, Parcelable {
    public static final Parcelable.Creator<GroupSettingItem> CREATOR = new C445510HSg(GroupSettingItem.class);

    @SerializedName("desc")
    public String desc;

    @SerializedName("is_edit")
    public List<Integer> editList;

    @SerializedName("ext")
    public Map<String, String> ext;

    @SerializedName("is_show")
    public List<Integer> showList;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.desc);
        parcel.writeMap(this.ext);
        parcel.writeList(this.showList);
        parcel.writeList(this.editList);
    }

    public GroupSettingItem() {
    }

    public final String getDesc() {
        return this.desc;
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

    public final void setDesc(String str) {
        this.desc = str;
    }

    public final void setEditList(List<Integer> list) {
        this.editList = list;
    }

    public final void setExt(Map<String, String> map) {
        this.ext = map;
    }

    public final void setShowList(List<Integer> list) {
        this.showList = list;
    }

    public GroupSettingItem(Parcel parcel) {
        this.desc = parcel.readString();
        this.ext = parcel.readHashMap(GroupSettingItem.class.getClassLoader());
        this.showList = parcel.readArrayList(GroupSettingItem.class.getClassLoader());
        this.editList = parcel.readArrayList(GroupSettingItem.class.getClassLoader());
    }
}
