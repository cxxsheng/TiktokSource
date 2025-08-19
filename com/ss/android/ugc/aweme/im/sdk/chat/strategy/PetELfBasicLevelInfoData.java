package com.ss.android.ugc.aweme.im.sdk.chat.strategy;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes29.dex */
public final class PetELfBasicLevelInfoData implements Parcelable {
    public static final Parcelable.Creator<PetELfBasicLevelInfoData> CREATOR = new C445510HSg(PetELfBasicLevelInfoData.class);

    @SerializedName("pet_elf_id")
    public final String a;

    @SerializedName("target_exp_info")
    public final List<PetElfTargetExp> b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeTypedList(this.b);
    }

    public PetELfBasicLevelInfoData() {
    }

    public final String LIZ() {
        return this.a;
    }

    public final List<PetElfTargetExp> LIZIZ() {
        return this.b;
    }

    public PetELfBasicLevelInfoData(Parcel parcel) {
        this.a = parcel.readString();
        this.b = parcel.createTypedArrayList(PetElfTargetExp.CREATOR);
    }
}
