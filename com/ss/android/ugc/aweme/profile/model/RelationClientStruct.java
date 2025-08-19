package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;

/* loaded from: classes24.dex */
public final class RelationClientStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<RelationClientStruct> CREATOR = new C445510HSg(RelationClientStruct.class);
    public int recommendUserCellType;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.recommendUserCellType);
    }

    public RelationClientStruct() {
    }

    public final int getRecommendUserCellType() {
        return this.recommendUserCellType;
    }

    public final void setRecommendUserCellType(int i) {
        this.recommendUserCellType = i;
    }

    public RelationClientStruct(Parcel parcel) {
        this.recommendUserCellType = parcel.readInt();
    }
}
