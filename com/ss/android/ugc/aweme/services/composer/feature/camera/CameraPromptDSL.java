package com.ss.android.ugc.aweme.services.composer.feature.camera;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class CameraPromptDSL extends CameraPrompt implements Slab {
    public static final Parcelable.Creator<CameraPromptDSL> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<CameraPromptDSL> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CameraPromptDSL createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new CameraPromptDSL();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CameraPromptDSL[] newArray(int i) {
            return new CameraPromptDSL[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.camera.CameraPrompt, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.camera.CameraPrompt, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public CameraPromptDSL() {
        super(null, null, null, null);
    }
}
