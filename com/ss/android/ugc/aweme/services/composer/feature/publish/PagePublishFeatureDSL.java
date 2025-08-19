package com.ss.android.ugc.aweme.services.composer.feature.publish;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.android.ugc.aweme.services.composer.feature.camera.FeatureCameraCustomStorageDSL;
import com.ss.android.ugc.aweme.services.composer.feature.publish.features.FeaturePublishActionBar;
import com.ss.android.ugc.aweme.services.composer.feature.publish.features.FeaturePublishAtFriend;
import com.ss.android.ugc.aweme.services.composer.feature.publish.features.FeaturePublishBottomNotice;
import com.ss.android.ugc.aweme.services.composer.feature.publish.features.FeaturePublishCheckPoint;
import com.ss.android.ugc.aweme.services.composer.feature.publish.features.FeaturePublishCompat;
import com.ss.android.ugc.aweme.services.composer.feature.publish.features.FeaturePublishCover;
import com.ss.android.ugc.aweme.services.composer.feature.publish.features.FeaturePublishDataPreFetch;
import com.ss.android.ugc.aweme.services.composer.feature.publish.features.FeaturePublishEdit;
import com.ss.android.ugc.aweme.services.composer.feature.publish.features.FeaturePublishFlashMob;
import com.ss.android.ugc.aweme.services.composer.feature.publish.features.FeaturePublishHashTag;
import com.ss.android.ugc.aweme.services.composer.feature.publish.features.FeaturePublishMusic;
import com.ss.android.ugc.aweme.services.composer.feature.publish.features.FeaturePublishNoteAnchor;
import com.ss.android.ugc.aweme.services.composer.feature.publish.features.FeaturePublishPaymentSettings;
import com.ss.android.ugc.aweme.services.composer.feature.publish.features.FeaturePublishPreCheck;
import com.ss.android.ugc.aweme.services.composer.feature.publish.features.FeaturePublishSettings;
import com.ss.android.ugc.aweme.services.composer.feature.publish.features.FeaturePublishShare;
import com.ss.android.ugc.aweme.services.composer.feature.publish.features.FeaturePublishTitleErrorCorrection;
import com.ss.android.ugc.aweme.services.composer.feature.publish.features.FeaturePublishTitleTemplate;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class PagePublishFeatureDSL extends FeaturePublishCompat implements Slab {
    public static final Parcelable.Creator<PagePublishFeatureDSL> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<PagePublishFeatureDSL> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PagePublishFeatureDSL createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new PagePublishFeatureDSL();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PagePublishFeatureDSL[] newArray(int i) {
            return new PagePublishFeatureDSL[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.publish.features.FeaturePublish, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.publish.features.FeaturePublish, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public PagePublishFeatureDSL() {
        super(null);
    }

    public final FeaturePublishActionBar actionBar(Function1<? super FeaturePublishActionBarDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeaturePublishActionBarDSL featurePublishActionBarDSL = new FeaturePublishActionBarDSL();
        init.invoke(featurePublishActionBarDSL);
        setActionBar(featurePublishActionBarDSL);
        return featurePublishActionBarDSL;
    }

    public final FeaturePublishAtFriend atFriend(Function1<? super FeaturePublishAtFriendDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeaturePublishAtFriendDSL featurePublishAtFriendDSL = new FeaturePublishAtFriendDSL();
        init.invoke(featurePublishAtFriendDSL);
        setAtFriend(featurePublishAtFriendDSL);
        return featurePublishAtFriendDSL;
    }

    public final FeaturePublishBottomNotice bottomNotice(Function1<? super FeaturePublishBottomNoticeDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeaturePublishBottomNoticeDSL featurePublishBottomNoticeDSL = new FeaturePublishBottomNoticeDSL();
        init.invoke(featurePublishBottomNoticeDSL);
        setBottomNotice(featurePublishBottomNoticeDSL);
        return featurePublishBottomNoticeDSL;
    }

    public final FeaturePublishCheckPoint checkPoint(Function1<? super FeaturePublishCheckPointDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeaturePublishCheckPointDSL featurePublishCheckPointDSL = new FeaturePublishCheckPointDSL();
        init.invoke(featurePublishCheckPointDSL);
        setCheckPoint(featurePublishCheckPointDSL);
        return featurePublishCheckPointDSL;
    }

    public final FeaturePublishCover cover(Function1<? super FeaturePublishCoverDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeaturePublishCoverDSL featurePublishCoverDSL = new FeaturePublishCoverDSL();
        init.invoke(featurePublishCoverDSL);
        setCover(featurePublishCoverDSL);
        return featurePublishCoverDSL;
    }

    public final FeatureCameraCustomStorageDSL customStorage(Function1<? super FeatureCameraCustomStorageDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureCameraCustomStorageDSL featureCameraCustomStorageDSL = new FeatureCameraCustomStorageDSL();
        init.invoke(featureCameraCustomStorageDSL);
        setCustomStorage(featureCameraCustomStorageDSL);
        return featureCameraCustomStorageDSL;
    }

    public final FeaturePublishDataPreFetch dataPrefetch(Function1<? super FeaturePublishDataPreFetchDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeaturePublishDataPreFetchDSL featurePublishDataPreFetchDSL = new FeaturePublishDataPreFetchDSL();
        init.invoke(featurePublishDataPreFetchDSL);
        setDataPrefetch(featurePublishDataPreFetchDSL);
        return featurePublishDataPreFetchDSL;
    }

    public final FeaturePublishEdit edit(Function1<? super FeaturePublishEditDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeaturePublishEditDSL featurePublishEditDSL = new FeaturePublishEditDSL();
        init.invoke(featurePublishEditDSL);
        setEdit(featurePublishEditDSL);
        return featurePublishEditDSL;
    }

    public final FeaturePublishFlashMob flashMob(Function1<? super FeaturePublishFlashMobDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeaturePublishFlashMobDSL featurePublishFlashMobDSL = new FeaturePublishFlashMobDSL();
        init.invoke(featurePublishFlashMobDSL);
        setFlashMob(featurePublishFlashMobDSL);
        return featurePublishFlashMobDSL;
    }

    public final FeaturePublishHashTag hashTag(Function1<? super FeaturePublishHashTagDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeaturePublishHashTagDSL featurePublishHashTagDSL = new FeaturePublishHashTagDSL();
        init.invoke(featurePublishHashTagDSL);
        setHashTag(featurePublishHashTagDSL);
        return featurePublishHashTagDSL;
    }

    public final FeaturePublishMusic music(Function1<? super FeaturePublishMusicDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeaturePublishMusicDSL featurePublishMusicDSL = new FeaturePublishMusicDSL();
        init.invoke(featurePublishMusicDSL);
        setMusic(featurePublishMusicDSL);
        return featurePublishMusicDSL;
    }

    public final FeaturePublishNoteAnchor noteAnchor(Function1<? super FeaturePublishNoteAnchorDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeaturePublishNoteAnchorDSL featurePublishNoteAnchorDSL = new FeaturePublishNoteAnchorDSL();
        init.invoke(featurePublishNoteAnchorDSL);
        setNoteAnchor(featurePublishNoteAnchorDSL);
        return featurePublishNoteAnchorDSL;
    }

    public final FeaturePublishPaymentSettings paymentSettings(Function1<? super FeaturePublishPaymentSettingsDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeaturePublishPaymentSettingsDSL featurePublishPaymentSettingsDSL = new FeaturePublishPaymentSettingsDSL();
        init.invoke(featurePublishPaymentSettingsDSL);
        setPaymentSettings(featurePublishPaymentSettingsDSL);
        return featurePublishPaymentSettingsDSL;
    }

    public final FeaturePublishPreCheck preCheck(Function1<? super FeaturePublishPreCheckDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeaturePublishPreCheckDSL featurePublishPreCheckDSL = new FeaturePublishPreCheckDSL();
        init.invoke(featurePublishPreCheckDSL);
        setPreCheck(featurePublishPreCheckDSL);
        return featurePublishPreCheckDSL;
    }

    public final FeaturePublishSettings settings(Function1<? super FeaturePublishSettingsDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeaturePublishSettingsDSL featurePublishSettingsDSL = new FeaturePublishSettingsDSL();
        init.invoke(featurePublishSettingsDSL);
        setSettings(featurePublishSettingsDSL);
        return featurePublishSettingsDSL;
    }

    public final FeaturePublishShare share(Function1<? super FeaturePublishShareDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeaturePublishShareDSL featurePublishShareDSL = new FeaturePublishShareDSL();
        init.invoke(featurePublishShareDSL);
        setShare(featurePublishShareDSL);
        return featurePublishShareDSL;
    }

    public final FeaturePublishTitleErrorCorrection titleErrorCorrection(Function1<? super FeaturePublishTitleErrorCorrectionDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeaturePublishTitleErrorCorrectionDSL featurePublishTitleErrorCorrectionDSL = new FeaturePublishTitleErrorCorrectionDSL();
        init.invoke(featurePublishTitleErrorCorrectionDSL);
        setTitleErrorCorrection(featurePublishTitleErrorCorrectionDSL);
        return featurePublishTitleErrorCorrectionDSL;
    }

    public final FeaturePublishTitleTemplate titleTemplate(Function1<? super FeaturePublishTitleTemplateDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeaturePublishTitleTemplateDSL featurePublishTitleTemplateDSL = new FeaturePublishTitleTemplateDSL();
        init.invoke(featurePublishTitleTemplateDSL);
        setTitleTemplate(featurePublishTitleTemplateDSL);
        return featurePublishTitleTemplateDSL;
    }
}
