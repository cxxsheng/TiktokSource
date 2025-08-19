package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.monitor;

import X.C03B5;
import X.C0ME3;
import X.C0MEB;
import X.C1252150ia2;
import X.C1B8J;
import X.C1B8N;
import X.C1BBR;
import X.C565860M1d;
import X.C8175031e;
import X.InterfaceC534800KrT;
import Y.ACallableS110S0200000_13;
import Y.ACallableS389S0100000_1;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.C2FeedArguments;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.utils.C2MonitorAction;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.monitor.C2FeedMonitor;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS287S0300000_13;
import kotlin.jvm.internal.ALambdaS538S0200000_13;
import kotlin.jvm.internal.ALambdaS75S0100100_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes6.dex */
public final class C2FeedMonitor {
    public static final /* synthetic */ int LJI = 0;
    public final C0ME3 LIZ;
    public long LIZIZ;
    public final C565860M1d LIZJ;
    public final C8175031e LIZLLL;
    public final Map<C2MonitorAction, Long> LJ;
    public final Map<C2MonitorAction, Long> LJFF;

    public final void LJI(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (!C03B5.LIZIZ(this.LIZLLL)) {
            return;
        }
        ALog.d("C2FeedMonitor", msg);
    }

    public final void LJIIIIZZ(HashMap<String, String> eventMap) {
        Intrinsics.checkNotNullParameter(eventMap, "eventMap");
        if (!this.LIZJ.LIZIZ(eventMap)) {
            LJIIIZ(new ALambdaS538S0200000_13(this, (C2FeedMonitor) eventMap, (HashMap<String, String>) 4));
        }
    }

    public final void LJIIJJI(HashMap<String, String> eventMap) {
        Intrinsics.checkNotNullParameter(eventMap, "eventMap");
        C565860M1d c565860M1d = this.LIZJ;
        c565860M1d.getClass();
        synchronized (c565860M1d.LJ) {
            c565860M1d.LJ.putAll(eventMap);
        }
        LJIIIZ(null);
    }

    public final void LJIIL(Map<String, String> eventMap) {
        Intrinsics.checkNotNullParameter(eventMap, "eventMap");
        if (!this.LIZJ.LIZLLL(eventMap)) {
            LJIIIZ(new ALambdaS538S0200000_13(this, (C2FeedMonitor) eventMap, (Map<String, String>) 5));
        }
    }

    public C2FeedMonitor(C0ME3 archContext) {
        Intrinsics.checkNotNullParameter(archContext, "archContext");
        this.LIZ = archContext;
        this.LIZJ = new C565860M1d(null);
        this.LIZLLL = archContext.getArguments().LIZ.LIZIZ.LJIIJJI;
        this.LJ = new ConcurrentHashMap();
        this.LJFF = new ConcurrentHashMap();
    }

