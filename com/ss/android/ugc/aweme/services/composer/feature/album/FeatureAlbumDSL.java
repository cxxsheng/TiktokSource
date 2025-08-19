package com.ss.android.ugc.aweme.services.composer.feature.album;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.android.ugc.aweme.services.composer.feature.album.features.FeatureAlbum;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FeatureAlbumDSL extends FeatureAlbum implements Slab {
    public static final Parcelable.Creator<FeatureAlbumDSL> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<FeatureAlbumDSL> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureAlbumDSL createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new FeatureAlbumDSL();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureAlbumDSL[] newArray(int i) {
            return new FeatureAlbumDSL[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.album.features.FeatureAlbum, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.album.features.FeatureAlbum, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public FeatureAlbumDSL() {
        super(null, null, null, null, null, false, false, null, false, false, null, null, null, null, null, null, null, null, null);
    }
}
