package com.ss.android.ugc.aweme.im.sdk.chat.strategy;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes51.dex */
public final class LightInteractionConfig implements Parcelable {
    public static final Parcelable.Creator<LightInteractionConfig> CREATOR = new C445510HSg(LightInteractionConfig.class);

    @SerializedName("action_type")
    public final Integer a;

    @SerializedName("click_action")
    public final String b;

    @SerializedName("animate_resource")
    public final String c;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        if (this.a == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.a.intValue());
        }
        parcel.writeString(this.b);
        parcel.writeString(this.c);
    }

    public LightInteractionConfig() {
    }

    public final String LIZ() {
        return this.c;
    }

    public final String LIZIZ() {
        return this.b;
    }

    public LightInteractionConfig(Parcel parcel) {
        Integer numValueOf;
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.a = numValueOf;
        this.b = parcel.readString();
        this.c = parcel.readString();
    }
}
