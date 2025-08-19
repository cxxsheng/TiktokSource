package com.ss.android.ugc.aweme.services.composer.feature.camera;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraToolbarUIConfig;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ToolbarConfigUIDSL extends FeatureCameraToolbarUIConfig implements Slab {
    public static final Parcelable.Creator<ToolbarConfigUIDSL> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<ToolbarConfigUIDSL> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ToolbarConfigUIDSL createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new ToolbarConfigUIDSL();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ToolbarConfigUIDSL[] newArray(int i) {
            return new ToolbarConfigUIDSL[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraToolbarUIConfig, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraToolbarUIConfig, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public ToolbarConfigUIDSL() {
        super("", null, null);
    }
}
