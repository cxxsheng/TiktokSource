package com.ss.android.ugc.aweme.services.composer.feature.camera;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraCountDown;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FeatureCameraCountDownDSL extends FeatureCameraCountDown implements Slab {
    public static final Parcelable.Creator<FeatureCameraCountDownDSL> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<FeatureCameraCountDownDSL> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureCameraCountDownDSL createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new FeatureCameraCountDownDSL();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureCameraCountDownDSL[] newArray(int i) {
            return new FeatureCameraCountDownDSL[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraCountDown, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraCountDown, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public FeatureCameraCountDownDSL() {
        super(null);
    }
}
