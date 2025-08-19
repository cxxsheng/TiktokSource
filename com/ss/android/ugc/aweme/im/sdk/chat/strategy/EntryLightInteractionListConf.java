package com.ss.android.ugc.aweme.im.sdk.chat.strategy;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.service.model.IBusinessData;
import com.ss.android.ugc.aweme.im.service.service.EntryLightInteractionConf;
import java.util.List;

/* loaded from: classes24.dex */
public final class EntryLightInteractionListConf extends IBusinessData {
    public static final Parcelable.Creator<EntryLightInteractionListConf> CREATOR = new C445510HSg(EntryLightInteractionListConf.class);

    @SerializedName("configs")
    public final List<EntryLightInteractionConf> a;

    public EntryLightInteractionListConf(Parcel parcel) {
        super(parcel);
        this.a = parcel.createTypedArrayList(EntryLightInteractionConf.CREATOR);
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

    public EntryLightInteractionListConf() {
    }

    public final List<EntryLightInteractionConf> LIZ() {
        return this.a;
    }
}
