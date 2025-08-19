package com.ss.android.ugc.aweme.services.composer.feature.camera;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraMusic;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FeatureCameraMusicDSL extends FeatureCameraMusic implements Slab {
    public static final Parcelable.Creator<FeatureCameraMusicDSL> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<FeatureCameraMusicDSL> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureCameraMusicDSL createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new FeatureCameraMusicDSL();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureCameraMusicDSL[] newArray(int i) {
            return new FeatureCameraMusicDSL[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraMusic, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraMusic, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public FeatureCameraMusicDSL() {
        super(null, null, null, null, null, null, null, null);
    }

    public final FeatureCameraMusicTabsDSL tabs(Function1<? super FeatureCameraMusicTabsDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureCameraMusicTabsDSL featureCameraMusicTabsDSL = new FeatureCameraMusicTabsDSL();
        init.invoke(featureCameraMusicTabsDSL);
        setTabs(featureCameraMusicTabsDSL);
        return featureCameraMusicTabsDSL;
    }
}
