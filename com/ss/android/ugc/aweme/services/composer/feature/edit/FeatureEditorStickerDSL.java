package com.ss.android.ugc.aweme.services.composer.feature.edit;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorCustomSticker;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorFlashMobSticker;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorHashTagSticker;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorInfoSticker;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorLyricSticker;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorMentionSticker;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorPoiSticker;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorSticker;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorStickerCommon;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorTextSticker;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorVoteSticker;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FeatureEditorStickerDSL extends FeatureEditorSticker implements Slab {
    public static final Parcelable.Creator<FeatureEditorStickerDSL> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<FeatureEditorStickerDSL> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureEditorStickerDSL createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new FeatureEditorStickerDSL();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureEditorStickerDSL[] newArray(int i) {
            return new FeatureEditorStickerDSL[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorSticker, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorSticker, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public FeatureEditorStickerDSL() {
        super(null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final FeatureEditorStickerCommon common(Function1<? super FeatureEditorStickerCommonDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureEditorStickerCommonDSL featureEditorStickerCommonDSL = new FeatureEditorStickerCommonDSL();
        init.invoke(featureEditorStickerCommonDSL);
        setStickerCommon(featureEditorStickerCommonDSL);
        return featureEditorStickerCommonDSL;
    }

    public final FeatureEditorCustomSticker customSticker(Function1<? super FeatureEditorCustomStickerDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureEditorCustomStickerDSL featureEditorCustomStickerDSL = new FeatureEditorCustomStickerDSL();
        init.invoke(featureEditorCustomStickerDSL);
        setCustomSticker(featureEditorCustomStickerDSL);
        return featureEditorCustomStickerDSL;
    }

    public final FeatureEditorFlashMobSticker flashMobSticker(Function1<? super FeatureEditorFlashMobStickerDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureEditorFlashMobStickerDSL featureEditorFlashMobStickerDSL = new FeatureEditorFlashMobStickerDSL();
        init.invoke(featureEditorFlashMobStickerDSL);
        setFlashMob(featureEditorFlashMobStickerDSL);
        return featureEditorFlashMobStickerDSL;
    }

    public final FeatureEditorHashTagSticker hashTagSticker(Function1<? super FeatureEditorHashTagStickerDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureEditorHashTagStickerDSL featureEditorHashTagStickerDSL = new FeatureEditorHashTagStickerDSL();
        init.invoke(featureEditorHashTagStickerDSL);
        setHashtagSticker(featureEditorHashTagStickerDSL);
        return featureEditorHashTagStickerDSL;
    }

    public final FeatureEditorInfoSticker infoSticker(Function1<? super FeatureEditorInfoStickerDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureEditorInfoStickerDSL featureEditorInfoStickerDSL = new FeatureEditorInfoStickerDSL();
        init.invoke(featureEditorInfoStickerDSL);
        setInfoSticker(featureEditorInfoStickerDSL);
        return featureEditorInfoStickerDSL;
    }

    public final FeatureEditorLyricSticker lyricSticker(Function1<? super FeatureEditorLyricStickerDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureEditorLyricStickerDSL featureEditorLyricStickerDSL = new FeatureEditorLyricStickerDSL();
        init.invoke(featureEditorLyricStickerDSL);
        setLyricSticker(featureEditorLyricStickerDSL);
        return featureEditorLyricStickerDSL;
    }

    public final FeatureEditorMentionSticker mentionSticker(Function1<? super FeatureEditorMentionStickerDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureEditorMentionStickerDSL featureEditorMentionStickerDSL = new FeatureEditorMentionStickerDSL();
        init.invoke(featureEditorMentionStickerDSL);
        setMentionSticker(featureEditorMentionStickerDSL);
        return featureEditorMentionStickerDSL;
    }

    public final FeatureEditorPoiSticker poiSticker(Function1<? super FeatureEditorPoiStickerDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureEditorPoiStickerDSL featureEditorPoiStickerDSL = new FeatureEditorPoiStickerDSL();
        init.invoke(featureEditorPoiStickerDSL);
        setPoiSticker(featureEditorPoiStickerDSL);
        return featureEditorPoiStickerDSL;
    }

    public final FeatureEditorTextSticker textSticker(Function1<? super FeatureEditorTextStickerDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureEditorTextStickerDSL featureEditorTextStickerDSL = new FeatureEditorTextStickerDSL();
        init.invoke(featureEditorTextStickerDSL);
        setTextSticker(featureEditorTextStickerDSL);
        return featureEditorTextStickerDSL;
    }

    public final FeatureEditorVoteSticker voteSticker(Function1<? super FeatureEditorVoteStickerDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureEditorVoteStickerDSL featureEditorVoteStickerDSL = new FeatureEditorVoteStickerDSL();
        init.invoke(featureEditorVoteStickerDSL);
        setVoteSticker(featureEditorVoteStickerDSL);
        return featureEditorVoteStickerDSL;
    }
}
