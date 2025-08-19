package com.ss.android.ugc.aweme.services.composer.edit;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.edit.IBasicConfigDsl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class TextStickerConfigDsl extends TextStickerConfigCompat implements IBasicConfigDsl {
    public static final Parcelable.Creator<TextStickerConfigDsl> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<TextStickerConfigDsl> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TextStickerConfigDsl createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new TextStickerConfigDsl();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TextStickerConfigDsl[] newArray(int i) {
            return new TextStickerConfigDsl[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.edit.TextStickerConfigCompat, com.ss.ugc.aweme.sticker.TextStickerConfig, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public TextStickerConfigDsl() {
        super(new BasicConfigDsl());
    }

    @Override // com.ss.android.ugc.aweme.services.composer.edit.IBasicConfigDsl
    public BasicConfigCompat basicConfig(Function1<? super BasicConfigDsl, Unit> function1) {
        return IBasicConfigDsl.DefaultImpls.basicConfig(this, function1);
    }
}
