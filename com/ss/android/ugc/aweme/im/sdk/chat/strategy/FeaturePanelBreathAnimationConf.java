package com.ss.android.ugc.aweme.im.sdk.chat.strategy;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.resource.StraExitConfig;
import com.ss.android.ugc.aweme.im.service.model.IBusinessData;
import java.util.List;

/* loaded from: classes29.dex */
public final class FeaturePanelBreathAnimationConf extends IBusinessData {
    public static final Parcelable.Creator<FeaturePanelBreathAnimationConf> CREATOR = new C445510HSg(FeaturePanelBreathAnimationConf.class);

    @SerializedName("key")
    public String a;

    @SerializedName("kind")
    public Integer b;

    @SerializedName("image_url")
    public String c;

    @SerializedName("resource_key")
    public Integer d;

    @SerializedName("priority")
    public Float e;

    @SerializedName("frequency_items")
    public List<StraExitConfig> f;
    public transient boolean g;

    @Override // com.ss.android.ugc.aweme.im.service.model.IBusinessData, android.os.Parcelable
    public final int describeContents() {
        return super.describeContents();
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IBusinessData, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.a);
        if (this.b == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.b.intValue());
        }
        parcel.writeString(this.c);
        if (this.d == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.d.intValue());
        }
        if (this.e == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeFloat(this.e.floatValue());
        }
        parcel.writeTypedList(this.f);
    }

    public final List<StraExitConfig> LIZ() {
        return this.f;
    }

    public final Float LIZIZ() {
        return this.e;
    }

    public final String LIZJ() {
        return this.c;
    }

    public final String getKey() {
        return this.a;
    }

    public FeaturePanelBreathAnimationConf() {
        this.g = true;
    }

    public FeaturePanelBreathAnimationConf(Parcel parcel) {
        super(parcel);
        this.g = true;
        this.a = parcel.readString();
        if (parcel.readByte() == 0) {
            this.b = null;
        } else {
            this.b = Integer.valueOf(parcel.readInt());
        }
        this.c = parcel.readString();
        if (parcel.readByte() == 0) {
            this.d = null;
        } else {
            this.d = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.e = null;
        } else {
            this.e = Float.valueOf(parcel.readFloat());
        }
        this.f = parcel.createTypedArrayList(StraExitConfig.CREATOR);
    }
}
