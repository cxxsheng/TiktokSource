package com.bytedance.dataplatform;

import X.C1259900imX;
import X.C1270520j3f;
import X.C1270540j3h;
import X.InterfaceC1415205Zb;
import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.ExperimentManager;
import com.bytedance.dataplatform.ExperimentPanel;
import com.bytedance.dataplatform.ISerializationService;
import com.bytedance.dataplatform.ISettings;
import com.bytedance.dataplatform.client.ClientDataSource;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* loaded from: classes21.dex */
public class ExperimentManager {
    public static ISettings LIZ;
    public static volatile C1270520j3f LIZIZ;
    public static volatile Future LIZLLL;
    public static String LJI;
    public static final Map<String, Object> LIZJ = new ConcurrentHashMap();
    public static volatile boolean LJ = false;
    public static volatile boolean LJFF = false;
    public static final Object LJII = new Object();
    public static boolean LJIIIIZZ = false;
    public static final Map<String, String> LJIIIZ = new ConcurrentHashMap();
    public static final Set<String> LJIIJ = new ConcurrentSkipListSet();
    public static final Map<String, String> LJIIJJI = new ConcurrentHashMap();

    public static void LJ() throws ExecutionException, InterruptedException {
        LIZIZ();
        LIZIZ.LIZJ(null);
    }

    public static void LIZIZ() throws ExecutionException, InterruptedException {
        boolean z = LJ;
        if (LIZLLL != null) {
            try {
                LIZLLL.get();
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.dataplatform.ExperimentManager", "checkInitFuture", "java/lang/Exception", ProfileManager.VERSION);
                throw new RuntimeException(e);
            }
        }
        throw new RuntimeException("ExperimentManager has not been init");
    }

