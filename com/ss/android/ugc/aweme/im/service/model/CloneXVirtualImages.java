package com.ss.android.ugc.aweme.im.service.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes29.dex */
public final class CloneXVirtualImages extends IBusinessData {
    public static final Parcelable.Creator<CloneXVirtualImages> CREATOR = new C445510HSg(CloneXVirtualImages.class);

    @SerializedName("light_interaction")
    public List<CloneXVirtualImage> a;

    public CloneXVirtualImages(Parcel parcel) {
        super(parcel);
        this.a = parcel.createTypedArrayList(CloneXVirtualImage.CREATOR);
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

    public CloneXVirtualImages() {
    }

    public final List<CloneXVirtualImage> LIZ() {
        return this.a;
    }
}
