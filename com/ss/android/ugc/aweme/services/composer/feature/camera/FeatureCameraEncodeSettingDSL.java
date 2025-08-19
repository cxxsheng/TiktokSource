package com.ss.android.ugc.aweme.services.composer.feature.camera;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraEncodeSetting;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class FeatureCameraEncodeSettingDSL extends FeatureCameraEncodeSetting implements Slab {
    public static final Parcelable.Creator<FeatureCameraEncodeSettingDSL> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<FeatureCameraEncodeSettingDSL> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureCameraEncodeSettingDSL createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new FeatureCameraEncodeSettingDSL();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureCameraEncodeSettingDSL[] newArray(int i) {
            return new FeatureCameraEncodeSettingDSL[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraEncodeSetting, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraEncodeSetting, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public FeatureCameraEncodeSettingDSL() {
        super(null, null);
    }
}
