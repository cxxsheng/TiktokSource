package com.ss.android.ugc.aweme.services.composer.feature.album;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbumSelectControlMediaSource;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class BasicAlbumSelectControlMediaSourceDSL extends BasicAlbumSelectControlMediaSource implements Slab {
    public static final Parcelable.Creator<BasicAlbumSelectControlMediaSourceDSL> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<BasicAlbumSelectControlMediaSourceDSL> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BasicAlbumSelectControlMediaSourceDSL createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new BasicAlbumSelectControlMediaSourceDSL();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BasicAlbumSelectControlMediaSourceDSL[] newArray(int i) {
            return new BasicAlbumSelectControlMediaSourceDSL[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbumSelectControlMediaSource, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbumSelectControlMediaSource, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public BasicAlbumSelectControlMediaSourceDSL() {
        super(null, null, null);
    }
}
