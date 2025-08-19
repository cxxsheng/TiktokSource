package com.ss.android.ugc.aweme.discover.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes2.dex */
public class InquiryStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<InquiryStruct> CREATOR = new C445510HSg(InquiryStruct.class);

    @SerializedName("desc")
    public String desc;

    @SerializedName("icon")
    public UrlModel icon;

    @SerializedName("open_url")
    public String openUrl;

    @SerializedName("web_url")
    public String webUrl;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.icon, i);
        parcel.writeString(this.desc);
        parcel.writeString(this.webUrl);
        parcel.writeString(this.openUrl);
    }

    public InquiryStruct() {
    }

    public String getDesc() {
        return this.desc;
    }

    public UrlModel getIcon() {
        return this.icon;
    }

    public String getOpenUrl() {
        return this.openUrl;
    }

    public String getWebUrl() {
        return this.webUrl;
    }

    public InquiryStruct(Parcel parcel) {
        this.icon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.desc = parcel.readString();
        this.webUrl = parcel.readString();
        this.openUrl = parcel.readString();
    }
}
