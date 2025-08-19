package com.ss.android.ugc.aweme.im.sdk.chat.platform;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes2.dex */
public final class GroupChatLayoutConf implements Parcelable {
    public static final Parcelable.Creator<GroupChatLayoutConf> CREATOR = new C445510HSg(GroupChatLayoutConf.class);

    @SerializedName("packet_list")
    public List<GroupChatPacketConf> a;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.a);
    }

    public GroupChatLayoutConf() {
    }

    public final List<GroupChatPacketConf> LIZ() {
        return this.a;
    }

    public final void LIZIZ(List<GroupChatPacketConf> list) {
        this.a = list;
    }

    public GroupChatLayoutConf(Parcel parcel) {
        this.a = parcel.createTypedArrayList(GroupChatPacketConf.CREATOR);
    }
}
