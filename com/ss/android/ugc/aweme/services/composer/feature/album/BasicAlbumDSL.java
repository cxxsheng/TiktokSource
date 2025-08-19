package com.ss.android.ugc.aweme.services.composer.feature.album;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbum;
import com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbumSelectControl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class BasicAlbumDSL extends BasicAlbum implements Slab {
    public static final Parcelable.Creator<BasicAlbumDSL> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<BasicAlbumDSL> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BasicAlbumDSL createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new BasicAlbumDSL();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BasicAlbumDSL[] newArray(int i) {
            return new BasicAlbumDSL[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbum, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbum, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public BasicAlbumDSL() {
        super(null, null);
    }

    public final BasicAlbumSelectControl selectControl(Function1<? super BasicAlbumSelectControlDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        BasicAlbumSelectControlDSL basicAlbumSelectControlDSL = new BasicAlbumSelectControlDSL();
        init.invoke(basicAlbumSelectControlDSL);
        setSelectControl(basicAlbumSelectControlDSL);
        return basicAlbumSelectControlDSL;
    }
}
