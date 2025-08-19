package com.ss.android.ugc.aweme.services.composer.feature.preview;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class PagePreviewDSL extends PagePreview implements Slab {
    public static final Parcelable.Creator<PagePreviewDSL> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<PagePreviewDSL> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PagePreviewDSL createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new PagePreviewDSL();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PagePreviewDSL[] newArray(int i) {
            return new PagePreviewDSL[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.preview.PagePreview, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.preview.PagePreview, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public PagePreviewDSL() {
        super(null, null, null);
    }

    public final FeaturePreview feature(Function1<? super PagePreviewFeatureDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        PagePreviewFeatureDSL pagePreviewFeatureDSL = new PagePreviewFeatureDSL();
        init.invoke(pagePreviewFeatureDSL);
        setFeature(pagePreviewFeatureDSL);
        return pagePreviewFeatureDSL;
    }
}
