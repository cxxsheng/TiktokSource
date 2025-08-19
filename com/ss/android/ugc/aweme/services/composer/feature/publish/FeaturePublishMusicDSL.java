package com.ss.android.ugc.aweme.services.composer.feature.publish;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.android.ugc.aweme.services.composer.feature.publish.features.FeaturePublishMusic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FeaturePublishMusicDSL extends FeaturePublishMusic implements Slab {
    public static final Parcelable.Creator<FeaturePublishMusicDSL> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<FeaturePublishMusicDSL> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeaturePublishMusicDSL createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new FeaturePublishMusicDSL();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeaturePublishMusicDSL[] newArray(int i) {
            return new FeaturePublishMusicDSL[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.publish.features.FeaturePublishMusic, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.publish.features.FeaturePublishMusic, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public FeaturePublishMusicDSL() {
        super(null);
    }
}