    public static void LIZ(Map<String, String> map) {
        boolean z = false;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            Map<String, String> map2 = LJIIIZ;
            if (!TextUtils.equals((CharSequence) ((ConcurrentHashMap) map2).get(key), value)) {
                ((ConcurrentHashMap) map2).put(key, value);
                z = true;
            }
        }
        if (z && LJ) {
            Worker.run(new Runnable() { // from class: X.0j3q
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws ExecutionException, InterruptedException {
                    ExperimentManager.LIZIZ();
                    ExperimentManager.LIZIZ.LIZJ(ExperimentManager.LJIIIZ);
                }
            });
        }
    }

    public static String LIZJ(String str) throws ExecutionException, InterruptedException {
        LIZIZ();
        C1270540j3h c1270540j3h = LIZIZ.LJII;
        c1270540j3h.getClass();
        if (!TextUtils.isEmpty(str)) {
            String str2 = c1270540j3h.LJIIIIZZ.get(str);
            if (!TextUtils.isEmpty(str2)) {
                if (((ConcurrentSkipListSet) c1270540j3h.LIZJ).contains(str2)) {
                    return str2;
                }
                return null;
            }
            Iterator it = ((ConcurrentHashMap) c1270540j3h.LJIIIZ).values().iterator();
            while (it.hasNext()) {
                String str3 = (String) ((Map) it.next()).get(str);
                if (!TextUtils.isEmpty(str3)) {
                    return str3;
                }
            }
            return null;
        }
        return null;
    }

    public static String LIZLLL(String str) throws ExecutionException, InterruptedException {
        LIZIZ();
        C1270540j3h c1270540j3h = LIZIZ.LJII;
        c1270540j3h.getClass();
        if (TextUtils.isEmpty(str) || "0".equals(str)) {
            str = "";
        }
        if (TextUtils.equals(c1270540j3h.LJI, str)) {
            return c1270540j3h.LJII;
        }
        Context context = c1270540j3h.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SP_EXPERIMENT_EXPOSURE_CACHE_");
        sb.append(str);
        return C1270540j3h.LIZJ(C1259900imX.LIZJ(context, StringBuilderCache.release(sb)), c1270540j3h.LIZJ, c1270540j3h.LIZLLL);
    }

    public static void LJFF(String str, Object obj, boolean z, String str2) {
        if (z && obj != null) {
            ((ConcurrentHashMap) LIZJ).put(str, obj);
        }
        ((ConcurrentHashMap) LJIIJJI).put(str, str2);
    }

    public static <T> T getExperimentValue(String str, Type type, T t2, boolean z, boolean z2) {
        return (T) getExperimentValue(str, type, t2, true, z, z2, false, null);
    }

    public static <T> T getExperimentValue(String str, Type type, T t2, boolean z, boolean z2, ClientDataSource<T> clientDataSource) {
        return (T) getExperimentValue(str, type, t2, true, z, z2, false, clientDataSource);
    }

    public static void init(final Application application, final String str, final boolean z, final ISettings iSettings, final ISerializationService iSerializationService, final IExposureService iExposureService, final INetService iNetService) {
        if (!LJ) {
            Object obj = LJII;
            synchronized (obj) {
                if (!LJ) {
                    LIZLLL = Worker.run(new Runnable() { // from class: X.0j3m
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ExperimentManager.LIZIZ = new C1270520j3f(application, str, z, iSerializationService, iExposureService, iNetService, ExperimentManager.LJIIIZ, ExperimentManager.LJIIJ);
                            ISettings iSettings2 = iSettings;
                            ExperimentManager.LIZ = iSettings2;
                            Application application2 = application;
                            ISerializationService iSerializationService2 = iSerializationService;
                            C1270520j3f c1270520j3f = ExperimentManager.LIZIZ;
                            InterfaceC1415205Zb interfaceC1415205Zb = ExperimentPanel.LIZ;
                            if (interfaceC1415205Zb != null) {
                                interfaceC1415205Zb.init(application2, iSettings2, iSerializationService2, c1270520j3f);
                            }
                            ExperimentManager.LJFF = true;
                            if (ExperimentManager.LJI != null) {
                                ExperimentManager.LIZIZ.LJFF(ExperimentManager.LJI);
                            }
                        }
                    });
                    LJ = true;
                }
                obj.notifyAll();
            }
            return;
        }
        if (iSettings != null) {
            LIZ = iSettings;
            C1270520j3f c1270520j3f = LIZIZ;
            InterfaceC1415205Zb interfaceC1415205Zb = ExperimentPanel.LIZ;
            if (interfaceC1415205Zb != null) {
                interfaceC1415205Zb.init(application, iSettings, iSerializationService, c1270520j3f);
            }
        }
    }

    public static <T> T getExperimentValue(String str, Type type, T t2, boolean z, boolean z2, boolean z3, boolean z4, ClientDataSource<T> clientDataSource) throws ExecutionException, InterruptedException {
        T t3;
        T t4;
        LIZIZ();
        if (z2) {
            Map<String, Object> map = LIZJ;
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) map;
            if (concurrentHashMap.containsKey(str) && concurrentHashMap.get(str).getClass() == type) {
                if (z3) {
                    try {
                        C1270520j3f c1270520j3f = LIZIZ;
                        Runnable runnable = (Runnable) ((ConcurrentHashMap) c1270520j3f.LJIIIZ).get(str);
                        if (runnable != null) {
                            ((ConcurrentHashMap) c1270520j3f.LJIIIZ).remove(str);
                            runnable.run();
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.dataplatform.ExperimentManager", "getExperimentValue", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                T t5 = (T) ((ConcurrentHashMap) map).get(str);
                LJFF(str, t5, z2, "sticky");
                return t5;
            }
        }
        if (!z) {
            LJFF(str, t2, z2, "enable");
            return t2;
        }
        InterfaceC1415205Zb interfaceC1415205Zb = ExperimentPanel.LIZ;
        if (interfaceC1415205Zb == null) {
            t3 = null;
        } else {
            t3 = (T) interfaceC1415205Zb.getPanalValue(str, type);
        }
        if (t3 != null) {
            LJFF(str, t3, z2, "panel");
            return t3;
        }
        ISettings iSettings = LIZ;
        if (iSettings != null && (t4 = (T) iSettings.ig(str, type)) != null) {
            LJFF(str, t4, z2, "setting");
            return t4;
        }
        T t6 = (T) LIZIZ.LIZIZ(str, type, z3, z4);
        if (t6 != null) {
            LJFF(str, t6, z2, "libra");
            return t6;
        }
        T t7 = (T) LIZIZ.LIZ(str, clientDataSource, z3);
        if (t7 != null) {
            LJFF(str, t7, z2, "client");
            return t7;
        }
        LJFF(str, t2, z2, "default");
        return t2;
    }
}
