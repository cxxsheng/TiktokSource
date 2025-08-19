package com.ss.android.ugc.aweme.discover.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes22.dex */
public class TaskAnchorInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<TaskAnchorInfo> CREATOR = new C445510HSg(TaskAnchorInfo.class);

    @SerializedName("can_modify_anchor")
    public boolean canModifyAnchor;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName("icon")
    public UrlModel icon;

    @SerializedName("id")
    public String id;

    @SerializedName("mp_url")
    public String mpUrl;

    @SerializedName("open_url")
    public String openUrl;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("type")
    public int type;

    @SerializedName("web_url")
    public String webUrl;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.type);
        parcel.writeString(this.id);
        parcel.writeString(this.content);
        parcel.writeParcelable(this.icon, i);
        parcel.writeString(this.title);
        parcel.writeString(this.openUrl);
        parcel.writeString(this.mpUrl);
        parcel.writeString(this.webUrl);
        parcel.writeByte(this.canModifyAnchor ? (byte) 1 : (byte) 0);
    }

    public boolean getCanModifyAnchor() {
        return this.canModifyAnchor;
    }

    public String getContent() {
        return this.content;
    }

    public UrlModel getIcon() {
        return this.icon;
    }

    public String getId() {
        return this.id;
    }

    public String getMpUrl() {
        return this.mpUrl;
    }

    public String getOpenUrl() {
        return this.openUrl;
    }

    public String getTitle() {
        return this.title;
    }

    public int getType() {
        return this.type;
    }

    public String getWebUrl() {
        return this.webUrl;
    }

    public TaskAnchorInfo() {
        this.type = -1;
    }

    public void setCanModifyAnchor(boolean z) {
        this.canModifyAnchor = z;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setIcon(UrlModel urlModel) {
        this.icon = urlModel;
    }

    public void setId(String str) {
        this.id = str;
    }

    public void setMpUrl(String str) {
        this.mpUrl = str;
    }

    public void setOpenUrl(String str) {
        this.openUrl = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setType(int i) {
        this.type = i;
    }

    public void setWebUrl(String str) {
        this.webUrl = str;
    }

    public TaskAnchorInfo(Parcel parcel) {
        boolean z;
        this.type = -1;
        this.type = parcel.readInt();
        this.id = parcel.readString();
        this.content = parcel.readString();
        this.icon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.title = parcel.readString();
        this.openUrl = parcel.readString();
        this.mpUrl = parcel.readString();
        this.webUrl = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.canModifyAnchor = z;
    }
}
