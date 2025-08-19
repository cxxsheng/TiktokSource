package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.SkipEditModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class SkipEditModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<SkipEditModel> CREATOR = new Parcelable.Creator<SkipEditModel>() { // from class: X.0TQD
        @Override // android.os.Parcelable.Creator
        public final SkipEditModel[] newArray(int i) {
            return new SkipEditModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SkipEditModel createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            return new SkipEditModel(z);
        }
    };

    @SerializedName("skip_edit_to_publish")
    public boolean skipEditToPublish;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.skipEditToPublish ? 1 : 0);
    }

    public final boolean getSkipEditToPublish() {
        return this.skipEditToPublish;
    }

    public SkipEditModel() {
        this(false);
    }

    public final void setSkipEditToPublish(boolean z) {
        this.skipEditToPublish = z;
    }

    public SkipEditModel(boolean z) {
        this.skipEditToPublish = z;
    }
}
