package com.ss.android.ugc.aweme.services.composer.feature.camera;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraTab;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FeatureCameraTabDSL extends FeatureCameraTab implements Slab, Parcelable {
    public static final Parcelable.Creator<FeatureCameraTabDSL> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<FeatureCameraTabDSL> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureCameraTabDSL createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new FeatureCameraTabDSL();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureCameraTabDSL[] newArray(int i) {
            return new FeatureCameraTabDSL[i];
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public FeatureCameraTabDSL() {
        super(null, new ArrayList(), new LinkedHashMap());
    }

    public final FeatureCameraTabMode mode(Function1<? super FeatureCameraTabModeDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureCameraTabModeDSL featureCameraTabModeDSL = new FeatureCameraTabModeDSL();
        init.invoke(featureCameraTabModeDSL);
        getModeList().add(featureCameraTabModeDSL);
        return featureCameraTabModeDSL;
    }
}
