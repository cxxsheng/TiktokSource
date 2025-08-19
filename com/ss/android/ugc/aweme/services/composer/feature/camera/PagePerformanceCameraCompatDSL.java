package com.ss.android.ugc.aweme.services.composer.feature.camera;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.android.ugc.aweme.services.composer.performance.camera.PerformanceCamera;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class PagePerformanceCameraCompatDSL extends PerformanceCamera implements Slab {
    public static final Parcelable.Creator<PagePerformanceCameraCompatDSL> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<PagePerformanceCameraCompatDSL> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PagePerformanceCameraCompatDSL createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new PagePerformanceCameraCompatDSL();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PagePerformanceCameraCompatDSL[] newArray(int i) {
            return new PagePerformanceCameraCompatDSL[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.performance.camera.PerformanceCamera, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.performance.camera.PerformanceCamera, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public PagePerformanceCameraCompatDSL() {
        super(null);
    }
}
