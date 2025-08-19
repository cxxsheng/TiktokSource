package com.ss.android.ugc.aweme.feed.model.xigua;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes49.dex */
public class XiGuaTaskStruct implements Serializable, Parcelable {
    public static final long serialVersionUID = 18;

    @SerializedName("desc")
    public String desc;

    @SerializedName("entrance_url")
    public String entranceUrl;

    @SerializedName("icon_url")
    public String iconUrl;

    @SerializedName("is_xigua_task")
    public boolean isXiGuaTask;

    @SerializedName("jump_url")
    public String jumpUrl;

    @SerializedName("switch_type")
    public int switchType;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;
    public static final Parcelable.Creator<XiGuaTaskStruct> CREATOR = new C445510HSg(XiGuaTaskStruct.class);
    public static final ProtoAdapter<XiGuaTaskStruct> ADAPTER = new ProtobufXiguaTaskStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.isXiGuaTask ? (byte) 1 : (byte) 0);
        parcel.writeString(this.jumpUrl);
        parcel.writeString(this.title);
        parcel.writeString(this.desc);
        parcel.writeString(this.iconUrl);
        parcel.writeString(this.entranceUrl);
        parcel.writeInt(this.switchType);
    }

    public XiGuaTaskStruct() {
    }

    public String getDesc() {
        return this.desc;
    }

    public String getEntranceUrl() {
        return this.entranceUrl;
    }

    public String getIconUrl() {
        return this.iconUrl;
    }

    public String getJumpUrl() {
        return this.jumpUrl;
    }

    public String getTitle() {
        return this.title;
    }

    public boolean isXiGuaTask() {
        return this.isXiGuaTask;
    }

    public void setDesc(String str) {
        this.desc = str;
    }

    public void setEntranceUrl(String str) {
        this.entranceUrl = str;
    }

    public void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public void setJumpUrl(String str) {
        this.jumpUrl = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setXiGuaTask(boolean z) {
        this.isXiGuaTask = z;
    }

    public XiGuaTaskStruct(Parcel parcel) {
        boolean z;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isXiGuaTask = z;
        this.jumpUrl = parcel.readString();
        this.title = parcel.readString();
        this.desc = parcel.readString();
        this.iconUrl = parcel.readString();
        this.entranceUrl = parcel.readString();
        this.switchType = parcel.readInt();
    }
}
