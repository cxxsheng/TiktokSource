package com.ss.android.ugc.aweme.commercialize.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes12.dex */
public class DouPlusLinkData implements Serializable, Parcelable {
    public static final Parcelable.Creator<DouPlusLinkData> CREATOR = new C445510HSg(DouPlusLinkData.class);

    @SerializedName("avatar_icon")
    public UrlModel avatarIcon;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.avatarIcon, i);
        parcel.writeString(this.title);
    }

    public DouPlusLinkData() {
    }

    public DouPlusLinkData(Parcel parcel) {
        this.avatarIcon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.title = parcel.readString();
    }
}
