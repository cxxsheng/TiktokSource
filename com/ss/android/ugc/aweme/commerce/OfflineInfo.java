package com.ss.android.ugc.aweme.commerce;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.utils.StringJsonAdapterFactory;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* loaded from: classes33.dex */
public class OfflineInfo implements Serializable, Parcelable {

    @SerializedName("action")
    public String action;

    @SerializedName("background_color_dark")
    public String backgroundColorDark;

    @SerializedName("background_color_light")
    public String backgroundColorLight;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    @JsonAdapter(StringJsonAdapterFactory.class)
    public Content content;

    @SerializedName("disable_enter_edit_page")
    public boolean disableEnterEditPage;

    @SerializedName("icon_url_dark")
    public String iconUrlDark;

    @SerializedName("icon_url_light")
    public String iconUrlLight;
    public boolean isNeedOpen;

    @SerializedName("link_type")
    public String linkType;

    @SerializedName("mob_params")
    public String mobParams;

    @SerializedName("offline_info_type")
    public int offlineInfoType;

    @SerializedName("offline_subtype")
    public int offlineSubtype;

    @SerializedName("text")
    public String text;

    @SerializedName("text_color_dark")
    public String textColorDark;

    @SerializedName("text_color_light")
    public String textColorLight;
    public static final Parcelable.Creator<OfflineInfo> CREATOR = new C445510HSg(OfflineInfo.class);
    public static final ProtoAdapter<OfflineInfo> ADAPTER = new ProtobufOfflineInfoStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.offlineInfoType);
        parcel.writeString(this.text);
        parcel.writeString(this.action);
        parcel.writeInt(this.offlineSubtype);
        parcel.writeString(this.linkType);
        parcel.writeParcelable(this.content, i);
        parcel.writeString(this.iconUrlLight);
        parcel.writeString(this.iconUrlDark);
        parcel.writeString(this.textColorLight);
        parcel.writeString(this.textColorDark);
        parcel.writeString(this.backgroundColorLight);
        parcel.writeString(this.backgroundColorDark);
        parcel.writeByte(this.disableEnterEditPage ? (byte) 1 : (byte) 0);
        parcel.writeString(this.mobParams);
        parcel.writeByte(this.isNeedOpen ? (byte) 1 : (byte) 0);
    }

    public static class Content implements Serializable, Parcelable {
        public static final Parcelable.Creator<Content> CREATOR = new C445510HSg(Content.class);

        @SerializedName("app_name")
        public String appName;

        @SerializedName(MiPushMessage.KEY_CONTENT)
        public String content;

        @SerializedName("need_query_pkg_info")
        public boolean needQueryPkgInfo;

        @SerializedName("phone_list")
        public List<Phone> phoneList;

        @SerializedName("pkg_name")
        public String pkgName;

        @SerializedName("poi_address")
        public String poiAddress;

        @SerializedName("poi_id")
        public String poiId;

        @SerializedName("poi_latitude")
        public double poiLatitude;

        @SerializedName("poi_longitude")
        public double poiLongitude;

        @SerializedName("poi_name")
        public String poiName;

        @SerializedName(MiPushMessage.KEY_TITLE)
        public String title;

        @SerializedName("type")
        public int type;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.title);
            parcel.writeString(this.content);
            parcel.writeString(this.poiId);
            parcel.writeString(this.poiName);
            parcel.writeString(this.poiAddress);
            parcel.writeDouble(this.poiLatitude);
            parcel.writeDouble(this.poiLongitude);
            parcel.writeTypedList(this.phoneList);
            parcel.writeByte(this.needQueryPkgInfo ? (byte) 1 : (byte) 0);
            parcel.writeString(this.pkgName);
            parcel.writeString(this.appName);
            parcel.writeInt(this.type);
        }

        public Content() {
        }

        public String getAppName() {
            return this.appName;
        }

        public String getContent() {
            return this.content;
        }

        public boolean getNeedQueryPkgInfo() {
            return this.needQueryPkgInfo;
        }

        public List<Phone> getPhoneList() {
            return this.phoneList;
        }

        public String getPkgName() {
            return this.pkgName;
        }

        public String getPoiAddress() {
            return this.poiAddress;
        }

        public String getPoiId() {
            return this.poiId;
        }

        public double getPoiLatitude() {
            return this.poiLatitude;
        }

        public double getPoiLongitude() {
            return this.poiLongitude;
        }

        public String getPoiName() {
            return this.poiName;
        }

        public String getTitle() {
            return this.title;
        }

        public int getType() {
            return this.type;
        }

        public void setAppName(String str) {
            this.appName = str;
        }

        public void setContent(String str) {
            this.content = str;
        }

        public void setNeedQueryPkgInfo(boolean z) {
            this.needQueryPkgInfo = z;
        }

        public void setPhoneList(List<Phone> list) {
            this.phoneList = list;
        }

        public void setPkgName(String str) {
            this.pkgName = str;
        }

        public void setPoiAddress(String str) {
            this.poiAddress = str;
        }

        public void setPoiId(String str) {
            this.poiId = str;
        }

        public void setPoiLatitude(double d) {
            this.poiLatitude = d;
        }

        public void setPoiLongitude(double d) {
            this.poiLongitude = d;
        }

        public void setPoiName(String str) {
            this.poiName = str;
        }

        public void setTitle(String str) {
            this.title = str;
        }

        public void setType(int i) {
            this.type = i;
        }

        public Content(Parcel parcel) {
            boolean z;
            this.title = parcel.readString();
            this.content = parcel.readString();
            this.poiId = parcel.readString();
            this.poiName = parcel.readString();
            this.poiAddress = parcel.readString();
            this.poiLatitude = parcel.readDouble();
            this.poiLongitude = parcel.readDouble();
            this.phoneList = parcel.createTypedArrayList(Phone.CREATOR);
            if (parcel.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            this.needQueryPkgInfo = z;
            this.pkgName = parcel.readString();
            this.appName = parcel.readString();
            this.type = parcel.readInt();
        }
    }

    public static class Phone implements Serializable, Parcelable {
        public static final Parcelable.Creator<Phone> CREATOR = new C445510HSg(Phone.class);

        @SerializedName("ab_args")
        public Map<String, Object> abArgs;

        @SerializedName("clue_account_id")
        public String clueAccountId;

        @SerializedName("clue_scene_type")
        public int clueSceneType;

        @SerializedName("encrypt_key")
        public String encryptKey;

        @SerializedName(MiPushMessage.KEY_EXTRA)
        public String extra;

        @SerializedName("phone")
        public String phone;

        @SerializedName("phone_id")
        public String phoneId;

        @SerializedName("schema")
        public String secretNumDialogUrl;

        @SerializedName("smart")
        public int smart;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.phone);
            parcel.writeInt(this.smart);
            parcel.writeString(this.phoneId);
            parcel.writeString(this.encryptKey);
            parcel.writeInt(this.clueSceneType);
            parcel.writeString(this.clueAccountId);
            parcel.writeString(this.extra);
            parcel.writeMap(this.abArgs);
            parcel.writeString(this.secretNumDialogUrl);
        }

        public Phone() {
        }

        public Map<String, Object> getAbArgs() {
            return this.abArgs;
        }

        public String getClueAccountId() {
            return this.clueAccountId;
        }

        public int getClueSceneType() {
            return this.clueSceneType;
        }

        public String getEncryptKey() {
            return this.encryptKey;
        }

        public String getExtra() {
            return this.extra;
        }

        public String getPhone() {
            return this.phone;
        }

        public String getPhoneId() {
            return this.phoneId;
        }

        public String getSecretNumDialogUrl() {
            return this.secretNumDialogUrl;
        }

        public int getSmart() {
            return this.smart;
        }

        public void setAbArgs(Map<String, Object> map) {
            this.abArgs = map;
        }

        public void setClueAccountId(String str) {
            this.clueAccountId = str;
        }

        public void setClueSceneType(int i) {
            this.clueSceneType = i;
        }

        public void setEncryptKey(String str) {
            this.encryptKey = str;
        }

        public void setExtra(String str) {
            this.extra = str;
        }

        public void setPhone(String str) {
            this.phone = str;
        }

        public void setPhoneId(String str) {
            this.phoneId = str;
        }

        public void setSecretNumDialogUrl(String str) {
            this.secretNumDialogUrl = str;
        }

        public void setSmart(int i) {
            this.smart = i;
        }

        public Phone(Parcel parcel) {
            this.phone = parcel.readString();
            this.smart = parcel.readInt();
            this.phoneId = parcel.readString();
            this.encryptKey = parcel.readString();
            this.clueSceneType = parcel.readInt();
            this.clueAccountId = parcel.readString();
            this.extra = parcel.readString();
            this.abArgs = parcel.readHashMap(Phone.class.getClassLoader());
            this.secretNumDialogUrl = parcel.readString();
        }
    }

    public OfflineInfo() {
    }

    public String getAction() {
        return this.action;
    }

    public String getBackgroundColorDark() {
        return this.backgroundColorDark;
    }

    public String getBackgroundColorLight() {
        return this.backgroundColorLight;
    }

    public Content getContent() {
        return this.content;
    }

    public String getIconUrlDark() {
        return this.iconUrlDark;
    }

    public String getIconUrlLight() {
        return this.iconUrlLight;
    }

    public String getLinkType() {
        return this.linkType;
    }

    public String getMobParams() {
        return this.mobParams;
    }

    public int getOfflineInfoType() {
        return this.offlineInfoType;
    }

    public int getOfflineSubtype() {
        return this.offlineSubtype;
    }

    public String getText() {
        return this.text;
    }

    public String getTextColorDark() {
        return this.textColorDark;
    }

    public String getTextColorLight() {
        return this.textColorLight;
    }

    public boolean isDisableEnterEditPage() {
        return this.disableEnterEditPage;
    }

    public boolean isNeedOpen() {
        return this.isNeedOpen;
    }

    public void setAction(String str) {
        this.action = str;
    }

    public void setBackgroundColorDark(String str) {
        this.backgroundColorDark = str;
    }

    public void setBackgroundColorLight(String str) {
        this.backgroundColorLight = str;
    }

    public void setContent(Content content) {
        this.content = content;
    }

    public void setDisableEnterEditPage(boolean z) {
        this.disableEnterEditPage = z;
    }

    public void setIconUrlDark(String str) {
        this.iconUrlDark = str;
    }

    public void setIconUrlLight(String str) {
        this.iconUrlLight = str;
    }

    public void setIsNeedOpen(boolean z) {
        this.isNeedOpen = z;
    }

    public void setLinkType(String str) {
        this.linkType = str;
    }

    public void setMobParams(String str) {
        this.mobParams = str;
    }

    public void setOfflineInfoType(int i) {
        this.offlineInfoType = i;
    }

    public void setOfflineSubtype(int i) {
        this.offlineSubtype = i;
    }

    public void setText(String str) {
        this.text = str;
    }

    public void setTextColorDark(String str) {
        this.textColorDark = str;
    }

    public void setTextColorLight(String str) {
        this.textColorLight = str;
    }

    public OfflineInfo(Parcel parcel) {
        boolean z;
        this.offlineInfoType = parcel.readInt();
        this.text = parcel.readString();
        this.action = parcel.readString();
        this.offlineSubtype = parcel.readInt();
        this.linkType = parcel.readString();
        this.content = (Content) parcel.readParcelable(Content.class.getClassLoader());
        this.iconUrlLight = parcel.readString();
        this.iconUrlDark = parcel.readString();
        this.textColorLight = parcel.readString();
        this.textColorDark = parcel.readString();
        this.backgroundColorLight = parcel.readString();
        this.backgroundColorDark = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.disableEnterEditPage = z;
        this.mobParams = parcel.readString();
        this.isNeedOpen = parcel.readByte() != 0;
    }
}
