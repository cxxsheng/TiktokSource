package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes2.dex */
public final class LinkAreaInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<LinkAreaInfo> CREATOR = new C445510HSg(LinkAreaInfo.class);

    @SerializedName("extra_info")
    public Map<String, String> extraInfo;

    @SerializedName("link_item_type")
    public int linkItemType;

    @SerializedName("schema")
    public String schema;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.linkItemType);
        parcel.writeString(this.title);
        parcel.writeString(this.schema);
        parcel.writeMap(this.extraInfo);
    }

    public final Map<String, String> getExtraInfo() {
        return this.extraInfo;
    }

    public final int getLinkItemType() {
        return this.linkItemType;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getTitle() {
        return this.title;
    }

    public LinkAreaInfo() {
        this.title = "";
        this.schema = "";
    }

    public final void setExtraInfo(Map<String, String> map) {
        this.extraInfo = map;
    }

    public final void setLinkItemType(int i) {
        this.linkItemType = i;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public LinkAreaInfo(Parcel parcel) {
        this.title = "";
        this.schema = "";
        this.linkItemType = parcel.readInt();
        this.title = parcel.readString();
        this.schema = parcel.readString();
        this.extraInfo = parcel.readHashMap(LinkAreaInfo.class.getClassLoader());
    }
}
