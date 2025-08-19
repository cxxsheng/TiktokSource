package com.ss.android.ugc.aweme.services.composer.feature.publish;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.android.ugc.aweme.services.composer.feature.publish.features.FeaturePublish;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class PagePublishDSL extends PagePublish implements Slab {
    public static final Parcelable.Creator<PagePublishDSL> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<PagePublishDSL> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PagePublishDSL createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new PagePublishDSL();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PagePublishDSL[] newArray(int i) {
            return new PagePublishDSL[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.publish.PagePublish, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.publish.PagePublish, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public PagePublishDSL() {
        super(null, null, null);
    }

    public final FeaturePublish feature(Function1<? super PagePublishFeatureDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        PagePublishFeatureDSL pagePublishFeatureDSL = new PagePublishFeatureDSL();
        init.invoke(pagePublishFeatureDSL);
        setFeature(pagePublishFeatureDSL);
        return pagePublishFeatureDSL;
    }
}
