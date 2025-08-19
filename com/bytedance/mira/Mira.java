package com.bytedance.mira;

import X.C02TL;
import X.C440040H7f;
import X.C457380Hpt;
import X.C457650HqK;
import X.C457700HqP;
import X.C457750HqU;
import X.C457770HqW;
import X.C457880Hqh;
import X.C457930Hqm;
import X.C458010Hqu;
import X.C458660Hrx;
import X.C458720Hs3;
import X.C458740Hs5;
import X.C458750Hs6;
import X.C458760Hs7;
import X.C458780Hs9;
import X.C458800HsB;
import X.C458810HsC;
import X.C458830HsE;
import X.RunnableC458730Hs4;
import android.app.Application;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.core.MiraResourcesManager;
import com.bytedance.mira.helper.ClassLoaderHelper;
import com.bytedance.mira.hook.delegate.DyMiraClassLoader;
import com.bytedance.mira.hook.delegate.MiraClassLoader;
import com.bytedance.mira.log.MiraLogger;
import com.bytedance.mira.oat.Dex2OatImpl;
import com.bytedance.mira.plugin.Plugin;
import com.bytedance.mira.plugin.trip.opt.Turbo;
import dalvik.system.BaseDexClassLoader;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public class Mira {
    public static Context LIZ;

    public static List<Plugin> LIZJ() {
        try {
            return C457880Hqh.LJI().LJJJJJ();
        } catch (Exception e) {
            MiraLogger.LIZIZ("mira/ppm", "PluginPackageManager getPluginList failed.", e);
            return null;
        }
    }

    public static List<String> getInstalledPackageNames() {
        try {
            return C457880Hqh.LJI().getInstalledPackageNames();
        } catch (Exception e) {
            MiraLogger.LIZIZ("mira/ppm", "PluginPackageManager getInstalledPackageNames failed.", e);
            return null;
        }
    }

    public static void LIZLLL() {
        C457700HqP c457700HqPLIZ = C457700HqP.LIZ();
        synchronized (c457700HqPLIZ) {
            if (!c457700HqPLIZ.LIZIZ && c457700HqPLIZ.LIZLLL.LIZ) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (C440040H7f.LIZJ(LIZ) || C440040H7f.LIZLLL(LIZ)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("MiraManager start hook in process : ");
                    sb.append(C440040H7f.LIZIZ(LIZ));
                    MiraLogger.LIZJ("mira/init", StringBuilderCache.release(sb));
                    C457650HqK.LIZ().LIZIZ();
                    RunnableC458730Hs4.b = System.currentTimeMillis() - jCurrentTimeMillis;
                }
                c457700HqPLIZ.LIZIZ = true;
            }
        }
    }

    public static boolean loadPlugin(String str) {
        return C458010Hqu.LIZIZ().LJIIIIZZ(str);
    }

    public static boolean LIZIZ(String str) {
        Plugin pluginLIZJ = C458010Hqu.LIZIZ().LIZJ(str);
        if (pluginLIZJ != null && pluginLIZJ.n == 8) {
            return true;
        }
        return false;
    }

    public static void LJ(String str) {
        try {
            C457880Hqh.LJI().LLILZIL(0, str);
        } catch (Exception e) {
            MiraLogger.LIZIZ("mira/ppm", "PluginPackageManager deletePackage failed.", e);
        }
    }

    public static void registerPluginEventListener(MiraPluginEventListener miraPluginEventListener) {
        C457700HqP c457700HqPLIZ = C457700HqP.LIZ();
        if (c457700HqPLIZ.LJII.isEmpty()) {
            c457700HqPLIZ.LJII = new CopyOnWriteArrayList();
        }
        c457700HqPLIZ.LJII.add(miraPluginEventListener);
    }

    public static void LIZ(Application application, C458800HsB c458800HsB) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        int i;
        Field fieldLIZ;
        LIZ = application;
        C458660Hrx.LIZ = application;
        Dex2OatImpl.LIZ = application.getApplicationContext();
        if (C457930Hqm.LIZ() && (fieldLIZ = C02TL.LIZ(BaseDexClassLoader.class, "reporter")) != null) {
            try {
                if (!fieldLIZ.isAccessible()) {
                    fieldLIZ.setAccessible(true);
                }
                Object obj = fieldLIZ.get(null);
                fieldLIZ.setAccessible(false);
                if (obj != null) {
                    if (!fieldLIZ.isAccessible()) {
                        fieldLIZ.setAccessible(true);
                    }
                    fieldLIZ.set(null, null);
                    fieldLIZ.setAccessible(false);
                }
            } catch (IllegalAccessException | Exception unused) {
            }
        }
        C457700HqP c457700HqPLIZ = C457700HqP.LIZ();
        synchronized (c457700HqPLIZ) {
            if (c457700HqPLIZ.LIZ) {
                MiraLogger.LJ("mira/init", "MiraManager mira has been inited!");
                return;
            }
            if (c458800HsB == null) {
                i = 4;
            } else {
                i = c458800HsB.LJJII;
            }
            MiraLogger.LIZIZ = i;
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (c458800HsB == null) {
                c458800HsB = new C458810HsC().LIZ();
                MiraLogger.LIZJ("mira/init", "MiraManager init, use default MiraParam");
            }
            c457700HqPLIZ.LIZLLL = c458800HsB;
            MiraLogger.LIZ = c458800HsB.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MiraManager init, context = ");
            sb.append(application);
            sb.append(", miraParam = ");
            sb.append(c458800HsB);
            MiraLogger.LIZJ("mira/init", StringBuilderCache.release(sb));
            boolean zLIZJ = C457770HqW.LIZJ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("MiraManager expand, loaded apk maps size result=");
            sb2.append(zLIZJ);
            MiraLogger.LIZJ("mira/init", StringBuilderCache.release(sb2));
            if (c457700HqPLIZ.LIZLLL.LJIJJ.size() > 0) {
                MiraLogger.LIZJ("mira/init", "MiraManager addPluginProcNames");
                List<String> list = c458800HsB.LJIJJ;
                String str = C440040H7f.LIZ;
                if (list != null && list.size() > 0) {
                    ((CopyOnWriteArrayList) C440040H7f.LIZIZ).addAll(list);
                }
            }
            if (c457700HqPLIZ.LIZLLL.LJ && C440040H7f.LIZJ(application)) {
                MiraLogger.LIZJ("mira/init", "MiraManager initFastDex2Oat");
                application.registerActivityLifecycleCallbacks(C458750Hs6.LIZ());
                C458740Hs5 c458740Hs5LIZIZ = C458740Hs5.LIZIZ();
                c458740Hs5LIZIZ.getClass();
                c458740Hs5LIZIZ.LIZJ = new C458720Hs3(c458740Hs5LIZIZ);
                C458750Hs6 c458750Hs6LIZ = C458750Hs6.LIZ();
                C458720Hs3 c458720Hs3 = c458740Hs5LIZIZ.LIZJ;
                c458750Hs6LIZ.getClass();
                ((ArrayList) C458750Hs6.c).add(c458720Hs3);
            }
            if (c457700HqPLIZ.LIZLLL.LIZ) {
                if (!C440040H7f.LIZJ(application) && !C440040H7f.LIZLLL(application)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("MiraManager can not init process : ");
                    sb3.append(C440040H7f.LIZIZ(application));
                    MiraLogger.LIZJ("mira/init", StringBuilderCache.release(sb3));
                } else {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("MiraManager init process : ");
                    sb4.append(C440040H7f.LIZIZ(application));
                    MiraLogger.LIZJ("mira/init", StringBuilderCache.release(sb4));
                    if (C457930Hqm.LIZIZ()) {
                        try {
                            C02TL.LJ(C457750HqU.LIZIZ(), "mHiddenApiWarningShown", Boolean.TRUE);
                            MiraLogger.LJ("mira/init", "MiraManager disableApiWarningShownForAndroidP, true");
                        } catch (Exception e) {
                            MiraLogger.LIZIZ("mira/init", "disableApiWarningShownForAndroidP failed", e);
                        }
                    }
                    if (c457700HqPLIZ.LIZLLL.LIZJ) {
                        MiraResourcesManager.LJIIJJI(application);
                    }
                    if (c457700HqPLIZ.LIZLLL.LIZLLL) {
                        C457650HqK.LIZ().getClass();
                        if (C457700HqP.LIZ().LIZLLL.LJIIL) {
                            DyMiraClassLoader.installHook((Application) LIZ);
                        } else {
                            MiraClassLoader.installHook();
                        }
                    }
                    C458800HsB c458800HsB2 = c457700HqPLIZ.LIZLLL;
                    if (c458800HsB2.LJJIJIIJI && c458800HsB2.LJIIL) {
                        MiraLogger.LIZJ("mira/init", "MiraManager enableNativeClassLoaderOpt");
                        C458830HsE.LIZIZ();
                    }
                    C458800HsB c458800HsB3 = c457700HqPLIZ.LIZLLL;
                    C458760Hs7.LIZ = c458800HsB3.LJJJI;
                    if (c458800HsB3.LJJJJ && c458800HsB3.LJIIL) {
                        MiraLogger.LIZJ("mira/init", "MiraManager isEnableOptFindClassDispatch");
                        c457700HqPLIZ.LIZLLL.getClass();
                        ClassLoaderHelper.inject(true, null);
                    }
                    C458010Hqu.LIZIZ().LIZLLL();
                    C458800HsB c458800HsB4 = c457700HqPLIZ.LIZLLL;
                    if (c458800HsB4.LJJJIL || (c458800HsB4.LJJIL && C440040H7f.LIZJ(application))) {
                        Turbo.init(new C458780Hs9());
                    }
                }
                c457700HqPLIZ.LIZLLL.getClass();
            }
            RunnableC458730Hs4.a = System.currentTimeMillis() - jCurrentTimeMillis;
            C457380Hpt.LIZIZ.schedule(new RunnableC458730Hs4(), 30L, TimeUnit.SECONDS);
            c457700HqPLIZ.LIZ = true;
        }
    }
}
