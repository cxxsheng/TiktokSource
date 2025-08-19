package com.ss.android.ugc.aweme.services.composer.feature.edit;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorAutoAnchor;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FeatureEditorAutoAnchorDSL extends FeatureEditorAutoAnchor implements Slab {
    public static final Parcelable.Creator<FeatureEditorAutoAnchorDSL> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<FeatureEditorAutoAnchorDSL> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureEditorAutoAnchorDSL createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new FeatureEditorAutoAnchorDSL();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureEditorAutoAnchorDSL[] newArray(int i) {
            return new FeatureEditorAutoAnchorDSL[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorAutoAnchor, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorAutoAnchor, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public FeatureEditorAutoAnchorDSL() {
        super(null, null);
    }
}
