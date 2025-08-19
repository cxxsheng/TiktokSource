package com.ss.android.ugc.aweme.main;

import X.C120C;
import X.C1258750ikg;
import X.C1261570ipE;
import X.C1270170j36;
import X.C1270180j37;
import X.C1270200j39;
import X.C1281950jM6;
import X.C1282220jMX;
import X.C1283190jO6;
import X.C2064207w5;
import X.C2064707wA;
import X.C2178041A5v;
import X.C664002bj;
import Y.AConsumerS106S0100000_19;
import android.app.Activity;
import android.util.Pair;
import com.bytedance.apm6.cpu.ApmCpuManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.BuiltinFetcher;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.libcore.perfcollector.ScalpelMemoryPerfCollector;
import com.bytedance.lightleakcananry.LightLeakCanary;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.FeedbackOptAB;
import com.ss.android.ugc.aweme.experiment.HFreqLooperOpt4AB;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS77S0201000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class FeedbackManager {
    public static C1283190jO6 LJI;
    public static boolean LJII;
    public static C1281950jM6 LJIIIIZZ;
    public static final FeedbackManager LIZ = new FeedbackManager();
    public static final String LIZIZ = "卡顿反馈";
    public static final String LIZJ = BuiltinFetcher.BUILTIN_DIR;
    public static final FeedbackManager$callback$1 LIZLLL = new JsEventSubscriber() { // from class: com.ss.android.ugc.aweme.main.FeedbackManager$callback$1
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
            final XReadableMap params;
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            if (((Boolean) FeedbackOptAB.LIZ.getValue()).booleanValue() && (params = jsEvent.getParams()) != null) {
                LegoExecutor.INSTANCE.getLegoHandler().post(new Runnable() { // from class: com.ss.android.ugc.aweme.main.FeedbackManager$callback$1$onReceiveJsEvent$1$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        C2064207w5 c2064207w5;
                        try {
                            String string = params.getString("feedbackContent");
                            C2064207w5 c2064207w52 = C2064707wA.LIZ;
                            try {
                                SettingsManager settingsManager = SettingsManager.getInstance();
                                c2064207w5 = C2064707wA.LIZ;
                                C2064207w5 c2064207w53 = (C2064207w5) settingsManager.getValueSafely("scalpel_keyword_config", C2064207w5.class, c2064207w5);
                                if (c2064207w53 != null) {
                                    c2064207w5 = c2064207w53;
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set1.sca26", "gsca2ketwor1con", "java/lang/Exception", ProfileManager.VERSION);
                                c2064207w5 = C2064707wA.LIZ;
                            }
                            Ref.IntRef intRef = new Ref.IntRef();
                            Iterator<T> it = c2064207w5.LIZIZ().iterator();
                            while (it.hasNext()) {
                                if (StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) it.next(), false, 2, (Object) null)) {
                                    Iterator<T> it2 = c2064207w5.LIZ().iterator();
                                    while (it2.hasNext()) {
                                        if (StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) it2.next(), false, 2, (Object) null)) {
                                            intRef.element = 1;
                                        }
                                    }
                                    if (intRef.element == 0) {
                                        intRef.element = 2;
                                    }
                                }
                            }
                            int i = params.getInt("feedbackId");
                            Single.just(1).observeOn(Schedulers.io()).delay(5L, TimeUnit.SECONDS).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS77S0201000_27(i, intRef, params, 1), 176));
                            if (intRef.element == 2) {
                                C1258750ikg c1258750ikg = C1258750ikg.h;
                                c1258750ikg.g = String.valueOf(i);
                                c1258750ikg.LJIILLIIL();
                            }
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("feedback_id", i);
                            jSONObject.put("feedback_context", string);
                            String str = FeedbackManager.LIZJ;
                            jSONObject.put("feedback_channel", str);
                            C1261570ipE.LIZLLL(C1282220jMX.LJJJJLI, System.currentTimeMillis(), jSONObject, null);
                            C664002bj.LIZIZ("user_feedback");
                            FeedbackManager feedbackManager = FeedbackManager.LIZ;
                            String strValueOf = String.valueOf(i);
                            feedbackManager.getClass();
                            FeedbackManager.LIZJ(strValueOf, str);
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.mai.FeedbackManager$callback$1$onReceiveJsEvent$1$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            CrashlyticsWrapper.log(3, FeedbackManager.LIZIZ, "卡顿反馈采集内容出现问题 ");
                        }
                    }
                });
            }
        }
    };
    public static final ArrayList<C1270170j36> LJ = new ArrayList<>();
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, new Function0<ArrayList<String>>() { // from class: com.ss.android.ugc.aweme.main.FeedbackManager$sysThreadList$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ArrayList<String> invoke() {
            ArrayList<String> arrayList = new ArrayList<>();
            arrayList.add("Signal Catcher");
            arrayList.add("RenderThread");
            arrayList.add("HeapTaskDaemon");
            arrayList.add("FinalizerDaemon");
            arrayList.add("VideoRender");
            arrayList.add("AudioTrack");
            return arrayList;
        }
    });
    public static final CopyOnWriteArrayList<C1270180j37> LJIIIZ = new CopyOnWriteArrayList<>();

    public static void LIZIZ() {
        Float fValueOf;
        int i = 0;
        if (!HFreqLooperOpt4AB.LIZIZ()) {
            StringBuffer stringBuffer = new StringBuffer("fps main monitor info\n");
            Iterator<C1270180j37> it = LJIIIZ.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                C1270180j37 next = it.next();
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C1270180j37 c1270180j37 = next;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("jank frame ");
                sb.append(i2);
                sb.append('\n');
                stringBuffer.append(StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("jank foucus activity : ");
                sb2.append(c1270180j37.LIZ);
                sb2.append(" jank start time ");
                sb2.append(new Date(c1270180j37.LIZJ - c1270180j37.LIZIZ));
                sb2.append(" , jank time : ");
                sb2.append(c1270180j37.LIZIZ);
                sb2.append("\n}");
                stringBuffer.append(StringBuilderCache.release(sb2));
                i2 = i3;
            }
            String str = LIZIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("采集最近10次丢帧信息 : ");
            sb3.append((Object) stringBuffer);
            sb3.append(' ');
            CrashlyticsWrapper.log(3, str, StringBuilderCache.release(sb3));
        }
        HashMap map = new HashMap();
        boolean z = LightLeakCanary.LIZ;
        List listLJI = LightLeakCanary.LJI();
        if (listLJI != null) {
            Iterator it2 = ((ArrayList) listLJI).iterator();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                if (next2 instanceof Activity) {
                    Activity activity = (Activity) next2;
                    if (!activity.isFinishing() && !activity.isDestroyed()) {
                        if (map.get(next2.getClass().getSimpleName().concat("_live")) == null) {
                            map.put(next2.getClass().getSimpleName().concat("_live"), 0);
                        }
                        map.put(next2.getClass().getSimpleName().concat("_live"), 1);
                    } else {
                        LIZ.getClass();
                        LIZ(map, next2);
                    }
                } else {
                    LIZ.getClass();
                    LIZ(map, next2);
                }
            }
        }
        StringBuffer stringBuffer2 = new StringBuffer("memory info\n");
        StringBuilder sb4 = new StringBuilder("java memory use rate : ");
        boolean z2 = LightLeakCanary.LIZ;
        sb4.append(LightLeakCanary.LJFF());
        sb4.append('\n');
        stringBuffer2.append(sb4.toString());
        try {
            stringBuffer2.append("java memory javaMax :" + Runtime.getRuntime().maxMemory() + "  javaTotal :" + Runtime.getRuntime().totalMemory() + " freeMemory :" + Runtime.getRuntime().freeMemory() + '\n');
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mai.fee372", "memoryDetect", "java/lang/Throwable", ProfileManager.VERSION);
        }
        C1283190jO6 c1283190jO6 = LJI;
        if (c1283190jO6 != null) {
            stringBuffer2.append("blockingGcCount " + c1283190jO6.LIZJ);
            stringBuffer2.append("\n");
            stringBuffer2.append("blockingGcTime " + c1283190jO6.LIZLLL);
            stringBuffer2.append("\n");
            stringBuffer2.append("graphics " + c1283190jO6.LJIIIZ);
            stringBuffer2.append("\n");
            stringBuffer2.append("nativePss " + c1283190jO6.LJFF);
            stringBuffer2.append("\n");
        }
        Set<Map.Entry> setEntrySet = map.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        for (Map.Entry entry : setEntrySet) {
            stringBuffer2.append("class info :" + ((String) entry.getKey()));
            stringBuffer2.append(" retained count : " + ((Number) entry.getValue()).intValue() + '\n');
        }
        CrashlyticsWrapper.log(3, LIZIZ, stringBuffer2.toString());
        Pair<Long, LinkedList<C1270200j39>> exceptionThreadList = ApmCpuManager.getInstance().getExceptionThreadList();
        StringBuffer stringBuffer3 = new StringBuffer();
        if (exceptionThreadList != null && ((LinkedList) exceptionThreadList.second).size() > 0) {
            stringBuffer3.append("cpu info\n");
            long jCurrentTimeMillis = System.currentTimeMillis();
            Object first = exceptionThreadList.first;
            Intrinsics.checkNotNullExpressionValue(first, "first");
            if (jCurrentTimeMillis - ((Number) first).longValue() < 120000) {
                Object second = exceptionThreadList.second;
                Intrinsics.checkNotNullExpressionValue(second, "second");
                ArrayList arrayList = new ArrayList();
                for (Object obj : (Iterable) second) {
                    LIZ.getClass();
                    if (!((ArrayList) LJFF.getValue()).contains(((C1270200j39) obj).LIZ)) {
                        arrayList.add(obj);
                    }
                }
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    C1270200j39 c1270200j39 = (C1270200j39) it3.next();
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("Thread name : ");
                    sb5.append(c1270200j39.LIZ);
                    sb5.append(" usage: ");
                    sb5.append(c1270200j39.LIZIZ);
                    sb5.append('\n');
                    stringBuffer3.append(StringBuilderCache.release(sb5));
                }
            }
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("last cpu exception : ");
            sb6.append(ApmCpuManager.getInstance().getLastCpuExceptionTimestamp());
            stringBuffer3.append(StringBuilderCache.release(sb6));
        } else {
            Pair<Long, LinkedList<C1270200j39>> threadList = ApmCpuManager.getInstance().getThreadList();
            if (threadList != null) {
                stringBuffer3.append("cpu info\n");
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("last thread info  : ");
                sb7.append(threadList.first);
                stringBuffer3.append(StringBuilderCache.release(sb7));
                Object second2 = threadList.second;
                Intrinsics.checkNotNullExpressionValue(second2, "second");
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : (Iterable) second2) {
                    LIZ.getClass();
                    if (!((ArrayList) LJFF.getValue()).contains(((C1270200j39) obj2).LIZ)) {
                        arrayList2.add(obj2);
                    }
                }
                Iterator it4 = arrayList2.iterator();
                int i4 = 0;
                while (it4.hasNext()) {
                    C1270200j39 c1270200j392 = (C1270200j39) it4.next();
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append("Thread name : ");
                    sb8.append(c1270200j392.LIZ);
                    sb8.append(" usage: ");
                    sb8.append(c1270200j392.LIZIZ);
                    sb8.append('\n');
                    stringBuffer3.append(StringBuilderCache.release(sb8));
                    i4++;
                    if (i4 > 5) {
                        break;
                    }
                }
            }
        }
        String str2 = LIZIZ;
        CrashlyticsWrapper.log(3, str2, stringBuffer3.toString());
        if (LJIIIIZZ == null) {
            LJIIIIZZ = C1281950jM6.LJIIZILJ(AppContextManager.INSTANCE.getApplicationContext());
        }
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append("卡顿反馈采集电池温度: ");
        C1281950jM6 c1281950jM6 = LJIIIIZZ;
        if (c1281950jM6 != null) {
            fValueOf = Float.valueOf(c1281950jM6.LIZIZ.LJFF);
        } else {
            fValueOf = null;
        }
        sb9.append(fValueOf);
        CrashlyticsWrapper.log(3, str2, StringBuilderCache.release(sb9));
        StringBuffer stringBuffer4 = new StringBuffer("network monitor info\n");
        Iterator<C1270170j36> it5 = LJ.iterator();
        while (it5.hasNext()) {
            C1270170j36 next3 = it5.next();
            int i5 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C1270170j36 c1270170j36 = next3;
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append("network state ");
            sb10.append(i);
            sb10.append('\n');
            stringBuffer4.append(StringBuilderCache.release(sb10));
            StringBuilder sb11 = StringBuilderCache.get();
            sb11.append("foucus activity : ");
            sb11.append(c1270170j36.LIZ);
            sb11.append(" record time ");
            sb11.append(new Date(c1270170j36.LIZLLL));
            sb11.append(" , 当前采集网络带宽质量: ");
            sb11.append(c1270170j36.LIZIZ);
            sb11.append(" 网速： ");
            sb11.append(c1270170j36.LIZJ);
            sb11.append(" \n}");
            stringBuffer4.append(StringBuilderCache.release(sb11));
            i = i5;
        }
        String str3 = LIZIZ;
        StringBuilder sb12 = StringBuilderCache.get();
        sb12.append("当前采集网络带宽质量: ");
        C2178041A5v c2178041A5v = C120C.LIZ;
        sb12.append(c2178041A5v.LIZIZ().name());
        sb12.append(" 网速： ");
        sb12.append(c2178041A5v.LIZJ());
        sb12.append(" \n ");
        CrashlyticsWrapper.log(3, str3, StringBuilderCache.release(sb12));
    }

    public static void LIZ(HashMap map, Object obj) {
        if (map.get(obj.getClass().getSimpleName()) == null) {
            map.put(obj.getClass().getSimpleName(), 0);
        }
        map.put(obj.getClass().getSimpleName(), 1);
    }

    public static void LIZJ(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (str == null) {
            str = "";
        }
        jSONObject.put("feedback_id", str);
        if (str2 == null) {
            str2 = "";
        }
        jSONObject.put("feedback_channel", str2);
        ScalpelMemoryPerfCollector.LIZ.getClass();
        jSONObject.put("memory_level", Float.valueOf(ScalpelMemoryPerfCollector.LJ(false).LIZLLL));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("scalpel_feedback_event", jSONObject, "com.ss.android.ugc.aweme.main.FeedbackManager", "com.ss.android.ugc.aweme.main.FeedbackManager", "sendFeedbackEvent", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
