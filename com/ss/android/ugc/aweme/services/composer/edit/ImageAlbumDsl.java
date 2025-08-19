package com.ss.android.ugc.aweme.services.composer.edit;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ImageAlbumDsl extends ImageAlbumCompat implements Slab {
    public static final Parcelable.Creator<ImageAlbumDsl> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<ImageAlbumDsl> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ImageAlbumDsl createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new ImageAlbumDsl();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ImageAlbumDsl[] newArray(int i) {
            return new ImageAlbumDsl[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.edit.ImageAlbumCompat, com.ss.ugc.aweme.images.ImageAlbum, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final ImageCompat image(Function1<? super ImageDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        ImageDsl imageDsl = new ImageDsl();
        init.invoke(imageDsl);
        getContents().add(imageDsl);
        return imageDsl;
    }
}
