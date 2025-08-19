package com.ss.android.ugc.tc.video;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C20282814Hv;
import X.C714630Rtq;
import X.C714650Rts;
import X.C831460Wcn;
import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class SimpleVideoActivity extends AppCompatActivity {
    public static final C714630Rtq Companion = new Object() { // from class: X.0Rtq
    };
    public final C714650Rts mobListener = new C831460Wcn() { // from class: X.0Rts
        @Override // X.C831460Wcn
        public final void LIZ() {
        }

        @Override // X.C831460Wcn
        public final void LIZJ() {
        }

        @Override // X.C831460Wcn
        public final void LIZLLL() {
        }

        @Override // X.C831460Wcn
        public final void LJ() {
        }

        @Override // X.C831460Wcn
        public final void LIZIZ() {
            HashMap map = new HashMap();
            map.put("product_feature", "video_card");
            map.put("current_page", "business_video");
            map.put("video_id", "");
        }
    };

    public boolean com_ss_android_ugc_tc_video_SimpleVideoActivity__onKeyDown$___twin___(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void com_ss_android_ugc_tc_video_SimpleVideoActivity__onResume$___twin___() {
        super.onResume();
    }

    public void com_ss_android_ugc_tc_video_SimpleVideoActivity__onStart$___twin___() {
        super.onStart();
    }

    public void com_ss_android_ugc_tc_video_SimpleVideoActivity__onStop$___twin___() {
        super.onStop();
    }

    public boolean getShouldShowVenus() {
        return false;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        com_ss_android_ugc_tc_video_SimpleVideoActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(this, bundle);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return com_ss_android_ugc_tc_video_SimpleVideoActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(this, i, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        com_ss_android_ugc_tc_video_SimpleVideoActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        com_ss_android_ugc_tc_video_SimpleVideoActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        com_ss_android_ugc_tc_video_SimpleVideoActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    public static void com_ss_android_ugc_tc_video_SimpleVideoActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(SimpleVideoActivity simpleVideoActivity) {
        com_ss_android_ugc_tc_video_SimpleVideoActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(simpleVideoActivity);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(simpleVideoActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.tc.vi.sim37", "com_ss_android_ugc_tc_video_SimpleVideoActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void com_ss_android_ugc_tc_video_SimpleVideoActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(SimpleVideoActivity simpleVideoActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(simpleVideoActivity);
        simpleVideoActivity.com_ss_android_ugc_tc_video_SimpleVideoActivity__onResume$___twin___();
    }

    public static void com_ss_android_ugc_tc_video_SimpleVideoActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(SimpleVideoActivity simpleVideoActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(simpleVideoActivity);
        simpleVideoActivity.com_ss_android_ugc_tc_video_SimpleVideoActivity__onStart$___twin___();
    }

    public static void com_ss_android_ugc_tc_video_SimpleVideoActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(SimpleVideoActivity simpleVideoActivity) {
        simpleVideoActivity.com_ss_android_ugc_tc_video_SimpleVideoActivity__onStop$___twin___();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(simpleVideoActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.tc.vi.sim37", "com_ss_android_ugc_tc_video_SimpleVideoActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public void com_ss_android_ugc_tc_video_SimpleVideoActivity__onCreate$___twin___(Bundle bundle) {
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d35d5);
        trySetStatusBar(this, getWindow(), true);
        C20282814Hv c20282814Hv = new C20282814Hv();
        Bundle bundle2 = new Bundle();
        bundle2.putAll(getIntent().getExtras());
        c20282814Hv.setArguments(bundle2);
        C714650Rts listener = this.mobListener;
        Intrinsics.checkNotNullParameter(listener, "listener");
        c20282814Hv.h = listener;
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.add(R.id.hkp, c20282814Hv);
        fragmentTransactionBeginTransaction.commitNow();
    }

    public static void com_ss_android_ugc_tc_video_SimpleVideoActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(SimpleVideoActivity simpleVideoActivity, Bundle bundle) {
        String name = simpleVideoActivity.getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(simpleVideoActivity.getSupportFragmentManager());
        }
        simpleVideoActivity.com_ss_android_ugc_tc_video_SimpleVideoActivity__onCreate$___twin___(bundle);
    }

    public static boolean com_ss_android_ugc_tc_video_SimpleVideoActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(SimpleVideoActivity simpleVideoActivity, int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), simpleVideoActivity.getClass().getName(), null);
        }
        return simpleVideoActivity.com_ss_android_ugc_tc_video_SimpleVideoActivity__onKeyDown$___twin___(i, keyEvent);
    }

    private final void trySetStatusBar(Activity activity, Window window, boolean z) {
        if (activity != null && window != null) {
            try {
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "getDecorView(...)");
                int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
                if (!z) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility & (-8193));
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility | 8192);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 67108864);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.tc.vi.sim37", "trsestabar", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
