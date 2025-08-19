package com.ss.android.ugc.aweme.services.composer.feature.album;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbum;
import com.ss.android.ugc.aweme.services.composer.feature.album.features.FeatureAlbum;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class PageAlbumDSL extends PageAlbum implements Slab {
    public static final Parcelable.Creator<PageAlbumDSL> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<PageAlbumDSL> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PageAlbumDSL createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new PageAlbumDSL();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PageAlbumDSL[] newArray(int i) {
            return new PageAlbumDSL[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.album.PageAlbum, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.album.PageAlbum, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public PageAlbumDSL() {
        super(null, null, null, null);
    }

    public final BasicAlbum basic(Function1<? super BasicAlbumDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        BasicAlbumDSL basicAlbumDSL = new BasicAlbumDSL();
        init.invoke(basicAlbumDSL);
        setBasic(basicAlbumDSL);
        return basicAlbumDSL;
    }

    public final FeatureAlbum feature(Function1<? super FeatureAlbumDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureAlbumDSL featureAlbumDSL = new FeatureAlbumDSL();
        init.invoke(featureAlbumDSL);
        setFeature(featureAlbumDSL);
        return featureAlbumDSL;
    }
}
