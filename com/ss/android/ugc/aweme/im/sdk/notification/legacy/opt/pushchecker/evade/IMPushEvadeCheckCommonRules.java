package com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.pushchecker.evade;

import X.AbstractC20455214uB;
import X.C1740710vI2;
import X.C1838840xqJ;
import X.C1865790yXm;
import X.C2246801Cq3;
import android.app.Activity;
import com.bytedance.im.mangguo.answer.IMGuessFacialActivity;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImPushInLiveExperiment;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.pushchecker.CheckStage;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.pushchecker.ImPushCheckStage;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.service.service.IImUtilService;
import com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushIMRefactorOpt;
import com.ss.android.ugc.aweme.innerpush.api.model.CheckResult;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.utils.ProcessUtil;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes44.dex */
public final class IMPushEvadeCheckCommonRules extends AbstractC20455214uB {
    @CheckStage
    public final CheckResult checkAntiAddictionPushShowing() {
        C2246801Cq3 c2246801Cq3 = C2246801Cq3.LIZ;
        if (C2246801Cq3.LJI()) {
            return new CheckResult(false, "anti_addiction");
        }
        return null;
    }

    @CheckStage
    public final CheckResult checkConsultListPage() {
        Activity activityLJ = C1740710vI2.LJ();
        if (activityLJ == null) {
            return null;
        }
        C2246801Cq3 c2246801Cq3 = C2246801Cq3.LIZ;
        if (!C2246801Cq3.LJIIJJI(activityLJ)) {
            return null;
        }
        return new CheckResult(false, "consult_list");
    }

    @CheckStage
    public final CheckResult checkDspMusicPage() {
        Activity activityLJ = C1740710vI2.LJ();
        if (activityLJ == null || !PlatformAbility.LIZIZ.getDsp().LIZLLL(activityLJ)) {
            return null;
        }
        return new CheckResult(false, "in_dsp_music");
    }

    @CheckStage
    public final CheckResult checkFacialPage() {
        Activity activityLJ;
        if (!InnerPushIMRefactorOpt.INSTANCE.isExp1() || (activityLJ = C1740710vI2.LJ()) == null || !(activityLJ instanceof IMGuessFacialActivity)) {
            return null;
        }
        return new CheckResult(false, "facial_guess");
    }

    @CheckStage
    public final CheckResult checkGroupAlbumPage() {
        if (!InnerPushIMRefactorOpt.INSTANCE.isExp1() || !C1838840xqJ.LIZIZ.LIZLLL().LJFF()) {
            return null;
        }
        return new CheckResult(false, "shared_album");
    }

    @CheckStage
    public final CheckResult checkMainProcess() {
        if (!ProcessUtil.INSTANCE.isMainProcess()) {
            return new CheckResult(false, "main_process");
        }
        return null;
    }

    @CheckStage
    public final CheckResult checkMomentPage() {
        Activity activityLJ = C1740710vI2.LJ();
        if (activityLJ == null || !MomentService.INSTANCE.LJJJJLI(activityLJ)) {
            return null;
        }
        return new CheckResult(false, "moment");
    }

    @CheckStage
    public final CheckResult checkOcrScanPage() {
        Activity activityLJ = C1740710vI2.LJ();
        if (activityLJ == null || !PoiServiceImpl.LLJJJJLIIL().LLJILLL(activityLJ)) {
            return null;
        }
        return new CheckResult(false, "life_service_ocr_scan");
    }

    @CheckStage
    public final CheckResult checkPublishPage() {
        if (C1865790yXm.LJIIL()) {
            return new CheckResult(false, "publish_page");
        }
        return null;
    }

    @CheckStage
    public final CheckResult checkShakeAShakePushShowing() {
        C2246801Cq3 c2246801Cq3 = C2246801Cq3.LIZ;
        if (C2246801Cq3.LJIJJLI()) {
            return new CheckResult(false, "shake_a_shake");
        }
        return null;
    }

    @CheckStage
    public final CheckResult checkStartGroupChatPage() {
        C2246801Cq3 c2246801Cq3 = C2246801Cq3.LIZ;
        if (C2246801Cq3.LJIJJ()) {
            return new CheckResult(false, "msg_related_page");
        }
        return null;
    }

    @CheckStage
    public final CheckResult checkAlbumPreviewPage() {
        Activity activityLJ;
        if (InnerPushIMRefactorOpt.INSTANCE.isExp2() && (activityLJ = C1740710vI2.LJ()) != null) {
            String localClassName = activityLJ.getLocalClassName();
            Intrinsics.checkNotNullExpressionValue(localClassName, "getLocalClassName(...)");
            if (StringsKt__StringsKt.contains$default((CharSequence) localClassName, (CharSequence) "im.sdk.media.edit.IMEditPreviewActivity", false, 2, (Object) null)) {
                return new CheckResult(false, "media_select_preview");
            }
        }
        return null;
    }

    @CheckStage
    public final CheckResult checkBulletPage() {
        Activity activityLJ = C1740710vI2.LJ();
        if (activityLJ == null) {
            return null;
        }
        String localClassName = activityLJ.getLocalClassName();
        Intrinsics.checkNotNullExpressionValue(localClassName, "getLocalClassName(...)");
        if (!StringsKt__StringsKt.contains$default((CharSequence) localClassName, (CharSequence) "ImBulletActivity", false, 2, (Object) null)) {
            return null;
        }
        return new CheckResult(false, "im_bullet_activity");
    }

