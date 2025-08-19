package com.ss.android.ugc.aweme.services.composer.feature.publish;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.android.ugc.aweme.services.composer.feature.publish.features.FeaturePublishPaymentSettings;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FeaturePublishPaymentSettingsDSL extends FeaturePublishPaymentSettings implements Slab {
    public static final Parcelable.Creator<FeaturePublishPaymentSettingsDSL> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<FeaturePublishPaymentSettingsDSL> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeaturePublishPaymentSettingsDSL createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new FeaturePublishPaymentSettingsDSL();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeaturePublishPaymentSettingsDSL[] newArray(int i) {
            return new FeaturePublishPaymentSettingsDSL[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.publish.features.FeaturePublishPaymentSettings, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.publish.features.FeaturePublishPaymentSettings, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public FeaturePublishPaymentSettingsDSL() {
        super(null);
    }
}
