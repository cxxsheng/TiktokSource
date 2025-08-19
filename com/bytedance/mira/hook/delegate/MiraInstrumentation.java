package com.bytedance.mira.hook.delegate;

import X.AbstractBinderC457460Hq1;
import X.ActivityC457990Hqs;
import X.BinderC457500Hq5;
import X.C02TI;
import X.C02TL;
import X.C0VUF;
import X.C2370751HkU;
import X.C2370781HkX;
import X.C440040H7f;
import X.C457450Hq0;
import X.C457530Hq8;
import X.C457700HqP;
import X.C457750HqU;
import X.C457800HqZ;
import X.C457880Hqh;
import X.C457930Hqm;
import X.C457940Hqn;
import X.C457960Hqp;
import X.C458000Hqt;
import X.C458010Hqu;
import X.C458330HrQ;
import X.C458540Hrl;
import X.C458800HsB;
import X.C459890Htw;
import X.InterfaceC457710HqQ;
import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.app.Instrumentation;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.PersistableBundle;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import android.view.ViewRootImpl;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.Mira;
import com.bytedance.mira.compat.o.ActivityConfigCallbackProxy;
import com.bytedance.mira.core.MiraResourcesManager;
import com.bytedance.mira.core.PluginClassLoader;
import com.bytedance.mira.log.MiraLogger;
import com.bytedance.mira.plugin.Plugin;
import com.bytedance.mira.plugin.PluginLoader;
import com.bytedance.mira.stub.MiraDefaultActivity;
import com.bytedance.squirtle.security.inlet.entry.InstrumentationEntry;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.intent.RebuildLaunchActivity;
import com.ss.android.ugc.aweme.lancet.ActivityIntentLancet;
import com.ss.android.ugc.aweme.main.MainPageServiceImpl;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.splash.MainRedirectUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.UndeclaredThrowableException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public class MiraInstrumentation extends Instrumentation implements InterfaceC457710HqQ {
    public BinderC457500Hq5 mAppThread = new AbstractBinderC457460Hq1() { // from class: X.0Hq5
    };
    public Instrumentation mOrigin;

    private Intent wrapIntent(Object obj, Intent intent, int i) {
        return com_bytedance_mira_hook_delegate_MiraInstrumentation_com_ss_android_ugc_aweme_lancet_ActivityIntentLancet_wrapIntent(this, obj, intent, i);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnCreate(Activity activity, Bundle bundle) throws Throwable {
        com_bytedance_mira_hook_delegate_MiraInstrumentation_com_ss_android_ugc_aweme_lancet_ActivityIntentLancet_callActivityOnCreate(this, activity, bundle);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnDestroy(Activity activity) {
        com_bytedance_mira_hook_delegate_MiraInstrumentation_com_ss_android_ugc_aweme_lancet_ActivityIntentLancet_callActivityOnDestroy(this, activity);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnNewIntent(Activity activity, Intent intent) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        InstrumentationEntry.callActivityOnNewIntent(activity, intent);
        com_bytedance_mira_hook_delegate_MiraInstrumentation_com_ss_android_ugc_aweme_lancet_ActivityIntentLancet_callActivityOnNewIntent(this, activity, intent);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnResume(Activity activity) {
        com_bytedance_mira_hook_delegate_MiraInstrumentation_com_ss_android_ugc_aweme_lancet_ActivityIntentLancet_callActivityOnResume(this, activity);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnSaveInstanceState(Activity activity, Bundle bundle) throws NoSuchFieldException, SecurityException {
        com_bytedance_mira_hook_delegate_MiraInstrumentation_com_ss_android_ugc_aweme_lancet_ActivityIntentLancet_callActivityOnSaveInstanceState(this, activity, bundle);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnSaveInstanceState(Activity activity, Bundle bundle, PersistableBundle persistableBundle) throws NoSuchFieldException, SecurityException {
        com_bytedance_mira_hook_delegate_MiraInstrumentation_com_ss_android_ugc_aweme_lancet_ActivityIntentLancet_callActivityOnSaveInstanceState(this, activity, bundle, persistableBundle);
    }

    @Override // android.app.Instrumentation
    public Activity newActivity(ClassLoader classLoader, String str, Intent intent) {
        return com_bytedance_mira_hook_delegate_MiraInstrumentation_com_ss_android_ugc_aweme_splash_hook_LaunchActivityRedirectLancet_newActivity(this, classLoader, str, intent);
    }

    private void ensureMiraHandlerCallbackInstalled() {
        try {
            if (!(((Handler.Callback) C02TL.LIZIZ((Handler) C02TL.LIZIZ(C457750HqU.LIZIZ(), "mH"), "mCallback")) instanceof MiraHandlerCallback)) {
                new MiraHandlerCallback().onHookInstall();
            }
        } catch (Throwable unused) {
        }
    }

    @Override // X.InterfaceC457710HqQ
    public void onHookInstall() {
        try {
            Object objLIZIZ = C457750HqU.LIZIZ();
            Instrumentation instrumentation = (Instrumentation) C02TL.LIZIZ(objLIZIZ, "mInstrumentation");
            if (!(instrumentation instanceof MiraInstrumentation)) {
                this.mOrigin = instrumentation;
                C02TL.LJ(objLIZIZ, "mInstrumentation", this);
                MiraLogger.LJ("mira/init", "MiraInstrumentation.hook");
            }
        } catch (Exception e) {
            MiraLogger.LIZIZ("mira/init", "MiraInstrumentation hook failed.", e);
        }
    }

    private void removeConfigChangeCallback(Activity activity) {
        FragmentManager fragmentManager;
        Fragment fragmentFindFragmentByTag;
        if (activity != null && (fragmentManager = activity.getFragmentManager()) != null && (fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("mira_fragment_config_change_tag")) != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    private void addConfigChangeCallback(Activity activity) {
        FragmentManager fragmentManager;
        if (activity != null && (fragmentManager = activity.getFragmentManager()) != null && fragmentManager.findFragmentByTag("mira_fragment_config_change_tag") == null) {
            Fragment fragment = new Fragment() { // from class: X.0Hql
                @Override // android.app.Fragment
                public final void onCreate(Bundle bundle) {
                    boolean zPush = SceneContextTracker.push(this, "onCreate", "fragment");
                    super.onCreate(bundle);
                    SceneContextTracker.pop(zPush);
                }

                /* JADX WARN: Removed duplicated region for block: B:13:0x008b  */
                @Override // android.app.Fragment, android.content.ComponentCallbacks
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onConfigurationChanged(android.content.res.Configuration r7) {
                    /*
                        r6 = this;
                        java.lang.String r1 = "onConfigurationChanged"
                        java.lang.String r0 = "fragment"
                        boolean r5 = com.bytedance.timon.scenecontext.SceneContextTracker.push(r6, r1, r0)
                        super.onConfigurationChanged(r7)
                        android.app.Activity r0 = r6.getActivity()
                        if (r0 == 0) goto L8b
                        java.lang.String r1 = r0.toString()
                        java.util.Map<java.lang.String, android.content.res.Resources> r0 = X.C457940Hqn.LIZ
                        java.util.HashMap r0 = (java.util.HashMap) r0
                        java.lang.Object r0 = r0.get(r1)
                        android.content.res.Resources r0 = (android.content.res.Resources) r0
                        if (r0 == 0) goto L8b
                        android.util.DisplayMetrics r3 = r0.getDisplayMetrics()
                    L25:
                        com.bytedance.mira.core.MiraResourcesManager r0 = com.bytedance.mira.core.MiraResourcesManager.LJ()
                        r0.getClass()
                        android.content.res.Resources r0 = com.bytedance.mira.core.MiraResourcesManager.LIZJ()
                        android.util.DisplayMetrics r4 = r0.getDisplayMetrics()
                        if (r3 == 0) goto L89
                        r1 = r3
                    L37:
                        com.bytedance.mira.core.MiraResourcesManager r0 = com.bytedance.mira.core.MiraResourcesManager.LJ()
                        r0.LJIJ(r7, r1)
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "Act:"
                        r1.append(r0)
                        android.app.Activity r0 = r6.getActivity()
                        r1.append(r0)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        java.lang.String r2 = "mira/activity"
                        com.bytedance.mira.log.MiraLogger.LIZJ(r2, r0)
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "ListenerConfigChangeFragment--> "
                        r1.append(r0)
                        r1.append(r7)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        com.bytedance.mira.log.MiraLogger.LIZJ(r2, r0)
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "ListenerConfigChangeFragment--> appMetrics="
                        r1.append(r0)
                        r1.append(r4)
                        java.lang.String r0 = "; actMetrics="
                        r1.append(r0)
                        r1.append(r3)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        com.bytedance.mira.log.MiraLogger.LIZJ(r2, r0)
                        com.bytedance.timon.scenecontext.SceneContextTracker.pop(r5)
                        return
                    L89:
                        r1 = r4
                        goto L37
                    L8b:
                        r3 = 0
                        goto L25
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.FragmentC457920Hql.onConfigurationChanged(android.content.res.Configuration):void");
                }
            };
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$FragmentLancet_add(fragmentTransactionBeginTransaction, 0, fragment, "mira_fragment_config_change_tag");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    private void ensureSavedInstanceStateLegal(Bundle bundle) {
        if (bundle != null) {
            ClassLoader classLoader = Mira.LIZ.getClassLoader();
            if (classLoader != bundle.getClassLoader()) {
                bundle.setClassLoader(classLoader);
            }
            Bundle bundle2 = bundle.getBundle("android:viewHierarchyState");
            if (bundle2 != null && classLoader != bundle2.getClassLoader()) {
                bundle2.setClassLoader(classLoader);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MiraInstrumentation ensureSavedInstanceStateLegal savedInstanceState = ");
            sb.append(bundle);
            MiraLogger.LIZJ("mira/activity", StringBuilderCache.release(sb));
        }
    }

    private String getPluginPackageName(Intent intent) {
        String stringExtra = intent.getStringExtra("plugin_package_name");
        if (!TextUtils.isEmpty(stringExtra)) {
            return stringExtra;
        }
        if (intent.getComponent() != null) {
            return intent.getComponent().getPackageName();
        }
        return intent.getPackage();
    }

    private boolean shareResources(String str) {
        C458800HsB c458800HsB = C457700HqP.LIZ().LIZLLL;
        if (c458800HsB != null && !c458800HsB.LIZJ) {
            return false;
        }
        if (Mira.LIZ.getPackageName().equals(str)) {
            return true;
        }
        return C457880Hqh.LJIILIIL(str);
    }

    private void updateContentResolverPkgName(Context context) throws NoSuchFieldException, SecurityException, IllegalArgumentException {
        String packageName = Mira.LIZ.getPackageName();
        if (context != null && !TextUtils.equals(context.getPackageName(), packageName)) {
            try {
                C02TL.LJ(C02TL.LIZIZ(context, "mContentResolver"), "mPackageName", packageName);
                MiraLogger.LJ("mira", "MiraInstrumentation updateContentResolverPkgName");
            } catch (IllegalAccessException e) {
                MiraLogger.LIZIZ("mira", "MiraInstrumentation updateContentResolverPkgName failed.", e);
            }
        }
    }

    private void updateContextImplOpPackageName(Context context) throws NoSuchFieldException, SecurityException, IllegalArgumentException {
        String packageName = Mira.LIZ.getPackageName();
        if (context != null && !TextUtils.equals(context.getPackageName(), packageName)) {
            try {
                C02TL.LJ(context, "mOpPackageName", packageName);
                MiraLogger.LJ("mira", "MiraInstrumentation updateContextImplOpPackageName");
            } catch (IllegalAccessException e) {
                MiraLogger.LIZIZ("mira", "MiraInstrumentation updateContextImplOpPackageName failed.", e);
            }
        }
    }

    @Override // android.app.Instrumentation
    public void callActivityOnPause(Activity activity) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiraInstrumentation callActivityOnPause, ");
        sb.append(activity);
        MiraLogger.LIZJ("mira/activity", StringBuilderCache.release(sb));
        Instrumentation instrumentation = this.mOrigin;
        if (instrumentation != null) {
            instrumentation.callActivityOnPause(activity);
        } else {
            super.callActivityOnPause(activity);
        }
    }

    @Override // android.app.Instrumentation
    public void callActivityOnRestart(Activity activity) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiraInstrumentation callActivityOnRestart, ");
        sb.append(activity);
        MiraLogger.LIZJ("mira/activity", StringBuilderCache.release(sb));
        Instrumentation instrumentation = this.mOrigin;
        if (instrumentation != null) {
            instrumentation.callActivityOnRestart(activity);
        } else {
            super.callActivityOnRestart(activity);
        }
    }

    @Override // android.app.Instrumentation
    public void callActivityOnStart(Activity activity) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiraInstrumentation callActivityOnStart, ");
        sb.append(activity);
        MiraLogger.LIZJ("mira/activity", StringBuilderCache.release(sb));
        Instrumentation instrumentation = this.mOrigin;
        if (instrumentation != null) {
            instrumentation.callActivityOnStart(activity);
        } else {
            super.callActivityOnStart(activity);
        }
    }

    @Override // android.app.Instrumentation
    public void callActivityOnStop(Activity activity) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiraInstrumentation callActivityOnStop, ");
        sb.append(activity);
        MiraLogger.LIZJ("mira/activity", StringBuilderCache.release(sb));
        Instrumentation instrumentation = this.mOrigin;
        if (instrumentation != null) {
            instrumentation.callActivityOnStop(activity);
        } else {
            super.callActivityOnStop(activity);
        }
    }

    @Override // android.app.Instrumentation
    public void callActivityOnUserLeaving(Activity activity) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiraInstrumentation callActivityOnUserLeaving, ");
        sb.append(activity);
        MiraLogger.LIZJ("mira/activity", StringBuilderCache.release(sb));
        Instrumentation instrumentation = this.mOrigin;
        if (instrumentation != null) {
            instrumentation.callActivityOnUserLeaving(activity);
        } else {
            super.callActivityOnUserLeaving(activity);
        }
    }

    public void com_bytedance_mira_hook_delegate_MiraInstrumentation__callActivityOnResume$___twin___(Activity activity) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiraInstrumentation callActivityOnResume, ");
        sb.append(activity);
        MiraLogger.LIZJ("mira/activity", StringBuilderCache.release(sb));
        Instrumentation instrumentation = this.mOrigin;
        if (instrumentation != null) {
            instrumentation.callActivityOnResume(activity);
        } else {
            super.callActivityOnResume(activity);
        }
    }

    private void createProcessRecord(Activity activity) {
        int i;
        Intent intent = activity.getIntent();
        if (intent != null && !C457530Hq8.LIZ(intent)) {
            ActivityInfo activityInfo = null;
            try {
                ActivityInfo activityInfo2 = (ActivityInfo) intent.getParcelableExtra("target_activityinfo");
                try {
                    activityInfo = (ActivityInfo) intent.getParcelableExtra("stub_activityinfo");
                } catch (Throwable unused) {
                }
                if (activityInfo2 != null && activityInfo != null) {
                    if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(activity) == -1 && (i = activityInfo2.screenOrientation) != -1) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(activity, i);
                    }
                    MiraLogger.LIZJ("mira/activity", "MiraInstrumentation createProcessRecord, " + activity);
                    try {
                        C457450Hq0.LIZIZ().LJJII(activityInfo, activityInfo2);
                    } catch (Exception e) {
                        MiraLogger.LIZIZ("mira/pam", "PluginActivityManager activityCreated failed.", e);
                    }
                }
            } catch (Throwable unused2) {
            }
        }
    }

    private void updateActivityApplication(Activity activity) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (!TextUtils.equals(activity.getPackageName(), Mira.LIZ.getPackageName())) {
            C458000Hqt.LIZ(activity.getBaseContext());
            return;
        }
        Application application = activity.getApplication();
        Context context = Mira.LIZ;
        if (application == context) {
            return;
        }
        try {
            C02TL.LJ(activity, "mApplication", context);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MiraInstrumentation updateActivityApplication, ");
            sb.append(activity);
            MiraLogger.LIZJ("mira/activity", StringBuilderCache.release(sb));
        } catch (Exception unused) {
            MiraLogger.LJ("mira/activity", "MiraInstrumentation updateActivityApplication, write mApplication failed then retry.");
            Field fieldLIZ = C02TL.LIZ(Activity.class, "mApplication");
            if (fieldLIZ != null) {
                try {
                    fieldLIZ.set(activity, Mira.LIZ);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("MiraInstrumentation updateActivityApplication = hostApplication");
                    sb2.append(activity);
                    MiraLogger.LJ("mira/activity", StringBuilderCache.release(sb2));
                    return;
                } catch (IllegalAccessException e) {
                    throw new RuntimeException(e);
                }
            }
            MiraLogger.LJ("mira/activity", "MiraInstrumentation updateActivityApplication, retry get Activity.mApplication failed");
        }
    }

    private void updateActivityPM(Activity activity) {
        try {
            Object objLIZIZ = C02TL.LIZIZ(C457750HqU.LIZIZ(), "sPackageManager");
            activity.getPackageManager();
            activity.getApplication().getPackageManager();
            activity.getBaseContext().getPackageManager();
            C02TL.LJ(activity.getPackageManager(), "mPM", objLIZIZ);
            C02TL.LJ(activity.getApplication().getPackageManager(), "mPM", objLIZIZ);
            C02TL.LJ(activity.getBaseContext().getPackageManager(), "mPM", objLIZIZ);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MiraInstrumentation updateActivityPM, ");
            sb.append(objLIZIZ);
            sb.append(", ");
            sb.append(activity);
            MiraLogger.LJ("mira/activity", StringBuilderCache.release(sb));
        } catch (Exception e) {
            MiraLogger.LIZIZ("mira/activity", "MiraInstrumentation updateActivityPM failed.", e);
        }
    }

    private void updateActivityWindowConfigCallback(Activity activity) {
        Set<String> set;
        if (!C457930Hqm.LIZIZ()) {
            return;
        }
        C458800HsB c458800HsB = C457700HqP.LIZ().LIZLLL;
        if (c458800HsB != null && (set = c458800HsB.LJIL) != null && set.contains(activity.getClass().getName())) {
            try {
                Window window = activity.getWindow();
                C02TL.LJ(window, "mActivityConfigCallback", new ActivityConfigCallbackProxy((ViewRootImpl.ActivityConfigCallback) C02TL.LIZIZ(window, "mActivityConfigCallback")));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MiraInstrumentation updateActivityWindowConfigCallback success, ");
                sb.append(activity);
                MiraLogger.LIZJ("mira/activity", StringBuilderCache.release(sb));
                return;
            } catch (Throwable th) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("MiraInstrumentation updateActivityWindowConfigCallback fail, ");
                sb2.append(activity);
                sb2.append(" err:");
                sb2.append(th.getMessage());
                MiraLogger.LIZJ("mira/activity", StringBuilderCache.release(sb2));
                return;
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("MiraInstrumentation updateActivityWindowConfigCallback ignore, ");
        sb3.append(activity);
        MiraLogger.LIZJ("mira/activity", StringBuilderCache.release(sb3));
    }

    @Override // android.app.Instrumentation
    public void callApplicationOnCreate(Application application) throws NoSuchFieldException, SecurityException, IOException, IllegalArgumentException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiraInstrumentation callApplicationOnCreate, app = ");
        sb.append(application);
        MiraLogger.LIZJ("mira/load", StringBuilderCache.release(sb));
        try {
            C02TL.LJ(application.getPackageManager(), "mPM", C02TL.LIZIZ(C457750HqU.LIZIZ(), "sPackageManager"));
        } catch (Exception e) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("MiraInstrumentation callApplicationOnCreate hook pkgMgr failed. pkg = ");
            sb2.append(application.getPackageName());
            MiraLogger.LIZIZ("mira/load", StringBuilderCache.release(sb2), e);
        }
        updateContextImplOpPackageName(application.getBaseContext());
        updateContentResolverPkgName(application.getBaseContext());
        try {
            C457450Hq0.LIZIZ().LJJJLL(application.getApplicationInfo(), C440040H7f.LIZIZ(application), Process.myPid(), this.mAppThread);
        } catch (Exception e2) {
            MiraLogger.LIZIZ("mira/pam", "PluginActivityManager applicationCreated failed.", e2);
        }
        Instrumentation instrumentation = this.mOrigin;
        if (instrumentation != null) {
            instrumentation.callApplicationOnCreate(application);
        } else {
            super.callApplicationOnCreate(application);
        }
    }

    public void com_bytedance_mira_hook_delegate_MiraInstrumentation__callActivityOnDestroy$___twin___(Activity activity) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiraInstrumentation callActivityOnDestroy, ");
        sb.append(activity);
        MiraLogger.LIZJ("mira/activity", StringBuilderCache.release(sb));
        if (activity != null) {
            ((HashMap) C457940Hqn.LIZ).remove(activity.toString());
        }
        if (C457700HqP.LIZ().LIZLLL.LJIILIIL) {
            removeConfigChangeCallback(activity);
        }
        Intent intent = activity.getIntent();
        if (intent != null && !C457530Hq8.LIZ(intent)) {
            ActivityInfo activityInfo = null;
            try {
                ActivityInfo activityInfo2 = (ActivityInfo) intent.getParcelableExtra("target_activityinfo");
                try {
                    activityInfo = (ActivityInfo) intent.getParcelableExtra("stub_activityinfo");
                } catch (Throwable unused) {
                }
                if (activityInfo2 != null && activityInfo != null) {
                    try {
                        C457450Hq0.LIZIZ().LJJL(activityInfo, activityInfo2);
                    } catch (Exception e) {
                        MiraLogger.LIZIZ("mira/pam", "PluginActivityManager activityDestroy failed.", e);
                    }
                }
            } catch (Throwable unused2) {
            }
        }
        Instrumentation instrumentation = this.mOrigin;
        if (instrumentation != null) {
            instrumentation.callActivityOnDestroy(activity);
        } else {
            super.callActivityOnDestroy(activity);
        }
    }

    private void supplementActivityInfoNotFound(Activity activity) throws Throwable {
        try {
            activity.getPackageManager().getActivityInfo(activity.getComponentName(), 128);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MiraInstrumentation supplementActivityInfoNotFound, ");
            sb.append(activity);
            MiraLogger.LJ("mira/activity", StringBuilderCache.release(sb));
        } catch (PackageManager.NameNotFoundException unused) {
            MiraLogger.LJ("mira/activity", "MiraInstrumentation supplementActivityInfoNotFound failed, then preload");
            if (C440040H7f.LIZJ(Mira.LIZ)) {
                String className = activity.getComponentName().getClassName();
                PluginLoader pluginLoader = C458010Hqu.LIZIZ().LJFF;
                pluginLoader.getClass();
                Iterator it = ((ArrayList) C458010Hqu.LIZIZ().LJII()).iterator();
                while (it.hasNext()) {
                    Plugin plugin = (Plugin) it.next();
                    if (plugin != null && plugin.n != 8) {
                        String str = plugin.a;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(str);
                        sb2.append(".");
                        if (className.startsWith(StringBuilderCache.release(sb2))) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("PluginLoader loadPluginsByClassName, class = ");
                            sb3.append(className);
                            sb3.append(", pluginPkg + ");
                            sb3.append(plugin.a);
                            MiraLogger.LIZJ("mira/load", StringBuilderCache.release(sb3));
                            pluginLoader.LJ(str, null);
                        } else {
                            for (String str2 : plugin.i) {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append(str2);
                                sb4.append(".");
                                if (className.startsWith(StringBuilderCache.release(sb4))) {
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append("PluginLoader loadPluginsByClassName, class = ");
                                    sb5.append(className);
                                    sb5.append(", pluginExtraPackage + ");
                                    sb5.append(str2);
                                    MiraLogger.LIZJ("mira/load", StringBuilderCache.release(sb5));
                                    pluginLoader.LJ(str, null);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public static void com_bytedance_mira_hook_delegate_MiraInstrumentation_com_ss_android_ugc_aweme_lancet_ActivityIntentLancet_callActivityOnDestroy(MiraInstrumentation miraInstrumentation, Activity activity) {
        miraInstrumentation.com_bytedance_mira_hook_delegate_MiraInstrumentation__callActivityOnDestroy$___twin___(activity);
        C458330HrQ.LIZIZ(activity);
    }

    public static void com_bytedance_mira_hook_delegate_MiraInstrumentation_com_ss_android_ugc_aweme_lancet_ActivityIntentLancet_callActivityOnResume(MiraInstrumentation miraInstrumentation, Activity activity) {
        miraInstrumentation.com_bytedance_mira_hook_delegate_MiraInstrumentation__callActivityOnResume$___twin___(activity);
        C458330HrQ.LIZJ(activity);
    }

    private void handleException(Intent intent, Exception exc) throws Throwable {
        MiraLogger.LJ("mira/activity", "MiraInstrumentation execStartActivity handleException");
        if (exc instanceof InvocationTargetException) {
            Throwable targetException = ((InvocationTargetException) exc).getTargetException();
            if (targetException instanceof SecurityException) {
                throw targetException;
            }
        }
        if (!intent.getBooleanExtra("start_only_for_android", false)) {
            MiraLogger.LIZIZ("mira/activity", "MiraInstrumentation execStartActivity error.", exc);
            return;
        }
        throw new RuntimeException(exc);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnRestoreInstanceState(Activity activity, Bundle bundle) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiraInstrumentation callActivityOnRestoreInstanceState, ");
        sb.append(activity);
        MiraLogger.LIZJ("mira/activity", StringBuilderCache.release(sb));
        ensureSavedInstanceStateLegal(bundle);
        super.callActivityOnRestoreInstanceState(activity, bundle);
    }

    private ClassNotFoundException getActivityClassNotFoundException(ClassLoader classLoader, ClassNotFoundException classNotFoundException) {
        StringBuilder sb = new StringBuilder("\nclassLoader.parent = ");
        sb.append(classLoader.getParent());
        sb.append("\n");
        if ((classLoader.getParent() instanceof MiraClassLoader) || (classLoader instanceof DyMiraClassLoader)) {
            for (PluginClassLoader pluginClassLoader : PluginLoader.sCachedPluginClassLoader.values()) {
                sb.append("pluginClassLoader:");
                sb.append(pluginClassLoader);
                sb.append("\n");
            }
        }
        return new ClassNotFoundException(sb.toString(), classNotFoundException);
    }

    private void updatePluginActivityTheme(Activity activity, ApplicationInfo applicationInfo) {
        ActivityInfo activityInfoLIZLLL;
        String packageName = Mira.LIZ.getPackageName();
        if (applicationInfo != null && !TextUtils.equals(packageName, applicationInfo.packageName) && (activityInfoLIZLLL = C457880Hqh.LIZLLL(new ComponentName(activity.getPackageName(), activity.getClass().getName()), 1)) != null) {
            if (activityInfoLIZLLL.applicationInfo == null) {
                activityInfoLIZLLL.applicationInfo = applicationInfo;
            }
            activity.setTheme(activityInfoLIZLLL.getThemeResource());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MiraInstrumentation updatePluginActivityTheme, ");
            sb.append(activity);
            MiraLogger.LIZJ("mira/activity", StringBuilderCache.release(sb));
        }
    }

    @Override // android.app.Instrumentation
    public void callActivityOnPostCreate(Activity activity, Bundle bundle) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiraInstrumentation callActivityOnPostCreate, ");
        sb.append(activity);
        MiraLogger.LIZJ("mira/activity", StringBuilderCache.release(sb));
        try {
            super.callActivityOnPostCreate(activity, bundle);
        } catch (RuntimeException e) {
            if (e.toString().contains("java.lang.UnsupportedOperationException")) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("MiraInstrumentation callActivityOnPostCreate, UnsupportedOperationException updateActivityTheme, ");
                sb2.append(activity);
                MiraLogger.LJ("mira/activity", StringBuilderCache.release(sb2));
                MiraResourcesManager.LJ().LJIILLIIL(activity);
                super.callActivityOnPostCreate(activity, bundle);
                return;
            }
            throw e;
        }
    }

    public void com_bytedance_mira_hook_delegate_MiraInstrumentation__callActivityOnNewIntent$___twin___(Activity activity, Intent intent) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiraInstrumentation callActivityOnNewIntent, ");
        sb.append(activity);
        MiraLogger.LIZJ("mira/activity", StringBuilderCache.release(sb));
        Intent intent2 = activity.getIntent();
        if (intent2 != null && !C457530Hq8.LIZ(intent2)) {
            ActivityInfo activityInfo = null;
            try {
                ActivityInfo activityInfo2 = (ActivityInfo) intent2.getParcelableExtra("target_activityinfo");
                try {
                    activityInfo = (ActivityInfo) intent2.getParcelableExtra("stub_activityinfo");
                } catch (Throwable unused) {
                }
                if (activityInfo2 != null && activityInfo != null) {
                    try {
                        C457450Hq0.LIZIZ().LJLJJI(activityInfo, activityInfo2, intent);
                    } catch (Exception e) {
                        MiraLogger.LIZIZ("mira/pam", "PluginActivityManager activityOnNewIntent failed.", e);
                    }
                }
            } catch (Throwable unused2) {
            }
        }
        Instrumentation instrumentation = this.mOrigin;
        if (instrumentation != null) {
            instrumentation.callActivityOnNewIntent(activity, intent);
        } else {
            super.callActivityOnNewIntent(activity, intent);
        }
    }

    public void com_bytedance_mira_hook_delegate_MiraInstrumentation__callActivityOnSaveInstanceState$___twin___(Activity activity, Bundle bundle) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiraInstrumentation callActivityOnSaveInstanceState, ");
        sb.append(activity);
        MiraLogger.LIZJ("mira/activity", StringBuilderCache.release(sb));
        Instrumentation instrumentation = this.mOrigin;
        if (instrumentation != null) {
            instrumentation.callActivityOnSaveInstanceState(activity, bundle);
        } else {
            super.callActivityOnSaveInstanceState(activity, bundle);
        }
    }

    @Override // android.app.Instrumentation
    public boolean onException(Object obj, Throwable th) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiraInstrumentation onException, obj=");
        sb.append(obj);
        sb.append(" >>> error=");
        sb.append(Log.getStackTraceString(th));
        MiraLogger.LJ("mira", StringBuilderCache.release(sb));
        if (C440040H7f.LIZLLL(Mira.LIZ) && (obj instanceof Activity) && th.toString().contains("ClassCastException")) {
            MiraLogger.LIZIZ("mira", "MiraInstrumentation activity start error.", th);
            ((Activity) obj).finish();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_killProcess(Process.myPid());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_exit(1);
            return true;
        }
        C457700HqP.LIZ().getClass();
        if (th != null && (th instanceof UndeclaredThrowableException)) {
            return true;
        }
        return super.onException(obj, th);
    }

    public void com_bytedance_mira_hook_delegate_MiraInstrumentation__callActivityOnCreate$___twin___(Activity activity, Bundle bundle) throws Throwable {
        boolean zShareResources;
        AssetManager assets;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiraInstrumentation callActivityOnCreate, activity = ");
        sb.append(activity);
        MiraLogger.LIZJ("mira/activity", StringBuilderCache.release(sb));
        Resources resources = activity.getResources();
        ((HashMap) C457940Hqn.LIZ).put(activity.toString(), resources);
        ApplicationInfo applicationInfo = activity.getApplicationInfo();
        if (applicationInfo != null) {
            zShareResources = shareResources(applicationInfo.packageName);
            if (zShareResources) {
                MiraResourcesManager miraResourcesManagerLJ = MiraResourcesManager.LJ();
                synchronized (miraResourcesManagerLJ) {
                    if (miraResourcesManagerLJ.LIZ == null) {
                        miraResourcesManagerLJ.LIZ = Mira.LIZ.getAssets();
                    }
                    assets = miraResourcesManagerLJ.LIZ;
                }
                if (assets == null) {
                    assets = activity.getApplication().getAssets();
                }
                MiraResourcesManager.LJ().LJIILL(activity, false, assets);
            }
        } else {
            zShareResources = false;
        }
        if (C457700HqP.LIZ().LIZLLL.LJIILIIL) {
            addConfigChangeCallback(activity);
        }
        updateActivityPM(activity);
        createProcessRecord(activity);
        updateContextImplOpPackageName(activity.getBaseContext());
        updateContentResolverPkgName(activity.getBaseContext());
        updatePluginActivityTheme(activity, applicationInfo);
        updateActivityApplication(activity);
        supplementActivityInfoNotFound(activity);
        C457960Hqp c457960Hqp = new C457960Hqp();
        c457960Hqp.LIZ = C458540Hrl.LIZJ(activity.getAssets());
        try {
            Instrumentation instrumentation = this.mOrigin;
            if (instrumentation != null) {
                instrumentation.callActivityOnCreate(activity, bundle);
            } else {
                super.callActivityOnCreate(activity, bundle);
            }
        } catch (RuntimeException e) {
            handleException(activity, e);
        }
        if (applicationInfo != null && zShareResources) {
            AssetManager assetManagerLIZIZ = MiraResourcesManager.LJ().LIZIZ();
            if (assetManagerLIZIZ == null) {
                assetManagerLIZIZ = activity.getApplication().getAssets();
            }
            if (C458540Hrl.LIZJ(assetManagerLIZIZ) != c457960Hqp.LIZ) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("MiraInstrumentation callActivityOnCreate, diffCurAsset updated Activity.Res, ");
                sb2.append(activity);
                MiraLogger.LJ("mira/activity", StringBuilderCache.release(sb2));
                MiraResourcesManager.LJ().LJIILL(activity, true, assetManagerLIZIZ);
            }
        }
        MiraResourcesManager miraResourcesManagerLJ2 = MiraResourcesManager.LJ();
        miraResourcesManagerLJ2.getClass();
        miraResourcesManagerLJ2.LIZIZ = new WeakReference<>(activity);
    }

    private void handleException(Activity activity, RuntimeException runtimeException) {
        boolean z;
        MiraLogger.LJ("mira/activity", "MiraInstrumentation callActivityOnCreate handleException");
        String string = runtimeException.toString();
        if (string.contains("NameNotFoundException")) {
            if (C440040H7f.LIZJ(Mira.LIZ)) {
                try {
                    Object objLIZIZ = C02TL.LIZIZ(C457750HqU.LIZIZ(), "sPackageManager");
                    PackageManager packageManager = activity.getPackageManager();
                    Object objLIZIZ2 = C02TL.LIZIZ(objLIZIZ, "mPM");
                    Object objLIZIZ3 = C02TL.LIZIZ(packageManager, "mPM");
                    Object obj = C457800HqZ.f;
                    ActivityInfo activityInfoLIZLLL = C457880Hqh.LIZLLL(activity.getComponentName(), 128);
                    StringBuilder sb = new StringBuilder("[");
                    Iterator it = ((ArrayList) C458010Hqu.LIZIZ().LJII()).iterator();
                    while (it.hasNext()) {
                        Plugin plugin = (Plugin) it.next();
                        sb.append(plugin.a);
                        sb.append(Constants.COLON_SEPARATOR);
                        sb.append(plugin.n);
                        sb.append(" ");
                    }
                    sb.append("]");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("currentActivityThread sPackageManager = ");
                    sb2.append(objLIZIZ);
                    sb2.append(" activity packageManager = ");
                    sb2.append(packageManager);
                    sb2.append(" sPackageManager mPM = ");
                    sb2.append(objLIZIZ2);
                    sb2.append(" activity mPM=");
                    sb2.append(objLIZIZ3);
                    sb2.append(" pmProxy = ");
                    sb2.append(obj);
                    sb2.append(" activityInfo = ");
                    sb2.append(activityInfoLIZLLL);
                    sb2.append(" pluginInfo = ");
                    sb2.append((Object) sb);
                    String strRelease = StringBuilderCache.release(sb2);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("WTF: ");
                    sb3.append(strRelease);
                    throw new RuntimeException(StringBuilderCache.release(sb3), runtimeException);
                } catch (Exception e) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("WTF CATCH: ");
                    sb4.append(e.getMessage());
                    throw new RuntimeException(StringBuilderCache.release(sb4), runtimeException);
                }
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("WTF: ");
            sb5.append(runtimeException.getMessage());
            throw new RuntimeException(StringBuilderCache.release(sb5), runtimeException);
        }
        String str = "";
        boolean z2 = true;
        if ((string.contains("android.content.res.Resources") || string.contains("Error inflating class") || string.contains("java.lang.ArrayIndexOutOfBoundsException")) && !string.contains("OutOfMemoryError")) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("");
            sb6.append(" activity            assets: ");
            sb6.append(C458540Hrl.LIZIZ(activity.getAssets()));
            String strRelease2 = StringBuilderCache.release(sb6);
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(strRelease2);
            sb7.append(" activity resources  assets: ");
            sb7.append(C458540Hrl.LIZIZ(activity.getResources().getAssets()));
            String strRelease3 = StringBuilderCache.release(sb7);
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append(strRelease3);
            sb8.append(" activity contextImp assets: ");
            sb8.append(C458540Hrl.LIZIZ(activity.getBaseContext().getAssets()));
            String strRelease4 = StringBuilderCache.release(sb8);
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append(strRelease4);
            sb9.append(" plugin application  assets: ");
            sb9.append(C458540Hrl.LIZIZ(activity.getApplication().getAssets()));
            String strRelease5 = StringBuilderCache.release(sb9);
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append(strRelease5);
            sb10.append(" plugin application res assets: ");
            sb10.append(C458540Hrl.LIZIZ(activity.getApplication().getResources().getAssets()));
            String strRelease6 = StringBuilderCache.release(sb10);
            StringBuilder sb11 = StringBuilderCache.get();
            sb11.append(strRelease6);
            sb11.append(" plugin application res == base#Res: ");
            if (activity.getApplication().getResources() == activity.getApplication().getBaseContext().getResources()) {
                z = true;
            } else {
                z = false;
            }
            sb11.append(z);
            String strRelease7 = StringBuilderCache.release(sb11);
            StringBuilder sb12 = StringBuilderCache.get();
            sb12.append(strRelease7);
            sb12.append(" application         assets: ");
            sb12.append(C458540Hrl.LIZIZ(Mira.LIZ.getAssets()));
            String strRelease8 = StringBuilderCache.release(sb12);
            StringBuilder sb13 = StringBuilderCache.get();
            sb13.append(strRelease8);
            sb13.append(" application  res      assets: ");
            sb13.append(C458540Hrl.LIZIZ(Mira.LIZ.getResources().getAssets()));
            String strRelease9 = StringBuilderCache.release(sb13);
            StringBuilder sb14 = StringBuilderCache.get();
            sb14.append(strRelease9);
            sb14.append(" application res == application#base#res ");
            if (Mira.LIZ.getResources() != ((ContextWrapper) Mira.LIZ).getBaseContext().getResources()) {
                z2 = false;
            }
            sb14.append(z2);
            throw new RuntimeException(StringBuilderCache.release(sb14), runtimeException);
        }
        if (string.contains("You need to use a Theme.AppCompat theme")) {
            try {
                str = String.format("themeId:0x%x themeResources:0x%x", C02TL.LIZIZ(activity, "mThemeId"), C02TL.LIZIZ(activity, "mThemeResource"));
            } catch (Exception unused) {
            }
            throw new RuntimeException(str, runtimeException);
        }
        throw runtimeException;
    }

    public static void com_bytedance_mira_hook_delegate_MiraInstrumentation_com_ss_android_ugc_aweme_lancet_ActivityIntentLancet_callActivityOnCreate(MiraInstrumentation miraInstrumentation, Activity activity, Bundle bundle) throws Throwable {
        C458330HrQ.LIZ(activity, bundle);
        miraInstrumentation.com_bytedance_mira_hook_delegate_MiraInstrumentation__callActivityOnCreate$___twin___(activity, bundle);
    }

    public static void com_bytedance_mira_hook_delegate_MiraInstrumentation_com_ss_android_ugc_aweme_lancet_ActivityIntentLancet_callActivityOnSaveInstanceState(MiraInstrumentation miraInstrumentation, Activity activity, Bundle bundle) throws NoSuchFieldException, SecurityException {
        miraInstrumentation.com_bytedance_mira_hook_delegate_MiraInstrumentation__callActivityOnSaveInstanceState$___twin___(activity, bundle);
        C458330HrQ.LIZLLL(activity, bundle);
    }

    public static void com_bytedance_mira_hook_delegate_MiraInstrumentation_com_ss_android_ugc_aweme_lancet_ActivityIntentLancet_callActivityOnNewIntent(MiraInstrumentation miraInstrumentation, Activity activity, Intent intent) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (C458330HrQ.LIZ) {
            C458330HrQ.LJFF(intent);
        }
        miraInstrumentation.com_bytedance_mira_hook_delegate_MiraInstrumentation__callActivityOnNewIntent$___twin___(activity, intent);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnCreate(Activity activity, Bundle bundle, PersistableBundle persistableBundle) {
        try {
            Instrumentation instrumentation = this.mOrigin;
            if (instrumentation != null) {
                instrumentation.callActivityOnCreate(activity, bundle, persistableBundle);
            } else {
                super.callActivityOnCreate(activity, bundle, persistableBundle);
            }
        } catch (RuntimeException e) {
            handleException(activity, e);
        }
    }

    @Override // android.app.Instrumentation
    public void callActivityOnRestoreInstanceState(Activity activity, Bundle bundle, PersistableBundle persistableBundle) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiraInstrumentation callActivityOnRestoreInstanceState, ");
        sb.append(activity);
        MiraLogger.LIZJ("mira/activity", StringBuilderCache.release(sb));
        ensureSavedInstanceStateLegal(bundle);
        super.callActivityOnRestoreInstanceState(activity, bundle, persistableBundle);
    }

    public void com_bytedance_mira_hook_delegate_MiraInstrumentation__callActivityOnSaveInstanceState$___twin___(Activity activity, Bundle bundle, PersistableBundle persistableBundle) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiraInstrumentation callActivityOnSaveInstanceState, ");
        sb.append(activity);
        MiraLogger.LIZJ("mira/activity", StringBuilderCache.release(sb));
        Instrumentation instrumentation = this.mOrigin;
        if (instrumentation != null) {
            instrumentation.callActivityOnSaveInstanceState(activity, bundle, persistableBundle);
        } else {
            super.callActivityOnSaveInstanceState(activity, bundle, persistableBundle);
        }
    }

    @Override // android.app.Instrumentation
    public Application newApplication(ClassLoader classLoader, String str, Context context) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiraInstrumentation newApplication, className = ");
        sb.append(str);
        MiraLogger.LIZJ("mira/load", StringBuilderCache.release(sb));
        if (C457930Hqm.LIZIZ()) {
            Application application = (Application) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(classLoader, str).newInstance();
            try {
                C02TI.LIZLLL(application, "attach", context);
                return application;
            } catch (Exception e) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("MiraInstrumentation newApplication attach failed. pkg = ");
                sb2.append(application.getPackageName());
                MiraLogger.LIZIZ("mira/load", StringBuilderCache.release(sb2), e);
                return application;
            }
        }
        return super.newApplication(classLoader, str, context);
    }

    public Activity com_bytedance_mira_hook_delegate_MiraInstrumentation__newActivity$___twin___(ClassLoader classLoader, String str, Intent intent) throws IllegalAccessException, InstantiationException, ClassNotFoundException {
        C457700HqP.LIZ().LIZJ = true;
        if (C440040H7f.LIZJ(Mira.LIZ)) {
            classLoader = Mira.LIZ.getClassLoader();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiraInstrumentation newActivity, className = ");
        sb.append(str);
        sb.append(", classLoader = ");
        sb.append(classLoader);
        MiraLogger.LIZJ("mira/activity", StringBuilderCache.release(sb));
        if (C457930Hqm.LIZIZ()) {
            try {
                Activity activity = (Activity) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(classLoader, str).newInstance();
                C459890Htw.LIZ().getClass();
                C459890Htw.LIZIZ(activity, str);
                return activity;
            } catch (ClassNotFoundException e) {
                C459890Htw.LIZ().getClass();
                if (C459890Htw.LIZJ(str)) {
                    return new MiraDefaultActivity();
                }
                throw getActivityClassNotFoundException(classLoader, e);
            }
        }
        try {
            Activity activityNewActivity = super.newActivity(classLoader, str, intent);
            C459890Htw.LIZ().getClass();
            C459890Htw.LIZIZ(activityNewActivity, str);
            return activityNewActivity;
        } catch (ClassNotFoundException e2) {
            C459890Htw.LIZ().getClass();
            if (C459890Htw.LIZJ(str)) {
                return new MiraDefaultActivity();
            }
            throw getActivityClassNotFoundException(classLoader, e2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.content.Intent com_bytedance_mira_hook_delegate_MiraInstrumentation__wrapIntent$___twin___(java.lang.Object r13, android.content.Intent r14, int r15) {
        /*
            Method dump skipped, instructions count: 403
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.mira.hook.delegate.MiraInstrumentation.com_bytedance_mira_hook_delegate_MiraInstrumentation__wrapIntent$___twin___(java.lang.Object, android.content.Intent, int):android.content.Intent");
    }

    public static void com_bytedance_mira_hook_delegate_MiraInstrumentation_com_ss_android_ugc_aweme_lancet_ActivityIntentLancet_callActivityOnSaveInstanceState(MiraInstrumentation miraInstrumentation, Activity activity, Bundle bundle, PersistableBundle persistableBundle) throws NoSuchFieldException, SecurityException {
        miraInstrumentation.com_bytedance_mira_hook_delegate_MiraInstrumentation__callActivityOnSaveInstanceState$___twin___(activity, bundle, persistableBundle);
        C458330HrQ.LIZLLL(activity, bundle);
    }

    public static Intent com_bytedance_mira_hook_delegate_MiraInstrumentation_com_ss_android_ugc_aweme_lancet_ActivityIntentLancet_wrapIntent(MiraInstrumentation miraInstrumentation, Object obj, Intent intent, int i) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Intent intentCom_bytedance_mira_hook_delegate_MiraInstrumentation__wrapIntent$___twin___ = miraInstrumentation.com_bytedance_mira_hook_delegate_MiraInstrumentation__wrapIntent$___twin___(obj, intent, i);
        Intent intentLJ = C458330HrQ.LJ(intentCom_bytedance_mira_hook_delegate_MiraInstrumentation__wrapIntent$___twin___);
        if (intentLJ != null) {
            return intentLJ;
        }
        return intentCom_bytedance_mira_hook_delegate_MiraInstrumentation__wrapIntent$___twin___;
    }

    public static Activity com_bytedance_mira_hook_delegate_MiraInstrumentation_com_ss_android_ugc_aweme_lancet_ActivityIntentLancet_newActivity(MiraInstrumentation miraInstrumentation, ClassLoader classLoader, String str, Intent intent) {
        Class cls;
        if (C458330HrQ.LIZLLL == null) {
            C458330HrQ.LIZLLL = MainPageServiceImpl.LIZJ().getMainActivityClass();
        }
        if (str != null && (cls = C458330HrQ.LIZLLL) != null && !str.equals(cls.getName()) && C458330HrQ.LJIIIIZZ(intent)) {
            str = RebuildLaunchActivity.class.getName();
        }
        ActivityIntentLancet.log(str);
        return miraInstrumentation.com_bytedance_mira_hook_delegate_MiraInstrumentation__newActivity$___twin___(classLoader, str, intent);
    }

    public static Activity com_bytedance_mira_hook_delegate_MiraInstrumentation_com_ss_android_ugc_aweme_splash_hook_LaunchActivityRedirectLancet_newActivity(MiraInstrumentation miraInstrumentation, ClassLoader classLoader, String str, Intent intent) {
        boolean z;
        WeakReference<Activity> weakReference;
        Activity activity;
        if (C2370751HkU.LIZIZ().LIZJ != null && TextUtils.equals("com.ss.android.ugc.aweme.main.MainActivity", str)) {
            C2370751HkU.LIZIZ().getClass();
            String name = ActivityC457990Hqs.class.getName();
            C2370751HkU.LIZIZ().getClass();
            Context context = C2370781HkX.LJIJI.LIZ;
            Intrinsics.checkNotNullParameter(context, "context");
            return miraInstrumentation.newActivity(classLoader, name, new Intent(context, (Class<?>) ActivityC457990Hqs.class));
        }
        if (TextUtils.equals(MainServiceImpl.createIMainServicebyMonsterPlugin(false).getMainActivityClass().getName(), str) && ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            z = true;
        } else {
            z = false;
        }
        if (z && !MainRedirectUtils.LIZ(intent) && AppMonitor.INSTANCE.isAppHot()) {
            intent.setFlags(268468224);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isTeenRedirect=");
        sb.append(z);
        sb.append(",className=");
        sb.append(str);
        CrashlyticsWrapper.log("isTeenRedirect", StringBuilderCache.release(sb));
        if (z) {
            return miraInstrumentation.newActivity(classLoader, "com.ss.android.ugc.aweme.teen.homepage.ui.TeenMainActivity", intent);
        }
        if (TextUtils.equals(MainServiceImpl.createIMainServicebyMonsterPlugin(false).getMainActivityClass().getName(), str) && ComplianceServiceProvider.businessService().isGuestMode()) {
            if (!MainRedirectUtils.LIZ(intent) && AppMonitor.INSTANCE.isAppHot()) {
                intent.setFlags(268468224);
            }
            return miraInstrumentation.newActivity(classLoader, ComplianceServiceProvider.businessService().basicFuncMainActivityClassName(), intent);
        }
        if (TextUtils.equals(MainServiceImpl.createIMainServicebyMonsterPlugin(false).getMainActivityClass().getName(), str) && ((!MainRedirectUtils.LIZ(intent) || (intent != null && intent.getBooleanExtra("key_is_move_task_to_front", false))) && AppMonitor.INSTANCE.isAppHot() && ((weakReference = MainRedirectUtils.LIZ) == null || (activity = weakReference.get()) == null || !activity.isFinishing()))) {
            return miraInstrumentation.newActivity(classLoader, C0VUF.class.getName(), intent);
        }
        return com_bytedance_mira_hook_delegate_MiraInstrumentation_com_ss_android_ugc_aweme_lancet_ActivityIntentLancet_newActivity(miraInstrumentation, classLoader, str, intent);
    }

    public void execStartActivities(Context context, IBinder iBinder, IBinder iBinder2, Activity activity, Intent[] intentArr, Bundle bundle) {
        try {
            Instrumentation instrumentation = this.mOrigin;
            if (instrumentation != null) {
                C02TI.LJ(instrumentation, "execStartActivities", new Object[]{context, iBinder, iBinder2, activity, intentArr, bundle}, new Class[]{Context.class, IBinder.class, IBinder.class, Activity.class, Intent[].class, Bundle.class});
            }
        } catch (Throwable th) {
            MiraLogger.LIZIZ("mira/load", "MiraInstrumentation execStartActivities hook pkgMgr failed. ", th);
        }
    }

    public Instrumentation.ActivityResult execStartActivity(Context context, IBinder iBinder, IBinder iBinder2, Fragment fragment, Intent intent, int i) throws Throwable {
        Intent intentWrapIntent = wrapIntent(fragment, intent, i);
        ensureMiraHandlerCallbackInstalled();
        try {
            C02TI.LJ(this.mOrigin, "execStartActivity", new Object[]{context, iBinder, iBinder2, fragment, intentWrapIntent, Integer.valueOf(i)}, new Class[]{Context.class, IBinder.class, IBinder.class, Fragment.class, Intent.class, Integer.TYPE});
            return null;
        } catch (Exception e) {
            handleException(intentWrapIntent, e);
            return null;
        }
    }

    public Instrumentation.ActivityResult execStartActivity(Context context, IBinder iBinder, IBinder iBinder2, Activity activity, Intent intent, int i) throws Throwable {
        Intent intentWrapIntent = wrapIntent(activity, intent, i);
        ensureMiraHandlerCallbackInstalled();
        try {
            C02TI.LJ(this.mOrigin, "execStartActivity", new Object[]{context, iBinder, iBinder2, activity, intentWrapIntent, Integer.valueOf(i)}, new Class[]{Context.class, IBinder.class, IBinder.class, Activity.class, Intent.class, Integer.TYPE});
            return null;
        } catch (Exception e) {
            handleException(intentWrapIntent, e);
            return null;
        }
    }

    public Instrumentation.ActivityResult execStartActivity(Context context, IBinder iBinder, IBinder iBinder2, String str, Intent intent, int i, Bundle bundle) throws Throwable {
        Intent intentWrapIntent = wrapIntent(str, intent, i);
        ensureMiraHandlerCallbackInstalled();
        try {
            C02TI.LJ(this.mOrigin, "execStartActivity", new Object[]{context, iBinder, iBinder2, str, intentWrapIntent, Integer.valueOf(i), bundle}, new Class[]{Context.class, IBinder.class, IBinder.class, String.class, Intent.class, Integer.TYPE, Bundle.class});
            return null;
        } catch (Exception e) {
            handleException(intentWrapIntent, e);
            return null;
        }
    }

    public Instrumentation.ActivityResult execStartActivity(Context context, IBinder iBinder, IBinder iBinder2, Fragment fragment, Intent intent, int i, Bundle bundle) throws Throwable {
        Intent intentWrapIntent = wrapIntent(fragment, intent, i);
        ensureMiraHandlerCallbackInstalled();
        try {
            C02TI.LJ(this.mOrigin, "execStartActivity", new Object[]{context, iBinder, iBinder2, fragment, intentWrapIntent, Integer.valueOf(i), bundle}, new Class[]{Context.class, IBinder.class, IBinder.class, Fragment.class, Intent.class, Integer.TYPE, Bundle.class});
            return null;
        } catch (Exception e) {
            handleException(intentWrapIntent, e);
            return null;
        }
    }

    public Instrumentation.ActivityResult execStartActivity(Context context, IBinder iBinder, IBinder iBinder2, Activity activity, Intent intent, int i, Bundle bundle) throws Throwable {
        Intent intentWrapIntent = wrapIntent(activity, intent, i);
        ensureMiraHandlerCallbackInstalled();
        try {
            C02TI.LJ(this.mOrigin, "execStartActivity", new Object[]{context, iBinder, iBinder2, activity, intentWrapIntent, Integer.valueOf(i), bundle}, new Class[]{Context.class, IBinder.class, IBinder.class, Activity.class, Intent.class, Integer.TYPE, Bundle.class});
            return null;
        } catch (Exception e) {
            handleException(intentWrapIntent, e);
            return null;
        }
    }
}
