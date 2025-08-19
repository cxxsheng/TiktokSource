package com.ss.android.ugc.aweme.services.composer.feature.camera;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.android.ugc.aweme.services.composer.feature.camera.basic.BasicCamera;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class PageCameraBasicDSL extends BasicCamera implements Slab {
    public static final Parcelable.Creator<PageCameraBasicDSL> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<PageCameraBasicDSL> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PageCameraBasicDSL createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new PageCameraBasicDSL();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PageCameraBasicDSL[] newArray(int i) {
            return new PageCameraBasicDSL[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.camera.basic.BasicCamera, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.camera.basic.BasicCamera, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public PageCameraBasicDSL() {
        super(null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final BasicCameraMediaTypeDSL mediaType(Function1<? super BasicCameraMediaTypeDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        BasicCameraMediaTypeDSL basicCameraMediaTypeDSL = new BasicCameraMediaTypeDSL();
        init.invoke(basicCameraMediaTypeDSL);
        setMediaType(basicCameraMediaTypeDSL);
        return basicCameraMediaTypeDSL;
    }
}
