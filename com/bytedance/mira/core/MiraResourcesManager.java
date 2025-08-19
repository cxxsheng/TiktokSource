package com.bytedance.mira.core;

import X.AbstractRunnableC458240HrH;
import X.C02TI;
import X.C02TL;
import X.C02TM;
import X.C457700HqP;
import X.C457750HqU;
import X.C457880Hqh;
import X.C457930Hqm;
import X.C458800HsB;
import X.C692602gL;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.ApplicationInfo;
import android.content.res.AssetManager;
import android.content.res.CompatibilityInfo;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Looper;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.DisplayMetrics;
import com.GlobalProxyLancet;
import com.bytedance.frameworks.plugin.core.res.MiraResourcesWrapper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.Mira;
import com.bytedance.mira.core.MiraResourcesManager;
import com.bytedance.mira.core.res.AssetManagerProcessor;
import com.bytedance.mira.log.MiraLogger;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/* loaded from: classes3.dex */
public class MiraResourcesManager {
    public static volatile MiraResourcesManager LJ;
    public volatile AssetManager LIZ;
    public WeakReference<Activity> LIZIZ;
    public final Map<Resources, String> LIZJ = new WeakHashMap();
    public final TransmitHandler LIZLLL;
    public AssetManagerProcessor mAssetManagerProcessor;

    public static Resources LIZJ() {
        return Mira.LIZ.getResources();
    }

    public final String LIZLLL() {
        return this.mAssetManagerProcessor.LIZJ();
    }

    public static final MiraResourcesManager LJ() {
        if (LJ == null) {
            synchronized (MiraResourcesManager.class) {
                if (LJ == null) {
                    LJ = new MiraResourcesManager();
                }
            }
        }
        return LJ;
    }

    public final synchronized AssetManager LIZIZ() {
        if (this.LIZ == null) {
            this.LIZ = Mira.LIZ.getAssets();
        }
        return this.LIZ;
    }

