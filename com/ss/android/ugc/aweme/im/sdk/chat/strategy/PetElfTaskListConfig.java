package com.ss.android.ugc.aweme.im.sdk.chat.strategy;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.service.model.IBusinessData;
import java.util.List;

/* loaded from: classes29.dex */
public final class PetElfTaskListConfig extends IBusinessData {
    public static final Parcelable.Creator<PetElfTaskListConfig> CREATOR = new C445510HSg(PetElfTaskListConfig.class);

    @SerializedName("each_task")
    public final List<PetElfTaskData> a;

    @SerializedName("basic_stage_info")
    public final List<PetELfBasicLevelInfoData> b;

    public PetElfTaskListConfig(Parcel parcel) {
        super(parcel);
        this.a = parcel.createTypedArrayList(PetElfTaskData.CREATOR);
        this.b = parcel.createTypedArrayList(PetELfBasicLevelInfoData.CREATOR);
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IBusinessData, android.os.Parcelable
    public final int describeContents() {
        return super.describeContents();
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IBusinessData, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeTypedList(this.a);
        parcel.writeTypedList(this.b);
    }

    public PetElfTaskListConfig() {
    }

    public final List<PetELfBasicLevelInfoData> LIZ() {
        return this.b;
    }
}
