package com.ss.android.ugc.aweme.services.composer.edit;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class InteractInfoDSL extends InteractInfo {
    public static final Parcelable.Creator<InteractInfoDSL> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<InteractInfoDSL> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final InteractInfoDSL createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new InteractInfoDSL();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final InteractInfoDSL[] newArray(int i) {
            return new InteractInfoDSL[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.edit.InteractInfo, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.edit.InteractInfo, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }
}
