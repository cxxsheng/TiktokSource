package com.ss.android.ugc.aweme.shortvideo.infini;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.shortvideo.infini.SingleCreationModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class SingleCreationModel implements Serializable, Parcelable {
    public static final Parcelable.Creator<SingleCreationModel> CREATOR = new Parcelable.Creator<SingleCreationModel>() { // from class: X.0TZr
        @Override // android.os.Parcelable.Creator
        public final SingleCreationModel[] newArray(int i) {
            return new SingleCreationModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SingleCreationModel createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            return new SingleCreationModel(z);
        }
    };
    public final boolean inSingleCreation;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.inSingleCreation ? 1 : 0);
    }

    public final boolean getInSingleCreation() {
        return this.inSingleCreation;
    }

    public SingleCreationModel() {
        this(false);
    }

    public SingleCreationModel(boolean z) {
        this.inSingleCreation = z;
    }
}
