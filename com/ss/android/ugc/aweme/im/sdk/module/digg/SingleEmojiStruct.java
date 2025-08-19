package com.ss.android.ugc.aweme.im.sdk.module.digg;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes29.dex */
public final class SingleEmojiStruct extends BaseEmojiStruct {
    public static final Parcelable.Creator<SingleEmojiStruct> CREATOR = new C445510HSg(SingleEmojiStruct.class);

    @SerializedName("unselected_icon_url")
    public String e;

    @SerializedName("unselected_icon_dark_url")
    public String f;

    @SerializedName("effect_url")
    public String g;

    public SingleEmojiStruct(Parcel parcel) {
        super(parcel);
        this.e = parcel.readString();
        this.f = parcel.readString();
        this.g = parcel.readString();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.digg.BaseEmojiStruct, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.digg.BaseEmojiStruct, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.e);
        parcel.writeString(this.f);
        parcel.writeString(this.g);
    }

    public SingleEmojiStruct() {
    }

    public final String LJI() {
        return this.g;
    }

    public final String LJII() {
        return this.e;
    }
}
