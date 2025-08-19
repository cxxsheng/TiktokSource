package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.utils.StringJsonAdapterFactory;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes12.dex */
public class StarActivityEntrance implements Serializable, Parcelable {
    public static final Parcelable.Creator<StarActivityEntrance> CREATOR = new C445510HSg(StarActivityEntrance.class);

    @SerializedName("raw_ad_data")
    @JsonAdapter(StringJsonAdapterFactory.class)
    public AwemeRawAd awemeRawAd;

    @SerializedName(MiPushMessage.KEY_DESC)
    public String description;

    @SerializedName("head_image")
    public UrlModel headImage;

    @SerializedName("open_url")
    public String openUrl;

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
        parcel.writeString(this.description);
        parcel.writeString(this.webUrl);
        parcel.writeString(this.openUrl);
        parcel.writeParcelable(this.headImage, i);
        parcel.writeParcelable(this.awemeRawAd, i);
    }

    public StarActivityEntrance() {
    }

    public AwemeRawAd getAwemeRawAd() {
        return this.awemeRawAd;
    }

    public String getDescription() {
        return this.description;
    }

    public UrlModel getHeadImage() {
        return this.headImage;
    }

    public String getOpenUrl() {
        return this.openUrl;
    }

    public int getType() {
        return this.type;
    }

    public String getWebUrl() {
        return this.webUrl;
    }

    public void setAwemeRawAd(AwemeRawAd awemeRawAd) {
        this.awemeRawAd = awemeRawAd;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setHeadImage(UrlModel urlModel) {
        this.headImage = urlModel;
    }

    public void setOpenUrl(String str) {
        this.openUrl = str;
    }

    public void setType(int i) {
        this.type = i;
    }

    public void setWebUrl(String str) {
        this.webUrl = str;
    }

    public StarActivityEntrance(Parcel parcel) {
        this.type = parcel.readInt();
        this.description = parcel.readString();
        this.webUrl = parcel.readString();
        this.openUrl = parcel.readString();
        this.headImage = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.awemeRawAd = (AwemeRawAd) parcel.readParcelable(AwemeRawAd.class.getClassLoader());
    }
}
