package com.ss.android.ugc.aweme.homepage.tab.monitor.stat;

import X.C0UWA;
import X.C1748690vUu;
import X.C1BTA;
import X.C561660Lth;
import X.C790580Ut3;
import X.C790610Ut6;
import X.C790680UtD;
import X.C790690UtE;
import X.C790850UtU;
import X.C806902ym;
import X.InterfaceC790640Ut9;
import android.os.Handler;
import android.os.Message;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.HomeTopTabFragLoadDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class StateSeriesManager implements IStateSeriesManager, ByteXGenericLifecycleObserver {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 493));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(488));
    public final Map<String, Map<String, List<String>>> c = new LinkedHashMap();
    public final Map<String, Map<String, Map<String, String>>> d = new LinkedHashMap();

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy(lifecycleOwner);
        }
    }

    public static boolean LIZLLL(String str) {
        if (Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            return true;
        }
        C790850UtU c790850UtU = C790850UtU.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" not in main thread.");
        c790850UtU.LIZ("StateSeriesManager", StringBuilderCache.release(sb));
        return false;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        ((LinkedHashMap) this.c).clear();
        ((LinkedHashMap) this.d).clear();
        QmiHandler.removeCallbacksAndMessages2((Handler) this.a.getValue(), null);
        ((Map) this.b.getValue()).clear();
    }

    public final C790610Ut6 LJ(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(str2);
        String strRelease = StringBuilderCache.release(sb);
        C790610Ut6 c790610Ut6 = (C790610Ut6) ((Map) this.b.getValue()).get(strRelease);
        if (c790610Ut6 == null) {
            C790610Ut6 c790610Ut62 = new C790610Ut6(str, str2);
            ((Map) this.b.getValue()).put(strRelease, c790610Ut62);
            return c790610Ut62;
        }
        return c790610Ut6;
    }

    public final void LJFF(String str, String str2) {
        if (str != null && str2 != null) {
            QmiHandler.removeMessages2((Handler) this.a.getValue(), 1, LJ(str, str2));
            Map map = (Map) this.b.getValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(str2);
            map.remove(StringBuilderCache.release(sb));
            return;
        }
        QmiHandler.removeCallbacksAndMessages2((Handler) this.a.getValue(), null);
        ((Map) this.b.getValue()).clear();
    }

    @Override // com.ss.android.ugc.aweme.homepage.tab.monitor.stat.IStateSeriesManager
    public final void LIZJ(String businessId, String newState) {
        Map map;
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(newState, "newState");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSeriesStart() ");
        sb.append(businessId);
        if (!LIZLLL(StringBuilderCache.release(sb)) || (map = (Map) ((LinkedHashMap) this.c).get(businessId)) == null) {
            return;
        }
        boolean z = !HomeTopTabFragLoadDelay.LIZIZ(businessId);
        boolean z2 = false;
        for (Map.Entry entry : map.entrySet()) {
            String seriesName = (String) entry.getKey();
            List list = (List) entry.getValue();
            if (!list.isEmpty()) {
                if (z) {
                    if (C790680UtD.LIZ(seriesName, (String) list.get(0))) {
                        Object state = list.get(list.size() - 1);
                        Intrinsics.checkNotNullParameter(seriesName, "seriesName");
                        Intrinsics.checkNotNullParameter(state, "state");
                        LinkedHashMap linkedHashMap = (LinkedHashMap) C790680UtD.LIZ;
                        Object[] objArr = (Object[]) linkedHashMap.get(seriesName);
                        if (objArr != null) {
                            int iIndexOf = ArraysKt___ArraysKt.indexOf(objArr, state);
                            Object[] objArr2 = (Object[]) linkedHashMap.get(seriesName);
                            if (objArr2 != null && ArraysKt___ArraysKt.indexOf((String[]) objArr2, newState) > iIndexOf) {
                                list.add(newState);
                                z2 = true;
                            }
                        }
                    }
                } else if (C790680UtD.LIZ(seriesName, (String) list.get(0))) {
                    Intrinsics.checkNotNullParameter(seriesName, "seriesName");
                    Object[] objArr3 = (Object[]) ((LinkedHashMap) C790680UtD.LIZ).get(seriesName);
                    if (objArr3 != null && ArraysKt___ArraysKt.indexOf((String[]) objArr3, newState) > 0) {
                        list.add(newState);
                        z2 = true;
                    }
                }
            }
        }
        if (!z2) {
            C790850UtU c790850UtU = C790850UtU.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onStateChanged, ");
            sb2.append(businessId);
            sb2.append(' ');
            sb2.append(newState);
            sb2.append(" invalid.");
            c790850UtU.LIZ("StateSeriesManager", StringBuilderCache.release(sb2));
        }
    }

    @Override // com.ss.android.ugc.aweme.homepage.tab.monitor.stat.IStateSeriesManager
    public final void LIZIZ(long j, final String seriesName, final String businessId) {
        List list;
        Map<? extends String, ? extends String> map;
        Map<String, Float> mapLIZ;
        Float f;
        Intrinsics.checkNotNullParameter(seriesName, "seriesName");
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("triggerStateDetection() ");
        sb.append(seriesName);
        if (!LIZLLL(StringBuilderCache.release(sb))) {
            return;
        }
        if (j > 0) {
            ThreadUtils.LIZJ(j, new Runnable() { // from class: X.0Ut8
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZIZ(0L, seriesName, businessId);
                }
            });
            return;
        }
        LJFF(seriesName, businessId);
        Map map2 = (Map) ((LinkedHashMap) this.c).get(businessId);
        if (map2 == null || (list = (List) map2.get(seriesName)) == null) {
            return;
        }
        InterfaceC790640Ut9.LIZ.getClass();
        Map map3 = (Map) ((LinkedHashMap) this.d).get(businessId);
        Map<String, Float> mapLIZ2 = null;
        if (map3 != null) {
            map = (Map) map3.get(seriesName);
        } else {
            map = null;
        }
        String[] strArr = (String[]) ((LinkedHashMap) C790680UtD.LIZ).get(seriesName);
        if (strArr != null) {
            C806902ym c806902ym = (C806902ym) C561660Lth.LIZIZ.LIZLLL("home_state_series_detect");
            if (c806902ym != null) {
                mapLIZ2 = c806902ym.LIZ();
            }
            if (mapLIZ2 != null && (mapLIZ = c806902ym.LIZ()) != null && (f = mapLIZ.get(seriesName)) != null && new Random().nextFloat() <= f.floatValue()) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("parent_business_id", C1BTA.LIZIZ.LJIJJLI(businessId));
                eventMapBuilderNewBuilder.appendParam("series_name", seriesName);
                eventMapBuilderNewBuilder.appendParam("business_id", businessId);
                eventMapBuilderNewBuilder.appendParam(map);
                for (String str : strArr) {
                    eventMapBuilderNewBuilder.appendParam(str, Boolean.valueOf(list.contains(str)));
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("home_state_series_detect", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.tab.monitor.stat.HitReportManger", "com.ss.android.ugc.aweme.homepage.tab.monitor.stat.HitReportManger", "report", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V", "0");
            }
        }
        list.clear();
        Map map4 = (Map) ((LinkedHashMap) this.d).get(businessId);
        if (map4 != null) {
            map4.remove(seriesName);
        }
        C790580Ut3.LIZIZ.remove(businessId);
        C790690UtE.LIZ.remove(businessId);
    }

    @Override // com.ss.android.ugc.aweme.homepage.tab.monitor.stat.IStateSeriesManager
    public final void LIZ(String seriesName, String businessId, String startState, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(seriesName, "seriesName");
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(startState, "startState");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSeriesStart() ");
        sb.append(seriesName);
        if (!LIZLLL(StringBuilderCache.release(sb))) {
            return;
        }
        Map<String, List<String>> linkedHashMap = (Map) ((LinkedHashMap) this.c).get(businessId);
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<>();
            this.c.put(businessId, linkedHashMap);
        }
        if (C1748690vUu.LIZIZ(linkedHashMap.get(seriesName))) {
            C790850UtU c790850UtU = C790850UtU.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("reject onSeriesStart, ");
            sb2.append(businessId);
            sb2.append(" has ");
            sb2.append(seriesName);
            sb2.append(" not finished.");
            c790850UtU.LIZ("StateSeriesManager", StringBuilderCache.release(sb2));
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(startState);
        linkedHashMap.put(seriesName, arrayList);
        Map<String, Map<String, String>> linkedHashMap2 = (Map) ((LinkedHashMap) this.d).get(businessId);
        if (linkedHashMap2 == null) {
            linkedHashMap2 = new LinkedHashMap<>();
            this.d.put(businessId, linkedHashMap2);
        }
        linkedHashMap2.put(seriesName, map);
        LJFF(seriesName, businessId);
        Message messageObtainMessage = ((Handler) this.a.getValue()).obtainMessage(1, LJ(seriesName, businessId));
        Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
        ((Handler) this.a.getValue()).sendMessageDelayed(messageObtainMessage, ((C0UWA) HomeStateSeriesExp.LIZIZ.getValue()).LIZJ());
    }
}
