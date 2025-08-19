package com.ss.android.ugc.aweme.services.composer.feature.edit;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorMusic;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorMusicTabs;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FeatureEditorMusicDSL extends FeatureEditorMusic implements Slab {
    public static final Parcelable.Creator<FeatureEditorMusicDSL> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<FeatureEditorMusicDSL> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureEditorMusicDSL createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new FeatureEditorMusicDSL();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureEditorMusicDSL[] newArray(int i) {
            return new FeatureEditorMusicDSL[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorMusic, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorMusic, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public FeatureEditorMusicDSL() {
        super(null, null, null, null, null, null, null, null, null);
    }

    public final FeatureEditorMusicTabs tabs(Function1<? super FeatureEditorMusicTabsDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureEditorMusicTabsDSL featureEditorMusicTabsDSL = new FeatureEditorMusicTabsDSL();
        init.invoke(featureEditorMusicTabsDSL);
        setTabs(featureEditorMusicTabsDSL);
        return featureEditorMusicTabsDSL;
    }
}
