package com.ss.android.ugc.aweme.sticker.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes54.dex */
public final class CustomBtnConfig implements Serializable, Parcelable {
    public static final Parcelable.Creator<CustomBtnConfig> CREATOR = new C445510HSg(CustomBtnConfig.class);

    @SerializedName("left_custom_btn_icon")
    public final UrlModel customBtnIcon;

    @SerializedName("left_custom_btn_open_schema")
    public final String customBtnOpenSchema;

    @SerializedName("left_custom_btn_text")
    public final String customBtnText;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.customBtnIcon, i);
        parcel.writeString(this.customBtnText);
        parcel.writeString(this.customBtnOpenSchema);
    }

    public CustomBtnConfig() {
    }

    public final UrlModel getCustomBtnIcon() {
        return this.customBtnIcon;
    }

    public final String getCustomBtnOpenSchema() {
        return this.customBtnOpenSchema;
    }

    public final String getCustomBtnText() {
        return this.customBtnText;
    }

    public CustomBtnConfig(Parcel parcel) {
        this.customBtnIcon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.customBtnText = parcel.readString();
        this.customBtnOpenSchema = parcel.readString();
    }
}
