package com.ss.android.ugc.aweme.im.sdk.chat.platform;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes2.dex */
public final class GroupChatUIItemConf implements Serializable, Parcelable {
    public static final Parcelable.Creator<GroupChatUIItemConf> CREATOR = new C445510HSg(GroupChatUIItemConf.class);

    @SerializedName("feature_id")
    public final String featureID;

    @SerializedName("sub_title")
    public final String featureSubTitle;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String featureTitle;

    @SerializedName("sub_item_list")
    public final List<GroupChatUIItemConf> subItemList;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.featureID);
        parcel.writeString(this.featureTitle);
        parcel.writeString(this.featureSubTitle);
        parcel.writeTypedList(this.subItemList);
    }

    public final String getFeatureID() {
        return this.featureID;
    }

    public final String getFeatureSubTitle() {
        return this.featureSubTitle;
    }

    public final String getFeatureTitle() {
        return this.featureTitle;
    }

    public final List<GroupChatUIItemConf> getSubItemList() {
        return this.subItemList;
    }

    public GroupChatUIItemConf() {
        this.featureID = "";
        this.featureTitle = "";
    }

    public GroupChatUIItemConf(Parcel parcel) {
        this.featureID = "";
        this.featureTitle = "";
        this.featureID = parcel.readString();
        this.featureTitle = parcel.readString();
        this.featureSubTitle = parcel.readString();
        this.subItemList = parcel.createTypedArrayList(CREATOR);
    }
}
