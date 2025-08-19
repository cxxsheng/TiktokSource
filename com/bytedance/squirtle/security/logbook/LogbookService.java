package com.bytedance.squirtle.security.logbook;

import X.AbstractC1241980iJd;
import X.AnonymousClass0261;
import X.AnonymousClass0262;
import X.AnonymousClass0265;
import X.C021R;
import X.C026B;
import X.C026D;
import X.C026V;
import X.C1235760i9b;
import X.C1235910i9q;
import X.C1239100iEz;
import X.C1241080iIB;
import X.C1241900iJV;
import X.C1241910iJW;
import X.C1242030iJi;
import X.C1242090iJo;
import X.C1242120iJr;
import X.C1242220iK1;
import X.C1281690jLg;
import X.InterfaceC1239090iEy;
import X.InterfaceC1281710jLi;
import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.squirtle.security.config.SecDomainHelper;
import com.bytedance.squirtle.security.logbook.collector.RecentEventType;
import com.bytedance.squirtle.security.logbook.config.RouterLogbookConfig;
import com.bytedance.squirtle.security.logbook.event.SecNetRelatedEvent;
import com.bytedance.squirtle.security.logbook.event.SecRouterRelatedEvent;
import com.bytedance.squirtle.security.logbook.log.RouterRelatedLog;
import com.bytedance.squirtle.security.logbook.process.SecEventSubscriber$matchHybridEvent$1$1;
import com.bytedance.squirtle.security.logbook.tessa.RouterTessaManager;
import com.bytedance.squirtle.security.logbook.tessa.data.RouterTessa;
import com.bytedance.squirtle.security.route.api.ITrafficShield;
import com.bytedance.squirtle.security.route.api.RouteLogType;
import com.bytedance.squirtle.security.route.impl.TrafficShieldImpl;
import com.bytedance.squirtle.security.schedule.ThreadUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Flowable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class LogbookService implements ILogbookService {
    public static volatile LogbookService LIZ;

    public static LogbookService LJIILIIL() {
        if (LIZ == null) {
            synchronized (LogbookService.class) {
                if (LIZ == null) {
                    LIZ = new LogbookService();
                }
            }
        }
        return LIZ;
    }

    public static ILogbookService LJIIL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILogbookService.class, false);
        if (serviceFromMap != null) {
            return (ILogbookService) serviceFromMap;
        }
        return LJIILIIL();
    }

    @Override // com.bytedance.squirtle.security.logbook.ILogbookService
    public final void LIZJ() {
        ITrafficShield iTrafficShieldLJIIL;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ITrafficShield.class, false);
        if (serviceFromMap != null) {
            iTrafficShieldLJIIL = (ITrafficShield) serviceFromMap;
        } else {
            iTrafficShieldLJIIL = TrafficShieldImpl.LJIIL();
        }
        Flowable<C1235760i9b> flowableLIZ = iTrafficShieldLJIIL.LIZ();
        if (flowableLIZ == null) {
            Intrinsics.throwUninitializedPropertyAccessException("routerData");
        }
        flowableLIZ.observeOn(Schedulers.newThread()).LJJIFFI(new Function<Throwable, C1235760i9b>() { // from class: X.0i9u
            @Override // io.reactivex.functions.Function
            public final C1235760i9b apply(Throwable th) {
                C1235250i8m.LIZ("SecEventSubscriber", "RXJava observing error message", th);
                return C1235770i9c.LIZ;
            }
        }).LJJIJ(new Consumer<C1235760i9b>() { // from class: X.0iJU
            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.reactivex.functions.Consumer
            public final void accept(C1235760i9b c1235760i9b) {
                List listEmptyList;
                int readHoldCount;
                boolean z;
                boolean z2;
                boolean z3;
                RouterTessa routerTessaPutIfAbsent;
                List listEmptyList2;
                int readHoldCount2;
                int readHoldCount3;
                C1235760i9b c1235760i9b2 = c1235760i9b;
                if (c1235760i9b2.LIZIZ == RouteLogType.InternalCheckin) {
                    final SecNetRelatedEvent secNetRelatedEvent = new SecNetRelatedEvent(c1235760i9b2.LIZ);
                    for (AnonymousClass0268 anonymousClass0268 : SequencesKt___SequencesKt.toList((Sequence) secNetRelatedEvent.LIZJ.getValue())) {
                        C1242030iJi<AnonymousClass0265> c1242030iJi = C026D.LIZ;
                        if (c1242030iJi != null) {
                            c1242030iJi.LIZ(anonymousClass0268);
                        }
                    }
                    AtomicInteger atomicInteger = ThreadUtils.LIZ;
                    ThreadUtils.LIZLLL(new Runnable() { // from class: X.026C
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            for (AnonymousClass0268 anonymousClass02682 : SequencesKt___SequencesKt.toList((Sequence) secNetRelatedEvent.LIZLLL.getValue())) {
                                C1242030iJi<AnonymousClass0265> c1242030iJi2 = C026D.LIZIZ;
                                if (c1242030iJi2 != null) {
                                    c1242030iJi2.LIZ(anonymousClass02682);
                                }
                            }
                        }
                    });
                }
                RouteLogType routeLogType = c1235760i9b2.LIZIZ;
                RouteLogType routeLogType2 = RouteLogType.External;
                int i = 0;
                if (routeLogType == routeLogType2 || routeLogType == RouteLogType.InternalCheckout || routeLogType == RouteLogType.Hybrid) {
                    boolean z4 = true;
                    if (routeLogType == RouteLogType.Hybrid) {
                        C1241910iJW c1241910iJW = C1242120iJr.LIZ;
                        if (C1242120iJr.LIZIZ.LIZJ()) {
                            String strTrimEnd = StringsKt__StringsKt.trimEnd(C026V.LIZLLL(new C02G4(c1235760i9b2.LIZ.LIZIZ), C026V.LIZIZ), '/');
                            C1242030iJi<RouterRelatedLog> c1242030iJi2 = C026B.LIZ;
                            if (c1242030iJi2 == null || (listEmptyList2 = c1242030iJi2.LIZJ(strTrimEnd)) == null) {
                                listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                            }
                            RouterTessaManager.LJII.LIZ(listEmptyList2);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("hybrid matched url: ");
                            sb.append(strTrimEnd);
                            sb.append(", result:\n");
                            sb.append(CollectionsKt___CollectionsKt.joinToString$default(listEmptyList2, "\n", null, null, 0, null, (SecEventSubscriber$matchHybridEvent$1$1) new Function1<RouterRelatedLog, String>() { // from class: com.bytedance.squirtle.security.logbook.process.SecEventSubscriber$matchHybridEvent$1$1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ String invoke(RouterRelatedLog routerRelatedLog) {
                                    return routerRelatedLog.LJ;
                                }
                            }, 30, null));
                            StringBuilderCache.release(sb);
                            String host = c1235760i9b2.LIZ.LIZIZ.getHost();
                            if (host != null && !SecDomainHelper.LIZIZ(host, true)) {
                                final SecRouterRelatedEvent secRouterRelatedEvent = new SecRouterRelatedEvent(c1235760i9b2.LIZ, c1235760i9b2.LIZIZ);
                                AtomicInteger atomicInteger2 = ThreadUtils.LIZ;
                                ThreadUtils.LIZLLL(new Runnable() { // from class: X.0269
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        List list = SequencesKt___SequencesKt.toList((Sequence) secRouterRelatedEvent.LIZ.getValue());
                                        ArrayList arrayList = new ArrayList();
                                        for (Object obj : list) {
                                            if (!((RouterRelatedLog) obj).LJI.isEmpty()) {
                                                arrayList.add(obj);
                                            }
                                        }
                                        Iterator it = arrayList.iterator();
                                        while (it.hasNext()) {
                                            AnonymousClass0268 anonymousClass02682 = (AnonymousClass0268) it.next();
                                            C1242030iJi<RouterRelatedLog> c1242030iJi3 = C026B.LIZ;
                                            if (c1242030iJi3 != null) {
                                                c1242030iJi3.LIZ(anonymousClass02682);
                                            }
                                        }
                                    }
                                });
                            }
                        }
                    } else {
                        C1241910iJW c1241910iJW2 = C1242120iJr.LIZ;
                        if (C1242120iJr.LIZIZ.LJ()) {
                            String strTrimEnd2 = StringsKt__StringsKt.trimEnd(C026V.LIZLLL(new C02G4(c1235760i9b2.LIZ.LIZIZ), C026V.LIZ), '/');
                            C1242030iJi<RouterRelatedLog> c1242030iJi3 = C026B.LIZ;
                            if (c1242030iJi3 == null || (listEmptyList = c1242030iJi3.LIZJ(strTrimEnd2)) == null) {
                                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                            }
                            RouterTessaManager routerTessaManager = RouterTessaManager.LJII;
                            routerTessaManager.LIZ(listEmptyList);
                            String scheme = c1235760i9b2.LIZ.LIZIZ.getScheme();
                            if (scheme != null && StringsKt__StringsJVMKt.startsWith(scheme, "http", true)) {
                                if (c1235760i9b2.LIZIZ == routeLogType2) {
                                    Lazy lazy = SecDomainHelper.LIZ;
                                    if (!SecDomainHelper.LIZIZ(c1235760i9b2.LIZ.LIZIZ.getHost(), true)) {
                                        final SecRouterRelatedEvent secRouterRelatedEvent2 = new SecRouterRelatedEvent(c1235760i9b2.LIZ, c1235760i9b2.LIZIZ);
                                        ThreadUtils.LIZLLL(new Runnable() { // from class: X.026A
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                for (AnonymousClass0268 anonymousClass02682 : SequencesKt___SequencesKt.toList((Sequence) secRouterRelatedEvent2.LIZ.getValue())) {
                                                    C1242030iJi<RouterRelatedLog> c1242030iJi4 = C026B.LIZ;
                                                    if (c1242030iJi4 != null) {
                                                        c1242030iJi4.LIZ(anonymousClass02682);
                                                    }
                                                }
                                            }
                                        });
                                    }
                                }
                            } else {
                                final SecRouterRelatedEvent secRouterRelatedEvent3 = new SecRouterRelatedEvent(c1235760i9b2.LIZ, c1235760i9b2.LIZIZ);
                                ThreadUtils.LIZLLL(new Runnable() { // from class: X.026A
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        for (AnonymousClass0268 anonymousClass02682 : SequencesKt___SequencesKt.toList((Sequence) secRouterRelatedEvent3.LIZ.getValue())) {
                                            C1242030iJi<RouterRelatedLog> c1242030iJi4 = C026B.LIZ;
                                            if (c1242030iJi4 != null) {
                                                c1242030iJi4.LIZ(anonymousClass02682);
                                            }
                                        }
                                    }
                                });
                                synchronized (routerTessaManager) {
                                    ConcurrentHashMap<String, RouterTessa> concurrentHashMap = RouterTessaManager.LIZIZ;
                                    RouterTessa routerTessa = concurrentHashMap.get(strTrimEnd2);
                                    if (routerTessa == null && (routerTessaPutIfAbsent = concurrentHashMap.putIfAbsent(strTrimEnd2, (routerTessa = new RouterTessa(strTrimEnd2, new LinkedHashSet(), new LinkedHashSet(), new LinkedHashSet(), new LinkedHashMap(), new LinkedHashMap())))) != null) {
                                        routerTessa = routerTessaPutIfAbsent;
                                    }
                                    RouterTessa routerTessa2 = routerTessa;
                                    C02HY.LIZJ.LIZIZ(strTrimEnd2);
                                    ReentrantReadWriteLock reentrantReadWriteLock = routerTessa2.LIZIZ;
                                    ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
                                    if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
                                        readHoldCount = reentrantReadWriteLock.getReadHoldCount();
                                        for (int i2 = 0; i2 < readHoldCount; i2++) {
                                            lock.unlock();
                                        }
                                    } else {
                                        readHoldCount = 0;
                                    }
                                    ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
                                    writeLock.lock();
                                    try {
                                        if (!routerTessa2.LJIIIIZZ().add(C1235900i9p.LIZ(c1235760i9b2.LIZIZ).getDesc())) {
                                            z = false;
                                        } else {
                                            z = true;
                                        }
                                        String str = c1235760i9b2.LIZ.LJ;
                                        if ((str == null || !routerTessa2.LIZLLL().add(str)) && !z) {
                                            z2 = false;
                                        } else {
                                            z2 = true;
                                        }
                                        if (!C447801hx.LIZIZ(routerTessa2.LJII(), c1235760i9b2.LIZ.LIZ) && !z2) {
                                            z3 = false;
                                        } else {
                                            z3 = true;
                                        }
                                        if (c1235760i9b2.LIZ.LJFF != null) {
                                            Set<String> setLJ = routerTessa2.LJ();
                                            String str2 = c1235760i9b2.LIZ.LJFF;
                                            if (str2 == null) {
                                                Intrinsics.throwNpe();
                                            }
                                            if (!setLJ.add(str2) && !z3) {
                                                z4 = false;
                                            }
                                            z3 = z4;
                                        }
                                        int i3 = 0;
                                        if (z3) {
                                            routerTessaManager.LIZLLL(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(strTrimEnd2, c1235760i9b2.LIZ.LIZJ)));
                                        }
                                    } finally {
                                        while (i < readHoldCount) {
                                            lock.lock();
                                            i++;
                                        }
                                        writeLock.unlock();
                                    }
                                }
                            }
                        }
                    }
                }
                RouteLogType routeLogType3 = c1235760i9b2.LIZIZ;
                if (routeLogType3 == RouteLogType.Hybrid) {
                    C5745025s c5745025s = c1235760i9b2.LIZ;
                    String str3 = c5745025s.LIZJ;
                    long j = c5745025s.LIZLLL;
                    ReentrantReadWriteLock reentrantReadWriteLock2 = C1241900iJV.LIZLLL;
                    ReentrantReadWriteLock.ReadLock lock2 = reentrantReadWriteLock2.readLock();
                    if (reentrantReadWriteLock2.getWriteHoldCount() == 0) {
                        readHoldCount3 = reentrantReadWriteLock2.getReadHoldCount();
                        for (int i4 = 0; i4 < readHoldCount3; i4++) {
                            lock2.unlock();
                        }
                    } else {
                        readHoldCount3 = 0;
                    }
                    ReentrantReadWriteLock.WriteLock writeLock2 = reentrantReadWriteLock2.writeLock();
                    writeLock2.lock();
                    try {
                        Queue<C1241970iJc> queue = C1241900iJV.LIZJ;
                        ((LinkedList) queue).add(new AbstractC1241980iJd(str3, j) { // from class: X.0iJc
                            public final String b;

                            public final String toString() {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("[t:WebPage]>");
                                sb2.append(this.b);
                                return StringBuilderCache.release(sb2);
                            }

                            {
                                super(j);
                                this.b = str3;
                            }
                        });
                        if (((LinkedList) queue).size() > 10) {
                            ((LinkedList) queue).poll();
                        }
                        return;
                    } finally {
                        while (i < readHoldCount3) {
                            lock2.lock();
                            i++;
                        }
                        writeLock2.unlock();
                    }
                }
                C5745025s c5745025s2 = c1235760i9b2.LIZ;
                String str4 = c5745025s2.LIZJ;
                String str5 = c5745025s2.LJFF;
                long j2 = c5745025s2.LIZLLL;
                ReentrantReadWriteLock reentrantReadWriteLock3 = C1241900iJV.LIZLLL;
                ReentrantReadWriteLock.ReadLock lock3 = reentrantReadWriteLock3.readLock();
                if (reentrantReadWriteLock3.getWriteHoldCount() == 0) {
                    readHoldCount2 = reentrantReadWriteLock3.getReadHoldCount();
                    for (int i5 = 0; i5 < readHoldCount2; i5++) {
                        lock3.unlock();
                    }
                } else {
                    readHoldCount2 = 0;
                }
                ReentrantReadWriteLock.WriteLock writeLock3 = reentrantReadWriteLock3.writeLock();
                writeLock3.lock();
                try {
                    Queue<C1241920iJX> queue2 = C1241900iJV.LIZIZ;
                    ((LinkedList) queue2).add(new AbstractC1241980iJd(str4, str5, routeLogType3, j2) { // from class: X.0iJX
                        public final String b;
                        public final String c;
                        public final RouteLogType d;

                        public final String toString() {
                            StringBuilder sb2;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("[t:Router]>[");
                            sb3.append(this.d.getStr());
                            if (this.c == null) {
                                sb2 = StringBuilderCache.get();
                            } else {
                                sb2 = StringBuilderCache.get();
                                sb2.append(">>");
                                sb2.append(this.c);
                            }
                            sb2.append(">>");
                            sb2.append(this.b);
                            sb3.append(StringBuilderCache.release(sb2));
                            sb3.append(']');
                            return StringBuilderCache.release(sb3);
                        }

                        {
                            super(j2);
                            this.b = str4;
                            this.c = str5;
                            this.d = routeLogType3;
                        }
                    });
                    if (((LinkedList) queue2).size() > 10) {
                        ((LinkedList) queue2).poll();
                    }
                    while (i < readHoldCount2) {
                        lock3.lock();
                        i++;
                    }
                    writeLock3.unlock();
                } finally {
                    while (i < readHoldCount2) {
                        lock3.lock();
                        i++;
                    }
                    writeLock3.unlock();
                }
            }
        });
        C1281690jLg.LIZIZ(new InterfaceC1281710jLi() { // from class: X.0iJZ
            @Override // X.InterfaceC1281710jLi
            public final void LIZ(Activity activity) {
            }

            @Override // X.InterfaceC1281710jLi
            public final void onBackground() {
            }

            @Override // X.InterfaceC1281710jLi
            public final void onDestroy(Activity activity) {
            }

            @Override // X.InterfaceC1281710jLi
            public final void onForeground() {
            }

            @Override // X.InterfaceC1281710jLi
            public final void onPause(Activity activity) {
            }

            @Override // X.InterfaceC1281710jLi
            public final void onResume(Activity activity) {
            }

            @Override // X.InterfaceC1281710jLi
            public final void onStart(final Activity activity) {
                final long jCurrentTimeMillis = System.currentTimeMillis();
                AtomicInteger atomicInteger = ThreadUtils.LIZ;
                ThreadUtils.LIZJ(new Runnable() { // from class: X.0iJa
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String name;
                        Activity activity2 = activity;
                        if (activity2 != null) {
                            name = activity2.getClass().getName();
                        } else {
                            name = "UnknownPage";
                        }
                        C1241900iJV.LIZ(name, RecentEventType.OnStart, jCurrentTimeMillis);
                    }
                });
            }

            @Override // X.InterfaceC1281710jLi
            public final void onStop(final Activity activity) {
                final long jCurrentTimeMillis = System.currentTimeMillis();
                AtomicInteger atomicInteger = ThreadUtils.LIZ;
                ThreadUtils.LIZJ(new Runnable() { // from class: X.0iJb
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String name;
                        Activity activity2 = activity;
                        if (activity2 != null) {
                            name = activity2.getClass().getName();
                        } else {
                            name = "UnknownPage";
                        }
                        C1241900iJV.LIZ(name, RecentEventType.OnStop, jCurrentTimeMillis);
                    }
                });
            }
        }, true);
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.util.List] */
    @Override // com.bytedance.squirtle.security.logbook.ILogbookService
    public final String LJIIJJI() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ReentrantReadWriteLock.ReadLock lock = C1241900iJV.LIZLLL.readLock();
        lock.lock();
        try {
            objectRef.element = CollectionsKt___CollectionsKt.plus((Collection) CollectionsKt___CollectionsKt.plus((Collection) C1241900iJV.LIZ, (Iterable) C1241900iJV.LIZIZ), (Iterable) C1241900iJV.LIZJ);
            lock.unlock();
            if (!((List) objectRef.element).isEmpty()) {
                ?? Sorted = CollectionsKt___CollectionsKt.sorted((List) objectRef.element);
                objectRef.element = Sorted;
                long j = ((AbstractC1241980iJd) Sorted.get(0)).a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(j);
                sb.append(' ');
                sb.append(((List) objectRef.element).get(0));
                sb.append("$|");
                String strRelease = StringBuilderCache.release(sb);
                if (((List) objectRef.element).size() > 1) {
                    int size = ((List) objectRef.element).size();
                    for (int i = 1; i < size; i++) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(strRelease);
                        sb2.append("[+");
                        sb2.append(((AbstractC1241980iJd) ((List) objectRef.element).get(i)).a - j);
                        sb2.append("ms]");
                        String strRelease2 = StringBuilderCache.release(sb2);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(strRelease2);
                        sb3.append(((List) objectRef.element).get(i));
                        String strRelease3 = StringBuilderCache.release(sb3);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(strRelease3);
                        sb4.append("$|");
                        strRelease = StringBuilderCache.release(sb4);
                        j = ((AbstractC1241980iJd) ((List) objectRef.element).get(i)).a;
                    }
                    return strRelease;
                }
                return strRelease;
            }
            return "";
        } catch (Throwable th) {
            lock.unlock();
            throw th;
        }
    }

    @Override // com.bytedance.squirtle.security.logbook.ILogbookService
    public final void LIZ(C1242090iJo c1242090iJo) {
        C1241910iJW c1241910iJW = C1242120iJr.LIZ;
        C1242120iJr.LIZIZ = c1242090iJo;
    }

    @Override // com.bytedance.squirtle.security.logbook.ILogbookService
    public final void LJFF(C1241910iJW c1241910iJW) {
        C1241910iJW c1241910iJW2 = C1242120iJr.LIZ;
        C1242120iJr.LIZ = c1241910iJW;
    }

    @Override // com.bytedance.squirtle.security.logbook.ILogbookService
    public final String LIZIZ(StringConfigQuery stringConfigQuery) {
        if (C1235910i9q.LIZIZ[stringConfigQuery.ordinal()] == 1) {
            C1241910iJW c1241910iJW = C1242120iJr.LIZ;
            return C1242120iJr.LIZ.LJII();
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.bytedance.squirtle.security.logbook.ILogbookService
    public final List<AnonymousClass0265> LJII(String str) {
        List listLIZJ;
        C1241910iJW c1241910iJW = C1242120iJr.LIZ;
        if (C1242120iJr.LIZ.LJ()) {
            C1242030iJi<AnonymousClass0265> c1242030iJi = C026D.LIZIZ;
            if (c1242030iJi != null && (listLIZJ = c1242030iJi.LIZJ(str)) != null) {
                return listLIZJ;
            }
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.bytedance.squirtle.security.logbook.ILogbookService
    public final Set<String> LJIIIIZZ(SetConfigQuery setConfigQuery) {
        if (C1235910i9q.LIZJ[setConfigQuery.ordinal()] == 1) {
            C1241910iJW c1241910iJW = C1242120iJr.LIZ;
            return C1242120iJr.LIZIZ.LJIIIZ();
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.bytedance.squirtle.security.logbook.ILogbookService
    public final List<AnonymousClass0265> LJIIIZ(String str) {
        List listLIZJ;
        C1241910iJW c1241910iJW = C1242120iJr.LIZ;
        if (C1242120iJr.LIZ.LJFF()) {
            C1242030iJi<AnonymousClass0265> c1242030iJi = C026D.LIZ;
            if (c1242030iJi != null && (listLIZJ = c1242030iJi.LIZJ(str)) != null) {
                return listLIZJ;
            }
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.bytedance.squirtle.security.logbook.ILogbookService
    public final boolean LIZLLL(BoolConfigQuery boolConfigQuery) {
        int i = C1235910i9q.LIZ[boolConfigQuery.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return false;
                    }
                    C1241910iJW c1241910iJW = C1242120iJr.LIZ;
                    return C1242120iJr.LIZIZ.LIZ();
                }
                C1241910iJW c1241910iJW2 = C1242120iJr.LIZ;
                return C1242120iJr.LIZIZ.LIZJ();
            }
            C1241910iJW c1241910iJW3 = C1242120iJr.LIZ;
            return C1242120iJr.LIZIZ.LJ();
        }
        C1241910iJW c1241910iJW4 = C1242120iJr.LIZ;
        return C1242120iJr.LIZ.LIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.squirtle.security.logbook.ILogbookService
    public final void LJ(String str) {
        List<RouterRelatedLog> listEmptyList;
        String strLIZIZ = C026V.LIZIZ(str);
        C1242030iJi<RouterRelatedLog> c1242030iJi = C026B.LIZ;
        if (c1242030iJi == null || (listEmptyList = c1242030iJi.LIZJ(strLIZIZ)) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        for (RouterRelatedLog routerRelatedLog : listEmptyList) {
            routerRelatedLog.LJI.put("request", CollectionsKt___CollectionsKt.toMutableSet(CollectionsKt__IterablesKt.flatten(((LinkedHashMap) routerRelatedLog.LJI).values())));
        }
        RouterTessaManager.LJII.LIZ(listEmptyList);
    }

    @Override // com.bytedance.squirtle.security.logbook.ILogbookService
    public final Map<String, Object> LJIIJ(AnonymousClass0265 anonymousClass0265, long j) {
        String strLIZJ = anonymousClass0265.LJI;
        String str = "";
        if (strLIZJ == null) {
            strLIZJ = C026V.LIZJ(anonymousClass0265.LJ);
            if (strLIZJ == null) {
                strLIZJ = "";
            }
            anonymousClass0265.LJI = strLIZJ;
        }
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("url_log_type", "router");
        String path = anonymousClass0265.LIZLLL.getPath();
        if (path != null) {
            str = path;
        }
        pairArr[1] = TuplesKt.to("url_log_referer", str);
        pairArr[2] = TuplesKt.to("url_log_normalized_referer", strLIZJ);
        pairArr[3] = TuplesKt.to("url_log_relatedKeyPath", anonymousClass0265.LJFF);
        pairArr[4] = TuplesKt.to("url_log_elapsed", Long.valueOf(j - anonymousClass0265.LIZIZ));
        Map<String, Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        Map<String, ? extends Object> map = AnonymousClass0262.LIZIZ;
        if (map != null) {
            mapMutableMapOf.putAll(map);
        }
        return mapMutableMapOf;
    }

    @Override // com.bytedance.squirtle.security.logbook.ILogbookService
    public final void LJI(File file, File file2) throws Throwable {
        C1242030iJi<AnonymousClass0265> c1242030iJi;
        C1242030iJi<RouterRelatedLog> c1242030iJi2;
        String strLIZIZ;
        String strLIZIZ2;
        if (file != null) {
            RouterLogbookConfig routerLogbookConfig = AnonymousClass0262.LIZ;
            if (Intrinsics.areEqual(LiveAudienceAvatarConfig.DEFAULT, "mock")) {
                InterfaceC1239090iEy.LIZ.getClass();
                strLIZIZ2 = C1239100iEz.LIZ().LIZ();
            } else {
                strLIZIZ2 = C1241080iIB.LIZIZ(file);
            }
            if (strLIZIZ2 != null) {
                Gson gson = C1242220iK1.LIZ;
                RouterLogbookConfig routerLogbookConfig2 = (RouterLogbookConfig) C1242220iK1.LIZ(strLIZIZ2, RouterLogbookConfig.class);
                if (routerLogbookConfig2 != null) {
                    AnonymousClass0262.LIZ = routerLogbookConfig2;
                    JSONObject jSONObjectOptJSONObject = new JSONObject(strLIZIZ2).optJSONObject("constants");
                    if (jSONObjectOptJSONObject != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
                        AnonymousClass0262.LIZIZ = C021R.LIZJ(jSONObjectOptJSONObject);
                    }
                    C026V.LIZ = routerLogbookConfig2.LJ();
                }
            }
        }
        if (file2 != null) {
            RouterLogbookConfig routerLogbookConfig3 = AnonymousClass0262.LIZ;
            if (Intrinsics.areEqual(LiveAudienceAvatarConfig.DEFAULT, "mock")) {
                InterfaceC1239090iEy.LIZ.getClass();
                strLIZIZ = C1239100iEz.LIZ().LIZ();
            } else {
                strLIZIZ = C1241080iIB.LIZIZ(file2);
            }
            if (strLIZIZ != null) {
                Gson gson2 = C1242220iK1.LIZ;
                AnonymousClass0261 anonymousClass0261 = (AnonymousClass0261) C1242220iK1.LIZ(strLIZIZ, AnonymousClass0261.class);
                if (anonymousClass0261 != null) {
                    C026V.LIZIZ = anonymousClass0261.LIZIZ();
                }
            }
        }
        C1241910iJW c1241910iJW = C1242120iJr.LIZ;
        C1242030iJi<AnonymousClass0265> c1242030iJi3 = null;
        if (C1242120iJr.LIZIZ.LIZ()) {
            if (C1242120iJr.LIZIZ.LIZ()) {
                c1242030iJi2 = new C1242030iJi<>(C1242120iJr.LIZ.LIZIZ());
            } else {
                c1242030iJi2 = null;
            }
            C026B.LIZ = c1242030iJi2;
        }
        if (C1242120iJr.LIZ.LIZ()) {
            C1241910iJW c1241910iJW2 = C1242120iJr.LIZ;
            if (c1241910iJW2.LIZLLL()) {
                c1242030iJi = new C1242030iJi<>(c1241910iJW2.LJIIIIZZ());
            } else {
                c1242030iJi = null;
            }
            C026D.LIZ = c1242030iJi;
            if (c1241910iJW2.LIZJ()) {
                c1242030iJi3 = new C1242030iJi<>(c1241910iJW2.LIZIZ());
            }
            C026D.LIZIZ = c1242030iJi3;
        }
    }
}
