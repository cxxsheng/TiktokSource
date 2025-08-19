package com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.pushchecker.filter;

import X.AbstractC20455014u9;
import X.C1740710vI2;
import X.C1838840xqJ;
import X.C1865790yXm;
import X.C2246801Cq3;
import android.app.Activity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.im.mangguo.answer.IMGuessFacialActivity;
import com.ss.android.ugc.aweme.detail.ui.DetailActivity;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.im.NotificationManager;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImInnerPushBlockListSetting;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.pushchecker.CheckStage;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.pushchecker.ImPushCheckStage;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.service.service.IImUtilService;
import com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushIMRefactorOpt;
import com.ss.android.ugc.aweme.innerpush.api.model.CheckResult;
import com.ss.android.ugc.aweme.utils.ProcessUtil;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes44.dex */
public final class IMPushFilterCheckCommonRules extends AbstractC20455014u9 {
    @CheckStage
    public final CheckResult checkAdPage() {
        if (C1865790yXm.LIZLLL()) {
            return new CheckResult(false, "splash_ad");
        }
        return null;
    }

    @CheckStage
    public final CheckResult checkChangePicturePage() {
        if (NotificationManager.LIZ().LJJII(C1740710vI2.LJ())) {
            return new CheckResult(false, "change_picture");
        }
        return null;
    }

    @CheckStage
    public final CheckResult checkFacialPage() {
        Activity activityLJ;
        if (!InnerPushIMRefactorOpt.INSTANCE.isExp2() || (activityLJ = C1740710vI2.LJ()) == null || !(activityLJ instanceof IMGuessFacialActivity)) {
            return null;
        }
        return new CheckResult(false, "facial_guess");
    }

    @CheckStage
    public final CheckResult checkGroupAlbumPage() {
        if (!InnerPushIMRefactorOpt.INSTANCE.isExp2() || !C1838840xqJ.LIZIZ.LIZLLL().LJFF()) {
            return null;
        }
        return new CheckResult(false, "shared_album");
    }

    @CheckStage(ImPushCheckStage.FILTER_INITIAL)
    public final CheckResult checkImReduction() {
        if (!IMInternalService.createIIMInternalServicebyMonsterPlugin(false).isImReduction()) {
            DefaultFlavorService.LIZIZ().isImReduction();
            return null;
        }
        return new CheckResult(false, "im_reduction");
    }

    @CheckStage(ImPushCheckStage.FILTER_INITIAL)
    public final CheckResult checkImSkylightTop() {
        C2246801Cq3 c2246801Cq3 = C2246801Cq3.LIZ;
        if (C2246801Cq3.LJIILJJIL()) {
            return new CheckResult(false, "im_top_window_open");
        }
        return null;
    }

    @CheckStage
    public final CheckResult checkMainProcess() {
        if (!ProcessUtil.INSTANCE.isMainProcess()) {
            return new CheckResult(false, "main_process");
        }
        return null;
    }

    @CheckStage
    public final CheckResult checkRedPacketPage() {
        if (NotificationManager.LIZ().isInRedPacket(C1740710vI2.LJ())) {
            return new CheckResult(false, "red_pack");
        }
        return null;
    }

    @CheckStage
    public final CheckResult checkAwemeDetailPage() {
        DetailActivity detailActivity;
        FeedParam feedParam;
        Activity activityLJ = C1740710vI2.LJ();
        if (activityLJ == null || !InnerPushIMRefactorOpt.INSTANCE.isExp2() || !(activityLJ instanceof DetailActivity) || (detailActivity = (DetailActivity) activityLJ) == null || (feedParam = detailActivity.z) == null || !feedParam.isFromChatDetail()) {
            return null;
        }
        return new CheckResult(false, "aweme_detail_page");
    }

