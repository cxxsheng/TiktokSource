package com.ss.android.ugc.aweme.commercialize.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;

/* loaded from: classes12.dex */
public final class SearchAlbumAdaptiveModel implements Serializable, Parcelable {
    public static final Parcelable.Creator<SearchAlbumAdaptiveModel> CREATOR = new C445510HSg(SearchAlbumAdaptiveModel.class);
    public boolean enable;
    public float proportion;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.enable ? (byte) 1 : (byte) 0);
        parcel.writeFloat(this.proportion);
    }

    public SearchAlbumAdaptiveModel() {
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final float getProportion() {
        return this.proportion;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setProportion(float f) {
        this.proportion = f;
    }

    public SearchAlbumAdaptiveModel(Parcel parcel) {
        boolean z;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.enable = z;
        this.proportion = parcel.readFloat();
    }
}
