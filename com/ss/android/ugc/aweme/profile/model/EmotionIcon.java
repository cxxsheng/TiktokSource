package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes12.dex */
public final class EmotionIcon implements Serializable, Parcelable {
    public static final Parcelable.Creator<EmotionIcon> CREATOR = new C445510HSg(EmotionIcon.class);

    @SerializedName("anim_icon")
    public UrlModel animIcon;

    @SerializedName("icon")
    public UrlModel icon;

    @SerializedName("icon_id")
    public String iconId;

    @SerializedName("translucent_icon")
    public UrlModel translucentIcon;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.iconId);
        parcel.writeParcelable(this.animIcon, i);
        parcel.writeParcelable(this.icon, i);
        parcel.writeParcelable(this.translucentIcon, i);
    }

    public EmotionIcon() {
    }

    public final UrlModel getAnimIcon() {
        return this.animIcon;
    }

    public final UrlModel getIcon() {
        return this.icon;
    }

    public final String getIconId() {
        return this.iconId;
    }

    public final UrlModel getTranslucentIcon() {
        return this.translucentIcon;
    }

    public final void setAnimIcon(UrlModel urlModel) {
        this.animIcon = urlModel;
    }

    public final void setIcon(UrlModel urlModel) {
        this.icon = urlModel;
    }

    public final void setIconId(String str) {
        this.iconId = str;
    }

    public final void setTranslucentIcon(UrlModel urlModel) {
        this.translucentIcon = urlModel;
    }

    public EmotionIcon(Parcel parcel) {
        this.iconId = parcel.readString();
        this.animIcon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.icon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.translucentIcon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
    }
}
