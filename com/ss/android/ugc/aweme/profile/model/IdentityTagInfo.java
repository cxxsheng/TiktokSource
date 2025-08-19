package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.commerce.OfflineInfo;
import com.ss.android.ugc.aweme.utils.StringJsonAdapterFactory;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class IdentityTagInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<IdentityTagInfo> CREATOR = new C445510HSg(IdentityTagInfo.class);

    @SerializedName("schema")
    public String action;

    @SerializedName("background_color_dark")
    public String backgroundColorDark;

    @SerializedName("background_color_light")
    public String backgroundColorLight;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    @JsonAdapter(StringJsonAdapterFactory.class)
    public OfflineInfo.Content content;

    @SerializedName("force_show")
    public boolean forceShow;

    @SerializedName("icon_url_dark")
    public String iconUrlDark;

    @SerializedName("icon_url_light")
    public String iconUrlLight;
    public boolean isFolded;
    public boolean isNeedOpen;

    @SerializedName("mob_params")
    public String mobParams;

    @SerializedName("identity_label_id")
    public int tagInfoType;

    @SerializedName("text")
    public String text;

    @SerializedName("text_color_dark")
    public String textColorDark;

    @SerializedName("text_color_light")
    public String textColorLight;

    public final IdentityTagInfo copy(int i, String str, String str2, OfflineInfo.Content content, String str3, String str4, String str5, String str6, String str7, String str8, boolean z, String str9, boolean z2, boolean z3) {
        return new IdentityTagInfo(i, str, str2, content, str3, str4, str5, str6, str7, str8, z, str9, z2, z3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IdentityTagInfo)) {
            return false;
        }
        IdentityTagInfo identityTagInfo = (IdentityTagInfo) obj;
        return this.tagInfoType == identityTagInfo.tagInfoType && Intrinsics.areEqual(this.text, identityTagInfo.text) && Intrinsics.areEqual(this.action, identityTagInfo.action) && Intrinsics.areEqual(this.content, identityTagInfo.content) && Intrinsics.areEqual(this.iconUrlLight, identityTagInfo.iconUrlLight) && Intrinsics.areEqual(this.iconUrlDark, identityTagInfo.iconUrlDark) && Intrinsics.areEqual(this.textColorLight, identityTagInfo.textColorLight) && Intrinsics.areEqual(this.textColorDark, identityTagInfo.textColorDark) && Intrinsics.areEqual(this.backgroundColorLight, identityTagInfo.backgroundColorLight) && Intrinsics.areEqual(this.backgroundColorDark, identityTagInfo.backgroundColorDark) && this.forceShow == identityTagInfo.forceShow && Intrinsics.areEqual(this.mobParams, identityTagInfo.mobParams) && this.isNeedOpen == identityTagInfo.isNeedOpen && this.isFolded == identityTagInfo.isFolded;
    }

    public int hashCode() {
        int i = this.tagInfoType * 31;
        String str = this.text;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.action;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        OfflineInfo.Content content = this.content;
        int iHashCode3 = (iHashCode2 + (content == null ? 0 : content.hashCode())) * 31;
        String str3 = this.iconUrlLight;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.iconUrlDark;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.textColorLight;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.textColorDark;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.backgroundColorLight;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.backgroundColorDark;
        int iHashCode9 = (((iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31) + (this.forceShow ? 1231 : 1237)) * 31;
        String str9 = this.mobParams;
        return ((((iHashCode9 + (str9 != null ? str9.hashCode() : 0)) * 31) + (this.isNeedOpen ? 1231 : 1237)) * 31) + (this.isFolded ? 1231 : 1237);
    }

    public String toString() {
        return "IdentityTagInfo(tagInfoType=" + this.tagInfoType + ", text=" + this.text + ", action=" + this.action + ", content=" + this.content + ", iconUrlLight=" + this.iconUrlLight + ", iconUrlDark=" + this.iconUrlDark + ", textColorLight=" + this.textColorLight + ", textColorDark=" + this.textColorDark + ", backgroundColorLight=" + this.backgroundColorLight + ", backgroundColorDark=" + this.backgroundColorDark + ", forceShow=" + this.forceShow + ", mobParams=" + this.mobParams + ", isNeedOpen=" + this.isNeedOpen + ", isFolded=" + this.isFolded + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.tagInfoType);
        parcel.writeString(this.text);
        parcel.writeString(this.action);
        parcel.writeParcelable(this.content, i);
        parcel.writeString(this.iconUrlLight);
        parcel.writeString(this.iconUrlDark);
        parcel.writeString(this.textColorLight);
        parcel.writeString(this.textColorDark);
        parcel.writeString(this.backgroundColorLight);
        parcel.writeString(this.backgroundColorDark);
        parcel.writeByte(this.forceShow ? (byte) 1 : (byte) 0);
        parcel.writeString(this.mobParams);
        parcel.writeByte(this.isNeedOpen ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isFolded ? (byte) 1 : (byte) 0);
    }

    public final String getAction() {
        return this.action;
    }

    public final String getBackgroundColorDark() {
        return this.backgroundColorDark;
    }

    public final String getBackgroundColorLight() {
        return this.backgroundColorLight;
    }

    public final OfflineInfo.Content getContent() {
        return this.content;
    }

    public final boolean getForceShow() {
        return this.forceShow;
    }

    public final String getIconUrlDark() {
        return this.iconUrlDark;
    }

    public final String getIconUrlLight() {
        return this.iconUrlLight;
    }

    public final String getMobParams() {
        return this.mobParams;
    }

    public final int getTagInfoType() {
        return this.tagInfoType;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTextColorDark() {
        return this.textColorDark;
    }

    public final String getTextColorLight() {
        return this.textColorLight;
    }

    public final boolean isFolded() {
        return this.isFolded;
    }

    public final boolean isNeedOpen() {
        return this.isNeedOpen;
    }

    public IdentityTagInfo() {
        this(0, null, null, null, null, null, null, null, null, null, false, null, false, false);
    }

    public final void setAction(String str) {
        this.action = str;
    }

    public final void setBackgroundColorDark(String str) {
        this.backgroundColorDark = str;
    }

    public final void setBackgroundColorLight(String str) {
        this.backgroundColorLight = str;
    }

    public final void setContent(OfflineInfo.Content content) {
        this.content = content;
    }

    public final void setFolded(boolean z) {
        this.isFolded = z;
    }

    public final void setForceShow(boolean z) {
        this.forceShow = z;
    }

    public final void setIconUrlDark(String str) {
        this.iconUrlDark = str;
    }

    public final void setIconUrlLight(String str) {
        this.iconUrlLight = str;
    }

    public final void setMobParams(String str) {
        this.mobParams = str;
    }

    public final void setNeedOpen(boolean z) {
        this.isNeedOpen = z;
    }

    public final void setTagInfoType(int i) {
        this.tagInfoType = i;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public final void setTextColorDark(String str) {
        this.textColorDark = str;
    }

    public final void setTextColorLight(String str) {
        this.textColorLight = str;
    }

    public IdentityTagInfo(Parcel parcel) {
        boolean z;
        boolean z2;
        this(0, null, null, null, null, null, null, null, null, null, false, null, false, false);
        this.tagInfoType = parcel.readInt();
        this.text = parcel.readString();
        this.action = parcel.readString();
        this.content = (OfflineInfo.Content) parcel.readParcelable(OfflineInfo.Content.class.getClassLoader());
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
        this.forceShow = z;
        this.mobParams = parcel.readString();
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.isNeedOpen = z2;
        this.isFolded = parcel.readByte() != 0;
    }

    public IdentityTagInfo(int i, String str, String str2, OfflineInfo.Content content, String str3, String str4, String str5, String str6, String str7, String str8, boolean z, String str9, boolean z2, boolean z3) {
        this.tagInfoType = i;
        this.text = str;
        this.action = str2;
        this.content = content;
        this.iconUrlLight = str3;
        this.iconUrlDark = str4;
        this.textColorLight = str5;
        this.textColorDark = str6;
        this.backgroundColorLight = str7;
        this.backgroundColorDark = str8;
        this.forceShow = z;
        this.mobParams = str9;
        this.isNeedOpen = z2;
        this.isFolded = z3;
    }
}
