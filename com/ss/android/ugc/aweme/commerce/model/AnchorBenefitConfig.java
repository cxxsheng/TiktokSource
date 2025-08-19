package com.ss.android.ugc.aweme.commerce.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class AnchorBenefitConfig implements Serializable, Parcelable {
    public static final Parcelable.Creator<AnchorBenefitConfig> CREATOR = new C445510HSg(AnchorBenefitConfig.class);

    @SerializedName("benefit_param")
    public String benefitParam;

    /* renamed from: switch, reason: not valid java name */
    @SerializedName("benefit_switch")
    public boolean f27switch;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.f27switch ? (byte) 1 : (byte) 0);
        parcel.writeString(this.benefitParam);
    }

    public AnchorBenefitConfig() {
    }

    public final String getBenefitParam() {
        return this.benefitParam;
    }

    public final boolean getSwitch() {
        return this.f27switch;
    }

    public final void setBenefitParam(String str) {
        this.benefitParam = str;
    }

    public final void setSwitch(boolean z) {
        this.f27switch = z;
    }

    public AnchorBenefitConfig(Parcel parcel) {
        boolean z;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.f27switch = z;
        this.benefitParam = parcel.readString();
    }
}
