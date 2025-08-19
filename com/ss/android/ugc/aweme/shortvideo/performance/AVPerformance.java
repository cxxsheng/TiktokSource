package com.ss.android.ugc.aweme.shortvideo.performance;

import X.C0RK8;
import X.C1DSV;
import X.C1G59;
import X.C2238941CdN;
import X.C2268221DjV;
import X.C2325508x8;
import android.content.Context;
import android.os.Handler;
import android.os.Message;
import androidx.core.os.TraceCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.performance.PerformanceMonitor;
import com.ss.android.ugc.aweme.services.performance.IAVPerformance;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.tools.utils.FileUtils;
import defpackage.PerformanceTestWriteLogExperiment;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS136S1000000_48;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class AVPerformance implements Handler.Callback, IAVPerformance {
    public static boolean c;
    public static final AVPerformance a = new AVPerformance();
    public static final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(520));
    public static final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(598));
    public static final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(518));
    public static final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(519));

    @Override // com.ss.android.ugc.aweme.services.performance.IAVPerformance
    public final void enter(Context context, String scene) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scene, "scene");
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            LIZ(message);
            StackCarrier.restore();
            return false;
        } catch (Throwable th) {
            StackCarrier.restore();
            throw th;
        }
    }

    @Override // com.ss.android.ugc.aweme.services.performance.IAVPerformance
    public final void leave(Context context, String scene) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scene, "scene");
    }

    @Override // com.ss.android.ugc.aweme.services.performance.IAVPerformance
    public final void pause(Context context, String scene, String str, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scene, "scene");
    }

    @Override // com.ss.android.ugc.aweme.services.performance.IAVPerformance
    public final void recordPerformanceLog(String eventName, Function0<? extends Map<String, String>> logProvider) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(logProvider, "logProvider");
    }

    public static void LJIIIIZZ(Message message) {
        C2238941CdN c2238941CdN;
        ArrayList arrayList;
        Object obj = message.obj;
        if ((obj instanceof C2238941CdN) && (c2238941CdN = (C2238941CdN) obj) != null && (arrayList = (ArrayList) ((HashMap) f.getValue()).get(c2238941CdN.LIZIZ)) != null && !LIZJ(c2238941CdN, arrayList)) {
            arrayList.add(c2238941CdN);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c2238941CdN.LIZIZ);
            sb.append(":Step:");
            sb.append(c2238941CdN.LIZLLL);
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[AVPerformance:step] sectionName: ");
            sb2.append(strRelease);
            C1DSV.LIZ(StringBuilderCache.release(sb2));
            try {
                TraceCompat.beginSection(strRelease);
            } finally {
                TraceCompat.endSection();
            }
        }
    }

    public static void LIZ(Message msg) {
        C2238941CdN c2238941CdN;
        Intrinsics.checkNotNullParameter(msg, "msg");
        switch (msg.what) {
            case 1:
                LJI(msg);
                break;
            case 2:
                LJIIIIZZ(msg);
                break;
            case 3:
                LIZIZ(msg);
                break;
            case 4:
                LJI(msg);
                break;
            case 5:
                LJIIIIZZ(msg);
                break;
            case 6:
                Object obj = msg.obj;
                if ((obj instanceof C2238941CdN) && (c2238941CdN = (C2238941CdN) obj) != null) {
                    PerformanceMonitor performanceMonitor = c2238941CdN.LJ;
                    if (performanceMonitor == null) {
                        LIZIZ(msg);
                        break;
                    } else {
                        String str = c2238941CdN.LIZLLL;
                        ArrayList arrayList = (ArrayList) ((HashMap) f.getValue()).get(c2238941CdN.LIZIZ);
                        if (arrayList != null) {
                            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                arrayList2.add(((C2238941CdN) it.next()).LIZLLL);
                            }
                            ArrayList arrayList3 = new ArrayList(performanceMonitor.RO());
                            arrayList3.remove(str);
                            if (arrayList2.containsAll(arrayList3)) {
                                LIZIZ(msg);
                                break;
                            } else {
                                LJIIIIZZ(msg);
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }

    public static void LJI(Message message) {
        C2238941CdN c2238941CdN;
        Object obj = message.obj;
        if ((obj instanceof C2238941CdN) && (c2238941CdN = (C2238941CdN) obj) != null) {
            Lazy lazy = f;
            ArrayList arrayList = (ArrayList) ((HashMap) lazy.getValue()).get(c2238941CdN.LIZIZ);
            if (arrayList == null) {
                HashMap map = (HashMap) lazy.getValue();
                String str = c2238941CdN.LIZIZ;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(c2238941CdN);
                map.put(str, arrayList2);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(c2238941CdN.LIZIZ);
                sb.append(':');
                sb.append(c2238941CdN.LIZLLL);
                String strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[AVPerformance:start] sectionName1: ");
                sb2.append(strRelease);
                C1DSV.LIZ(StringBuilderCache.release(sb2));
                try {
                    TraceCompat.beginSection(strRelease);
                    return;
                } finally {
                }
            }
            if (!LIZJ(c2238941CdN, arrayList)) {
                arrayList.add(c2238941CdN);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(c2238941CdN.LIZIZ);
                sb3.append(":Start:");
                sb3.append(c2238941CdN.LIZLLL);
                String strRelease2 = StringBuilderCache.release(sb3);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("[AVPerformance:start] sectionName2: ");
                sb4.append(strRelease2);
                C1DSV.LIZ(StringBuilderCache.release(sb4));
                try {
                    TraceCompat.beginSection(strRelease2);
                } finally {
                }
            }
        }
    }

    public static void LJIIIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((DateFormat) d.getValue()).format(new Date(System.currentTimeMillis())));
        sb.append(" KoopaPerformanceLog ");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(C2268221DjV.LIZIZ()));
        sb2.append("/tools_perf.log");
        String strRelease2 = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[AVPerformance:writeLog2SDCard] filePath: ");
        sb3.append(strRelease2);
        C1DSV.LIZ(StringBuilderCache.release(sb3));
        File fileLJII = FileUtils.LJII(strRelease2, true);
        if (fileLJII == null) {
            C1DSV.LIZIZ("[AVPerformance:writeLog2SDCard] create file failed");
            return;
        }
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileLJII, c)));
            Throwable th = null;
            try {
                bufferedWriter.write(strRelease);
                bufferedWriter.newLine();
                bufferedWriter.flush();
                if (!c) {
                    c = true;
                }
                CloseableKt.closeFinally(bufferedWriter, null);
            } finally {
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.pe.avp3", "wrlog12sdcar", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("[AVPerformance:writeLog2SDCard] exception: ");
            sb4.append(e2.getMessage());
            C1DSV.LIZIZ(StringBuilderCache.release(sb4));
        }
    }

    public static void LIZIZ(Message message) {
        C2238941CdN c2238941CdN;
        ArrayList arrayList;
        Object obj = message.obj;
        if (!(obj instanceof C2238941CdN) || (c2238941CdN = (C2238941CdN) obj) == null || (arrayList = (ArrayList) ((HashMap) f.getValue()).remove(c2238941CdN.LIZIZ)) == null) {
            return;
        }
        arrayList.add(c2238941CdN);
        if (arrayList.size() <= 1) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c2238941CdN.LIZIZ);
        sb.append(":End:");
        sb.append(c2238941CdN.LIZLLL);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[AVPerformance:end] sectionName: ");
        sb2.append(strRelease);
        C1DSV.LIZ(StringBuilderCache.release(sb2));
        try {
            TraceCompat.beginSection(strRelease);
            TraceCompat.endSection();
            EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
            Iterator it = arrayList.iterator();
            int i = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C2238941CdN c2238941CdN2 = (C2238941CdN) next;
                if (i != arrayList.size() - 1) {
                    long j = ((C2238941CdN) arrayList.get(i2)).LIZ - c2238941CdN2.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("step");
                    sb3.append(i2);
                    eventJsonBuilderNewBuilder.addValuePair(StringBuilderCache.release(sb3), Long.valueOf(j));
                }
                i = i2;
            }
            eventJsonBuilderNewBuilder.addValuePair("totaltime", Long.valueOf(((C2238941CdN) arrayList.get(arrayList.size() - 1)).LIZ - ((C2238941CdN) arrayList.get(0)).LIZ));
            eventJsonBuilderNewBuilder.addValuePair("totalstep", Integer.valueOf(arrayList.size()));
            if (StringUtilsKt.isNonNullOrEmpty(((C2238941CdN) arrayList.get(arrayList.size() - 1)).LIZJ)) {
                eventJsonBuilderNewBuilder.addValuePair("subType", ((C2238941CdN) arrayList.get(arrayList.size() - 1)).LIZJ);
            } else {
                eventJsonBuilderNewBuilder.addValuePair("subType", ((C2238941CdN) arrayList.get(0)).LIZJ);
            }
            Map<String, String> map = ((C2238941CdN) arrayList.get(arrayList.size() - 1)).LJFF;
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    eventJsonBuilderNewBuilder.addValuePair(entry.getKey(), entry.getValue());
                }
            }
            eventJsonBuilderNewBuilder.addValuePair("type", c2238941CdN.LIZIZ);
            Lazy lazy = e;
            Object obj2 = ((HashMap) lazy.getValue()).get(c2238941CdN.LIZIZ);
            Boolean bool = Boolean.FALSE;
            if (Intrinsics.areEqual(obj2, bool)) {
                eventJsonBuilderNewBuilder.addValuePair("cold_start", bool);
            } else {
                eventJsonBuilderNewBuilder.addValuePair("cold_start", Boolean.TRUE);
                ((HashMap) lazy.getValue()).put(c2238941CdN.LIZIZ, bool);
            }
            PerformanceMonitor performanceMonitor = c2238941CdN.LJ;
            if (performanceMonitor != null) {
                eventJsonBuilderNewBuilder.addValuePair("content_type", performanceMonitor.getContentType());
                eventJsonBuilderNewBuilder.addValuePair("content_source", performanceMonitor.getContentSource());
                eventJsonBuilderNewBuilder.addValuePair("enter_from", performanceMonitor.getEnterFrom());
                eventJsonBuilderNewBuilder.addValuePair("shoot_way", performanceMonitor.getShootWay());
                eventJsonBuilderNewBuilder.addValuePair("album_choose_scene", Integer.valueOf(performanceMonitor.iS()));
                eventJsonBuilderNewBuilder.addValuePair("creation_id", performanceMonitor.getCreationId());
            }
            JSONObject jSONObjectBuild = eventJsonBuilderNewBuilder.build();
            CreativeMonitorExperiment.LJIIJJI(c2238941CdN.LIZIZ, jSONObjectBuild);
            CreativeMonitorExperiment.LJII("tool_performance_operation_cost_time", new ALambdaS893S0100000_9(jSONObjectBuild, 556));
            if (PerformanceTestWriteLogExperiment.enabled()) {
                StringBuilder sb4 = new StringBuilder("=================Start====================\n");
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("av-performance: eventName = ");
                sb5.append(c2238941CdN.LIZIZ);
                sb5.append('\n');
                sb4.append(StringBuilderCache.release(sb5));
                Iterator it2 = arrayList.iterator();
                int i3 = 0;
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    C2238941CdN c2238941CdN3 = (C2238941CdN) next2;
                    if (i3 == arrayList.size() - 1) {
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("totalTime = ");
                        sb6.append(c2238941CdN3.LIZ - ((C2238941CdN) arrayList.get(0)).LIZ);
                        sb6.append('\n');
                        sb4.append(StringBuilderCache.release(sb6));
                    } else {
                        long j2 = ((C2238941CdN) arrayList.get(i4)).LIZ - c2238941CdN3.LIZ;
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("step");
                        sb7.append(i4);
                        sb7.append(": ");
                        sb7.append(c2238941CdN3.LIZLLL);
                        sb7.append(" => ");
                        sb7.append(((C2238941CdN) arrayList.get(i4)).LIZLLL);
                        sb7.append(", costTime = ");
                        sb7.append(j2);
                        sb7.append('\n');
                        sb4.append(StringBuilderCache.release(sb7));
                    }
                    i3 = i4;
                }
                sb4.append("=================End====================");
                String string = sb4.toString();
                if (string != null) {
                    C1G59.LJIILIIL(C0RK8.LIZIZ, string);
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator it3 = arrayList.iterator();
                int i5 = 0;
                while (it3.hasNext()) {
                    Object next3 = it3.next();
                    int i6 = i5 + 1;
                    if (i5 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    C2238941CdN c2238941CdN4 = (C2238941CdN) next3;
                    if (i5 != arrayList.size() - 1) {
                        Long lValueOf = Long.valueOf(((C2238941CdN) arrayList.get(i6)).LIZ - c2238941CdN4.LIZ);
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append("step");
                        sb8.append(i6);
                        sb8.append(": ");
                        sb8.append(c2238941CdN4.LIZLLL);
                        sb8.append("_2_");
                        sb8.append(((C2238941CdN) arrayList.get(i6)).LIZLLL);
                        linkedHashMap.put(StringBuilderCache.release(sb8), lValueOf);
                    }
                    i5 = i6;
                }
                String strLIZJ = C2325508x8.LIZJ(MapsKt__MapsKt.mutableMapOf(new Pair(c2238941CdN.LIZIZ, linkedHashMap)));
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append("KoopaPerformanceLog ");
                sb9.append(strLIZJ);
                String strRelease2 = StringBuilderCache.release(sb9);
                if (strRelease2 != null) {
                    C1G59.LJIILIIL(C0RK8.LIZIZ, strRelease2);
                }
                ALambdaS136S1000000_48 aLambdaS136S1000000_48 = new ALambdaS136S1000000_48(strLIZJ, 6);
                File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(C2268221DjV.LIZIZ(), "koopa_save_log.conf");
                if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir != null && FileUtils.LIZJ(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.getPath())) {
                    aLambdaS136S1000000_48.invoke();
                }
            }
            arrayList.clear();
        } catch (Throwable th) {
            TraceCompat.endSection();
            throw th;
        }
    }

    @Override // com.ss.android.ugc.aweme.services.performance.IAVPerformance
    public final void end(PerformanceMonitor performanceMonitor, String str) {
        Intrinsics.checkNotNullParameter(performanceMonitor, "performanceMonitor");
        end(performanceMonitor, "", str);
    }

    public static boolean LIZJ(C2238941CdN c2238941CdN, List list) {
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((C2238941CdN) it.next()).LIZLLL, c2238941CdN.LIZLLL)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.performance.IAVPerformance
    public final void start(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        getClass();
        LJ(str, "", str2, null, 1, null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[AVPerformance:start] eventName: ");
        sb.append(str);
        sb.append(", eventStepName: ");
        sb.append(str2);
        C1DSV.LIZ(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.services.performance.IAVPerformance
    public final void step(PerformanceMonitor performanceMonitor, String str) {
        Intrinsics.checkNotNullParameter(performanceMonitor, "performanceMonitor");
        if (str == null) {
            return;
        }
        String type = performanceMonitor.getType();
        getClass();
        LJ(type, "", str, performanceMonitor, 5, null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[AVPerformance:step] eventName: ");
        sb.append(performanceMonitor.getType());
        sb.append(", eventStepName: ");
        sb.append(str);
        C1DSV.LIZ(StringBuilderCache.release(sb));
    }

    public static void LIZLLL(String eventName, Function0 logProvider) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(logProvider, "logProvider");
        if (PerformanceTestWriteLogExperiment.enabled()) {
            HashMap map = new HashMap();
            map.put(eventName, logProvider.invoke());
            String strLIZJ = C2325508x8.LIZJ(map);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("KoopaPerformanceLog ");
            sb.append(strLIZJ);
            String strRelease = StringBuilderCache.release(sb);
            if (strRelease != null) {
                C1G59.LJIILIIL(C0RK8.LIZIZ, strRelease);
            }
            ALambdaS136S1000000_48 aLambdaS136S1000000_48 = new ALambdaS136S1000000_48(strLIZJ, 7);
            File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(C2268221DjV.LIZIZ(), "koopa_save_log.conf");
            if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir != null && FileUtils.LIZJ(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.getPath())) {
                aLambdaS136S1000000_48.invoke();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.services.performance.IAVPerformance
    public final void start(PerformanceMonitor performanceMonitor, String str) {
        Intrinsics.checkNotNullParameter(performanceMonitor, "performanceMonitor");
        if (str == null) {
            return;
        }
        String type = performanceMonitor.getType();
        String subType = performanceMonitor.getSubType();
        getClass();
        LJ(type, subType, str, performanceMonitor, 4, null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[AVPerformance:start] eventName: ");
        sb.append(performanceMonitor.getType());
        sb.append(", subEventName: ");
        sb.append(performanceMonitor.getSubType());
        sb.append(", eventStepName: ");
        sb.append(str);
        C1DSV.LIZ(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.services.performance.IAVPerformance
    public final void step(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        getClass();
        LJ(str, "", str2, null, 2, null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[AVPerformance:step] eventName: ");
        sb.append(str);
        sb.append(", eventStepName: ");
        sb.append(str2);
        C1DSV.LIZ(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.services.performance.IAVPerformance
    public final void end(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        getClass();
        LJ(str, "", str2, null, 3, null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[AVPerformance:end] eventName: ");
        sb.append(str);
        sb.append(", eventStepName: ");
        sb.append(str2);
        C1DSV.LIZ(StringBuilderCache.release(sb));
    }

    public final void LJII(String str, String str2, String str3) {
        if (str == null || str2 == null || str3 == null) {
            return;
        }
        getClass();
        LJ(str, str2, str3, null, 1, null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[AVPerformance:start] eventName: ");
        sb.append(str);
        sb.append(", eventStepName: ");
        sb.append(str3);
        C1DSV.LIZ(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.services.performance.IAVPerformance
    public final void end(PerformanceMonitor performanceMonitor, String subEventName, String str) {
        Intrinsics.checkNotNullParameter(performanceMonitor, "performanceMonitor");
        Intrinsics.checkNotNullParameter(subEventName, "subEventName");
        if (str == null) {
            return;
        }
        String type = performanceMonitor.getType();
        getClass();
        LJ(type, subEventName, str, performanceMonitor, 6, null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[AVPerformance:end] eventName: ");
        sb.append(performanceMonitor.getType());
        sb.append(", eventStepName: ");
        sb.append(str);
        C1DSV.LIZ(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.services.performance.IAVPerformance
    public final void end(String str, String str2, String str3) {
        String str4 = str2;
        if (str == null || str3 == null) {
            return;
        }
        if (str4 == null) {
            str4 = "";
        }
        getClass();
        LJ(str, str4, str3, null, 3, null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[AVPerformance:end] eventName: ");
        sb.append(str);
        sb.append(", eventStepName: ");
        sb.append(str3);
        C1DSV.LIZ(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.services.performance.IAVPerformance
    public final void end(String str, String str2, Map<String, String> map) {
        if (str == null || str2 == null) {
            return;
        }
        LJ(str, "", str2, null, 3, map);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[AVPerformance:end] eventName: ");
        sb.append(str);
        sb.append(", eventStepName: ");
        sb.append(str2);
        C1DSV.LIZ(StringBuilderCache.release(sb));
    }

    public static void LJ(String str, String str2, String str3, PerformanceMonitor performanceMonitor, int i, Map map) {
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TraceMsg:");
            sb.append(str);
            sb.append(':');
            sb.append(str2);
            sb.append(':');
            sb.append(str3);
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[AVPerformance:sendMessage] sectionName: ");
            sb2.append(strRelease);
            C1DSV.LIZ(StringBuilderCache.release(sb2));
            TraceCompat.beginSection(strRelease);
            Handler handler = (Handler) b.getValue();
            Message messageObtain = Message.obtain();
            messageObtain.what = i;
            messageObtain.obj = new C2238941CdN(System.currentTimeMillis(), str, str2, str3, performanceMonitor, map);
            handler.sendMessage(messageObtain);
        } finally {
            TraceCompat.endSection();
        }
    }
}
