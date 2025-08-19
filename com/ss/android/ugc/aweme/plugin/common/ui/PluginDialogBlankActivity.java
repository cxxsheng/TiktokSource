package com.ss.android.ugc.aweme.plugin.common.ui;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1301230jrC;
import X.C1301240jrD;
import Y.ADListenerS433S0200000_28;
import Y.ARunnableS161S0200000_28;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.main.uiApiImpl.HomePageUIFrameServiceImpl;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* loaded from: classes22.dex */
public class PluginDialogBlankActivity extends Activity {
    public static final /* synthetic */ int a = 0;

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, 0);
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
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.plu.com.ui.PluginDialogBlankActivity", "com_ss_android_ugc_aweme_plugin_common_ui_PluginDialogBlankActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.plu.com.ui.PluginDialogBlankActivity", "com_ss_android_ugc_aweme_plugin_common_ui_PluginDialogBlankActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void LIZ(Context context) {
        Activity validTopActivity;
        if (C1301240jrD.LIZIZ().LIZ != null) {
            return;
        }
        if (context instanceof Activity) {
            validTopActivity = (Activity) context;
        } else {
            validTopActivity = ActivityStack.getValidTopActivity();
        }
        boolean z = false;
        if (ActivityStack.getMainActivity() == null && validTopActivity != null) {
            ContextCompat.startActivity(validTopActivity, HomePageUIFrameServiceImpl.createHomePageUIFrameServicebyMonsterPlugin(false).getMainActivityIntent(ApplicationHolder.getApplication()), null);
            z = true;
        }
        ARunnableS161S0200000_28 aRunnableS161S0200000_28 = new ARunnableS161S0200000_28(validTopActivity, context, 2);
        if (z) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "PluginDialogBlankActivity_showProgressDialog");
            transmitHandler.postDelayed(aRunnableS161S0200000_28, 1000L);
            return;
        }
        aRunnableS161S0200000_28.run();
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        PluginProgressDialog pluginProgressDialog;
        super.onCreate(bundle);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, getResources().getConfiguration());
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.plu.com.ui.PluginDialogBlankActivity", "INVOKESPECIAL_com_ss_android_ugc_aweme_plugin_common_ui_PluginDialogBlankActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        final C1301240jrD c1301240jrDLIZ = C1301230jrC.LIZ();
        c1301240jrDLIZ.getClass();
        WeakReference weakReference = new WeakReference(this);
        final PluginProgressDialog pluginProgressDialog2 = new PluginProgressDialog(this, 3);
        pluginProgressDialog2.setMessage(getString(R.string.__res_0x7f11683d));
        pluginProgressDialog2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0jr8
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                pluginProgressDialog2.setMessage(this.getString(R.string.__res_0x7f11683d));
                Iterator<InterfaceC1301220jrB> it = c1301240jrDLIZ.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().onShow();
                }
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(pluginProgressDialog2, new ADListenerS433S0200000_28(weakReference, c1301240jrDLIZ, 3));
        GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(pluginProgressDialog2, new DialogInterface.OnCancelListener() { // from class: X.0jr9
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                Iterator<InterfaceC1301220jrB> it = c1301240jrDLIZ.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().onCancel();
                }
            }
        });
        c1301240jrDLIZ.LIZ = pluginProgressDialog2;
        try {
            if (!isFinishing() && !isDestroyed() && (pluginProgressDialog = c1301240jrDLIZ.LIZ) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(pluginProgressDialog);
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.plu.com.ui.plu6", "sdi", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
