package com.ss.android.ugc.aweme.shortvideo.mvtemplate.choosemedia;

import X.AbstractC422060Ga1;
import X.C2268221DjV;
import X.C681840Qi3;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.AlbumItemIconMode;
import com.ss.android.ugc.aweme.album.AvAlbumConfig;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.EnableComposerMigrationAllAlbum;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.setting.AlbumImageRatio;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoConfig;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import kotlin.jvm.internal.ALambdaS232S0300000_9;
import kotlin.jvm.internal.ALambdaS89S0400000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes2.dex */
public final class RecordServiceEnterAlbumAction extends AbstractC422060Ga1 {
    public final Activity LIZ;
    public final ShortVideoContext LIZIZ;
    public final AvAlbumConfig LIZJ;
    public final String LIZLLL;

    @Override // X.AbstractC422060Ga1
    public final void LIZ() {
        int iIntValue;
        int i;
        C681840Qi3 c681840Qi3;
        String bindChallengeId;
        Creation creation;
        Ref.IntRef intRef = new Ref.IntRef();
        Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(this.LIZJ.getTabFlag());
        if (intOrNull != null) {
            iIntValue = intOrNull.intValue();
        } else {
            iIntValue = -1;
        }
        intRef.element = iIntValue;
        if (iIntValue == -1) {
            intRef.element = 10;
        }
        Context applicationContext = this.LIZ.getApplicationContext();
        if (EnableComposerMigrationAllAlbum.INSTANCE.enable()) {
            boolean onlyOneKeyMv = this.LIZJ.getOnlyOneKeyMv();
            AvAlbumConfig avAlbumConfig = this.LIZJ;
            if (onlyOneKeyMv) {
                creation = CreationDslKt.creation(new ALambdaS89S0400000_9(intRef, applicationContext, avAlbumConfig, this, 11));
            } else {
                creation = CreationDslKt.creation(new ALambdaS232S0300000_9(this, intRef, avAlbumConfig, 46));
            }
            IComposerService iComposerServiceComposerService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService();
            Activity activity = this.LIZ;
            AlbumComposer album = creation.getAlbum();
            Intrinsics.checkNotNull(album);
            iComposerServiceComposerService.startAlbum(activity, album, creation.getInfiniEditor(), creation.getPublish(), creation.getBizData(), creation.getDataConfig(), creation.getFeatureConfig(), creation.getFlowConfig(), creation.getCallback());
            return;
        }
        if (this.LIZJ.getOnlyOneKeyMv()) {
            c681840Qi3 = new C681840Qi3(14);
            c681840Qi3.LIZ.putInt("key_support_flag", intRef.element);
            c681840Qi3.LJIILLIIL(this.LIZJ.getTabName());
            c681840Qi3.LJJIFFI("personal_homepage");
            c681840Qi3.LIZIZ("ugc_task");
            c681840Qi3.LIZLLL = "ugc_task";
            c681840Qi3.LJ(3);
            c681840Qi3.LJFF(-1, 30);
            c681840Qi3.LJII(-1L, 600000L);
            c681840Qi3.LJIIZILJ(AlbumItemIconMode.MODE_ICON_NUMBER);
            c681840Qi3.LJIIL(applicationContext.getString(R.string.__res_0x7f1138f5));
        } else {
            if (Intrinsics.areEqual(this.LIZLLL, "challenge")) {
                i = 29;
            } else {
                i = 0;
            }
            c681840Qi3 = new C681840Qi3(i);
            c681840Qi3.LIZ.putInt("key_support_flag", intRef.element);
            c681840Qi3.LJFF(1, 35);
            c681840Qi3.LJIILLIIL(this.LIZJ.getTabName());
            c681840Qi3.LJ(Integer.valueOf(this.LIZJ.getColumnsCount()));
            Boolean boolValueOf = Boolean.valueOf(this.LIZJ.getForceLandingImageMode());
            Boolean boolValueOf2 = Boolean.valueOf(this.LIZJ.getForceImageModeCanSwitchVideo());
            if (boolValueOf != null) {
                c681840Qi3.LIZ.putBoolean("force_landing_image_mode", boolValueOf.booleanValue());
            }
            if (boolValueOf2 != null) {
                c681840Qi3.LIZ.putBoolean("force_landing_image_mode_can_switch_video", boolValueOf2.booleanValue());
            }
        }
        int i2 = intRef.element;
        if (i2 != 2 && i2 != 3) {
            if (i2 == 8 || i2 == 12) {
                c681840Qi3.LJIIL(applicationContext.getString(R.string.__res_0x7f11221c));
            }
        } else {
            c681840Qi3.LJIIL(applicationContext.getString(R.string.__res_0x7f112218));
        }
        if (this.LIZJ.getForceLandingImageMode()) {
            c681840Qi3.LJIIL(applicationContext.getString(R.string.__res_0x7f112218));
        }
        if (!StringsKt__StringsKt.isBlank(this.LIZJ.getBindChallengeId()) && (bindChallengeId = this.LIZJ.getBindChallengeId()) != null) {
            c681840Qi3.LIZ.putString("challenge_id", bindChallengeId);
        }
        c681840Qi3.LJIIIZ = this.LIZJ.getMusicId();
        c681840Qi3.LJJI(this.LIZJ.getSelectMediaPath(), true);
        if (!this.LIZJ.getOnlyOneKeyMv()) {
            String str = ShortVideoConfig.LJJIIZI;
            c681840Qi3.LJII(0L, -1L);
        }
        c681840Qi3.LJIILJJIL(AlbumImageRatio.INSTANCE.getRatioValue(), null);
        Bundle bundleLIZLLL = c681840Qi3.LIZLLL();
        bundleLIZLLL.putParcelable("key_short_video_context", this.LIZIZ);
        C2268221DjV.LIZ().LJJLIIIIJ().startChooseMediaActivity(this.LIZ, bundleLIZLLL);
    }

    public RecordServiceEnterAlbumAction(Activity context, ShortVideoContext shortVideoContext, AvAlbumConfig config, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = context;
        this.LIZIZ = shortVideoContext;
        this.LIZJ = config;
        this.LIZLLL = str;
    }
}
