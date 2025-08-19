package com.ss.android.ugc.aweme.homepage.monitor;

import X.C1288230jWE;
import X.C1BRC;
import android.os.SystemClock;
import com.bytedance.apm.perf.PerfCollectUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.api.IHomepageMonitorService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.homepage.experiment.HomepageTabFpsMonitorExp;
import com.ss.android.ugc.aweme.homepage.experiment.HomepageTabMemoryMonitorExp;
import com.ss.android.ugc.aweme.homepage.log.PLog;
import com.ss.android.ugc.aweme.log.ab.HpHomeLogPerformanceOptExp;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.FpsMonitor;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class HomepageMonitorServiceImpl implements IHomepageMonitorService {
    public static volatile HomepageMonitorServiceImpl LJ;
    public final HashMap<String, String> LIZ = new HashMap<>();
    public final HashMap<String, Long> LIZIZ = new HashMap<>();
    public final Set<String> LIZJ = new LinkedHashSet();
    public final C1288230jWE LIZLLL;

    public static HomepageMonitorServiceImpl LJ() {
        if (LJ == null) {
            synchronized (HomepageMonitorServiceImpl.class) {
                if (LJ == null) {
                    LJ = new HomepageMonitorServiceImpl();
                }
            }
        }
        return LJ;
    }

    public HomepageMonitorServiceImpl() {
        C1288230jWE c1288230jWE;
        TransmitHandler transmitHandler = C1288230jWE.LJ;
        if (((Boolean) HomepageTabMemoryMonitorExp.LIZ.getValue()).booleanValue()) {
            c1288230jWE = new C1288230jWE();
        } else {
            c1288230jWE = null;
        }
        this.LIZLLL = c1288230jWE;
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageMonitorService
    public final boolean LIZIZ(String tabName) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        return this.LIZJ.contains(tabName);
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageMonitorService
    public final void LIZJ(String tabName) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        if (!((Boolean) HomepageTabMemoryMonitorExp.LIZ.getValue()).booleanValue()) {
            C1BRC c1brc = C1BRC.LIZIZ;
            if (!HpHomeLogPerformanceOptExp.LIZ()) {
                c1brc.getClass();
                PLog.LJFF("HomepageMonitorService", "HomepageTabMemoryMonitorExp not open");
                return;
            }
            return;
        }
        C1BRC c1brc2 = C1BRC.LIZIZ;
        if (!HpHomeLogPerformanceOptExp.LIZ()) {
            c1brc2.getClass();
            PLog.LJFF("HomepageMonitorService", "recordMemory");
        }
        final C1288230jWE c1288230jWE = this.LIZLLL;
        if (c1288230jWE != null && !c1288230jWE.LIZ) {
            c1288230jWE.LIZIZ = tabName;
            c1288230jWE.LIZ = true;
            ThreadPoolHelper.getDefaultExecutor().execute(new Runnable() { // from class: X.0jWC
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1288230jWE c1288230jWE2 = c1288230jWE;
                    c1288230jWE2.getClass();
                    c1288230jWE2.LIZJ = PerfCollectUtils.getMemory(AppContextManager.INSTANCE.getApplicationContext());
                }
            });
            C1288230jWE.LJ.postDelayed(c1288230jWE.LIZLLL, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.api.IHomepageMonitorService
    public final void LIZLLL(String target) {
        Intrinsics.checkNotNullParameter(target, "target");
        Set<Map.Entry<String, String>> setEntrySet = this.LIZ.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        Iterator<T> it = setEntrySet.iterator();
        Object key = "";
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (Intrinsics.areEqual(entry.getValue(), target)) {
                key = entry.getKey();
            }
        }
        CharSequence charSequence = (CharSequence) key;
        if (charSequence != null && charSequence.length() != 0) {
            this.LIZ.put(key, "");
            Long l = this.LIZIZ.get(target);
            if (l != null) {
                long jLongValue = l.longValue();
                if (jLongValue > 0) {
                    String scene = (String) key;
                    long jUptimeMillis = SystemClock.uptimeMillis() - jLongValue;
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, scene);
                    eventMapBuilderNewBuilder.appendParam("duration", jUptimeMillis);
                    eventMapBuilderNewBuilder.appendParam("tab_name", target);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("home_tab_duration", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.monitor.HomepageMonitorMobHelper", "com.ss.android.ugc.aweme.homepage.monitor.HomepageMonitorMobHelper", "mobDuration", "(Ljava/lang/String;Ljava/lang/String;J)V", ProfileManager.VERSION);
                }
            }
            if (!HomepageTabFpsMonitorExp.LIZ()) {
                C1BRC c1brc = C1BRC.LIZIZ;
                if (!HpHomeLogPerformanceOptExp.LIZ()) {
                    c1brc.getClass();
                    PLog.LJFF("HomepageMonitorService", "HomepageTabFpsMonitorExp not open");
                    return;
                }
                return;
            }
            boolean zLIZIZ = LIZIZ(target);
            if (!zLIZIZ) {
                this.LIZJ.add(target);
            }
            C1BRC c1brc2 = C1BRC.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stopMonitor: scene:");
            String str = (String) key;
            sb.append(str);
            sb.append(" horizontal_slide_tab_name:");
            sb.append(target);
            sb.append(", is_first_horizontal_slide:");
            boolean z = !zLIZIZ;
            sb.append(z);
            c1brc2.LIZLLL("HomepageMonitorService", StringBuilderCache.release(sb));
            FpsMonitor fpsMonitorCreate = FpsMonitorFactory.Companion.create(str);
            fpsMonitorCreate.putExtra("horizontal_slide_tab_name", target);
            fpsMonitorCreate.putExtra("is_first_horizontal_slide", Boolean.valueOf(z));
            fpsMonitorCreate.stop();
            return;
        }
        this.LIZJ.add(target);
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageMonitorService
    public final void LIZ(String tabName, String scene, String str) {
        boolean z;
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (scene.length() == 0) {
            return;
        }
        String str2 = this.LIZ.get(scene);
        if (str2 == null) {
            str2 = "";
        }
        this.LIZ.put(scene, tabName);
        this.LIZIZ.put(tabName, Long.valueOf(SystemClock.uptimeMillis()));
        if (!HomepageTabFpsMonitorExp.LIZ()) {
            C1BRC c1brc = C1BRC.LIZIZ;
            if (!HpHomeLogPerformanceOptExp.LIZ()) {
                c1brc.getClass();
                PLog.LJFF("HomepageMonitorService", "HomepageTabFpsMonitorExp not open");
                return;
            }
            return;
        }
        FpsMonitor fpsMonitorCreate = FpsMonitorFactory.Companion.create(scene);
        C1BRC c1brc2 = C1BRC.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startMonitor:");
        sb.append(str2);
        sb.append(", ");
        sb.append(tabName);
        c1brc2.LIZLLL("HomepageMonitorService", StringBuilderCache.release(sb));
        if (str2.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z && !Intrinsics.areEqual(str2, tabName)) {
            this.LIZJ.add(str2);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("startMonitor: scene:");
            sb2.append(scene);
            sb2.append(", data_type:");
            sb2.append("extra_main_top_tab_click_ignore");
            c1brc2.LIZLLL("HomepageMonitorService", StringBuilderCache.release(sb2));
            fpsMonitorCreate.putExtra("data_type", "extra_main_top_tab_click_ignore");
            fpsMonitorCreate.stop();
        }
        if (str != null && str.length() > 0) {
            fpsMonitorCreate.putExtra("last_tab_name", str);
        }
        fpsMonitorCreate.putExtra("data_type", "");
        fpsMonitorCreate.start();
    }
}
