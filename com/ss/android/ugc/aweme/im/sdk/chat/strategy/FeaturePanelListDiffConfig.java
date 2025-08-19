package com.ss.android.ugc.aweme.im.sdk.chat.strategy;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.service.model.IBusinessData;
import java.util.List;

/* loaded from: classes29.dex */
public final class FeaturePanelListDiffConfig extends IBusinessData {
    public static final Parcelable.Creator<FeaturePanelListDiffConfig> CREATOR = new C445510HSg(FeaturePanelListDiffConfig.class);

    @SerializedName("apply_groups")
    public List<FeaturePanelListConfig> a;

    public FeaturePanelListDiffConfig(Parcel parcel) {
        super(parcel);
        this.a = parcel.createTypedArrayList(FeaturePanelListConfig.CREATOR);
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

    public FeaturePanelListDiffConfig() {
    }

    public final List<FeaturePanelListConfig> LIZ() {
        return this.a;
    }
}
