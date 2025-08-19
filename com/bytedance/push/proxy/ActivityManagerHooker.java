package com.bytedance.push.proxy;

import X.AbstractC447590Ha6;
import X.C0HZA;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.reflect.Field;

/* loaded from: classes3.dex */
public class ActivityManagerHooker extends AbstractC447590Ha6 {
    public static volatile ActivityManagerHooker activityTaskManagerHandler;

    @Override // X.AbstractC447590Ha6
    public String getLogTag() {
        return "ActivityManagerHooker";
    }

    public static ActivityManagerHooker getInstance() {
        if (activityTaskManagerHandler == null) {
            synchronized (ActivityManagerHooker.class) {
                if (activityTaskManagerHandler == null) {
                    activityTaskManagerHandler = new ActivityManagerHooker();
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
            Field declaredField = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityManager").getDeclaredField("IActivityManagerSingleton");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(null);
            Field declaredField2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.util.Singleton").getDeclaredField("mInstance");
            declaredField2.setAccessible(true);
            Object obj2 = declaredField2.get(obj);
            if (obj2 == null) {
                C0HZA.LJIIIZ(this.TAG, "hook field because rawIActivityManager is null");
                return false;
            }
            if (obj2 instanceof ActivityManagerHooker) {
                C0HZA.LJIIIZ(this.TAG, "not duplicate hook field because rawIActivityManager is ActivityTaskManagerHooker");
                return true;
            }
            this.mBase = obj2;
            declaredField2.set(obj, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(ThreadMethodProxy.currentThread().getContextClassLoader(), new Class[]{GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.IActivityManager")}, this));
            C0HZA.LIZIZ(this.TAG, "success hook IActivityManager");
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.pro15.ActivityManagerHooker", "doHook", "java/lang/Throwable", ProfileManager.VERSION);
            C0HZA.LJFF(this.TAG, "error when hook IActivityManager ", th);
            return false;
        }
    }
}
