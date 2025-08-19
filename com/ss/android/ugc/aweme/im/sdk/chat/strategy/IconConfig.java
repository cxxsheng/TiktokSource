package com.ss.android.ugc.aweme.im.sdk.chat.strategy;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.service.model.IBusinessData;

/* loaded from: classes29.dex */
public final class IconConfig extends IBusinessData {
    public static final Parcelable.Creator<IconConfig> CREATOR = new C445510HSg(IconConfig.class);

    @SerializedName("btn_icon_url")
    public final String a;

    @SerializedName("btn_icon_url_dark")
    public final String b;

    @SerializedName("display_name")
    public final String c;

    @SerializedName("light_interaction_conf")
    public final LightInteractionConfig d;

    public IconConfig(Parcel parcel) {
        super(parcel);
        this.a = parcel.readString();
        this.b = parcel.readString();
        this.c = parcel.readString();
        this.d = (LightInteractionConfig) parcel.readParcelable(LightInteractionConfig.class.getClassLoader());
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IBusinessData, android.os.Parcelable
    public final int describeContents() {
        return super.describeContents();
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IBusinessData, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeParcelable(this.d, i);
    }

    public IconConfig() {
    }

    public final String LIZ() {
        return this.b;
    }

    public final String LIZIZ() {
        return this.a;
    }

    public final LightInteractionConfig LIZJ() {
        return this.d;
    }
}
