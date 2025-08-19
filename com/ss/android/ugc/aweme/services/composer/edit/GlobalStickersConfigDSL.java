package com.ss.android.ugc.aweme.services.composer.edit;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class GlobalStickersConfigDSL extends GlobalStickersConfigCompat implements Slab {
    public static final Parcelable.Creator<GlobalStickersConfigDSL> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<GlobalStickersConfigDSL> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GlobalStickersConfigDSL createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new GlobalStickersConfigDSL();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GlobalStickersConfigDSL[] newArray(int i) {
            return new GlobalStickersConfigDSL[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.edit.GlobalStickersConfigCompat, com.ss.ugc.aweme.sticker.GlobalStickersConfig, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final NewHashTagStickerConfigCompat newHashTagSticker(Function1<? super NewHashTagStickerConfigDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        NewHashTagStickerConfigDsl newHashTagStickerConfigDsl = new NewHashTagStickerConfigDsl();
        init.invoke(newHashTagStickerConfigDsl);
        getNewHashtagSticker().add(newHashTagStickerConfigDsl);
        return newHashTagStickerConfigDsl;
    }

    public final QuickFlashStickerConfigCompat quickFlashSticker(Function1<? super QuickFlashStickerConfigDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        QuickFlashStickerConfigDSL quickFlashStickerConfigDSL = new QuickFlashStickerConfigDSL();
        init.invoke(quickFlashStickerConfigDSL);
        getQuickFlashSticker().add(quickFlashStickerConfigDSL);
        return quickFlashStickerConfigDSL;
    }
}
