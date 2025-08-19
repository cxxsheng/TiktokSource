package com.bytedance.bdturing.verify;

import X.AbstractC825440WJn;
import X.C0WBQ;
import X.C0WJB;
import X.C0WLE;
import X.C825650WKi;
import X.InterfaceC825430WJm;
import X.InterfaceC825660WKj;
import X.InterfaceC825710WKo;
import Y.ADListenerS293S0000000_20;
import Y.ARunnableS152S0000000_20;
import Y.ARunnableS157S0200000_20;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.bdturing.BdTuringQaSmsVerifyActivity;
import com.bytedance.bdturing.BdTuringVerifyActivity;
import com.bytedance.bdturing.BdTuringWebLiveActivity;
import com.bytedance.bdturing.EventReport;
import com.bytedance.bdturing.VerifyDialog;
import com.bytedance.bdturing.loginverify.LoginVerifyService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class RiskControlService implements ITuringVerifyService {
    public static final RiskControlService INSTANCE = new RiskControlService();
    public static AbstractC825440WJn currentRequest;
    public static InterfaceC825430WJm mDialogShowing;
    public static boolean mOnVerify;
    public static AbstractC825440WJn mRequest;
    public static C0WJB resultCallBack;

    @Override // com.bytedance.bdturing.verify.ITuringVerifyService, X.InterfaceC825710WKo
    public boolean isProcess(int i) {
        return i == 1 || i == 2 || i == 3 || i == 5 || i == 12;
    }

    public final AbstractC825440WJn getCurrentRequest() {
        return currentRequest;
    }

    public final C0WJB getResultCallBack() {
        return resultCallBack;
    }

    @Override // com.bytedance.bdturing.verify.ITuringVerifyService
    public synchronized boolean isOnVerify() {
        return mOnVerify;
    }

    /* renamed from: execute$lambda-0, reason: not valid java name */
    public static final void m373execute$lambda0() {
        InterfaceC825430WJm interfaceC825430WJm = mDialogShowing;
        if (interfaceC825430WJm != null) {
            interfaceC825430WJm.cancelByConflict(1001);
        }
    }

    public final void release() {
        mDialogShowing = null;
        currentRequest = null;
        resultCallBack = null;
        onVerify(false);
    }

    public final void dismissVerifyDialog() {
        try {
            InterfaceC825430WJm interfaceC825430WJm = mDialogShowing;
            if (interfaceC825430WJm != null) {
                Intrinsics.checkNotNull(interfaceC825430WJm);
                if (interfaceC825430WJm.isShowing()) {
                    onVerify(false);
                    InterfaceC825430WJm interfaceC825430WJm2 = mDialogShowing;
                    Intrinsics.checkNotNull(interfaceC825430WJm2);
                    interfaceC825430WJm2.dismiss();
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.ver.RiskControlService", "dismissVerifyDialog", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void setCurrentRequest(AbstractC825440WJn abstractC825440WJn) {
        currentRequest = abstractC825440WJn;
    }

    public final void setResultCallBack(C0WJB c0wjb) {
        resultCallBack = c0wjb;
    }

    private final boolean isWebLive(AbstractC825440WJn abstractC825440WJn) {
        return Intrinsics.areEqual("live_h5", abstractC825440WJn.LJIIL);
    }

    /* renamed from: startVerifyV1$lambda-1, reason: not valid java name */
    public static final void m376startVerifyV1$lambda1(DialogInterface dialogInterface) {
        if (dialogInterface == mDialogShowing) {
            mDialogShowing = null;
            INSTANCE.onVerify(false);
        }
    }

    public final void bindVerifyInterface(InterfaceC825430WJm dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        onVerify(true);
        mDialogShowing = dialog;
    }

    public final synchronized void onVerify(boolean z) {
        EventReport.LIZLLL(mRequest, "RiskControlService", z);
        mOnVerify = z;
    }

    private final void startVerifyV1(AbstractC825440WJn abstractC825440WJn, C0WJB c0wjb) {
        abstractC825440WJn.getClass();
        if (AbstractC825440WJn.LIZJ() == null) {
            c0wjb.LIZ(1, null);
            return;
        }
        VerifyDialog verifyDialog = new VerifyDialog(abstractC825440WJn, c0wjb);
        mDialogShowing = verifyDialog;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(verifyDialog, new ADListenerS293S0000000_20(2));
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(verifyDialog);
        onVerify(true);
    }

    public final void doVerify(AbstractC825440WJn abstractC825440WJn, C0WJB c0wjb) throws JSONException {
        C825650WKi c825650WKi = C825650WKi.LIZ;
        if (C825650WKi.LJ("common").optInt("verify_use_dialog_v2", 0) != 1 && !isWebLive(abstractC825440WJn)) {
            EventReport.LJJIJL(abstractC825440WJn);
            startVerifyV1(abstractC825440WJn, c0wjb);
        } else {
            EventReport.LJJIJL(abstractC825440WJn);
            startVerifyV2(abstractC825440WJn, c0wjb);
        }
    }

    private final void startVerifyV2(AbstractC825440WJn abstractC825440WJn, C0WJB c0wjb) throws JSONException {
        String name;
        currentRequest = abstractC825440WJn;
        resultCallBack = c0wjb;
        abstractC825440WJn.getClass();
        Activity activityLIZJ = AbstractC825440WJn.LIZJ();
        if (activityLIZJ != null) {
            if (abstractC825440WJn.LJI() != 1 && abstractC825440WJn.LJI() != 3) {
                if (isWebLive(abstractC825440WJn)) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activityLIZJ, new Intent(activityLIZJ, (Class<?>) BdTuringWebLiveActivity.class));
                    name = BdTuringWebLiveActivity.class.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "BdTuringWebLiveActivity::class.java.name");
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activityLIZJ, new Intent(activityLIZJ, (Class<?>) BdTuringVerifyActivity.class));
                    name = BdTuringVerifyActivity.class.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "BdTuringVerifyActivity::class.java.name");
                }
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activityLIZJ, new Intent(activityLIZJ, (Class<?>) BdTuringQaSmsVerifyActivity.class));
                name = BdTuringQaSmsVerifyActivity.class.getName();
                Intrinsics.checkNotNullExpressionValue(name, "BdTuringQaSmsVerifyActivity::class.java.name");
            }
            EventReport.LJJIJIIJI(abstractC825440WJn, name, true);
            return;
        }
        EventReport.LJJIJIIJI(abstractC825440WJn, "activity is null", false);
        c0wjb.LIZ(6, null);
    }

    @Override // com.bytedance.bdturing.verify.ITuringVerifyService, X.InterfaceC825710WKo
    public boolean execute(final AbstractC825440WJn request, final C0WJB callback) {
        InterfaceC825710WKo interfaceC825710WKo;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (isOnVerify()) {
            C0WLE.LIZ().LIZLLL(request);
            HashMap<String, InterfaceC825710WKo> map = C0WBQ.LIZ.LIZLLL;
            if (map != null && (interfaceC825710WKo = map.get(LoginVerifyService.class.getName())) != null && (interfaceC825710WKo instanceof LoginVerifyService) && ((LoginVerifyService) interfaceC825710WKo).isOnVerify()) {
                request.getClass();
                Activity activityLIZJ = AbstractC825440WJn.LIZJ();
                if (activityLIZJ != null) {
                    TimonTransmit.android_app_Activity_runOnUiThread(activityLIZJ, new ARunnableS152S0000000_20(3));
                }
            } else {
                EventReport.LJJJJL(request, "RiskControlService");
                callback.LIZ(998, null);
                return true;
            }
        }
        mRequest = request;
        C825650WKi.LIZ.LJIIJ(false, new InterfaceC825660WKj() { // from class: X.0WJl
            @Override // X.InterfaceC825660WKj
            public final void LIZ(int i, long j, String str) {
                request.getClass();
                Activity activityLIZJ2 = AbstractC825440WJn.LIZJ();
                if (activityLIZJ2 != null && activityLIZJ2.isFinishing()) {
                    return;
                }
                request.getClass();
                Activity activityLIZJ3 = AbstractC825440WJn.LIZJ();
                if (activityLIZJ3 != null) {
                    TimonTransmit.android_app_Activity_runOnUiThread(activityLIZJ3, new ARunnableS157S0200000_20(request, callback, 13));
                }
            }
        });
        return true;
    }
}
