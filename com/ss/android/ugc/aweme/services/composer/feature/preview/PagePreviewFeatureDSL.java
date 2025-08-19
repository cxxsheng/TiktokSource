package com.ss.android.ugc.aweme.services.composer.feature.preview;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class PagePreviewFeatureDSL extends FeaturePreview implements Slab {
    public static final Parcelable.Creator<PagePreviewFeatureDSL> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<PagePreviewFeatureDSL> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PagePreviewFeatureDSL createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new PagePreviewFeatureDSL();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PagePreviewFeatureDSL[] newArray(int i) {
            return new PagePreviewFeatureDSL[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.preview.FeaturePreview, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.preview.FeaturePreview, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }
}
