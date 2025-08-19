package com.ss.android.ugc.aweme.services.composer.feature.album;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbumSelectControl;
import com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbumSelectControlMediaSource;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class BasicAlbumSelectControlDSL extends BasicAlbumSelectControl implements Slab {
    public static final Parcelable.Creator<BasicAlbumSelectControlDSL> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<BasicAlbumSelectControlDSL> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BasicAlbumSelectControlDSL createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new BasicAlbumSelectControlDSL();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BasicAlbumSelectControlDSL[] newArray(int i) {
            return new BasicAlbumSelectControlDSL[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbumSelectControl, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbumSelectControl, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public BasicAlbumSelectControlDSL() {
        super(null, null, null, null, null, null, null, null, null);
    }

    public final BasicAlbumSelectControlMediaSource mediaSource(Function1<? super BasicAlbumSelectControlMediaSourceDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        BasicAlbumSelectControlMediaSourceDSL basicAlbumSelectControlMediaSourceDSL = new BasicAlbumSelectControlMediaSourceDSL();
        init.invoke(basicAlbumSelectControlMediaSourceDSL);
        setMediaSource(basicAlbumSelectControlMediaSourceDSL);
        return basicAlbumSelectControlMediaSourceDSL;
    }
}
