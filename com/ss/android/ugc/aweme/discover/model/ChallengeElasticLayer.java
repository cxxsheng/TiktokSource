package com.ss.android.ugc.aweme.discover.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes22.dex */
public class ChallengeElasticLayer implements Serializable, Parcelable {
    public static final Parcelable.Creator<ChallengeElasticLayer> CREATOR = new C445510HSg(ChallengeElasticLayer.class);

    @SerializedName("desc")
    public String desc;

    @SerializedName("download_component")
    public DownloadComponent downloadComponent;

    @SerializedName("tag")
    public String tag;

    @SerializedName("wc_mini_app")
    public WeChatMiniAppStruct wechatMiniAppStruct;

    public ChallengeElasticLayer(Parcel parcel) {
        this.tag = parcel.readString();
        this.desc = parcel.readString();
        this.downloadComponent = (DownloadComponent) parcel.readParcelable(DownloadComponent.class.getClassLoader());
        this.wechatMiniAppStruct = (WeChatMiniAppStruct) parcel.readParcelable(WeChatMiniAppStruct.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.tag);
        parcel.writeString(this.desc);
        parcel.writeParcelable(this.downloadComponent, i);
        parcel.writeParcelable(this.wechatMiniAppStruct, i);
    }

    public String getDesc() {
        return this.desc;
    }

    public DownloadComponent getDownloadComponent() {
        return this.downloadComponent;
    }

    public String getTag() {
        return this.tag;
    }

    public WeChatMiniAppStruct getWechatMiniAppStruct() {
        return this.wechatMiniAppStruct;
    }

    public ChallengeElasticLayer(String str, String str2) {
        this.tag = str;
        this.desc = str2;
    }
}
