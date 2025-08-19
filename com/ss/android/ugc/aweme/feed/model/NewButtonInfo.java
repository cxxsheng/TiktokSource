package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class NewButtonInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<NewButtonInfo> CREATOR = new C445510HSg(NewButtonInfo.class);

    @SerializedName("app_data")
    public final AppRawData appData;

    @SerializedName("apple_id")
    public final String appleId;

    @SerializedName("button_background_color")
    public final String buttonBackgroundColor;

    @SerializedName("button_text")
    public final String buttonText;

    @SerializedName("image_url_list")
    public final AwemeUrl imageUrlList;

    @SerializedName("show_text_link")
    public final Integer showTextLink;

    @SerializedName("source")
    public final String source;

    @SerializedName("style_type")
    public final Integer styleType;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final NewButtonInfo copy(Integer num, String str, String str2, AppRawData appRawData, String str3, String str4, String str5, AwemeUrl awemeUrl, Integer num2) {
        return new NewButtonInfo(num, str, str2, appRawData, str3, str4, str5, awemeUrl, num2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NewButtonInfo)) {
            return false;
        }
        NewButtonInfo newButtonInfo = (NewButtonInfo) obj;
        return Intrinsics.areEqual(this.styleType, newButtonInfo.styleType) && Intrinsics.areEqual(this.buttonText, newButtonInfo.buttonText) && Intrinsics.areEqual(this.buttonBackgroundColor, newButtonInfo.buttonBackgroundColor) && Intrinsics.areEqual(this.appData, newButtonInfo.appData) && Intrinsics.areEqual(this.appleId, newButtonInfo.appleId) && Intrinsics.areEqual(this.source, newButtonInfo.source) && Intrinsics.areEqual(this.title, newButtonInfo.title) && Intrinsics.areEqual(this.imageUrlList, newButtonInfo.imageUrlList) && Intrinsics.areEqual(this.showTextLink, newButtonInfo.showTextLink);
    }

    public int hashCode() {
        Integer num = this.styleType;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.buttonText;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.buttonBackgroundColor;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        AppRawData appRawData = this.appData;
        int iHashCode4 = (iHashCode3 + (appRawData == null ? 0 : appRawData.hashCode())) * 31;
        String str3 = this.appleId;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.source;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.title;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        AwemeUrl awemeUrl = this.imageUrlList;
        int iHashCode8 = (iHashCode7 + (awemeUrl == null ? 0 : awemeUrl.hashCode())) * 31;
        Integer num2 = this.showTextLink;
        return iHashCode8 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NewButtonInfo(styleType=");
        sb.append(this.styleType);
        sb.append(", buttonText=");
        sb.append(this.buttonText);
        sb.append(", buttonBackgroundColor=");
        sb.append(this.buttonBackgroundColor);
        sb.append(", appData=");
        sb.append(this.appData);
        sb.append(", appleId=");
        sb.append(this.appleId);
        sb.append(", source=");
        sb.append(this.source);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", imageUrlList=");
        sb.append(this.imageUrlList);
        sb.append(", showTextLink=");
        sb.append(this.showTextLink);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.styleType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.styleType.intValue());
        }
        parcel.writeString(this.buttonText);
        parcel.writeString(this.buttonBackgroundColor);
        parcel.writeParcelable(this.appData, i);
        parcel.writeString(this.appleId);
        parcel.writeString(this.source);
        parcel.writeString(this.title);
        parcel.writeParcelable(this.imageUrlList, i);
        if (this.showTextLink == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.showTextLink.intValue());
        }
    }

    public final AppRawData getAppData() {
        return this.appData;
    }

    public final String getAppleId() {
        return this.appleId;
    }

    public final String getButtonBackgroundColor() {
        return this.buttonBackgroundColor;
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    public final AwemeUrl getImageUrlList() {
        return this.imageUrlList;
    }

    public final Integer getShowTextLink() {
        return this.showTextLink;
    }

    public final String getSource() {
        return this.source;
    }

    public final Integer getStyleType() {
        return this.styleType;
    }

    public final String getTitle() {
        return this.title;
    }

    public NewButtonInfo() {
        this(0, null, null, null, null, null, null, null, 0);
    }

    public NewButtonInfo(Parcel parcel) {
        this(0, null, null, null, null, null, null, null, 0);
        if (parcel.readByte() == 0) {
            this.styleType = null;
        } else {
            this.styleType = Integer.valueOf(parcel.readInt());
        }
        this.buttonText = parcel.readString();
        this.buttonBackgroundColor = parcel.readString();
        this.appData = (AppRawData) parcel.readParcelable(AppRawData.class.getClassLoader());
        this.appleId = parcel.readString();
        this.source = parcel.readString();
        this.title = parcel.readString();
        this.imageUrlList = (AwemeUrl) parcel.readParcelable(AwemeUrl.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.showTextLink = null;
        } else {
            this.showTextLink = Integer.valueOf(parcel.readInt());
        }
    }

    public NewButtonInfo(Integer num, String str, String str2, AppRawData appRawData, String str3, String str4, String str5, AwemeUrl awemeUrl, Integer num2) {
        this.styleType = num;
        this.buttonText = str;
        this.buttonBackgroundColor = str2;
        this.appData = appRawData;
        this.appleId = str3;
        this.source = str4;
        this.title = str5;
        this.imageUrlList = awemeUrl;
        this.showTextLink = num2;
    }
}
