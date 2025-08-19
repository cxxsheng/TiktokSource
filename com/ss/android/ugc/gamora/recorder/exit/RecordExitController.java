package com.ss.android.ugc.gamora.recorder.exit;

import X.C0S0W;
import X.C0S0X;
import X.C0S0Y;
import X.C1339120kqJ;
import X.C1G59;
import X.C2268221DjV;
import X.C505100Jkf;
import X.C689980QvB;
import X.C716270RwU;
import X.InterfaceC683320QkR;
import X.InterfaceC692890Qzs;
import Y.ACListenerS543S0100000_16;
import android.app.Activity;
import android.app.Application;
import android.content.res.Resources;
import android.view.View;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.property.CameraAppWidgetEffectPathExperiment;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.bean.EffectPathExitCountLimitSettings;
import com.ss.android.ugc.aweme.services.bean.QuitRecordPageParams;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.basic.BasicCamera;
import com.ss.android.ugc.aweme.shortvideo.PublishNoLandingStack;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.ipm.IPM;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.view.DuxMultiStylePrompt;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt___MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS15S1100100_16;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes9.dex */
public final class RecordExitController implements InterfaceC683320QkR {
    public final FragmentActivity LIZ;
    public final ShortVideoContext LIZIZ;
    public final InterfaceC692890Qzs LIZJ;

    @Override // X.InterfaceC683320QkR
    public final void LIZLLL() {
        this.LIZJ.uO(true, false);
    }

    @Override // X.InterfaceC683320QkR
    public final void LIZJ(String exitMethod) {
        String str;
        Application application;
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        BasicCamera basic;
        Intrinsics.checkNotNullParameter(exitMethod, "exitMethod");
        long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZIZ.getEditReportModel().getShootEntranceTime();
        CreativeMonitorExperiment.LJII("exit_camera", new ALambdaS15S1100100_16(this, exitMethod, jCurrentTimeMillis, 4));
        if (C689980QvB.LIZIZ != null) {
            C689980QvB.LIZIZ = null;
        }
        this.LIZJ.closeRecording();
        ShortVideoContext shortVideoContext = this.LIZIZ;
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        Creation creation = shortVideoContext.U6;
        if (creation == null || (featureConfig = creation.getFeatureConfig()) == null || (pageCamera = featureConfig.getPageCamera()) == null || (basic = pageCamera.getBasic()) == null || !Intrinsics.areEqual(basic.getDisableClearDraft(), Boolean.TRUE)) {
            C2268221DjV.LIZ().LJJIIZ();
            DraftServiceOld.LIZ.LJII(false);
        }
        Lazy lazy = DraftMonitorLog.LJ;
        try {
            if (DraftMonitorLog.LJIIIZ().count() > 10) {
                Map<String, ?> all = DraftMonitorLog.LJIIIZ().getAll();
                Intrinsics.checkNotNullExpressionValue(all, "getAll(...)");
                Iterator it = MapsKt___MapsKt.toList(all).subList(0, DraftMonitorLog.LJIIIZ().count() - 10).iterator();
                while (it.hasNext()) {
                    DraftMonitorLog.LJIIIZ().erase((String) ((Pair) it.next()).getFirst());
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dr.dra14", "cle1drlifcy", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        PublishNoLandingStack.Companion.getClass();
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        if (validTopActivity != null && (application = validTopActivity.getApplication()) != null) {
            application.unregisterActivityLifecycleCallbacks(C505100Jkf.LIZ);
        }
        if (Intrinsics.areEqual(this.LIZIZ.getEditReportModel().getShootWay(), "prop_shortcut") && jCurrentTimeMillis < ((EffectPathExitCountLimitSettings) CameraAppWidgetEffectPathExperiment.LIZLLL.getValue()).getTimeLimit() * 1000) {
            IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abilityService().cameraService().saveCameraWidgetEffectPathExitCount();
        }
        ShortVideoContext shortVideoContext2 = this.LIZIZ;
        if (shortVideoContext2.y1) {
            str = "video_edit_page";
        } else {
            str = "video_shoot_page";
        }
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abilityService().cameraService().quitRecordPage(new QuitRecordPageParams(str, exitMethod, shortVideoContext2.getEditReportModel().getShootEnterFrom(), this.LIZIZ.getEditReportModel().getShootWay()));
        IPM.LIZ.getClass();
        IPM.LIZIZ("tool_perf_shoot", exitMethod);
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [T, com.ss.android.ugc.aweme.view.DuxMultiStylePrompt] */
    @Override // X.InterfaceC683320QkR
    public final void LIZ(View view, Function0<Unit> drop) throws Resources.NotFoundException {
        String string;
        Intrinsics.checkNotNullParameter(drop, "drop");
        DuxMultiStylePrompt.Style style = DuxMultiStylePrompt.Style.POP_OVER;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        DuxMultiStylePrompt.Style style2 = DuxMultiStylePrompt.Style.ALERT_DIALOG;
        C0S0X c0s0x = null;
        if (style == style2) {
            c0s0x = new C0S0X(this.LIZ.getResources().getString(R.string.__res_0x7f110688), null, 14);
        }
        if (style == style2) {
            string = this.LIZ.getResources().getString(R.string.__res_0x7f113616);
        } else {
            string = this.LIZ.getResources().getString(R.string.__res_0x7f113618);
        }
        Intrinsics.checkNotNull(string);
        ?? LIZJ = C716270RwU.LIZJ(this.LIZ, style, new C0S0W(CollectionsKt__CollectionsJVMKt.listOf(new C0S0Y(string, Integer.valueOf(R.drawable.__res_0x7f082594), true, null, new ALambdaS485S0200000_12(objectRef, (Ref.ObjectRef<DuxMultiStylePrompt>) drop, (Function0<Unit>) 404), 8)), c0s0x), view, null);
        objectRef.element = LIZJ;
        LIZJ.LJFF(0, 0);
    }

    public RecordExitController(FragmentActivity activity, ShortVideoContext shortVideoContext, InterfaceC692890Qzs recordControlApi) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(recordControlApi, "recordControlApi");
        this.LIZ = activity;
        this.LIZIZ = shortVideoContext;
        this.LIZJ = recordControlApi;
    }

    @Override // X.InterfaceC683320QkR
    public final void LIZIZ(Function0<Unit> cancel, Function0<Unit> exit, Function0<Unit> record) {
        Intrinsics.checkNotNullParameter(cancel, "cancel");
        Intrinsics.checkNotNullParameter(exit, "exit");
        Intrinsics.checkNotNullParameter(record, "record");
        try {
            AlertDialog.Builder builder = new AlertDialog.Builder(this.LIZ, R.style.__res_0x7f120747);
            builder.setMessage(R.string.__res_0x7f11361e);
            builder.setNegativeButton(R.string.__res_0x7f110cca, new ACListenerS543S0100000_16(cancel, 23));
            builder.setPositiveButton(R.string.__res_0x7f1107ab, new ACListenerS543S0100000_16(exit, 24));
            builder.setNeutralButton(R.string.__res_0x7f11079b, new ACListenerS543S0100000_16(record, 25));
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_alertShowX(builder);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.exi1.rec27", "sdroeddi", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LJIIIZ(C1339120kqJ.LIZIZ, e);
        }
    }
}
