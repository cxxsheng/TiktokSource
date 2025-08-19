package com.ss.android.ugc.aweme.services.composer.feature.camera;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FeatureCameraTabModeDSL extends FeatureCameraTabMode implements Slab {
    public static final Parcelable.Creator<FeatureCameraTabModeDSL> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<FeatureCameraTabModeDSL> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureCameraTabModeDSL createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new FeatureCameraTabModeDSL();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureCameraTabModeDSL[] newArray(int i) {
            return new FeatureCameraTabModeDSL[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.camera.FeatureCameraTabMode, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.camera.FeatureCameraTabMode, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public FeatureCameraTabModeDSL() {
        super(null, null, null, new ArrayList(), false);
    }

    public final FeatureCameraTabMode subMode(Function1<? super FeatureCameraTabModeDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureCameraTabModeDSL featureCameraTabModeDSL = new FeatureCameraTabModeDSL();
        init.invoke(featureCameraTabModeDSL);
        getSubModeList().add(featureCameraTabModeDSL);
        return featureCameraTabModeDSL;
    }
}
