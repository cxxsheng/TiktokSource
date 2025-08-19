package com.bytedance.ies.safemode.SmartProtected.fastboot;

import X.C0H7R;
import X.C0HU8;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C464250I2i;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.safemode.SmartProtected.utils.logger.LLog;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;

/* loaded from: classes3.dex */
public final class FastBootRedirectActivity extends Activity {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(71));

    public final Keva LIZ() {
        return (Keva) this.a.getValue();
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
                CatcherTrace.reportThrowable(th, "c.b.ie.sa.sm.fas.FastBootRedirectActivity", "com_bytedance_ies_safemode_SmartProtected_fastboot_FastBootRedirectActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ie.sa.sm.fas.FastBootRedirectActivity", "com_bytedance_ies_safemode_SmartProtected_fastboot_FastBootRedirectActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, getResources().getConfiguration());
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.sa.sm.fas.FastBootRedirectActivity", "INVOKESPECIAL_com_bytedance_ies_safemode_SmartProtected_fastboot_FastBootRedirectActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        requestWindowFeature(1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(getWindow(), 1024, 1024);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d00fb);
        C0H7R.LIZIZ(this);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FastBootRedirectActivity_onCreate_intent");
        final TransmitHandler transmitHandler2 = transmitHandler;
        ResultReceiver resultReceiver = new ResultReceiver(transmitHandler2) { // from class: com.bytedance.ies.safemode.SmartProtected.fastboot.FastBootRedirectActivity$onCreate$resultReceiver$1
            @Override // android.os.ResultReceiver
            public final void onReceiveResult(int i, Bundle bundle2) {
                Serializable serializable;
                super.onReceiveResult(i, bundle2);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onReceiveResult() called with: resultCode = ");
                sb.append(i);
                sb.append(", resultData = ");
                sb.append(bundle2);
                LLog.LIZ("FastBootRedirectAct", StringBuilderCache.release(sb), new Object[0]);
                if (bundle2 != null) {
                    serializable = bundle2.getSerializable("costTimeHashMap");
                } else {
                    serializable = null;
                }
                HashMap<String, Long> map = (HashMap) serializable;
                Boolean bool = C464250I2i.LIZ;
                C0HU8 c0hu8 = C464250I2i.LJFF;
                if (c0hu8 != null) {
                    c0hu8.LIZ(map);
                }
            }
        };
        Intent intent = new Intent(this, (Class<?>) FastBootBlankActivity.class);
        intent.putExtra("receiver", resultReceiver);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(this, intent, 1);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), FastBootRedirectActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00f6 A[PHI: r0
      0x00f6: PHI (r0v5 int) = (r0v4 int), (r0v7 int) binds: [B:39:0x00dc, B:41:0x00e6] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onActivityResult(int r25, int r26, android.content.Intent r27) {
        /*
            Method dump skipped, instructions count: 457
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.safemode.SmartProtected.fastboot.FastBootRedirectActivity.onActivityResult(int, int, android.content.Intent):void");
    }
}
