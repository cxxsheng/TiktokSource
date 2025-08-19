package com.ss.android.ugc.aweme.services.composer.common;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class DualCameraDsl extends DualCameraCompat implements Slab {
    public static final Parcelable.Creator<DualCameraDsl> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<DualCameraDsl> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DualCameraDsl createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new DualCameraDsl();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DualCameraDsl[] newArray(int i) {
            return new DualCameraDsl[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.common.DualCameraCompat, com.ss.ugc.aweme.creation.publish.DualCamera, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }
}
