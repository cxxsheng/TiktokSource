package com.bytedance.pangle.wrapper;

import X.C1261510ip8;
import X.C1261570ipE;
import android.app.Activity;
import android.content.ContextWrapper;
import android.view.KeyEvent;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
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
import java.lang.reflect.Field;

/* loaded from: classes3.dex */
public class PluginFragmentActivityWrapper extends GenerateFragmentActivityWrapper {
    public boolean hasInit = true;

    public boolean com_bytedance_pangle_wrapper_PluginFragmentActivityWrapper__onKeyDown$___twin___(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void com_bytedance_pangle_wrapper_PluginFragmentActivityWrapper__onResume$___twin___() {
        super.onResume();
    }

    public void com_bytedance_pangle_wrapper_PluginFragmentActivityWrapper__onStart$___twin___() {
        super.onStart();
    }

    public void com_bytedance_pangle_wrapper_PluginFragmentActivityWrapper__onStop$___twin___() {
        super.onStop();
    }

    @Override // com.bytedance.pangle.wrapper.GenerateFragmentActivityWrapper, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return com_bytedance_pangle_wrapper_PluginFragmentActivityWrapper_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(this, i, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        com_bytedance_pangle_wrapper_PluginFragmentActivityWrapper_com_ss_android_ugc_aweme_lancet_BstHook_onResume(this);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        com_bytedance_pangle_wrapper_PluginFragmentActivityWrapper_com_ss_android_ugc_aweme_lancet_BstHook_onStart(this);
    }

    @Override // com.bytedance.pangle.wrapper.GenerateFragmentActivityWrapper, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        com_bytedance_pangle_wrapper_PluginFragmentActivityWrapper_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    public Activity getOriginActivity() {
        return this.mOriginActivity;
    }

    @Override // com.bytedance.pangle.wrapper.GenerateFragmentActivityWrapper, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        if (!this.hasInit) {
            try {
                LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(this);
                try {
                    Field declaredField = LifecycleRegistry.class.getDeclaredField("mEnforceMainThread");
                    declaredField.setAccessible(true);
                    declaredField.set(lifecycleRegistry, Boolean.FALSE);
                } catch (Throwable unused) {
                }
                return lifecycleRegistry;
            } catch (Throwable unused2) {
            }
        }
        return super.getLifecycle();
    }

    public static void com_bytedance_pangle_wrapper_PluginFragmentActivityWrapper_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(PluginFragmentActivityWrapper pluginFragmentActivityWrapper) {
        com_bytedance_pangle_wrapper_PluginFragmentActivityWrapper_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(pluginFragmentActivityWrapper);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(pluginFragmentActivityWrapper.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pan24.wr.PluginFragmentActivityWrapper", "com_bytedance_pangle_wrapper_PluginFragmentActivityWrapper_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void com_bytedance_pangle_wrapper_PluginFragmentActivityWrapper_com_ss_android_ugc_aweme_lancet_BstHook_onResume(PluginFragmentActivityWrapper pluginFragmentActivityWrapper) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(pluginFragmentActivityWrapper);
        pluginFragmentActivityWrapper.com_bytedance_pangle_wrapper_PluginFragmentActivityWrapper__onResume$___twin___();
    }

    public static void com_bytedance_pangle_wrapper_PluginFragmentActivityWrapper_com_ss_android_ugc_aweme_lancet_BstHook_onStart(PluginFragmentActivityWrapper pluginFragmentActivityWrapper) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(pluginFragmentActivityWrapper);
        pluginFragmentActivityWrapper.com_bytedance_pangle_wrapper_PluginFragmentActivityWrapper__onStart$___twin___();
    }

    public static void com_bytedance_pangle_wrapper_PluginFragmentActivityWrapper_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(PluginFragmentActivityWrapper pluginFragmentActivityWrapper) {
        pluginFragmentActivityWrapper.com_bytedance_pangle_wrapper_PluginFragmentActivityWrapper__onStop$___twin___();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(pluginFragmentActivityWrapper.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pan24.wr.PluginFragmentActivityWrapper", "com_bytedance_pangle_wrapper_PluginFragmentActivityWrapper_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public PluginFragmentActivityWrapper(Activity activity, PluginContext pluginContext) throws NoSuchFieldException, SecurityException, IllegalArgumentException {
        FragmentActivity fragmentActivity = (FragmentActivity) activity;
        this.mOriginActivity = fragmentActivity;
        this.pluginContext = pluginContext;
        if (!fragmentActivity.isDestroyed()) {
            Zeus.getAppApplication().registerActivityLifecycleCallbacks(new b() { // from class: com.bytedance.pangle.wrapper.PluginFragmentActivityWrapper.1
                @Override // com.bytedance.pangle.b, android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityDestroyed(Activity activity2) {
                    super.onActivityDestroyed(activity2);
                    if (activity2 == PluginFragmentActivityWrapper.this.mOriginActivity) {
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

    public static boolean com_bytedance_pangle_wrapper_PluginFragmentActivityWrapper_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(PluginFragmentActivityWrapper pluginFragmentActivityWrapper, int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), pluginFragmentActivityWrapper.getClass().getName(), null);
        }
        return pluginFragmentActivityWrapper.com_bytedance_pangle_wrapper_PluginFragmentActivityWrapper__onKeyDown$___twin___(i, keyEvent);
    }
}
