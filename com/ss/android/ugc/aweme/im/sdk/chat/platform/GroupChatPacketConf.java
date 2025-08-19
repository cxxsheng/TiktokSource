package com.ss.android.ugc.aweme.im.sdk.chat.platform;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes2.dex */
public final class GroupChatPacketConf implements Serializable, Parcelable {
    public static final Parcelable.Creator<GroupChatPacketConf> CREATOR = new C445510HSg(GroupChatPacketConf.class);

    @SerializedName("edit_role_list")
    public final List<Integer> editList;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String groupTitle;

    @SerializedName("item_list")
    public List<GroupChatUIItemConf> itemList;

    @SerializedName("packet_id")
    public int packetId;

    @SerializedName("show_role_list")
    public List<Integer> showList;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.groupTitle);
        parcel.writeList(this.showList);
        parcel.writeInt(this.packetId);
        parcel.writeList(this.editList);
        parcel.writeTypedList(this.itemList);
    }

    public GroupChatPacketConf() {
    }

    public final List<Integer> getEditList() {
        return this.editList;
    }

    public final String getGroupTitle() {
        return this.groupTitle;
    }

    public final List<GroupChatUIItemConf> getItemList() {
        return this.itemList;
    }

    public final int getPacketId() {
        return this.packetId;
    }

    public final List<Integer> getShowList() {
        return this.showList;
    }

    public final void setGroupTitle(String str) {
        this.groupTitle = str;
    }

    public final void setItemList(List<GroupChatUIItemConf> list) {
        this.itemList = list;
    }

    public final void setPacketId(int i) {
        this.packetId = i;
    }

    public final void setShowList(List<Integer> list) {
        this.showList = list;
    }

    public GroupChatPacketConf(Parcel parcel) {
        this.groupTitle = parcel.readString();
        this.showList = parcel.readArrayList(GroupChatPacketConf.class.getClassLoader());
        this.packetId = parcel.readInt();
        this.editList = parcel.readArrayList(GroupChatPacketConf.class.getClassLoader());
        this.itemList = parcel.createTypedArrayList(GroupChatUIItemConf.CREATOR);
    }
}