    public MiraResourcesManager() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MiraResourcesManager_<init>_mMainHandler");
        this.LIZLLL = transmitHandler;
        this.mAssetManagerProcessor = new AssetManagerProcessor();
    }

    public static List LJI() {
        List list;
        ApplicationInfo applicationInfo;
        ArrayList arrayList = new ArrayList();
        try {
            list = (List) C02TL.LIZIZ(C457750HqU.LIZIZ(), "mAllApplications");
        } catch (Throwable th) {
            MiraLogger.LIZIZ("mira/load", "ActivityThreadHelper getApplications failed.", th);
            list = null;
        }
        ArrayList arrayList2 = new ArrayList(list);
        if (arrayList2.size() > 0) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                ContextWrapper contextWrapper = (ContextWrapper) it.next();
                if (contextWrapper != null && (applicationInfo = contextWrapper.getApplicationInfo()) != null) {
                    if (TextUtils.equals(applicationInfo.packageName, Mira.LIZ.getPackageName())) {
                        arrayList.add(contextWrapper);
                    } else if (C457880Hqh.LJIILIIL(applicationInfo.packageName)) {
                        arrayList.add(contextWrapper);
                    }
                }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiraResourcesManager getNeedUpdatedApplications, size = ");
        sb.append(arrayList.size());
        MiraLogger.LIZ("mira/load", StringBuilderCache.release(sb));
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LJII() {
        /*
            java.lang.String r3 = "mira/load"
            r4 = 0
            java.lang.String r0 = "android.support.v7.widget.TintContextWrapper"
            java.lang.Class r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(r0)     // Catch: java.lang.Exception -> L39
            java.lang.String r0 = "sCache"
            java.lang.Object r0 = X.C02TL.LIZLLL(r1, r0)     // Catch: java.lang.Exception -> L39
            if (r0 == 0) goto L41
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Exception -> L39
            r2.<init>()     // Catch: java.lang.Exception -> L39
            java.util.List r0 = (java.util.List) r0     // Catch: java.lang.Exception -> L37
            java.util.Iterator r1 = r0.iterator()     // Catch: java.lang.Exception -> L37
        L1d:
            boolean r0 = r1.hasNext()     // Catch: java.lang.Exception -> L37
            if (r0 == 0) goto L40
            java.lang.Object r0 = r1.next()     // Catch: java.lang.Exception -> L37
            java.lang.ref.WeakReference r0 = (java.lang.ref.WeakReference) r0     // Catch: java.lang.Exception -> L37
            if (r0 == 0) goto L1d
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Exception -> L37
            android.content.ContextWrapper r0 = (android.content.ContextWrapper) r0     // Catch: java.lang.Exception -> L37
            if (r0 == 0) goto L1d
            r2.add(r0)     // Catch: java.lang.Exception -> L37
            goto L1d
        L37:
            r1 = move-exception
            goto L3b
        L39:
            r1 = move-exception
            r2 = r4
        L3b:
            java.lang.String r0 = "MiraResourcesManager getNeedUpdatedTintContextWrapperCache failed."
            com.bytedance.mira.log.MiraLogger.LJFF(r3, r0, r1)
        L40:
            r4 = r2
        L41:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "MiraResourcesManager getNeedUpdatedTintContextWrapperCache, size = "
            r1.append(r0)
            if (r4 == 0) goto L5b
            int r0 = r4.size()
        L50:
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.mira.log.MiraLogger.LIZ(r3, r0)
            return r4
        L5b:
            r0 = 0
            goto L50
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.mira.core.MiraResourcesManager.LJII():java.util.List");
    }

    public final Set<Activity> LJFF() {
        Activity activity;
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        try {
            Object objLIZIZ = C02TL.LIZIZ(C457750HqU.LIZIZ(), "mActivities");
            if (objLIZIZ instanceof HashMap) {
                arrayList2.addAll(((HashMap) objLIZIZ).values());
            } else if (objLIZIZ instanceof ArrayMap) {
                arrayList2.addAll(((ArrayMap) objLIZIZ).values());
            }
        } catch (Exception e) {
            MiraLogger.LIZIZ("mira/load", "ActivityThreadHelper getActivityRecords failed.", e);
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            try {
                activity = (Activity) C02TL.LIZIZ(next, "activity");
            } catch (Exception e2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ActivityThreadHelper reflect activityRecord.activity failed, record = ");
                sb.append(next);
                MiraLogger.LIZIZ("mira/load", StringBuilderCache.release(sb), e2);
                activity = null;
            }
            if (activity != null) {
                arrayList.add(activity);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Activity activity2 = (Activity) it2.next();
            if (LJIILIIL(activity2)) {
                hashSet.add(activity2);
            }
        }
        WeakReference<Activity> weakReference = this.LIZIZ;
        if (weakReference != null && weakReference.get() != null) {
            Activity activity3 = this.LIZIZ.get();
            if (LJIILIIL(activity3)) {
                hashSet.add(activity3);
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("MiraResourcesManager getNeedUpdatedActivities, size = ");
        sb2.append(hashSet.size());
        MiraLogger.LIZ("mira/load", StringBuilderCache.release(sb2));
        return hashSet;
    }

    public static boolean LJIILIIL(Activity activity) {
        ApplicationInfo applicationInfo = activity.getApplicationInfo();
        if (applicationInfo != null) {
            if (TextUtils.equals(applicationInfo.packageName, Mira.LIZ.getPackageName())) {
                return true;
            }
            return C457880Hqh.LJIILIIL(applicationInfo.packageName);
        }
        return false;
    }

    public final void LJIILLIIL(final Activity activity) {
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
            LJIIZILJ(activity);
        } else {
            this.LIZLLL.post(new AbstractRunnableC458240HrH<Activity>(activity) { // from class: X.0HrG
                public CallbackRunnable _d_p;

                @Override // X.AbstractRunnableC458240HrH
                public final void LIZ(Activity activity2) {
                    this.b.LJIIZILJ(activity2);
                }
            });
        }
    }

    public final void LJIJI(final Context context) {
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
            LJIJJ(context);
        } else {
            this.LIZLLL.post(new AbstractRunnableC458240HrH<Context>(context) { // from class: X.0HrI
                public CallbackRunnable _d_p;

                @Override // X.AbstractRunnableC458240HrH
                public final void LIZ(Context context2) {
                    this.b.getClass();
                    MiraResourcesManager.LJIJJ(context2);
                }
            });
        }
    }

    public static void LJIJJ(Context context) {
        int iIntValue;
        if (context == null) {
            return;
        }
        try {
            if (!context.getClass().getName().contains("TintContextWrapper")) {
                iIntValue = ((Integer) C02TL.LIZIZ(context, "mThemeResource")).intValue();
                C02TL.LJ(context, "mTheme", null);
                C02TL.LJ(context, "mThemeResource", 0);
            } else {
                iIntValue = ((Integer) C02TL.LIZIZ(((ContextWrapper) context).getBaseContext(), "mThemeResource")).intValue();
                C02TL.LJ(context, "mTheme", null);
                C02TL.LJ(((ContextWrapper) context).getBaseContext(), "mTheme", null);
                C02TL.LJ(((ContextWrapper) context).getBaseContext(), "mThemeResource", 0);
            }
            context.setTheme(iIntValue);
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LJIIJ(Resources resources) throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ResourcesManager");
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.content.res.ResourcesImpl");
            Object objInvoke = C02TI.LIZ(Resources.class, "getImpl", new Class[0]).invoke(resources, new Object[0]);
            Object objInvoke2 = C02TI.LIZ(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "getInstance", new Class[0]).invoke(null, new Object[0]);
            Method methodLIZJ = C02TM.LIZJ(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "findKeyForResourceImplLocked", clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2);
            methodLIZJ.setAccessible(true);
            int i = Build.VERSION.SDK_INT;
            if (i >= 31 || (i == 30 && Build.VERSION.PREVIEW_SDK_INT > 0)) {
                Object objLIZIZ = C02TL.LIZIZ(objInvoke2, "mLock");
                if (objLIZIZ != null) {
                    synchronized (objLIZIZ) {
                        Object objInvoke3 = methodLIZJ.invoke(objInvoke2, objInvoke);
                        Object objLIZIZ2 = C02TL.LIZIZ(objInvoke2, "mResourceImpls");
                        if (objLIZIZ2 instanceof Map) {
                            ((Map) objLIZIZ2).remove(objInvoke3);
                        }
                    }
                }
            } else if (C457930Hqm.LIZLLL()) {
                synchronized (objInvoke2) {
                    Object objInvoke4 = methodLIZJ.invoke(objInvoke2, objInvoke);
                    Object objLIZIZ3 = C02TL.LIZIZ(objInvoke2, "mResourceImpls");
                    if (objLIZIZ3 instanceof Map) {
                        ((Map) objLIZIZ3).remove(objInvoke4);
                    }
                }
            } else {
                synchronized (objInvoke2) {
                    Object objInvoke5 = methodLIZJ.invoke(objInvoke2, objInvoke);
                    Method methodLIZJ2 = C02TM.LIZJ(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "cleanupResourceImpl", GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.content.res.ResourcesKey"));
                    if (methodLIZJ2 != null) {
                        methodLIZJ2.setAccessible(true);
                        methodLIZJ2.invoke(objInvoke2, objInvoke5);
                    }
                }
            }
            MiraLogger.LIZIZ("mira/init", "MiraResourcesManager removeAppResFromResourcesManager success", null);
        } catch (Exception e) {
            MiraLogger.LIZIZ("mira/init", "MiraResourcesManager removeAppResFromResourcesManager fail", e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0050 A[Catch: all -> 0x00bd, TRY_LEAVE, TryCatch #1 {, blocks: (B:6:0x0010, B:8:0x0021, B:10:0x0029, B:11:0x0033, B:13:0x003b, B:14:0x0045, B:16:0x0050), top: B:32:0x0010 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIJJI(android.app.Application r9) throws java.lang.IllegalAccessException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            android.content.res.Resources r4 = r9.getResources()
            boolean r0 = r4 instanceof com.bytedance.frameworks.plugin.core.res.MiraResourcesWrapper
            r3 = 1
            if (r0 != 0) goto Lc8
            android.content.res.AssetManager r5 = r4.getAssets()
            java.lang.Class<X.0HKh> r6 = X.C443440HKh.class
            monitor-enter(r6)
            java.lang.Class r0 = r4.getClass()     // Catch: java.lang.Throwable -> Lbd
            java.lang.String r1 = r0.getName()     // Catch: java.lang.Throwable -> Lbd
            java.lang.String r0 = "android.content.res.Resources"
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Throwable -> Lbd
            r8 = 0
            if (r0 != 0) goto L50
            java.lang.String r0 = "android.content.res.HwResources"
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Throwable -> Lbd
            if (r0 == 0) goto L33
            X.0HKg r0 = new X.0HKg     // Catch: java.lang.Throwable -> Lbd
            r0.<init>()     // Catch: java.lang.Throwable -> Lbd
            android.content.res.Resources r2 = r0.LIZ(r4, r5)     // Catch: java.lang.Throwable -> Lbd
            goto L4e
        L33:
            java.lang.String r0 = "android.content.res.VivoResources"
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Throwable -> Lbd
            if (r0 == 0) goto L45
            X.0HKi r0 = new X.0HKi     // Catch: java.lang.Throwable -> Lbd
            r0.<init>()     // Catch: java.lang.Throwable -> Lbd
            android.content.res.Resources r2 = r0.LIZ(r4, r5)     // Catch: java.lang.Throwable -> Lbd
            goto L4e
        L45:
            X.0HKf r0 = new X.0HKf     // Catch: java.lang.Throwable -> Lbd
            r0.<init>()     // Catch: java.lang.Throwable -> Lbd
            android.content.res.Resources r2 = r0.LIZ(r4, r5)     // Catch: java.lang.Throwable -> Lbd
        L4e:
            if (r2 != 0) goto L5d
        L50:
            android.content.res.Resources r2 = new android.content.res.Resources     // Catch: java.lang.Throwable -> Lbd
            android.util.DisplayMetrics r1 = r4.getDisplayMetrics()     // Catch: java.lang.Throwable -> Lbd
            android.content.res.Configuration r0 = r4.getConfiguration()     // Catch: java.lang.Throwable -> Lbd
            r2.<init>(r5, r1, r0)     // Catch: java.lang.Throwable -> Lbd
        L5d:
            monitor-exit(r6)
            com.bytedance.frameworks.plugin.core.res.MiraResourcesWrapper r5 = new com.bytedance.frameworks.plugin.core.res.MiraResourcesWrapper
            r5.<init>(r2)
            java.lang.String r0 = "android.app.ContextImpl"
            java.lang.Class r7 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(r0)     // Catch: java.lang.Exception -> Lc0
            java.lang.String r6 = "getImpl"
            java.lang.Class[] r1 = new java.lang.Class[r3]     // Catch: java.lang.Exception -> Lc0
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            r2 = 0
            r1[r2] = r0     // Catch: java.lang.Exception -> Lc0
            java.lang.reflect.Method r1 = X.C02TI.LIZ(r7, r6, r1)     // Catch: java.lang.Exception -> Lc0
            java.lang.Object[] r0 = new java.lang.Object[r3]     // Catch: java.lang.Exception -> Lc0
            r0[r2] = r9     // Catch: java.lang.Exception -> Lc0
            java.lang.Object r1 = r1.invoke(r8, r0)     // Catch: java.lang.Exception -> Lc0
            java.lang.String r0 = "mPackageInfo"
            java.lang.Object r1 = X.C02TL.LIZIZ(r1, r0)     // Catch: java.lang.Exception -> Lc0
            java.lang.String r0 = "mResources"
            X.C02TL.LJ(r1, r0, r5)     // Catch: java.lang.Exception -> Lc0
            java.lang.String r2 = "mira/init"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> Lc0
            java.lang.String r0 = "MiraResourcesManager replaceApplicationRes, loadedApk.mResources = "
            r1.append(r0)     // Catch: java.lang.Exception -> Lc0
            r1.append(r5)     // Catch: java.lang.Exception -> Lc0
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> Lc0
            com.bytedance.mira.log.MiraLogger.LJ(r2, r0)     // Catch: java.lang.Exception -> Lc0
            android.content.Context r1 = r9.getBaseContext()     // Catch: java.lang.Exception -> Lc0
            java.lang.String r0 = "mResources"
            X.C02TL.LJ(r1, r0, r5)     // Catch: java.lang.Exception -> Lc0
            java.lang.String r2 = "mira/init"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> Lc0
            java.lang.String r0 = "MiraResourcesManager replaceApplicationRes, app.ContextImpl.mResources = "
            r1.append(r0)     // Catch: java.lang.Exception -> Lc0
            r1.append(r5)     // Catch: java.lang.Exception -> Lc0
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> Lc0
            com.bytedance.mira.log.MiraLogger.LJ(r2, r0)     // Catch: java.lang.Exception -> Lc0
            goto Lc8
        Lbd:
            r0 = move-exception
            monitor-exit(r6)
            throw r0
        Lc0:
            r2 = move-exception
            java.lang.String r1 = "mira/init"
            java.lang.String r0 = "MiraResourcesManager replaceApplicationRes failed."
            com.bytedance.mira.log.MiraLogger.LIZIZ(r1, r0, r2)
        Lc8:
            X.0Hqq r0 = new X.0Hqq
            r0.<init>()
            r9.registerComponentCallbacks(r0)
            X.0HqP r0 = X.C457700HqP.LIZ()
            X.0HsB r0 = r0.LIZLLL
            boolean r0 = r0.LJIILIIL
            if (r0 == 0) goto Ldd
            LJIIJ(r4)
        Ldd:
            X.C1220930hlg.LJFF = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.mira.core.MiraResourcesManager.LJIIJJI(android.app.Application):void");
    }

    public final synchronized void LJIIZILJ(Activity activity) {
        int iIntValue;
        if (activity == null) {
            return;
        }
        synchronized (activity) {
            try {
                int iIntValue2 = ((Integer) C02TL.LIZIZ(activity.getBaseContext(), "mThemeResource")).intValue();
                C02TL.LJ(activity.getBaseContext(), "mTheme", null);
                C02TL.LJ(activity.getBaseContext(), "mThemeResource", 0);
                activity.getBaseContext().setTheme(iIntValue2);
                Object objLIZIZ = C02TL.LIZIZ(activity, "mThemeId");
                if (objLIZIZ != null) {
                    iIntValue = ((Integer) objLIZIZ).intValue();
                } else {
                    iIntValue = ((Integer) C02TL.LIZIZ(activity, "mThemeResource")).intValue();
                }
                if (C457930Hqm.LIZJ()) {
                    Field fieldLIZIZ = C02TM.LIZIZ(activity.getClass(), "mTheme");
                    if (fieldLIZIZ != null) {
                        C02TL.LJFF(fieldLIZIZ, activity, null);
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("MiraResourcesManager");
                        sb.append(String.format("getField %s#mTheme failed !!!", activity.getClass()));
                        MiraLogger.LJ("mira/activity", StringBuilderCache.release(sb));
                    }
                } else {
                    C02TL.LJ(activity, "mTheme", null);
                }
                C02TL.LJ(activity, "mThemeResource", 0);
                activity.setTheme(iIntValue);
            } catch (Exception e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                MiraLogger.LIZIZ("MiraResourcesManager", "UpdateActivityTheme failed.", e);
            }
        }
    }

    public static void LJIIIIZZ(Activity activity, MiraResourcesWrapper miraResourcesWrapper) throws NoSuchFieldException, SecurityException, IllegalArgumentException {
        Class<?> superclass = activity.getClass();
        do {
            try {
                Field declaredField = superclass.getDeclaredField("mResources");
                if (declaredField != null) {
                    C02TL.LJFF(declaredField, activity, miraResourcesWrapper);
                }
            } catch (IllegalAccessException unused) {
                MiraLogger.LJ("mira/activity", "MiraResourcesManager reflectReplaceActivityResources failed");
            } catch (NoSuchFieldException unused2) {
            }
            superclass = superclass.getSuperclass();
        } while (superclass != Object.class);
    }

    public static void LJIIIZ(Resources resources, AssetManager assetManager) throws IllegalAccessException, IllegalArgumentException {
        try {
            try {
                C02TL.LIZ(Resources.class, "mAssets").set(resources, assetManager);
            } catch (Exception unused) {
                Object obj = C02TL.LIZ(Resources.class, "mResourcesImpl").get(resources);
                C02TL.LIZ(obj.getClass(), "mAssets").set(obj, assetManager);
            }
        } catch (Exception e) {
            MiraLogger.LIZIZ("mira/load", "MiraResourcesManager reflectReplaceImpl", e);
        }
    }

    public static void LJIIL(Resources resources, AssetManager assetManager) throws IllegalAccessException, IllegalArgumentException {
        if (resources.getAssets() != assetManager) {
            LJIIIZ(resources, assetManager);
            if (resources instanceof MiraResourcesWrapper) {
                Resources resources2 = ((MiraResourcesWrapper) resources).getResources();
                LJIIIZ(resources2, assetManager);
                C692602gL.LIZIZ(resources2);
            }
            C692602gL.LIZIZ(resources);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_updateConfiguration(resources, resources.getConfiguration(), resources.getDisplayMetrics());
        }
    }

    public static void LJIILJJIL(Resources resources, Resources resources2) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_updateConfiguration(resources, resources2.getConfiguration(), resources2.getDisplayMetrics());
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                C02TI.LJFF(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("androidx.appcompat.app.ResourcesFlusher"), "flushNougats", resources);
            } else {
                C02TI.LJFF(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("androidx.appcompat.app.ResourcesFlusher"), "flush", resources);
            }
        } catch (Throwable th) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MiraResourcesManager flushRes ");
            sb.append(th.getMessage());
            MiraLogger.LJ("mira/activity", StringBuilderCache.release(sb));
        }
    }

    public final synchronized void LJIJ(Configuration configuration, DisplayMetrics displayMetrics) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_updateConfiguration(LIZJ(), configuration, displayMetrics);
        if (((WeakHashMap) this.LIZJ).size() > 0) {
            Configuration configuration2 = null;
            for (Map.Entry entry : ((WeakHashMap) this.LIZJ).entrySet()) {
                if (configuration2 == null) {
                    configuration2 = new Configuration(configuration);
                    configuration2.uiMode = ((Resources) entry.getKey()).getConfiguration().uiMode;
                }
                if (entry.getKey() != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_updateConfiguration((Resources) entry.getKey(), configuration2, displayMetrics);
                }
            }
        }
    }

    public final synchronized Resources LIZ(String str, String str2) {
        Resources resourcesLIZJ;
        if (!TextUtils.isEmpty(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MiraResourcesManager addPluginPath, sourceDir = ");
            sb.append(str);
            MiraLogger.LIZJ("mira/load", StringBuilderCache.release(sb));
            resourcesLIZJ = LIZJ();
            if (this.mAssetManagerProcessor == null) {
                this.mAssetManagerProcessor = new AssetManagerProcessor();
            }
            AssetManagerProcessor assetManagerProcessor = this.mAssetManagerProcessor;
            AssetManager assets = resourcesLIZJ.getAssets();
            assetManagerProcessor.LIZLLL(assets, str);
            if (assets != null) {
                this.LIZ = assets;
                if (resourcesLIZJ.getAssets() != assets) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("MiraResourcesManager update HostContext.Res.AssetManager, ");
                    sb2.append(str2);
                    MiraLogger.LIZJ("mira/load", StringBuilderCache.release(sb2));
                    LJIIL(resourcesLIZJ, assets);
                }
                Iterator it = ((ArrayList) LJI()).iterator();
                while (it.hasNext()) {
                    Application application = (Application) it.next();
                    if (application.getResources().getAssets() != assets) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("MiraResourcesManager update Application.Res.AssetManager, application=");
                        sb3.append(application);
                        sb3.append(", ");
                        sb3.append(str2);
                        MiraLogger.LIZJ("mira/load", StringBuilderCache.release(sb3));
                        LJIIL(application.getResources(), assets);
                    }
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("MiraResourcesManager update Application.ContextImpl.Theme, baseContext=");
                    sb4.append(application.getBaseContext());
                    sb4.append(", ");
                    sb4.append(str2);
                    MiraLogger.LIZJ("mira/load", StringBuilderCache.release(sb4));
                    LJIJI(application.getBaseContext());
                }
                Iterator it2 = ((HashSet) LJFF()).iterator();
                while (it2.hasNext()) {
                    Activity activity = (Activity) it2.next();
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("MiraResourcesManager updated Activity.Res, activity=");
                    sb5.append(activity);
                    sb5.append(", ");
                    sb5.append(str2);
                    MiraLogger.LIZJ("mira/load", StringBuilderCache.release(sb5));
                    LJIILL(activity, true, assets);
                }
                try {
                    List<ContextWrapper> listLJII = LJII();
                    if (listLJII != null && listLJII.size() > 0) {
                        for (ContextWrapper contextWrapper : listLJII) {
                            if (contextWrapper.getResources() instanceof MiraResourcesWrapper) {
                                Resources resources = ((MiraResourcesWrapper) contextWrapper.getResources()).getResources();
                                if ("android.support.v7.widget.VectorEnabledTintResources".equals(resources.getClass().getName())) {
                                    StringBuilder sb6 = StringBuilderCache.get();
                                    sb6.append("MiraResourcesManager update TintContextWrapper.Res.AssetManager, tintContextWrapper=");
                                    sb6.append(contextWrapper);
                                    sb6.append(", ");
                                    sb6.append(str2);
                                    MiraLogger.LIZJ("mira/load", StringBuilderCache.release(sb6));
                                    LJIIL(resources, assets);
                                    StringBuilder sb7 = StringBuilderCache.get();
                                    sb7.append("MiraResourcesManager update TintContextWrapper.Theme, tintContextWrapper=");
                                    sb7.append(contextWrapper);
                                    sb7.append(", ");
                                    sb7.append(str2);
                                    MiraLogger.LIZJ("mira/load", StringBuilderCache.release(sb7));
                                    LJIJI(contextWrapper);
                                }
                            }
                            if ("android.support.v7.widget.VectorEnabledTintResources".equals(contextWrapper.getResources().getClass().getName())) {
                                StringBuilder sb8 = StringBuilderCache.get();
                                sb8.append("MiraResourcesManager update VectorEnabledTintResources.Res.AssetManager, tintContextWrapper=");
                                sb8.append(contextWrapper);
                                sb8.append(", ");
                                sb8.append(str2);
                                MiraLogger.LIZJ("mira/load", StringBuilderCache.release(sb8));
                                LJIIL(contextWrapper.getResources(), assets);
                                StringBuilder sb9 = StringBuilderCache.get();
                                sb9.append("MiraResourcesManager update VectorEnabledTintResources.Theme, tintContextWrapper=");
                                sb9.append(contextWrapper);
                                sb9.append(", ");
                                sb9.append(str2);
                                MiraLogger.LIZJ("mira/load", StringBuilderCache.release(sb9));
                                LJIJI(contextWrapper);
                            }
                        }
                    }
                } catch (Exception e) {
                    MiraLogger.LIZIZ("mira/load", "MiraResourcesManager update TintContextWrapper.sCache.Res failed.", e);
                }
            }
        } else {
            throw new IllegalArgumentException();
        }
        return resourcesLIZJ;
    }

    public final synchronized void LJIILL(Activity activity, boolean z, AssetManager assetManager) {
        Set<String> set;
        String str;
        String str2;
        if (assetManager == null) {
            if (!z) {
                str2 = "mira/activity";
            } else {
                str2 = "mira/load";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MiraResourcesManager updateActivityResources, newAssetManager null, ");
            sb.append(activity);
            MiraLogger.LJ(str2, StringBuilderCache.release(sb));
            return;
        }
        C458800HsB c458800HsB = C457700HqP.LIZ().LIZLLL;
        if (c458800HsB != null && (set = c458800HsB.LJIJI) != null && set.contains(activity.getClass().getName())) {
            if (!z) {
                str = "mira/activity";
            } else {
                str = "mira/load";
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("MiraResourcesManager updateActivityResources, withoutHookActivityRes, ");
            sb2.append(activity);
            MiraLogger.LJ(str, StringBuilderCache.release(sb2));
            return;
        }
        if (!z) {
            Resources resourcesLIZJ = LIZJ();
            Resources resources = activity.getResources();
            if (resourcesLIZJ != null && resourcesLIZJ != resources) {
                try {
                    CompatibilityInfo compatibilityInfo = (CompatibilityInfo) C02TI.LIZLLL(resources, "getCompatibilityInfo", new Object[0]);
                    CompatibilityInfo compatibilityInfo2 = (CompatibilityInfo) C02TI.LIZLLL(resourcesLIZJ, "getCompatibilityInfo", new Object[0]);
                    if (compatibilityInfo != null && compatibilityInfo != compatibilityInfo2) {
                        C02TI.LIZLLL(resourcesLIZJ, "updateConfiguration", resources.getConfiguration(), resources.getDisplayMetrics(), compatibilityInfo);
                        MiraLogger.LJ("mira/activity", "MiraResourcesManager updateActivityResources, updateConfiguration");
                    } else {
                        LJIILJJIL(resourcesLIZJ, resources);
                    }
                } catch (Exception e) {
                    MiraLogger.LIZIZ("mira/activity", "MiraResourcesManager updateActivityResources, updateConfiguration failed.", e);
                }
                try {
                    C02TL.LJ(activity.getBaseContext(), "mResources", resourcesLIZJ);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("MiraResourcesManager updateActivityResources, activity.mBase.mResources=");
                    sb3.append(resourcesLIZJ);
                    sb3.append(", ");
                    sb3.append(activity);
                    MiraLogger.LJ("mira/activity", StringBuilderCache.release(sb3));
                } catch (Exception e2) {
                    MiraLogger.LIZIZ("mira/activity", "MiraResourcesManager updateActivityResources, update activity.mBase.mResources failed.", e2);
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("MiraResourcesManager updateActivityResources, activity.mResources=null, ");
                sb4.append(activity);
                MiraLogger.LJ("mira/activity", StringBuilderCache.release(sb4));
                LJIIIIZZ(activity, null);
                Resources resources2 = activity.getResources();
                if (resources2.getClass().getName().equals("android.support.v7.widget.VectorEnabledTintResources")) {
                    MiraResourcesWrapper miraResourcesWrapper = new MiraResourcesWrapper(resources2);
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("MiraResourcesManager updateActivityResources, VectorEnabledTintResources activity.mResources=");
                    sb5.append(miraResourcesWrapper);
                    sb5.append(", ");
                    sb5.append(activity);
                    MiraLogger.LJ("mira/activity", StringBuilderCache.release(sb5));
                    LJIIIIZZ(activity, miraResourcesWrapper);
                }
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("MiraResourcesManager updateActivityResources, updateTheme, ");
                sb6.append(activity);
                MiraLogger.LJ("mira/activity", StringBuilderCache.release(sb6));
                LJIILLIIL(activity);
                if (C457930Hqm.LIZ() && resourcesLIZJ.getClass().getName().equals("android.content.res.HwResources") && !resources.getDisplayMetrics().equals(resourcesLIZJ.getDisplayMetrics())) {
                    try {
                        C02TL.LJ(activity.getBaseContext(), "mDisplay", null);
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("MiraResourcesManager updateActivityResources, activity.mBase.mDisplay=null, ");
                        sb7.append(activity);
                        MiraLogger.LJ("mira/activity", StringBuilderCache.release(sb7));
                    } catch (Exception e3) {
                        MiraLogger.LIZIZ("mira/activity", "MiraResourcesManager updateActivityResources, set activity.mBase.mDisplay=null failed.", e3);
                    }
                }
            }
            if (activity.getResources() != LIZJ()) {
                ((WeakHashMap) this.LIZJ).put(activity.getResources(), "MiraResourcesManager");
            }
        }
        Resources resources3 = activity.getResources();
        if (resources3.getAssets() != assetManager) {
            if (resources3.getClass().getName().equals("android.support.v7.widget.TintResources")) {
                try {
                    resources3 = (Resources) C02TL.LIZIZ(resources3, "mResources");
                } catch (Exception e4) {
                    MiraLogger.LIZIZ("mira/install", "MiraResourcesManager get android.support.v7.widget.TintResources mResources failed.", e4);
                }
            }
            if (activity.getBaseContext().getResources() != resources3) {
                LJIIL(activity.getBaseContext().getResources(), assetManager);
            }
            LJIIL(resources3, assetManager);
            if (activity.getResources() != resources3) {
                LJIIL(activity.getResources(), assetManager);
            }
        }
        LJIILLIIL(activity);
    }
}
