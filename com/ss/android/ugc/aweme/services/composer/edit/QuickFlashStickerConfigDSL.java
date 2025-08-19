package com.ss.android.ugc.aweme.services.composer.edit;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.ugc.aweme.sticker.BasicConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class QuickFlashStickerConfigDSL extends QuickFlashStickerConfigCompat {
    public static final Parcelable.Creator<QuickFlashStickerConfigDSL> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<QuickFlashStickerConfigDSL> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final QuickFlashStickerConfigDSL createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new QuickFlashStickerConfigDSL();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final QuickFlashStickerConfigDSL[] newArray(int i) {
            return new QuickFlashStickerConfigDSL[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.edit.QuickFlashStickerConfigCompat, com.ss.ugc.aweme.sticker.QuickFlashStickerConfig, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public QuickFlashStickerConfigDSL() {
        super(new BasicConfigDsl());
    }

    public final BasicConfigCompat basicConfig(Function1<? super BasicConfigDsl, Unit> init) {
        BasicConfigCompat basicConfigCompat;
        Intrinsics.checkNotNullParameter(init, "init");
        BasicConfig basic = getBasic();
        if ((basic instanceof BasicConfigDsl) && (basicConfigCompat = (BasicConfigCompat) basic) != null) {
            init.invoke(basicConfigCompat);
            return basicConfigCompat;
        }
        return new BasicConfigCompat();
    }
}