    @CheckStage
    public final CheckResult checkBlackPageList() {
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            ArrayList<String> arrayList = ImInnerPushBlockListSetting.LIZ;
            if (ImInnerPushBlockListSetting.LIZ(Reflection.getOrCreateKotlinClass(currentActivity.getClass()).getSimpleName())) {
                return new CheckResult(false, "im_inner_push_black_list_setting");
            }
            return null;
        }
        return null;
    }

    @CheckStage
    public final CheckResult checkChatRelatedPage() {
        Activity activityLJ;
        if (!InnerPushIMRefactorOpt.INSTANCE.isExp2() || (activityLJ = C1740710vI2.LJ()) == null) {
            return null;
        }
        C2246801Cq3 c2246801Cq3 = C2246801Cq3.LIZ;
        if (!C2246801Cq3.LJIILIIL(activityLJ)) {
            return null;
        }
        return new CheckResult(false, "msg_related_page");
    }

    @CheckStage
    public final CheckResult checkFlowPage() {
        Activity activityLJ;
        if (!InnerPushIMRefactorOpt.INSTANCE.isExp2() || (activityLJ = C1740710vI2.LJ()) == null) {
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
        if (!InnerPushIMRefactorOpt.INSTANCE.isExp2() || (activityLJ = C1740710vI2.LJ()) == null) {
            return null;
        }
        String localClassName = activityLJ.getLocalClassName();
        Intrinsics.checkNotNullExpressionValue(localClassName, "getLocalClassName(...)");
        if (!StringsKt__StringsKt.contains$default((CharSequence) localClassName, (CharSequence) "GroupAQActivity", false, 2, (Object) null)) {
            return null;
        }
        return new CheckResult(false, "group_aq");
    }

    @CheckStage
    public final CheckResult checkHuolongguoGroupRedPacketActivity() {
        Activity activityLJ;
        if (!InnerPushIMRefactorOpt.INSTANCE.isExp2() || (activityLJ = C1740710vI2.LJ()) == null) {
            return null;
        }
        String localClassName = activityLJ.getLocalClassName();
        Intrinsics.checkNotNullExpressionValue(localClassName, "getLocalClassName(...)");
        if (!StringsKt__StringsKt.contains$default((CharSequence) localClassName, (CharSequence) "HuolongguoRedPacketActivity", false, 2, (Object) null)) {
            return null;
        }
        return new CheckResult(false, "huo_long_guo_group");
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002e, code lost:
    
        if (kotlin.text.StringsKt__StringsKt.contains$default((java.lang.CharSequence) r2, (java.lang.CharSequence) "router.GroupJoinDialogActivity", false, 2, (java.lang.Object) null) != false) goto L12;
     */
    @com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.pushchecker.CheckStage
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.innerpush.api.model.CheckResult checkImPage() {
        /*
            r5 = this;
            r4 = 0
            r3 = 0
            boolean r0 = X.C1865790yXm.LJIIJ(r4, r3)
            if (r0 != 0) goto L30
            X.1Cq3 r0 = X.C2246801Cq3.LIZ
            boolean r0 = X.C2246801Cq3.LJIIIIZZ()
            if (r0 != 0) goto L30
            com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushIMRefactorOpt r0 = com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushIMRefactorOpt.INSTANCE
            boolean r0 = r0.isExp2()
            if (r0 == 0) goto L38
            android.app.Activity r0 = X.C1740710vI2.LJ()
            if (r0 == 0) goto L38
            java.lang.String r2 = r0.getLocalClassName()
            java.lang.String r0 = "getLocalClassName(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            r1 = 2
            java.lang.String r0 = "router.GroupJoinDialogActivity"
            boolean r0 = kotlin.text.StringsKt.contains$default(r2, r0, r3, r1, r4)
            if (r0 == 0) goto L38
        L30:
            com.ss.android.ugc.aweme.innerpush.api.model.CheckResult r1 = new com.ss.android.ugc.aweme.innerpush.api.model.CheckResult
            java.lang.String r0 = "msg_related_page"
            r1.<init>(r3, r0)
            return r1
        L38:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.pushchecker.filter.IMPushFilterCheckCommonRules.checkImPage():com.ss.android.ugc.aweme.innerpush.api.model.CheckResult");
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x002f, code lost:
    
        if (kotlin.text.StringsKt__StringsKt.contains$default((java.lang.CharSequence) r1, (java.lang.CharSequence) "im.search.ui.sub.ImSubSearchActivity", false, 2, (java.lang.Object) null) != false) goto L10;
     */
    @com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.pushchecker.CheckStage
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.innerpush.api.model.CheckResult checkImSearchPage() {
        /*
            r7 = this;
            com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushIMRefactorOpt r0 = com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushIMRefactorOpt.INSTANCE
            boolean r0 = r0.isExp2()
            r6 = 0
            if (r0 == 0) goto L39
            android.app.Activity r5 = X.C1740710vI2.LJ()
            r4 = 0
            if (r5 == 0) goto L39
            java.lang.String r1 = r5.getLocalClassName()
            java.lang.String r3 = "getLocalClassName(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r3)
            java.lang.String r0 = "im.search.ui.ImSearchActivity"
            r2 = 2
            boolean r0 = kotlin.text.StringsKt.contains$default(r1, r0, r4, r2, r6)
            if (r0 != 0) goto L31
            java.lang.String r1 = r5.getLocalClassName()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r3)
            java.lang.String r0 = "im.search.ui.sub.ImSubSearchActivity"
            boolean r0 = kotlin.text.StringsKt.contains$default(r1, r0, r4, r2, r6)
            if (r0 == 0) goto L39
        L31:
            com.ss.android.ugc.aweme.innerpush.api.model.CheckResult r1 = new com.ss.android.ugc.aweme.innerpush.api.model.CheckResult
            java.lang.String r0 = "im_search_page"
            r1.<init>(r4, r0)
            return r1
        L39:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.pushchecker.filter.IMPushFilterCheckCommonRules.checkImSearchPage():com.ss.android.ugc.aweme.innerpush.api.model.CheckResult");
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x002f, code lost:
    
        if (kotlin.text.StringsKt__StringsKt.contains$default((java.lang.CharSequence) r1, (java.lang.CharSequence) "business.setting.ui.GroupChatProfileActivity2", false, 2, (java.lang.Object) null) != false) goto L10;
     */
    @com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.pushchecker.CheckStage
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.innerpush.api.model.CheckResult checkImSettingPage() {
        /*
            r7 = this;
            com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushIMRefactorOpt r0 = com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushIMRefactorOpt.INSTANCE
            boolean r0 = r0.isExp2()
            r6 = 0
            if (r0 == 0) goto L39
            android.app.Activity r5 = X.C1740710vI2.LJ()
            r4 = 0
            if (r5 == 0) goto L39
            java.lang.String r1 = r5.getLocalClassName()
            java.lang.String r3 = "getLocalClassName(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r3)
            java.lang.String r0 = "im.sdk.chatprofile.singlechat.SingleChatProfileActivity2"
            r2 = 2
            boolean r0 = kotlin.text.StringsKt.contains$default(r1, r0, r4, r2, r6)
            if (r0 != 0) goto L31
            java.lang.String r1 = r5.getLocalClassName()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r3)
            java.lang.String r0 = "business.setting.ui.GroupChatProfileActivity2"
            boolean r0 = kotlin.text.StringsKt.contains$default(r1, r0, r4, r2, r6)
            if (r0 == 0) goto L39
        L31:
            com.ss.android.ugc.aweme.innerpush.api.model.CheckResult r1 = new com.ss.android.ugc.aweme.innerpush.api.model.CheckResult
            java.lang.String r0 = "im_setting_page"
            r1.<init>(r4, r0)
            return r1
        L39:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.pushchecker.filter.IMPushFilterCheckCommonRules.checkImSettingPage():com.ss.android.ugc.aweme.innerpush.api.model.CheckResult");
    }

    @CheckStage
    public final CheckResult checkRefMsgDetailPage() {
        Activity activityLJ;
        if (InnerPushIMRefactorOpt.INSTANCE.isExp2() && (activityLJ = C1740710vI2.LJ()) != null) {
            String localClassName = activityLJ.getLocalClassName();
            Intrinsics.checkNotNullExpressionValue(localClassName, "getLocalClassName(...)");
            if (StringsKt__StringsKt.contains$default((CharSequence) localClassName, (CharSequence) "refmsg.activity.RefMsgDetailActivity", false, 2, (Object) null)) {
                return new CheckResult(false, "ref_msg_detail");
            }
        }
        return null;
    }

    @CheckStage
    public final CheckResult checkShareMerge() {
        Activity activityLJ;
        IImUtilService utilService;
        if (!InnerPushIMRefactorOpt.INSTANCE.isExp2() || (activityLJ = C1740710vI2.LJ()) == null || (utilService = IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getUtilService()) == null || !utilService.LIZ(activityLJ)) {
            return null;
        }
        return new CheckResult(false, "share_merge");
    }

    @CheckStage
    public final CheckResult checkLocationPage() {
        Activity activityLJ;
        String localClassName;
        if (!InnerPushIMRefactorOpt.INSTANCE.isExp2() || (activityLJ = C1740710vI2.LJ()) == null) {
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
