package com.ss.android.ugc.aweme.shortvideo.cocreate.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.cocreate.model.CoSearchPreParams;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class CoSearchPreParams implements Parcelable {
    public static final Parcelable.Creator<CoSearchPreParams> CREATOR = new Parcelable.Creator<CoSearchPreParams>() { // from class: X.0GnW
        @Override // android.os.Parcelable.Creator
        public final CoSearchPreParams[] newArray(int i) {
            return new CoSearchPreParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CoSearchPreParams createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new CoSearchPreParams();
        }
    };

    @SerializedName("pre_query_ids")
    public String a = "";

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final void LIZ(String str) {
        this.a = str;
    }
}
