package com.ss.android.ugc.aweme.im.sdk.chat.strategy;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.service.model.IBusinessData;
import java.util.List;

/* loaded from: classes18.dex */
public final class SharePanelFuncConfig extends IBusinessData {
    public static final Parcelable.Creator<SharePanelFuncConfig> CREATOR = new C445510HSg(SharePanelFuncConfig.class);

    @SerializedName("func_config")
    public List<SharePanelLine> a;

    public SharePanelFuncConfig(Parcel parcel) {
        super(parcel);
        this.a = parcel.createTypedArrayList(SharePanelLine.CREATOR);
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

    public SharePanelFuncConfig() {
    }

    public final List<SharePanelLine> LIZ() {
        return this.a;
    }

    public final void LIZIZ(List<SharePanelLine> list) {
        this.a = list;
    }
}
