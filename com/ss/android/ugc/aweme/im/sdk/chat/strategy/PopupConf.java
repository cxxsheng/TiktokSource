package com.ss.android.ugc.aweme.im.sdk.chat.strategy;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.service.model.IBusinessData;
import java.util.List;

/* loaded from: classes24.dex */
public final class PopupConf extends IBusinessData {
    public static final Parcelable.Creator<PopupConf> CREATOR = new C445510HSg(PopupConf.class);

    @SerializedName("popup_conf")
    public final List<PopupConfDetail> a;

    public PopupConf(Parcel parcel) {
        super(parcel);
        this.a = parcel.createTypedArrayList(PopupConfDetail.CREATOR);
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

    public PopupConf() {
    }
}