    public final void LJII(final Function0<String> msgCallback) {
        Intrinsics.checkNotNullParameter(msgCallback, "msgCallback");
        if (!C03B5.LIZIZ(this.LIZLLL)) {
            return;
        }
        if (this.LIZ.getArguments().LIZJ.b) {
            C1B8N.LIZ(this.LIZ, new Runnable() { // from class: X.03DL
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ALog.d("C2FeedMonitor", msgCallback.invoke());
                }
            });
        } else {
            Task.callInBackground(new ACallableS389S0100000_1(msgCallback, 2));
        }
    }

    public final void LJIIIZ(final Function0<Unit> function0) {
        if (this.LIZ.getArguments().LIZJ.b) {
            C1B8N.LIZ(this.LIZ, new Runnable() { // from class: X.0MEE
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C2FeedMonitor.LJIIJ(this.a, function0);
                }
            });
        } else {
            Task.callInBackground(new ACallableS110S0200000_13(function0, this, 1));
        }
    }

    public final void LJ(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        C565860M1d c565860M1d = this.LIZJ;
        c565860M1d.getClass();
        synchronized (c565860M1d.LJII) {
            c565860M1d.LJII.put(key, value);
        }
    }

    public final void LJFF(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        C565860M1d c565860M1d = this.LIZJ;
        c565860M1d.getClass();
        synchronized (c565860M1d.LIZ) {
            c565860M1d.LIZ.put(key, value);
        }
    }

    public static final void LJIIJ(C2FeedMonitor c2FeedMonitor, Function0<Unit> function0) {
        Map<String, String> mapLJ = c2FeedMonitor.LIZJ.LJ(new C2FeedMonitor$sendC2MonitorEvent$sendEvent$params$1(c2FeedMonitor.LIZLLL));
        if (!mapLJ.isEmpty()) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            C1252150ia2.LIZ(AppContextManager.INSTANCE.getApplicationContext());
            eventMapBuilderNewBuilder.appendParam("is_new_user", C1252150ia2.LIZ ? 1 : 0);
            C1BBR.LIZIZ(eventMapBuilderNewBuilder, C1BBR.LJI(c2FeedMonitor.LIZ));
            C1BBR.LIZLLL(eventMapBuilderNewBuilder, C1BBR.LJI(c2FeedMonitor.LIZ));
            eventMapBuilderNewBuilder.appendParam(mapLJ);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("c2feed_common_monitor", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.monitor.C2FeedMonitor", "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.monitor.C2FeedMonitor", "sendC2MonitorEvent$sendEvent", "(Lcom/ss/android/ugc/aweme/c2page/impl/newarchitecture/monitor/C2FeedMonitor;Lkotlin/jvm/functions/Function0;)V", ProfileManager.VERSION);
        }
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void LIZIZ(C2MonitorAction action, long j) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(action, "action");
        ((ConcurrentHashMap) this.LJ).put(action, Long.valueOf(j));
        if (action == C2MonitorAction.INITIALIZE) {
            C2VariableStore c2VariableStore = C2VariableStore.INSTANCE;
            String value = this.LIZ.getScene().getValue();
            c2VariableStore.getClass();
            Long lValueOf = Long.valueOf(C2VariableStore.LJIIIZ(value).LJII);
            if (lValueOf.longValue() > 0) {
                long jLongValue2 = lValueOf.longValue();
                Map<C2MonitorAction, Long> map = this.LJFF;
                C2MonitorAction c2MonitorAction = C2MonitorAction.BEFORE_INITIALIZE;
                long j2 = j - jLongValue2;
                ((ConcurrentHashMap) map).put(c2MonitorAction, Long.valueOf(j2));
                this.LIZJ.LIZJ(c2MonitorAction.getValue(), String.valueOf(j2));
                jLongValue = lValueOf.longValue();
            } else {
                jLongValue = j;
            }
            this.LIZIZ = jLongValue;
        }
        LJII(new ALambdaS75S0100100_13(action, j, 0));
    }

    public final void LIZLLL(final C2MonitorAction action, Long l) {
        long jLongValue;
        long jLongValue2;
        Intrinsics.checkNotNullParameter(action, "action");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (l != null) {
            jLongValue2 = l.longValue();
        } else {
            Long l2 = (Long) ((ConcurrentHashMap) this.LJ).remove(action);
            if (l2 != null) {
                jLongValue = l2.longValue();
            } else {
                jLongValue = 0;
            }
            jLongValue2 = jCurrentTimeMillis - jLongValue;
        }
        ((ConcurrentHashMap) this.LJFF).put(action, Long.valueOf(jLongValue2));
        C0ME3 c0me3 = this.LIZ;
        final Map<C2MonitorAction, Long> map = this.LJFF;
        c0me3.M70(new InterfaceC534800KrT(map, action, jCurrentTimeMillis) { // from class: X.0MED
            public final Map<C2MonitorAction, Long> LIZ;

            {
                Intrinsics.checkNotNullParameter(map, "costTimeMap");
                Intrinsics.checkNotNullParameter(action, "action");
                this.LIZ = map;
            }
        }, IDispatcher.EventType.STICKY_CONSUMED_ONCE);
        this.LIZJ.LIZJ(action.getValue(), String.valueOf(jLongValue2));
        LJII(new ALambdaS75S0100100_13(action, jLongValue2, 1));
        if (C0MEB.LIZ[action.ordinal()] == 1) {
            this.LIZJ.LIZJ("page_build_time", String.valueOf(jCurrentTimeMillis - this.LIZIZ));
        }
    }

    public final void onDispatchEvent(InterfaceC534800KrT action, IDispatcher.EventType eventType, Long l) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        LJII(new ALambdaS287S0300000_13(eventType, action, l, 3));
    }

    public static final void LIZ(C2FeedMonitor c2FeedMonitor, C2FeedArguments c2FeedArguments, List<C1B8J> list) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initialize scene:");
        sb.append(c2FeedArguments.LJ);
        c2FeedMonitor.LJI(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("page_config: ");
        sb2.append(c2FeedArguments.LIZ);
        c2FeedMonitor.LJI(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("card_config: ");
        sb3.append(c2FeedArguments.LIZIZ);
        c2FeedMonitor.LJI(StringBuilderCache.release(sb3));
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Reflection.getOrCreateKotlinClass(it.next().getClass()).getQualifiedName());
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("arch_components: ");
        sb4.append(arrayList);
        c2FeedMonitor.LJI(StringBuilderCache.release(sb4));
    }
}