    @CheckStage
    public final CheckResult checkChatRelatedPage() {
        Activity activityLJ;
        if (!InnerPushIMRefactorOpt.INSTANCE.isExp1() || (activityLJ = C1740710vI2.LJ()) == null) {
            return null;
        }
        C2246801Cq3 c2246801Cq3 = C2246801Cq3.LIZ;
        if (!C2246801Cq3.LJIILIIL(activityLJ)) {
            return null;
        }
        return new CheckResult(false, "msg_related_page");
    }

    @CheckStage
    public final CheckResult checkCloudGamePushShowing() {
        Activity activityLJ;
        if (InnerPushIMRefactorOpt.INSTANCE.isExp2() || (activityLJ = C1740710vI2.LJ()) == null) {
            return null;
        }
        C2246801Cq3 c2246801Cq3 = C2246801Cq3.LIZ;
        if (!C2246801Cq3.LJIIJ(activityLJ)) {
            return null;
        }
        return new CheckResult(false, "cloud_game");
    }

    @CheckStage
    public final CheckResult checkDetailFeedPage() {
        Activity activityLJ = C1740710vI2.LJ();
        if (activityLJ == null || !PlatformAbility.LIZIZ.getDetailFeed().LJI(activityLJ) || !activityLJ.getIntent().getBooleanExtra("is_cf", false)) {
            return null;
        }
        return new CheckResult(false, "detail_feed");
    }

    @CheckStage
    public final CheckResult checkFlowPage() {
        Activity activityLJ;
        if (!InnerPushIMRefactorOpt.INSTANCE.isExp1() || (activityLJ = C1740710vI2.LJ()) == null) {
            return null;
        }
        C2246801Cq3 c2246801Cq3 = C2246801Cq3.LIZ;
        if (!C2246801Cq3.LIZLLL(activityLJ)) {
            return null;
        }
        return new CheckResult(false, "flow");
    }

    @CheckStage
    public final CheckResult checkGroupAnswerPage() {
        Activity activityLJ;
        if (!InnerPushIMRefactorOpt.INSTANCE.isExp1() || (activityLJ = C1740710vI2.LJ()) == null) {
            return null;
        }
        String localClassName = activityLJ.getLocalClassName();
        Intrinsics.checkNotNullExpressionValue(localClassName, "getLocalClassName(...)");
        if (!StringsKt__StringsKt.contains$default((CharSequence) localClassName, (CharSequence) "GroupAQActivity", false, 2, (Object) null)) {
            return null;
        }
        return new CheckResult(false, "group_aq");
    }

    @CheckStage(ImPushCheckStage.EVADE_BEFORE_CACHE)
    public final CheckResult checkHalfChatRoom() {
        if (C1865790yXm.LJI()) {
            if (C1865790yXm.LJIIIIZZ() || C1865790yXm.LJIIIZ() || C1865790yXm.LJIIJJI() || C1865790yXm.LJFF()) {
                return new CheckResult(false, "half_chat_room");
            }
            return null;
        }
        return null;
    }

    @CheckStage
    public final CheckResult checkHuolongguoGroupRedPacketActivity() {
        Activity activityLJ;
        if (!InnerPushIMRefactorOpt.INSTANCE.isExp1() || (activityLJ = C1740710vI2.LJ()) == null) {
            return null;
        }
        String localClassName = activityLJ.getLocalClassName();
        Intrinsics.checkNotNullExpressionValue(localClassName, "getLocalClassName(...)");
        if (!StringsKt__StringsKt.contains$default((CharSequence) localClassName, (CharSequence) "HuolongguoRedPacketActivity", false, 2, (Object) null)) {
            return null;
        }
        return new CheckResult(false, "huo_long_guo_group");
    }

    @CheckStage
    public final CheckResult checkLivePage() {
        Activity activityLJ = C1740710vI2.LJ();
        if (activityLJ == null) {
            return null;
        }
        C2246801Cq3 c2246801Cq3 = C2246801Cq3.LIZ;
        if (C2246801Cq3.LJIJ(activityLJ, ImPushInLiveExperiment.LIZ())) {
            return new CheckResult(false, "live_playing");
        }
        if (!PlatformAbility.LIZIZ.getLive().isFaceLiveSdkActivity(activityLJ)) {
            return null;
        }
        return new CheckResult(false, "face_live");
    }

    @CheckStage
    public final CheckResult checkShareMerge() {
        Activity activityLJ;
        IImUtilService utilService;
        if (!InnerPushIMRefactorOpt.INSTANCE.isExp1() || (activityLJ = C1740710vI2.LJ()) == null || (utilService = IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getUtilService()) == null || !utilService.LIZ(activityLJ)) {
            return null;
        }
        return new CheckResult(false, "share_merge");
    }

    @CheckStage
    public final CheckResult checkLocationPage() {
        Activity activityLJ;
        String localClassName;
        if (!InnerPushIMRefactorOpt.INSTANCE.isExp1() || (activityLJ = C1740710vI2.LJ()) == null) {
            return null;
        }
        String localClassName2 = activityLJ.getLocalClassName();
        if ((localClassName2 == null || !StringsKt__StringsKt.contains$default((CharSequence) localClassName2, (CharSequence) "LocationDetailActivity", false, 2, (Object) null)) && ((localClassName = activityLJ.getLocalClassName()) == null || !StringsKt__StringsKt.contains$default((CharSequence) localClassName, (CharSequence) "LocationSendActivity", false, 2, (Object) null))) {
            String localClassName3 = activityLJ.getLocalClassName();
            Intrinsics.checkNotNullExpressionValue(localClassName3, "getLocalClassName(...)");
            if (!StringsKt__StringsKt.contains$default((CharSequence) localClassName3, (CharSequence) "PoiSearchActivity", false, 2, (Object) null)) {
                return null;
            }
        }
        return new CheckResult(false, "location_page");
    }
}
