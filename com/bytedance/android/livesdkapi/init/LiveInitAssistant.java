package com.bytedance.android.livesdkapi.init;

import X.C14YB;
import X.C20458614uj;
import X.C20458914um;
import X.C21254417zn;
import X.InterfaceC1879030yt8;
import android.os.SystemClock;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.init.LiveInitAssistant;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class LiveInitAssistant {
    public static C20458914um LJ;
    public static InterfaceC1879030yt8 LJIIIIZZ;
    public static boolean LJIIIZ;
    public static volatile boolean LJIIJJI;
    public static volatile boolean LJIIL;
    public static volatile boolean LJIILIIL;
    public static volatile boolean LJIILJJIL;
    public static final LiveInitAssistant INSTANCE = new LiveInitAssistant();
    public static final ConcurrentHashMap<String, String> LIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, C14YB> LIZIZ = new ConcurrentHashMap<>();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(29));
    public static final ConcurrentSkipListSet<String> LIZLLL = new ConcurrentSkipListSet<>();
    public static LiveInitializeSettingConfig LJFF = new LiveInitializeSettingConfig();
    public static LiveInitLoggerConfig LJI = new LiveInitLoggerConfig();
    public static C21254417zn LJII = new C21254417zn();
    public static final CopyOnWriteArrayList<String> LJIIJ = new CopyOnWriteArrayList<>();
    public static final Lazy LJIILL = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(28));

    public final Executor getInitExecutor() {
        return null;
    }

    public final int getInitThreadSize() {
        return 0;
    }

    public final boolean getEnablePreInit() {
        return LJIIL;
    }

    public boolean isInitFinish() {
        return LJIILJJIL;
    }

    public LiveInitializeSettingConfig optimizeConfig() {
        return LJFF;
    }

    public static void LIZ() {
        ServiceManager.LIZJ = null;
        LIZ.clear();
        LIZIZ.clear();
        LIZLLL.clear();
        ((C20458614uj) LIZJ.getValue()).LIZ.clear();
    }

    public static void LIZJ() {
        if (LJIIIZ) {
            return;
        }
        if (!LJI.LIZIZ()) {
            LIZ();
            return;
        }
        if (!LJIILIIL && LJIILJJIL) {
            if (LJI.LIZJ() && !((C20458614uj) LIZJ.getValue()).LIZIZ) {
                return;
            }
            final LiveInitLoggerConfig liveInitLoggerConfig = LJI;
            C20458914um c20458914um = LJ;
            if (c20458914um != null && c20458914um.LIZLLL == c20458914um.LJFF) {
                c20458914um.LJFF = SystemClock.elapsedRealtime();
            }
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "LiveInitAssistant_postReport");
            transmitHandler.postDelayed(new Runnable() { // from class: X.14ul
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    long j;
                    ConcurrentHashMap<String, C14YB> concurrentHashMap = LiveInitAssistant.LIZIZ;
                    if (!concurrentHashMap.isEmpty()) {
                        Collection<C14YB> collectionValues = concurrentHashMap.values();
                        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                        for (C14YB c14yb : collectionValues) {
                            LiveInitAssistant.LIZ.put(c14yb.LIZ, String.valueOf(c14yb.LIZJ));
                        }
                    }
                    if (!LiveInitAssistant.LIZLLL.isEmpty()) {
                        Iterator<String> it = liveInitLoggerConfig.LJI().iterator();
                        while (it.hasNext()) {
                            LiveInitAssistant.LIZLLL.remove(it.next());
                        }
                        LiveInitAssistant.LIZ.put("get_service_npe_error_list", CollectionsKt___CollectionsKt.joinToString$default(LiveInitAssistant.LIZLLL, null, null, null, 0, null, null, 63, null));
                    }
                    C20458914um c20458914um2 = LiveInitAssistant.LJ;
                    if (c20458914um2 != null) {
                        ConcurrentHashMap<String, String> map = LiveInitAssistant.LIZ;
                        Intrinsics.checkNotNullParameter(map, "map");
                        map.put(Scene.SCENE_SERVICE, c20458914um2.LIZ);
                        map.put("page_type", String.valueOf(c20458914um2.LIZIZ));
                        map.put("card_position", String.valueOf(c20458914um2.LIZJ));
                        long j2 = c20458914um2.LIZLLL;
                        long j3 = c20458914um2.LJFF;
                        if (j2 != j3) {
                            map.put("scene_wait_duration", String.valueOf(j3 - c20458914um2.LJ));
                        }
                    }
                    ConcurrentHashMap<String, String> concurrentHashMap2 = LiveInitAssistant.LIZ;
                    LiveInitAssistant.INSTANCE.getClass();
                    C20458614uj c20458614uj = (C20458614uj) LiveInitAssistant.LIZJ.getValue();
                    c20458614uj.getClass();
                    HashMap map2 = new HashMap();
                    Iterator<C20458714uk> it2 = c20458614uj.LIZ.iterator();
                    while (it2.hasNext()) {
                        C20458714uk next = it2.next();
                        String str = next.LIZ;
                        Locale ROOT = Locale.ROOT;
                        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                        String lowerCase = str.toLowerCase(ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(lowerCase);
                        sb.append("_schedule_duration");
                        map2.put(StringBuilderCache.release(sb), String.valueOf(next.LIZJ));
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(lowerCase);
                        sb2.append("_schedule_thread_count");
                        map2.put(StringBuilderCache.release(sb2), String.valueOf(next.LIZLLL.size()));
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(lowerCase);
                        sb3.append("_schedule_task_count");
                        map2.put(StringBuilderCache.release(sb3), String.valueOf(next.LJ.size()));
                        Iterator<C14Y4> it3 = next.LJ.iterator();
                        while (it3.hasNext()) {
                            C14Y4 next2 = it3.next();
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append(lowerCase);
                            sb4.append('_');
                            String str2 = next2.LIZ;
                            Locale ROOT2 = Locale.ROOT;
                            Intrinsics.checkNotNullExpressionValue(ROOT2, "ROOT");
                            String lowerCase2 = str2.toLowerCase(ROOT2);
                            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                            sb4.append(lowerCase2);
                            sb4.append("_duration");
                            map2.put(StringBuilderCache.release(sb4), String.valueOf(next2.LIZJ));
                        }
                    }
                    concurrentHashMap2.putAll(map2);
                    LiveInitAssistant.INSTANCE.getClass();
                    ConcurrentHashMap<String, C14YB> concurrentHashMap3 = LiveInitAssistant.LIZIZ;
                    C14YB c14yb2 = concurrentHashMap3.get("pre_init_duration");
                    long j4 = 0;
                    if (c14yb2 != null) {
                        j = c14yb2.LIZJ;
                    } else {
                        j = 0;
                    }
                    C14YB c14yb3 = concurrentHashMap3.get("init_duration");
                    if (c14yb3 != null) {
                        j4 = c14yb3.LIZJ;
                    }
                    ConcurrentHashMap<String, String> concurrentHashMap4 = LiveInitAssistant.LIZ;
                    concurrentHashMap4.put("init_total_duration", String.valueOf(j + j4));
                    concurrentHashMap4.put("newinit_thread_count", String.valueOf(LiveInitAssistant.LJIIJ.size()));
                    ILiveService liveService = TTLiveService.getLiveService();
                    if (liveService != null) {
                        liveService.sendLog("livesdk_init_monitor", concurrentHashMap4, new Object[0]);
                    }
                    LiveInitAssistant.LIZ();
                }
            }, liveInitLoggerConfig.LJII());
            LJIILIIL = true;
        }
    }

    public final void listenTaskExecute(ILiveInitTaskController taskController) {
        Intrinsics.checkNotNullParameter(taskController, "taskController");
        taskController.setInitTaskListener((C20458614uj) LIZJ.getValue());
    }

    public void markTimeStart(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        ConcurrentHashMap<String, C14YB> concurrentHashMap = LIZIZ;
        C14YB c14yb = concurrentHashMap.get(name);
        if (c14yb == null) {
            c14yb = new C14YB();
            c14yb.LIZ = name;
            concurrentHashMap.put(name, c14yb);
        }
        c14yb.LIZIZ = System.currentTimeMillis();
    }

    public void markTimeEnd(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        C14YB c14yb = LIZIZ.get(name);
        if (c14yb != null) {
            c14yb.LIZJ = System.currentTimeMillis() - c14yb.LIZIZ;
            if (name.equals("init_duration")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(name);
                sb.append("  duration  =  ");
                sb.append(c14yb.LIZJ);
                ALogger.i("LiveInitExecutor_", StringBuilderCache.release(sb));
            }
        }
    }

    public static void LIZIZ(String name) {
        InterfaceC1879030yt8 interfaceC1879030yt8;
        Intrinsics.checkNotNullParameter(name, "name");
        ConcurrentHashMap<String, String> concurrentHashMap = LIZ;
        concurrentHashMap.put(name, "true");
        if (!LJI.LIZ()) {
            return;
        }
        try {
            if (new Random().nextInt(100) < LJI.LJFF()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(name);
                sb.append("_stack");
                String strRelease = StringBuilderCache.release(sb);
                if (LJI.LJ()) {
                    String stackTraceString = Log.getStackTraceString(new Throwable());
                    Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
                    String strSubstring = stackTraceString.substring(0, LJI.LJIIIIZZ());
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    concurrentHashMap.put(strRelease, strSubstring);
                }
                if (LJI.LIZLLL() && (interfaceC1879030yt8 = LJIIIIZZ) != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("live_init_error_");
                    sb2.append(name);
                    RuntimeException runtimeException = new RuntimeException(StringBuilderCache.release(sb2));
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("live_init_error_");
                    sb3.append(name);
                    String strRelease2 = StringBuilderCache.release(sb3);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry<String, String> entry : concurrentHashMap.entrySet()) {
                        if (!entry.getKey().equals(strRelease)) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    interfaceC1879030yt8.LIZ(runtimeException, strRelease2, linkedHashMap);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv4.ini.liv498", "marer", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public void markInfo(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        LIZ.put(key, value);
    }

    public final synchronized void LIZLLL(LiveInitializeSettingConfig optimizeConfig, LiveInitLoggerConfig loggerConfig, C21254417zn initConfig) {
        Intrinsics.checkNotNullParameter(optimizeConfig, "optimizeConfig");
        Intrinsics.checkNotNullParameter(loggerConfig, "loggerConfig");
        Intrinsics.checkNotNullParameter(initConfig, "initConfig");
        if (LJIIJJI) {
            return;
        }
        LJIIJJI = true;
        LJI = loggerConfig;
        LJFF = optimizeConfig;
        LJII = initConfig;
    }
}
