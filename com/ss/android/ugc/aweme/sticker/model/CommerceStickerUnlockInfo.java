package com.ss.android.ugc.aweme.sticker.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes12.dex */
public class CommerceStickerUnlockInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<CommerceStickerUnlockInfo> CREATOR = new C445510HSg(CommerceStickerUnlockInfo.class);

    @SerializedName("desc")
    public String desc;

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
        parcel.writeString(this.desc);
        parcel.writeString(this.webUrl);
        parcel.writeString(this.openUrl);
    }

    public CommerceStickerUnlockInfo() {
    }

    public CommerceStickerUnlockInfo(Parcel parcel) {
        this.desc = parcel.readString();
        this.webUrl = parcel.readString();
        this.openUrl = parcel.readString();
    }
}
