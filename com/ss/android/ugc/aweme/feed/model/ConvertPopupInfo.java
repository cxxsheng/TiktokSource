package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes40.dex */
public final class ConvertPopupInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<ConvertPopupInfo> CREATOR = new C445510HSg(ConvertPopupInfo.class);

    @SerializedName("cancel_toast")
    public final String cancelToast;

    @SerializedName("confirm_toast")
    public final String confirmToast;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String content;

    @SerializedName("convert_type")
    public final int convertType;

    @SerializedName("jump_url")
    public final String jumpUrl;

    @SerializedName("picture_url")
    public final String pictureUrl;

    @SerializedName("short_content")
    public final String shortContent;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("card_type")
    public final int type;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.type);
        parcel.writeString(this.title);
        parcel.writeString(this.content);
        parcel.writeString(this.shortContent);
        parcel.writeString(this.pictureUrl);
        parcel.writeInt(this.convertType);
        parcel.writeString(this.jumpUrl);
        parcel.writeString(this.confirmToast);
        parcel.writeString(this.cancelToast);
    }

    public final String getCancelToast() {
        return this.cancelToast;
    }

    public final String getConfirmToast() {
        return this.confirmToast;
    }

    public final String getContent() {
        return this.content;
    }

    public final int getConvertType() {
        return this.convertType;
    }

    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public final String getPictureUrl() {
        return this.pictureUrl;
    }

    public final String getShortContent() {
        return this.shortContent;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getType() {
        return this.type;
    }

    public ConvertPopupInfo() {
        this(0, "", "", "", "", -1, "", "", "");
    }

    public ConvertPopupInfo(Parcel parcel) {
        this(0, "", "", "", "", -1, "", "", "");
        this.type = parcel.readInt();
        this.title = parcel.readString();
        this.content = parcel.readString();
        this.shortContent = parcel.readString();
        this.pictureUrl = parcel.readString();
        this.convertType = parcel.readInt();
        this.jumpUrl = parcel.readString();
        this.confirmToast = parcel.readString();
        this.cancelToast = parcel.readString();
    }

    public ConvertPopupInfo(int i, String str, String str2, String str3, String str4, int i2, String str5, String str6, String str7) {
        this.type = i;
        this.title = str;
        this.content = str2;
        this.shortContent = str3;
        this.pictureUrl = str4;
        this.convertType = i2;
        this.jumpUrl = str5;
        this.confirmToast = str6;
        this.cancelToast = str7;
    }
}
