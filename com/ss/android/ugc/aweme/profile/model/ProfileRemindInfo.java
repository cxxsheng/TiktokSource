package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes33.dex */
public final class ProfileRemindInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<ProfileRemindInfo> CREATOR = new C445510HSg(ProfileRemindInfo.class);

    @SerializedName("business")
    public String business;

    @SerializedName("popup")
    public Popup popupInfo;

    @SerializedName("remind_id")
    public String remindId;

    @SerializedName("remind_level")
    public String remindLevel;

    @SerializedName("dark_style")
    public RemindStyle remindStyleDark;

    @SerializedName("light_style")
    public RemindStyle remindStyleLight;

    @SerializedName("link_url")
    public String schema;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String text;

    @SerializedName("type")
    public int type;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.type);
        parcel.writeString(this.remindId);
        parcel.writeString(this.text);
        parcel.writeString(this.schema);
        parcel.writeParcelable(this.remindStyleLight, i);
        parcel.writeParcelable(this.remindStyleDark, i);
        parcel.writeParcelable(this.popupInfo, i);
        parcel.writeString(this.business);
        parcel.writeString(this.remindLevel);
    }

    public ProfileRemindInfo() {
    }

    public final String getBusiness() {
        return this.business;
    }

    public final Popup getPopupInfo() {
        return this.popupInfo;
    }

    public final String getRemindId() {
        return this.remindId;
    }

    public final String getRemindLevel() {
        return this.remindLevel;
    }

    public final RemindStyle getRemindStyleDark() {
        return this.remindStyleDark;
    }

    public final RemindStyle getRemindStyleLight() {
        return this.remindStyleLight;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getText() {
        return this.text;
    }

    public final int getType() {
        return this.type;
    }

    public final boolean isValid() {
        String str;
        RemindStyle remindStyle;
        RemindStyle remindStyle2;
        Popup popup;
        String str2 = this.text;
        if (str2 == null || str2.length() == 0 || (str = this.remindId) == null || str.length() == 0 || (remindStyle = this.remindStyleLight) == null || !remindStyle.isValid() || (remindStyle2 = this.remindStyleDark) == null || !remindStyle2.isValid() || (popup = this.popupInfo) == null || !popup.isValid()) {
            return false;
        }
        return true;
    }

    public final void setBusiness(String str) {
        this.business = str;
    }

    public final void setPopupInfo(Popup popup) {
        this.popupInfo = popup;
    }

    public final void setRemindId(String str) {
        this.remindId = str;
    }

    public final void setRemindLevel(String str) {
        this.remindLevel = str;
    }

    public final void setRemindStyleDark(RemindStyle remindStyle) {
        this.remindStyleDark = remindStyle;
    }

    public final void setRemindStyleLight(RemindStyle remindStyle) {
        this.remindStyleLight = remindStyle;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public ProfileRemindInfo(Parcel parcel) {
        this.type = parcel.readInt();
        this.remindId = parcel.readString();
        this.text = parcel.readString();
        this.schema = parcel.readString();
        this.remindStyleLight = (RemindStyle) parcel.readParcelable(RemindStyle.class.getClassLoader());
        this.remindStyleDark = (RemindStyle) parcel.readParcelable(RemindStyle.class.getClassLoader());
        this.popupInfo = (Popup) parcel.readParcelable(Popup.class.getClassLoader());
        this.business = parcel.readString();
        this.remindLevel = parcel.readString();
    }
}
