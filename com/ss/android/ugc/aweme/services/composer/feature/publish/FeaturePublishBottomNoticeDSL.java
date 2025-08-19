package com.ss.android.ugc.aweme.services.composer.feature.publish;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.android.ugc.aweme.services.composer.feature.publish.features.FeaturePublishBottomNotice;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FeaturePublishBottomNoticeDSL extends FeaturePublishBottomNotice implements Slab {
    public static final Parcelable.Creator<FeaturePublishBottomNoticeDSL> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<FeaturePublishBottomNoticeDSL> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeaturePublishBottomNoticeDSL createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new FeaturePublishBottomNoticeDSL();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeaturePublishBottomNoticeDSL[] newArray(int i) {
            return new FeaturePublishBottomNoticeDSL[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.publish.features.FeaturePublishBottomNotice, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.publish.features.FeaturePublishBottomNotice, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public FeaturePublishBottomNoticeDSL() {
        super(null);
    }
}
