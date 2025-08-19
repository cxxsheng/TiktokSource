package com.ss.ugc.aweme.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.common.WorkSynchronizationModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class WorkSynchronizationModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<WorkSynchronizationModel> CREATOR = new Parcelable.Creator<WorkSynchronizationModel>() { // from class: X.0eaS
        @Override // android.os.Parcelable.Creator
        public final WorkSynchronizationModel[] newArray(int i) {
            return new WorkSynchronizationModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final WorkSynchronizationModel createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            return new WorkSynchronizationModel(boolValueOf);
        }
    };

    @SerializedName("is_sync_to_ulike")
    public Boolean isSyncToUlike;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        int iBooleanValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        Boolean bool = this.isSyncToUlike;
        if (bool == null) {
            iBooleanValue = 0;
        } else {
            dest.writeInt(1);
            iBooleanValue = bool.booleanValue();
        }
        dest.writeInt(iBooleanValue);
    }

    public final Boolean isSyncToUlike() {
        return this.isSyncToUlike;
    }

    public WorkSynchronizationModel() {
        this(null);
    }

    public final void setSyncToUlike(Boolean bool) {
        this.isSyncToUlike = bool;
    }

    public WorkSynchronizationModel(Boolean bool) {
        this.isSyncToUlike = bool;
    }
}
