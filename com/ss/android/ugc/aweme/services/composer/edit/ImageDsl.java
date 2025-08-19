package com.ss.android.ugc.aweme.services.composer.edit;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ImageDsl extends ImageCompat {
    public static final Parcelable.Creator<ImageDsl> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<ImageDsl> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ImageDsl createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new ImageDsl();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ImageDsl[] newArray(int i) {
            return new ImageDsl[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.edit.ImageCompat, com.ss.ugc.aweme.images.Image, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final FilterConfigCompat filter(Function1<? super FilterConfigDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FilterConfigDsl filterConfigDsl = new FilterConfigDsl();
        init.invoke(filterConfigDsl);
        setFilterConfig(filterConfigDsl);
        return filterConfigDsl;
    }

    public final StickersConfigCompat stickers(Function1<? super StickerDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        StickerDsl stickerDsl = new StickerDsl();
        init.invoke(stickerDsl);
        setStickerConfig(stickerDsl);
        return stickerDsl;
    }
}
