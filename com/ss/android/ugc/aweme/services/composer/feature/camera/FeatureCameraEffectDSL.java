package com.ss.android.ugc.aweme.services.composer.feature.camera;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraEffect;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class FeatureCameraEffectDSL extends FeatureCameraEffect implements Slab {
    public static final Parcelable.Creator<FeatureCameraEffectDSL> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<FeatureCameraEffectDSL> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureCameraEffectDSL createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new FeatureCameraEffectDSL();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureCameraEffectDSL[] newArray(int i) {
            return new FeatureCameraEffectDSL[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraEffect, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraEffect, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public FeatureCameraEffectDSL() {
        super(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }
}
