package com.bytedance.push.proxy;

import X.AbstractC447590Ha6;
import X.C0HZA;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* loaded from: classes3.dex */
public class ActivityTaskManagerHooker extends AbstractC447590Ha6 {
    public static volatile ActivityTaskManagerHooker activityTaskManagerHandler;

    @Override // X.AbstractC447590Ha6
    public String getLogTag() {
        return "ActivityTaskManagerHooker";
    }

    public static ActivityTaskManagerHooker getInstance() {
        if (activityTaskManagerHandler == null) {
            synchronized (ActivityTaskManagerHooker.class) {
                if (activityTaskManagerHandler == null) {
                    activityTaskManagerHandler = new ActivityTaskManagerHooker();
                }
            }
        }
        return activityTaskManagerHandler;
    }

    @Override // X.AbstractC447590Ha6
    public synchronized boolean doHook() {
        try {
            if (this.hookSuccess) {
                return true;
            }
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityTaskManager");
            Field declaredField = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("IActivityTaskManagerSingleton");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(null);
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.util.Singleton");
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("getService", new Class[0]), null, new Object[0]);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pus.pro15.ActivityTaskManagerHooker", "doHook", "java/lang/Throwable", ProfileManager.VERSION);
                String str = this.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("error when invoke ActivityTaskManager#getService:");
                sb.append(th.getLocalizedMessage());
                sb.append(" use IActivityTaskManagerSingleton.get backup");
                C0HZA.LJ(str, StringBuilderCache.release(sb));
                Method declaredMethod = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2.getDeclaredMethod(FetchV3Method.METHOD_GET, new Class[0]);
                declaredMethod.setAccessible(true);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, obj, new Object[0]);
            }
            Field declaredField2 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2.getDeclaredField("mInstance");
            declaredField2.setAccessible(true);
            Object obj2 = declaredField2.get(obj);
            if (obj2 == null) {
                C0HZA.LJIIIZ(this.TAG, "hook field because rawIActivityManager is null");
                return false;
            }
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName3 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.IActivityTaskManager");
            if (obj2 instanceof ActivityTaskManagerHooker) {
                C0HZA.LJIIIZ(this.TAG, "not duplicate hook field because rawIActivityManager is ActivityTaskManagerHooker");
                return true;
            }
            this.mBase = obj2;
            declaredField2.set(obj, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(ThreadMethodProxy.currentThread().getContextClassLoader(), new Class[]{clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName3}, this));
            C0HZA.LIZIZ(this.TAG, "success hook ActivityTaskManager");
            return true;
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.pus.pro15.ActivityTaskManagerHooker", "doHook", "java/lang/Throwable", ProfileManager.VERSION);
            C0HZA.LJFF(this.TAG, "error when hook IActivityTaskManager ", th2);
            return false;
        }
    }
}
