package com.ss.android.ugc.aweme.im.sdk.chat.strategy;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes18.dex */
public final class SharePanelLine implements Parcelable {
    public static final Parcelable.Creator<SharePanelLine> CREATOR = new C445510HSg(SharePanelLine.class);

    @SerializedName("line")
    public List<SharePanelBtn> a;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.a);
    }

    public SharePanelLine() {
    }

    public final List<SharePanelBtn> LIZ() {
        return this.a;
    }

    public final void LIZIZ(List<SharePanelBtn> list) {
        this.a = list;
    }

    public SharePanelLine(Parcel parcel) {
        this.a = parcel.createTypedArrayList(SharePanelBtn.CREATOR);
    }
}
