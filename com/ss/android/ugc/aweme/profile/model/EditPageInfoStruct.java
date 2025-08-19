package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes33.dex */
public class EditPageInfoStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<EditPageInfoStruct> CREATOR = new C445510HSg(EditPageInfoStruct.class);

    @SerializedName("icon_dark")
    public UrlModel iconUrlDark;

    @SerializedName("icon_light")
    public UrlModel iconUrlLight;

    @SerializedName("show_on_edit_page")
    public int showOnEditPage;

    @SerializedName("subtitle")
    public String subtitle;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.title);
        parcel.writeString(this.subtitle);
        parcel.writeParcelable(this.iconUrlDark, i);
        parcel.writeParcelable(this.iconUrlLight, i);
        parcel.writeInt(this.showOnEditPage);
    }

    public EditPageInfoStruct() {
    }

    public EditPageInfoStruct(Parcel parcel) {
        this.title = parcel.readString();
        this.subtitle = parcel.readString();
        this.iconUrlDark = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.iconUrlLight = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.showOnEditPage = parcel.readInt();
    }
}
