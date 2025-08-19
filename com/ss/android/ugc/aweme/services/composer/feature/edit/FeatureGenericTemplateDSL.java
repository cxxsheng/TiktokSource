package com.ss.android.ugc.aweme.services.composer.feature.edit;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureGenericTemplate;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FeatureGenericTemplateDSL extends FeatureGenericTemplate implements Slab {
    public static final Parcelable.Creator<FeatureGenericTemplateDSL> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<FeatureGenericTemplateDSL> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureGenericTemplateDSL createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new FeatureGenericTemplateDSL();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureGenericTemplateDSL[] newArray(int i) {
            return new FeatureGenericTemplateDSL[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureGenericTemplate, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureGenericTemplate, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public FeatureGenericTemplateDSL() {
        super(null);
    }
}
