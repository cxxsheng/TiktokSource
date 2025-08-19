package com.ss.android.ugc.aweme.services.composer.feature.camera;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraZoom;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FeatureCameraZoomDSL extends FeatureCameraZoom implements Slab {
    public static final Parcelable.Creator<FeatureCameraZoomDSL> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<FeatureCameraZoomDSL> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureCameraZoomDSL createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new FeatureCameraZoomDSL();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureCameraZoomDSL[] newArray(int i) {
            return new FeatureCameraZoomDSL[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraZoom, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraZoom, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public FeatureCameraZoomDSL() {
        super(null, null);
    }
}
