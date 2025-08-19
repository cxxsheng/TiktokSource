package com.ss.android.ugc.aweme.services.composer.feature.camera;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.android.ugc.aweme.services.composer.feature.camera.basic.BasicCameraMediaType;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class BasicCameraMediaTypeDSL extends BasicCameraMediaType implements Slab {
    public static final Parcelable.Creator<BasicCameraMediaTypeDSL> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<BasicCameraMediaTypeDSL> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BasicCameraMediaTypeDSL createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new BasicCameraMediaTypeDSL();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BasicCameraMediaTypeDSL[] newArray(int i) {
            return new BasicCameraMediaTypeDSL[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.camera.basic.BasicCameraMediaType, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.camera.basic.BasicCameraMediaType, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public BasicCameraMediaTypeDSL() {
        super(null, null, null);
    }
}
