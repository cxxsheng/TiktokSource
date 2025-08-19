package com.ss.android.ugc.aweme.services.composer.feature.publish;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.android.ugc.aweme.services.composer.feature.publish.features.FeaturePublishShare;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FeaturePublishShareDSL extends FeaturePublishShare implements Slab {
    public static final Parcelable.Creator<FeaturePublishShareDSL> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<FeaturePublishShareDSL> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeaturePublishShareDSL createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new FeaturePublishShareDSL();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeaturePublishShareDSL[] newArray(int i) {
            return new FeaturePublishShareDSL[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.publish.features.FeaturePublishShare, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.publish.features.FeaturePublishShare, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public FeaturePublishShareDSL() {
        super(null);
    }
}
