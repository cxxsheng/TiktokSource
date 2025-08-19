package com.ss.android.ugc.aweme.emoji.bean;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes29.dex */
public final class AnimateBackground implements Serializable, Parcelable {
    public static final Parcelable.Creator<AnimateBackground> CREATOR = new C445510HSg(AnimateBackground.class);

    @SerializedName("android_middle_url")
    public String commerceMiddleUrl;

    @SerializedName("android_tail_url")
    public String commerceTailUrl;

    @SerializedName("head_url")
    public String headUrl;

    @SerializedName("middle")
    public StretchImage middle;

    @SerializedName("tail_url")
    public String tailUrl;

    @SerializedName("type")
    public int type;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.type);
        parcel.writeString(this.headUrl);
        parcel.writeParcelable(this.middle, i);
        parcel.writeString(this.tailUrl);
        parcel.writeString(this.commerceMiddleUrl);
        parcel.writeString(this.commerceTailUrl);
    }

    public AnimateBackground() {
    }

    public final String getCommerceMiddleUrl() {
        return this.commerceMiddleUrl;
    }

    public final String getCommerceTailUrl() {
        return this.commerceTailUrl;
    }

    public final String getHeadUrl() {
        return this.headUrl;
    }

    public final StretchImage getMiddle() {
        return this.middle;
    }

    public final String getTailUrl() {
        return this.tailUrl;
    }

    public final int getType() {
        return this.type;
    }

    public final void setCommerceMiddleUrl(String str) {
        this.commerceMiddleUrl = str;
    }

    public final void setCommerceTailUrl(String str) {
        this.commerceTailUrl = str;
    }

    public final void setHeadUrl(String str) {
        this.headUrl = str;
    }

    public final void setMiddle(StretchImage stretchImage) {
        this.middle = stretchImage;
    }

    public final void setTailUrl(String str) {
        this.tailUrl = str;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public AnimateBackground(Parcel parcel) {
        this.type = parcel.readInt();
        this.headUrl = parcel.readString();
        this.middle = (StretchImage) parcel.readParcelable(StretchImage.class.getClassLoader());
        this.tailUrl = parcel.readString();
        this.commerceMiddleUrl = parcel.readString();
        this.commerceTailUrl = parcel.readString();
    }
}
