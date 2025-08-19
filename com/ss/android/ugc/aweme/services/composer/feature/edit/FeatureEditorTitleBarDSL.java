package com.ss.android.ugc.aweme.services.composer.feature.edit;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorTitleBar;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FeatureEditorTitleBarDSL extends FeatureEditorTitleBar implements Slab {
    public static final Parcelable.Creator<FeatureEditorTitleBarDSL> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<FeatureEditorTitleBarDSL> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureEditorTitleBarDSL createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new FeatureEditorTitleBarDSL();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureEditorTitleBarDSL[] newArray(int i) {
            return new FeatureEditorTitleBarDSL[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorTitleBar, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorTitleBar, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public FeatureEditorTitleBarDSL() {
        super(null);
    }
}
