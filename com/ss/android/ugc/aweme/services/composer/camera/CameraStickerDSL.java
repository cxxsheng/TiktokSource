package com.ss.android.ugc.aweme.services.composer.camera;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.edit.NewHashTagStickerConfigCompat;
import com.ss.android.ugc.aweme.services.composer.edit.NewHashTagStickerConfigDsl;
import com.ss.android.ugc.aweme.services.composer.edit.QuickFlashStickerConfigCompat;
import com.ss.android.ugc.aweme.services.composer.edit.QuickFlashStickerConfigDSL;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class CameraStickerDSL extends CameraStickerCompat {
    public static final Parcelable.Creator<CameraStickerDSL> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<CameraStickerDSL> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CameraStickerDSL createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new CameraStickerDSL();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CameraStickerDSL[] newArray(int i) {
            return new CameraStickerDSL[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.camera.CameraStickerCompat, com.ss.ugc.aweme.creation.camera.CameraSticker, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final NewHashTagStickerConfigCompat newHashtagSticker(Function1<? super NewHashTagStickerConfigDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        NewHashTagStickerConfigDsl newHashTagStickerConfigDsl = new NewHashTagStickerConfigDsl();
        init.invoke(newHashTagStickerConfigDsl);
        setNewHashtagSticker(newHashTagStickerConfigDsl);
        return newHashTagStickerConfigDsl;
    }

    public final QuickFlashStickerConfigCompat quickFlashSticker(Function1<? super QuickFlashStickerConfigDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        QuickFlashStickerConfigDSL quickFlashStickerConfigDSL = new QuickFlashStickerConfigDSL();
        init.invoke(quickFlashStickerConfigDSL);
        setQuickFlashSticker(quickFlashStickerConfigDSL);
        return quickFlashStickerConfigDSL;
    }
}
