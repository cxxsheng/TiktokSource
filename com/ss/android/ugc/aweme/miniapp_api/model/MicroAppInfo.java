package com.ss.android.ugc.aweme.miniapp_api.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.model.MiniAppCard;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes40.dex */
public class MicroAppInfo implements Serializable, Parcelable {

    @SerializedName(Constants.APP_ID)
    public String appId;

    @SerializedName(MiPushMessage.KEY_DESC)
    public String desc;

    @SerializedName("icon")
    public String icon;

    @SerializedName("card")
    public MiniAppCard miniAppCard;

    @SerializedName("app_name")
    public String name;

    @SerializedName("orientation")
    public int orientation;

    @SerializedName("schema")
    public String schema;

    @SerializedName("state")
    public int state;

    @SerializedName("summary")
    public String summary;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("type")
    public int type;

    @SerializedName("web_url")
    public String webUrl;
    public static final Parcelable.Creator<MicroAppInfo> CREATOR = new C445510HSg(MicroAppInfo.class);
    public static final ProtoAdapter<MicroAppInfo> ADAPTER = new ProtobufMicroAppStructV2Adapter();

    public interface IMicroAppType {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.appId);
        parcel.writeString(this.name);
        parcel.writeString(this.icon);
        parcel.writeInt(this.type);
        parcel.writeInt(this.orientation);
        parcel.writeInt(this.state);
        parcel.writeString(this.summary);
        parcel.writeString(this.schema);
        parcel.writeString(this.title);
        parcel.writeString(this.desc);
        parcel.writeParcelable(this.miniAppCard, i);
        parcel.writeString(this.webUrl);
    }

    public MicroAppInfo() {
    }

    public String getAppId() {
        return this.appId;
    }

    public String getDesc() {
        return this.desc;
    }

    public String getIcon() {
        return this.icon;
    }

    public MiniAppCard getMiniAppCard() {
        return this.miniAppCard;
    }

    public String getName() {
        return this.name;
    }

    public int getOrientation() {
        return this.orientation;
    }

    public String getSchema() {
        return this.schema;
    }

    public int getState() {
        return this.state;
    }

    public String getSummary() {
        return this.summary;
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

    public boolean isApp() {
        int i = this.type;
        if (i == 1 || i == 3) {
            return true;
        }
        return false;
    }

    public boolean isGame() {
        if (this.type == 2) {
            return true;
        }
        return false;
    }

    public void setAppId(String str) {
        this.appId = str;
    }

    public void setDesc(String str) {
        this.desc = str;
    }

    public void setIcon(String str) {
        this.icon = str;
    }

    public void setMiniAppCard(MiniAppCard miniAppCard) {
        this.miniAppCard = miniAppCard;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setOrientation(int i) {
        this.orientation = i;
    }

    public void setSchema(String str) {
        this.schema = str;
    }

    public void setState(int i) {
        this.state = i;
    }

    public void setSummary(String str) {
        this.summary = str;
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

    public MicroAppInfo(Parcel parcel) {
        this.appId = parcel.readString();
        this.name = parcel.readString();
        this.icon = parcel.readString();
        this.type = parcel.readInt();
        this.orientation = parcel.readInt();
        this.state = parcel.readInt();
        this.summary = parcel.readString();
        this.schema = parcel.readString();
        this.title = parcel.readString();
        this.desc = parcel.readString();
        this.miniAppCard = (MiniAppCard) parcel.readParcelable(MiniAppCard.class.getClassLoader());
        this.webUrl = parcel.readString();
    }
}
