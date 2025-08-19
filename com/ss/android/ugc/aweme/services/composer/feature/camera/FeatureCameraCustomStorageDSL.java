package com.ss.android.ugc.aweme.services.composer.feature.camera;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.ugc.aweme.creation.settings.FeatureCameraCustomStorage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FeatureCameraCustomStorageDSL extends FeatureCameraCustomStorage implements Slab {
    public static final Parcelable.Creator<FeatureCameraCustomStorageDSL> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<FeatureCameraCustomStorageDSL> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureCameraCustomStorageDSL createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new FeatureCameraCustomStorageDSL();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureCameraCustomStorageDSL[] newArray(int i) {
            return new FeatureCameraCustomStorageDSL[i];
        }
    }

    @Override // com.ss.ugc.aweme.creation.settings.FeatureCameraCustomStorage, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public FeatureCameraCustomStorageDSL() {
        super(null, null);
    }
}
