package com.ss.ugc.aweme.commerce;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.commerce.APPModel;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class APPModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<APPModel> CREATOR = new Parcelable.Creator<APPModel>() { // from class: X.03Wo
        @Override // android.os.Parcelable.Creator
        public final APPModel[] newArray(int i) {
            return new APPModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final APPModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            int i = parcel.readInt();
            LinkedHashMap linkedHashMap = new LinkedHashMap(i);
            for (int i2 = 0; i2 != i; i2++) {
                linkedHashMap.put(parcel.readString(), parcel.readString());
            }
            return new APPModel(string, string2, string3, string4, string5, string6, linkedHashMap);
        }
    };

    @SerializedName(Constants.APP_ID)
    public String appId;

    @SerializedName("app_title")
    public String appTitle;

    @SerializedName("app_url")
    public String appUrl;

    @SerializedName("card_code")
    public String cardCode;

    @SerializedName("card_image")
    public String cardImage;

    @SerializedName(MiPushMessage.KEY_DESC)
    public String description;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Map<String, String> extra;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.appId);
        dest.writeString(this.appUrl);
        dest.writeString(this.appTitle);
        dest.writeString(this.description);
        dest.writeString(this.cardImage);
        dest.writeString(this.cardCode);
        Map<String, String> map = this.extra;
        dest.writeInt(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            dest.writeString(entry.getKey());
            dest.writeString(entry.getValue());
        }
    }

    public final String getAppId() {
        return this.appId;
    }

    public final String getAppTitle() {
        return this.appTitle;
    }

    public final String getAppUrl() {
        return this.appUrl;
    }

    public final String getCardCode() {
        return this.cardCode;
    }

    public final String getCardImage() {
        return this.cardImage;
    }

    public final String getDescription() {
        return this.description;
    }

    public final Map<String, String> getExtra() {
        return this.extra;
    }

    public APPModel() {
        this(null, null, null, null, null, null, new LinkedHashMap());
    }

    public final void setAppId(String str) {
        this.appId = str;
    }

    public final void setAppTitle(String str) {
        this.appTitle = str;
    }

    public final void setAppUrl(String str) {
        this.appUrl = str;
    }

    public final void setCardCode(String str) {
        this.cardCode = str;
    }

    public final void setCardImage(String str) {
        this.cardImage = str;
    }

    public final void setDescription(String str) {
        this.description = str;
    }

    public final void setExtra(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.extra = map;
    }

    public APPModel(String str, String str2, String str3, String str4, String str5, String str6, Map<String, String> extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.appId = str;
        this.appUrl = str2;
        this.appTitle = str3;
        this.description = str4;
        this.cardImage = str5;
        this.cardCode = str6;
        this.extra = extra;
    }
}
