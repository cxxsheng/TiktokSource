package com.ss.android.ugc.aweme.services.composer.edit;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.edit.IBasicConfigDsl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class HashTagStickerConfigDsl extends HashTagStickerConfigCompat implements IBasicConfigDsl {
    public static final Parcelable.Creator<HashTagStickerConfigDsl> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<HashTagStickerConfigDsl> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final HashTagStickerConfigDsl createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new HashTagStickerConfigDsl();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final HashTagStickerConfigDsl[] newArray(int i) {
            return new HashTagStickerConfigDsl[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.edit.HashTagStickerConfigCompat, com.ss.ugc.aweme.sticker.HashtagStickerConfig, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public HashTagStickerConfigDsl() {
        super(new BasicConfigDsl());
    }

    @Override // com.ss.android.ugc.aweme.services.composer.edit.IBasicConfigDsl
    public BasicConfigCompat basicConfig(Function1<? super BasicConfigDsl, Unit> function1) {
        return IBasicConfigDsl.DefaultImpls.basicConfig(this, function1);
    }
}
