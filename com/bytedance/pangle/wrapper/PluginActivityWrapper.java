package com.bytedance.pangle.wrapper;

import X.C1261510ip8;
import X.C1261570ipE;
import android.app.Activity;
import android.content.ContextWrapper;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.pangle.PluginContext;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.b;
import com.bytedance.pangle.util.FieldUtils;
import com.bytedance.pangle.util.i;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;

/* loaded from: classes3.dex */
public class PluginActivityWrapper extends GenerateActivityWrapper {
    public boolean com_bytedance_pangle_wrapper_PluginActivityWrapper__onKeyDown$___twin___(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void com_bytedance_pangle_wrapper_PluginActivityWrapper__onResume$___twin___() {
        super.onResume();
    }

    public void com_bytedance_pangle_wrapper_PluginActivityWrapper__onStart$___twin___() {
        super.onStart();
    }

    public void com_bytedance_pangle_wrapper_PluginActivityWrapper__onStop$___twin___() {
        super.onStop();
    }

    @Override // com.bytedance.pangle.wrapper.GenerateActivityWrapper, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return com_bytedance_pangle_wrapper_PluginActivityWrapper_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(this, i, keyEvent);
    }

    @Override // android.app.Activity
    public void onResume() {
        com_bytedance_pangle_wrapper_PluginActivityWrapper_com_ss_android_ugc_aweme_lancet_BstHook_onResume(this);
    }

    @Override // android.app.Activity
    public void onStart() {
        com_bytedance_pangle_wrapper_PluginActivityWrapper_com_ss_android_ugc_aweme_lancet_BstHook_onStart(this);
    }

    @Override // com.bytedance.pangle.wrapper.GenerateActivityWrapper, android.app.Activity
    public void onStop() {
        com_bytedance_pangle_wrapper_PluginActivityWrapper_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    public static void com_bytedance_pangle_wrapper_PluginActivityWrapper_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(PluginActivityWrapper pluginActivityWrapper) {
        com_bytedance_pangle_wrapper_PluginActivityWrapper_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(pluginActivityWrapper);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(pluginActivityWrapper.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pan24.wr.PluginActivityWrapper", "com_bytedance_pangle_wrapper_PluginActivityWrapper_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void com_bytedance_pangle_wrapper_PluginActivityWrapper_com_ss_android_ugc_aweme_lancet_BstHook_onResume(PluginActivityWrapper pluginActivityWrapper) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(pluginActivityWrapper);
        pluginActivityWrapper.com_bytedance_pangle_wrapper_PluginActivityWrapper__onResume$___twin___();
    }

    public static void com_bytedance_pangle_wrapper_PluginActivityWrapper_com_ss_android_ugc_aweme_lancet_BstHook_onStart(PluginActivityWrapper pluginActivityWrapper) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(pluginActivityWrapper);
        pluginActivityWrapper.com_bytedance_pangle_wrapper_PluginActivityWrapper__onStart$___twin___();
    }

    public static void com_bytedance_pangle_wrapper_PluginActivityWrapper_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(PluginActivityWrapper pluginActivityWrapper) {
        pluginActivityWrapper.com_bytedance_pangle_wrapper_PluginActivityWrapper__onStop$___twin___();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(pluginActivityWrapper.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pan24.wr.PluginActivityWrapper", "com_bytedance_pangle_wrapper_PluginActivityWrapper_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public PluginActivityWrapper(Activity activity, PluginContext pluginContext) throws NoSuchFieldException, SecurityException, IllegalArgumentException {
        this.mOriginActivity = activity;
        this.pluginContext = pluginContext;
        if (!activity.isDestroyed()) {
            Zeus.getAppApplication().registerActivityLifecycleCallbacks(new b() { // from class: com.bytedance.pangle.wrapper.PluginActivityWrapper.1
                @Override // com.bytedance.pangle.b, android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityDestroyed(Activity activity2) {
                    super.onActivityDestroyed(activity2);
                    if (activity2 == PluginActivityWrapper.this.mOriginActivity) {
                        Zeus.getAppApplication().unregisterActivityLifecycleCallbacks(this);
                    }
                }
            });
        }
        try {
            FieldUtils.writeField(this, "mBase", pluginContext);
            if (!i.a()) {
                FieldUtils.writeField(FieldUtils.getField(ContextWrapper.class, "mBase"), this, pluginContext);
            }
        } catch (IllegalAccessException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        try {
            FieldUtils.writeField(this, "mApplication", activity.getApplication());
        } catch (IllegalAccessException e2) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        com.bytedance.pangle.util.a.a(this, activity);
    }

    public static boolean com_bytedance_pangle_wrapper_PluginActivityWrapper_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(PluginActivityWrapper pluginActivityWrapper, int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), pluginActivityWrapper.getClass().getName(), null);
        }
        return pluginActivityWrapper.com_bytedance_pangle_wrapper_PluginActivityWrapper__onKeyDown$___twin___(i, keyEvent);
    }
}
