package com.ss.android.ugc.aweme.im.sdk.module.digg;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes29.dex */
public class BaseEmojiStruct implements Parcelable {
    public static final Parcelable.Creator<BaseEmojiStruct> CREATOR = new C445510HSg(BaseEmojiStruct.class);

    @SerializedName("key")
    public String a;

    @SerializedName("text")
    public String b;

    @SerializedName("me_text")
    public String c;

    @SerializedName("icon_url")
    public String d;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeString(this.d);
    }

    public final String LIZ() {
        return this.d;
    }

    public final String LIZIZ() {
        return this.b;
    }

    public final String getKey() {
        return this.a;
    }

    public BaseEmojiStruct() {
        this.a = "se:[爱心]";
        this.b = "❤️";
    }

    public final void LIZJ(String str) {
        this.d = str;
    }

    public final void LIZLLL(String str) {
        this.a = str;
    }

    public final void LJ(String str) {
        this.c = str;
    }

    public final void LJFF(String str) {
        this.b = str;
    }

    public BaseEmojiStruct(Parcel parcel) {
        this.a = "se:[爱心]";
        this.b = "❤️";
        this.a = parcel.readString();
        this.b = parcel.readString();
        this.c = parcel.readString();
        this.d = parcel.readString();
    }
}
