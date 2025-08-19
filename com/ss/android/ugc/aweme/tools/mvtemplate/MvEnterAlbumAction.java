package com.ss.android.ugc.aweme.tools.mvtemplate;

import X.AbstractC422060Ga1;
import X.C2268221DjV;
import X.C681840Qi3;
import X.C708550Rk2;
import android.app.Activity;
import android.os.Bundle;
import com.ss.android.ugc.aweme.album.AlbumItemIconMode;
import com.ss.android.ugc.aweme.album.AlbumSelectState;
import com.ss.android.ugc.aweme.mv.CutSameMobForOffline;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.EnableComposerMigrationAllAlbum;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.shortvideo.PublishExternalModel;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource;
import com.ss.android.ugc.aweme.sticker.EffectSdkExtra;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.commerce.NearbyModel;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS937S0100000_53;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class MvEnterAlbumAction extends AbstractC422060Ga1 {
    public final Activity LIZ;
    public final MvThemeData LIZIZ;
    public final ShortVideoContext LIZJ;
    public final Bundle LIZLLL;

    @Override // X.AbstractC422060Ga1
    public final void LIZ() {
        RecordPresetResource recordPresetResource;
        String musicId;
        InteractStickerStruct interactStickerStruct;
        NearbyModel nearbyModel;
        PublishExternalModel publishExternalModel;
        List<String> challenge;
        MvThemeData mvThemeData = this.LIZIZ;
        mvThemeData.l = C708550Rk2.LJ(mvThemeData);
        MvThemeData mvThemeData2 = this.LIZIZ;
        mvThemeData2.f13617m = C708550Rk2.LIZLLL(mvThemeData2);
        EditReportModel editReportModel = null;
        if (EnableComposerMigrationAllAlbum.INSTANCE.enable()) {
            Creation creation = CreationDslKt.creation(new ALambdaS937S0100000_53(this, 159));
            IComposerService iComposerServiceComposerService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService();
            Activity activity = this.LIZ;
            AlbumComposer album = creation.getAlbum();
            Intrinsics.checkNotNull(album);
            iComposerServiceComposerService.startAlbum(activity, album, creation.getInfiniEditor(), creation.getPublish(), creation.getBizData(), creation.getDataConfig(), creation.getFeatureConfig(), creation.getFlowConfig(), creation.getCallback());
        } else {
            C681840Qi3 c681840Qi3 = new C681840Qi3(2);
            c681840Qi3.LJIJ("mv_entrance");
            MvThemeData mvThemeData3 = this.LIZIZ;
            c681840Qi3.LJIJJ(mvThemeData3.q, mvThemeData3.r, mvThemeData3.s);
            c681840Qi3.LJJIIJ(AlbumSelectState.ONLY_MULTI_PHOTO);
            MvThemeData mvThemeData4 = this.LIZIZ;
            c681840Qi3.LJFF(mvThemeData4.c, mvThemeData4.d);
            c681840Qi3.LJIIZILJ(AlbumItemIconMode.MODE_ICON_REPEAT);
            MvThemeData mvThemeData5 = this.LIZIZ;
            EffectSdkExtra effectSdkExtra = mvThemeData5.u;
            String str = mvThemeData5.n;
            String hint = "";
            if (str == null) {
                str = "";
            }
            if (effectSdkExtra != null) {
                c681840Qi3.LIZ.putParcelable("key_effect_sdk_extra", effectSdkExtra);
                c681840Qi3.LIZ.putString("key_mv_algorithm_hint", str);
            }
            Effect effect = this.LIZIZ.a;
            if (effect != null) {
                hint = effect.getHint();
            }
            c681840Qi3.LJIIL(hint);
            c681840Qi3.LIZ.putParcelable("extra_record_inspire_model", this.LIZLLL.getParcelable("extra_record_inspire_model"));
            Bundle bundleLIZLLL = c681840Qi3.LIZLLL();
            bundleLIZLLL.putParcelable("key_select_mv_data", this.LIZIZ);
            bundleLIZLLL.putParcelable("key_short_video_context", this.LIZJ);
            ArrayList<String> arrayList = this.LIZIZ.x;
            if (arrayList != null && (true ^ arrayList.isEmpty())) {
                bundleLIZLLL.putStringArrayList("Key_challenge_id", arrayList);
            }
            String str2 = this.LIZIZ.y;
            if (str2 != null) {
                bundleLIZLLL.putString("Key_mv_id", str2);
            }
            this.LIZIZ.getClass();
            bundleLIZLLL.putInt("mv_type", 0);
            Effect effect2 = this.LIZIZ.a;
            if (effect2 != null && (challenge = effect2.getChallenge()) != null) {
                bundleLIZLLL.putStringArrayList("Key_challenge_id", new ArrayList<>(challenge));
            }
            ShortVideoContext shortVideoContext = this.LIZJ;
            if (shortVideoContext != null && (publishExternalModel = shortVideoContext.j5) != null) {
                bundleLIZLLL.putParcelable("EXTRA_PUBLISH_EXTERNAL_MODEL", publishExternalModel);
            }
            ShortVideoContext shortVideoContext2 = this.LIZJ;
            if (shortVideoContext2 != null && (nearbyModel = shortVideoContext2.k5) != null) {
                bundleLIZLLL.putParcelable("EXTRA_PUBLISH_NEARBY_MODEL", nearbyModel);
            }
            ShortVideoContext shortVideoContext3 = this.LIZJ;
            if (shortVideoContext3 != null && (interactStickerStruct = shortVideoContext3.v) != null) {
                bundleLIZLLL.putSerializable("live_notice_struct", interactStickerStruct);
            }
            bundleLIZLLL.putAll(this.LIZLLL);
            ShortVideoContext shortVideoContext4 = this.LIZJ;
            if (shortVideoContext4 != null && (recordPresetResource = shortVideoContext4.L1) != null && (musicId = recordPresetResource.getMusicId()) != null) {
                bundleLIZLLL.putString("music_id", musicId);
            }
            ShortVideoContext shortVideoContext5 = this.LIZJ;
            if (shortVideoContext5 != null) {
                editReportModel = shortVideoContext5.getEditReportModel();
            }
            if (editReportModel != null) {
                bundleLIZLLL.putSerializable("EXTRA_EDIT_REPORT_MODEL", editReportModel);
            }
            C2268221DjV.LIZ().LJJLIIIIJ().startChooseMediaActivityForResult(this.LIZ, bundleLIZLLL, 10007);
        }
        CutSameMobForOffline.LIZ(new ALambdaS847S0100000_16(this, 1085));
    }

    public MvEnterAlbumAction(Activity activity, MvThemeData data, ShortVideoContext shortVideoContext, Bundle extra) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZ = activity;
        this.LIZIZ = data;
        this.LIZJ = shortVideoContext;
        this.LIZLLL = extra;
    }
}
