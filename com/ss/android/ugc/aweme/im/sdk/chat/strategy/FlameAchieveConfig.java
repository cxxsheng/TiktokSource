package com.ss.android.ugc.aweme.im.sdk.chat.strategy;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.adapter.FlameAchieveConfigJsonAdapter;
import com.ss.android.ugc.aweme.im.service.model.IBusinessData;

@JsonAdapter(FlameAchieveConfigJsonAdapter.class)
/* loaded from: classes21.dex */
public final class FlameAchieveConfig extends IBusinessData {
    public static final Parcelable.Creator<FlameAchieveConfig> CREATOR = new C445510HSg(FlameAchieveConfig.class);

    @SerializedName("raw_data")
    public String a;

    @Override // com.ss.android.ugc.aweme.im.service.model.IBusinessData, android.os.Parcelable
    public final int describeContents() {
        return super.describeContents();
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IBusinessData, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.a);
    }

    public FlameAchieveConfig() {
    }

    public final String LIZ() {
        return this.a;
    }

    public final void LIZIZ(String str) {
        this.a = str;
    }

    public FlameAchieveConfig(Parcel parcel) {
        super(parcel);
        this.a = parcel.readString();
    }
}
