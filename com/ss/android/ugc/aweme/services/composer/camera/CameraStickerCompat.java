package com.ss.android.ugc.aweme.services.composer.camera;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.ugc.aweme.creation.camera.CameraSticker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class CameraStickerCompat extends CameraSticker {
    public static final Parcelable.Creator<CameraStickerCompat> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<CameraStickerCompat> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CameraStickerCompat createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new CameraStickerCompat();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CameraStickerCompat[] newArray(int i) {
            return new CameraStickerCompat[i];
        }
    }

    @Override // com.ss.ugc.aweme.creation.camera.CameraSticker, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public CameraStickerCompat() {
        super(null, null);
    }
}
