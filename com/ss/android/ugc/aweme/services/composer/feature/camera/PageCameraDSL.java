package com.ss.android.ugc.aweme.services.composer.feature.camera;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.android.ugc.aweme.services.composer.performance.camera.PerformanceCamera;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class PageCameraDSL extends PageCamera implements Slab {
    public static final Parcelable.Creator<PageCameraDSL> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<PageCameraDSL> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PageCameraDSL createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new PageCameraDSL();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PageCameraDSL[] newArray(int i) {
            return new PageCameraDSL[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public PageCameraDSL() {
        super(null, null, null, null, null, null);
    }

    public final PageCameraBasicDSL basic(Function1<? super PageCameraBasicDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        PageCameraBasicDSL pageCameraBasicDSL = new PageCameraBasicDSL();
        init.invoke(pageCameraBasicDSL);
        setBasic(pageCameraBasicDSL);
        return pageCameraBasicDSL;
    }

    public final PageCameraFeatureDSL feature(Function1<? super PageCameraFeatureDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        PageCameraFeatureDSL pageCameraFeatureDSL = new PageCameraFeatureDSL();
        init.invoke(pageCameraFeatureDSL);
        setFeature(pageCameraFeatureDSL);
        return pageCameraFeatureDSL;
    }

    public final PerformanceCamera performance(Function1<? super PagePerformanceCameraCompatDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        PagePerformanceCameraCompatDSL pagePerformanceCameraCompatDSL = new PagePerformanceCameraCompatDSL();
        init.invoke(pagePerformanceCameraCompatDSL);
        setPerformance(pagePerformanceCameraCompatDSL);
        return pagePerformanceCameraCompatDSL;
    }
}
