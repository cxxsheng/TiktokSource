package com.ss.android.ugc.aweme.sticker.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.sticker.model.FaceStickerCommerceBean;

/* loaded from: classes9.dex */
public class FaceStickerCommerceBean implements Parcelable {
    public static final Parcelable.Creator<FaceStickerCommerceBean> CREATOR = new Parcelable.Creator<FaceStickerCommerceBean>() { // from class: X.0Qmu
        @Override // android.os.Parcelable.Creator
        public final FaceStickerCommerceBean[] newArray(int i) {
            return new FaceStickerCommerceBean[i];
        }

        @Override // android.os.Parcelable.Creator
        public final FaceStickerCommerceBean createFromParcel(Parcel parcel) {
            return new FaceStickerCommerceBean(parcel);
        }
    };

    @SerializedName("commerce_sticker_web_url")
    public String a;

    @SerializedName("commerce_sticker_open_url")
    public String b;

    @SerializedName("commerce_sticker_buy_text")
    public String c;

    @SerializedName("commerce_sticker_type")
    public int d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String LIZ() {
        return this.c;
    }

    public final String LIZIZ() {
        return this.b;
    }

    public final int LIZJ() {
        return this.d;
    }

    public final String LIZLLL() {
        return this.a;
    }

    public FaceStickerCommerceBean(Parcel parcel) {
        this.a = parcel.readString();
        this.b = parcel.readString();
        this.c = parcel.readString();
        this.d = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeInt(this.d);
    }
}
