package com.ss.android.ugc.aweme.services.composer.feature.edit;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorBrush;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FeatureEditorBrushDSL extends FeatureEditorBrush implements Slab {
    public static final Parcelable.Creator<FeatureEditorBrushDSL> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<FeatureEditorBrushDSL> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureEditorBrushDSL createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new FeatureEditorBrushDSL();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureEditorBrushDSL[] newArray(int i) {
            return new FeatureEditorBrushDSL[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorBrush, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorBrush, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public FeatureEditorBrushDSL() {
        super(null, null, null, null);
    }
}
