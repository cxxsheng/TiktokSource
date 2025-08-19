package com.ss.android.ugc.aweme.services.composer.feature.edit;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorClickForbidEnterTextPanel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FeatureEditorClickForbidEnterTextPanelDSL extends FeatureEditorClickForbidEnterTextPanel implements Slab {
    public static final Parcelable.Creator<FeatureEditorClickForbidEnterTextPanelDSL> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<FeatureEditorClickForbidEnterTextPanelDSL> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureEditorClickForbidEnterTextPanelDSL createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new FeatureEditorClickForbidEnterTextPanelDSL();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureEditorClickForbidEnterTextPanelDSL[] newArray(int i) {
            return new FeatureEditorClickForbidEnterTextPanelDSL[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorClickForbidEnterTextPanel, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorClickForbidEnterTextPanel, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public FeatureEditorClickForbidEnterTextPanelDSL() {
        super(null);
    }
}
