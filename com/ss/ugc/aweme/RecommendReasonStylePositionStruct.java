package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class RecommendReasonStylePositionStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<RecommendReasonStylePositionStruct> CREATOR = new C445510HSg(RecommendReasonStylePositionStruct.class);

    @SerializedName("end")
    public final int end;

    @SerializedName("start")
    public final int start;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.start);
        parcel.writeInt(this.end);
    }

    public RecommendReasonStylePositionStruct() {
    }

    public final int getEnd() {
        return this.end;
    }

    public final int getStart() {
        return this.start;
    }

    public RecommendReasonStylePositionStruct(Parcel parcel) {
        this.start = parcel.readInt();
        this.end = parcel.readInt();
    }
}
