package com.ss.android.ugc.aweme.services.composer.feature.edit;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureChangeCanvasBg;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorToolbar;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureUploadImage;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FeatureEditorToolbarDSL extends FeatureEditorToolbar implements Slab {
    public static final Parcelable.Creator<FeatureEditorToolbarDSL> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<FeatureEditorToolbarDSL> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureEditorToolbarDSL createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new FeatureEditorToolbarDSL();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureEditorToolbarDSL[] newArray(int i) {
            return new FeatureEditorToolbarDSL[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorToolbar, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorToolbar, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public FeatureEditorToolbarDSL() {
        super(null, null, null, null, null, null, null, null, null, true, new ArrayList());
    }

    public final FeatureChangeCanvasBg changeCanvasBg(Function1<? super FeatureChangeCanvasBgDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureChangeCanvasBgDSL featureChangeCanvasBgDSL = new FeatureChangeCanvasBgDSL();
        init.invoke(featureChangeCanvasBgDSL);
        setChangeCanvasBg(featureChangeCanvasBgDSL);
        return featureChangeCanvasBgDSL;
    }

    public final FeatureUploadImage uploadImage(Function1<? super FeatureUploadImageDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureUploadImageDSL featureUploadImageDSL = new FeatureUploadImageDSL();
        init.invoke(featureUploadImageDSL);
        setUploadImage(featureUploadImageDSL);
        return featureUploadImageDSL;
    }
}
