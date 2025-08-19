package com.bytedance.ies.safemode.SmartProtected.fastboot;

import X.C1261510ip8;
import X.C1261570ipE;
import Y.ACListenerS47S0100000_10;
import android.app.Activity;
import android.app.Application;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.safemode.SmartProtected.utils.dialog.CustomDialog;
import com.bytedance.ies.safemode.SmartProtected.utils.logger.LLog;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class FastBootBlankActivity extends Activity {
    public static final /* synthetic */ int c = 0;
    public CustomDialog a;
    public ResultReceiver b;

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        CustomDialog customDialog = this.a;
        if (customDialog != null) {
            customDialog.dismiss();
        }
        this.a = null;
    }

    @Override // android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.sa.sm.fas.fas24", "com_bytedance_ies_safemode_SmartProtected_fastboot_FastBootBlankActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ie.sa.sm.fas.fas24", "com_bytedance_ies_safemode_SmartProtected_fastboot_FastBootBlankActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v26, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v28, types: [T, java.lang.Object, java.lang.String] */
    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        ResultReceiver resultReceiver;
        super.onCreate(bundle);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, getResources().getConfiguration());
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.sa.sm.fas.fas24", "INVOKESPECIAL_com_bytedance_ies_safemode_SmartProtected_fastboot_FastBootBlankActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        LLog.LIZ("FastBootLauncher_FastBootBlankActivity", "FastBootBlankActivity call onCreate", new Object[0]);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d00fb);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            ?? string = getString(R.string.__res_0x7f1125cc);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            callResult.value = string;
        }
        T t2 = callScope.getCallResult().value;
        Intrinsics.checkNotNullExpressionValue(t2, "call(...)");
        String str = (String) t2;
        CallScope callScope2 = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope2.getHasMatched()) {
            CallResult callResult2 = callScope2.getCallResult();
            ?? string2 = getString(R.string.__res_0x7f11248d);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            callResult2.value = string2;
        }
        T t3 = callScope2.getCallResult().value;
        Intrinsics.checkNotNullExpressionValue(t3, "call(...)");
        CustomDialog customDialog = new CustomDialog(this, R.style.__res_0x7f120ce3);
        customDialog.setsMessage((String) t3);
        customDialog.setsCancel("优化", new ACListenerS47S0100000_10(this, 7));
        customDialog.setsConfirm("去下载", new ACListenerS47S0100000_10(this, 8));
        customDialog.setsTitle(str);
        this.a = customDialog;
        GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(customDialog, new DialogInterface.OnCancelListener() { // from class: X.0HhJ
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                LLog.LIZ.getClass();
                LLog.LIZIZ("FastBootLauncher_FastBootBlankActivity", "dialog cancelled...", new Object[0]);
                Application application = this.a.getApplication();
                Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_killProcess(C452150HhS.LIZIZ(application));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_exit(0);
                throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
            }
        });
        CustomDialog customDialog2 = this.a;
        if (customDialog2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(customDialog2);
        }
        Intent intent = getIntent();
        if (intent != null) {
            resultReceiver = (ResultReceiver) intent.getParcelableExtra("receiver");
        } else {
            resultReceiver = null;
        }
        this.b = resultReceiver;
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), FastBootBlankActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
