package com.ss.android.ugc.aweme.lancet.activities;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public final class ActivitiesArrayMap {
    public static final ActivitiesArrayMap INSTANCE = new ActivitiesArrayMap();
    public volatile boolean disable;
    public volatile boolean isInit;
    public Object mActivities;
    public Object mResourcesManager;
    public Object mServices;

    public static ActivitiesArrayMap getInstance() {
        return INSTANCE;
    }

    public Object getActivities() {
        return this.mActivities;
    }

    public Object getResourcesManager() {
        return this.mResourcesManager;
    }

    public Object getServices() {
        return this.mServices;
    }

    private boolean isOpen() {
        return ActivitiesArrayMapHookSettings.INSTANCE.isOpen();
    }

    public void report() {
        if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()).getId() != ThreadMethodProxy.currentThread().getId()) {
            Ensure.ensureNotReachHereWithLogType("LOG_TYPE_ARRAY_MAP_TEST", new RuntimeException("ARRAY_MAP_TEST_EXCEPTION"), String.format("currentThread: %s", ThreadMethodProxy.currentThread().getName()));
        }
    }

    public synchronized void init() {
        if (!this.isInit && !this.disable) {
            boolean z = true;
            try {
                this.mResourcesManager = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ResourcesManager").getMethod("getInstance", new Class[0]), null, new Object[0]);
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread");
                Method declaredMethod = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("currentActivityThread", new Class[0]);
                declaredMethod.setAccessible(true);
                Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, new Object[0]);
                Field declaredField = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("mActivities");
                declaredField.setAccessible(true);
                this.mActivities = declaredField.get(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke);
                Field declaredField2 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("mServices");
                declaredField2.setAccessible(true);
                this.mServices = declaredField2.get(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.act18.act41", "in", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                Ensure.ensureNotReachHereWithLogType("LOG_TYPE_ARRAY_MAP_TEST", e, String.format("currentThread: %s", ThreadMethodProxy.currentThread().getName()));
            }
            this.isInit = true;
            if (this.mServices != null && this.mActivities != null && this.mResourcesManager != null) {
                z = false;
            }
            this.disable = z;
            if (this.disable) {
                Ensure.ensureNotReachHereWithLogType("LOG_TYPE_ARRAY_MAP_TEST", new RuntimeException("ARRAY_MAP_TEST_EXCEPTION"), "disable is true");
            }
        }
    }

    public boolean isTargetArrayMap(Object obj) {
        if (this.disable || !isOpen()) {
            return false;
        }
        if (!this.isInit) {
            init();
            if (this.disable) {
                return false;
            }
        }
        Object activities = getInstance().getActivities();
        Object services = getInstance().getServices();
        if (obj != activities && obj != services) {
            return false;
        }
        report();
        return true;
    }
}
