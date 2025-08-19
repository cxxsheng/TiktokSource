package com.ss.android.ugc.aweme.im.sdk.chat.strategy;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.service.model.IBusinessData;
import java.util.List;

/* loaded from: classes29.dex */
public final class SkyLightGroupSort extends IBusinessData {
    public static final Parcelable.Creator<SkyLightGroupSort> CREATOR = new C445510HSg(SkyLightGroupSort.class);

    @SerializedName("groups")
    public final List<GroupSort> a;

    public SkyLightGroupSort(Parcel parcel) {
        super(parcel);
        this.a = parcel.createTypedArrayList(GroupSort.CREATOR);
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IBusinessData, android.os.Parcelable
    public final int describeContents() {
        return super.describeContents();
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IBusinessData, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeTypedList(this.a);
    }

    public SkyLightGroupSort() {
    }

    public final List<GroupSort> LIZ() {
        return this.a;
    }
}
