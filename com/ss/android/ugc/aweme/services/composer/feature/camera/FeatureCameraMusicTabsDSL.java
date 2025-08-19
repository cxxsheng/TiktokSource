package com.ss.android.ugc.aweme.services.composer.feature.camera;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraMusicTabs;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FeatureCameraMusicTabsDSL extends FeatureCameraMusicTabs implements Slab {
    public static final Parcelable.Creator<FeatureCameraMusicTabsDSL> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<FeatureCameraMusicTabsDSL> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureCameraMusicTabsDSL createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new FeatureCameraMusicTabsDSL();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureCameraMusicTabsDSL[] newArray(int i) {
            return new FeatureCameraMusicTabsDSL[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraMusicTabs, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraMusicTabs, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public FeatureCameraMusicTabsDSL() {
        super(null, null, null);
    }
}
