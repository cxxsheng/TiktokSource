package com.ss.android.ugc.aweme.videomanage;

import X.ActivityC2353011Gwy;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1345710l0w;
import X.C1345720l0x;
import X.C1345750l10;
import X.C2317371Fga;
import X.InterfaceC1345730l0y;
import android.app.Application;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ixigua.create.protocol.common.ICreateCommonInputService;
import com.ixigua.create.protocol.videomanage.input.IVideoManageInputService;
import com.ixigua.utility.GlobalContext;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.util.HashMap;

/* loaded from: classes22.dex */
public final class XGWorksManageActivity extends ActivityC2353011Gwy {
    public static final /* synthetic */ int B = 0;

    static {
        GlobalContext.setApplication(C2317371Fga.LIZ);
        Application application = C2317371Fga.LIZ;
        HashMap<Class<?>, Class<InterfaceC1345730l0y<?>>> map = C1345750l10.LIZIZ;
        map.put(ICreateCommonInputService.class, C1345720l0x.class);
        map.put(IVideoManageInputService.class, C1345710l0w.class);
    }

    @Override // X.ActivityC2353011Gwy, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // X.ActivityC2353011Gwy, X.C0L1O, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vid119.XGWorksManageActivity", "com_ss_android_ugc_aweme_videomanage_XGWorksManageActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.vid119.XGWorksManageActivity", "com_ss_android_ugc_aweme_videomanage_XGWorksManageActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), XGWorksManageActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
