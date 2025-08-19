package com.minigame.merge.miniapp.tmatest;

import X.C0J9U;
import X.C1261510ip8;
import X.C1261570ipE;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.host.IMglHostAppService;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.minigame.merge.miniapp.tmatest.TmaTestActivity;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class TmaTestActivity extends Activity {
    public static final /* synthetic */ int a = 0;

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
                CatcherTrace.reportThrowable(th, "c.mi.me.m.tma.tma10", "com_minigame_merge_miniapp_tmatest_TmaTestActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.mi.me.m.tma.tma10", "com_minigame_merge_miniapp_tmatest_TmaTestActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, getResources().getConfiguration());
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.tma.tma10", "INVOKESPECIAL_com_minigame_merge_miniapp_tmatest_TmaTestActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d2548);
        try {
            BdpManager inst = BdpManager.getInst();
            if (((IMglHostAppService) inst.getService(IMglHostAppService.class)) == null) {
                finish();
                return;
            }
            BdpHostInfo hostInfo = HostAppInfoUtil.getHostInfo();
            if (!inst.isDebugMode() && !Intrinsics.areEqual(hostInfo.getChannel(), "local_test")) {
                finish();
                return;
            }
            Intent intent = getIntent();
            if (intent == null) {
                finish();
                return;
            }
            final Uri data = intent.getData();
            if (data == null) {
                finish();
            } else {
                C0J9U.LIZIZ(new Runnable() { // from class: X.0HUN
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            TmaTestActivity tmaTestActivity = this.a;
                            C485380Itx c485380Itx = C485380Itx.LIZ;
                            Uri uri = data;
                            C485400Itz c485400Itz = new C485400Itz(tmaTestActivity, tmaTestActivity);
                            c485380Itx.getClass();
                            C485380Itx.LIZ(tmaTestActivity, uri, c485400Itz);
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.mi.me.m.tma.TmaTestActivity$onCreate$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            this.a.finish();
                        }
                    }
                });
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.mi.me.m.tma.tma10", "oc", "java/lang/Exception", ProfileManager.VERSION);
            finish();
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), TmaTestActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
