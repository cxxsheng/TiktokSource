package com.ss.android.ugc.aweme.basicmodule.bytesync;

import X.C1005710cAY;
import X.InterfaceC1003750c7O;
import X.InterfaceC1005820cAj;
import X.InterfaceC1005830cAk;
import X.InterfaceC1005860cAn;
import Y.AConsumerS110S0100000_23;
import Y.AFunctionS456S0100000_23;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.basicmodule.bytesync.cache.BytesyncNoticeCacheManager;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbySyncData;
import com.ss.android.ugc.aweme.feed.struct.LifeNoticeStruct;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.ALambdaS496S0200000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* loaded from: classes17.dex */
public final class NearbyByteSyncManager {
    public static long LIZIZ;
    public static boolean LIZJ;
    public static InterfaceC1003750c7O LJ;
    public static InterfaceC1005860cAn LJFF;
    public static final NearbyByteSyncManager LIZ = new NearbyByteSyncManager();
    public static final ConcurrentHashMap<Integer, CopyOnWriteArrayList<InterfaceC1005820cAj>> LIZLLL = new ConcurrentHashMap<>();
    public static final Map<String, InterfaceC1005860cAn> LJI = new LinkedHashMap();
    public static final CopyOnWriteArrayList<InterfaceC1005830cAk> LJII = new CopyOnWriteArrayList<>();
    public static final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(217));
    public static final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(218));

    static {
        LIZIZ(new InterfaceC1005830cAk() { // from class: X.0cAZ
            public static final /* synthetic */ int LIZ = 0;

            @Override // X.InterfaceC1005830cAk
            public final boolean LIZ(int i) {
                return true;
            }

            @Override // X.InterfaceC1005830cAk
            public final void LIZIZ(int i, NearbySyncData syncData, String str, Map map) {
                Intrinsics.checkNotNullParameter(syncData, "syncData");
                HashMap mapLIZIZ = C1005640cAR.LIZIZ(syncData, str);
                if (map != null) {
                    mapLIZIZ.putAll(map);
                }
                C1005640cAR.LIZJ(1, Integer.valueOf(i), null, mapLIZIZ);
            }

            @Override // X.InterfaceC1005830cAk
            public final void LIZJ(int i, int i2, NearbySyncData syncData, String str) {
                Intrinsics.checkNotNullParameter(syncData, "syncData");
                HashMap mapLIZIZ = C1005640cAR.LIZIZ(syncData, str);
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    if (i == 5) {
                                        C1005640cAR.LIZJ(0, Integer.valueOf(i2), "poi_listener_null", mapLIZIZ);
                                        return;
                                    }
                                    return;
                                }
                                C1005640cAR.LIZJ(0, Integer.valueOf(i2), "data_invalid_notice_invalid", mapLIZIZ);
                                return;
                            }
                            mapLIZIZ.put("sync_init_duration", String.valueOf(System.currentTimeMillis() - syncData.getSyncInitTime()));
                            C1005640cAR.LIZJ(0, Integer.valueOf(i2), "not_register", mapLIZIZ);
                            return;
                        }
                        C1005640cAR.LIZJ(0, Integer.valueOf(i2), "data_invalid_sync_data_null", mapLIZIZ);
                        return;
                    }
                    C1005640cAR.LIZJ(0, Integer.valueOf(i2), "data_invalid", mapLIZIZ);
                    return;
                }
                C1005640cAR.LIZJ(0, Integer.valueOf(i2), "data_invalid_notice_null", mapLIZIZ);
            }
        });
        LIZIZ(new C1005710cAY());
        LIZIZ(new InterfaceC1005830cAk() { // from class: X.0cAa
            public static final /* synthetic */ int LIZ = 0;

            @Override // X.InterfaceC1005830cAk
            public final boolean LIZ(int i) {
                return i == 3;
            }

            @Override // X.InterfaceC1005830cAk
            public final void LIZIZ(int i, NearbySyncData syncData, String str, Map map) {
                Intrinsics.checkNotNullParameter(syncData, "syncData");
            }

            @Override // X.InterfaceC1005830cAk
            public final void LIZJ(int i, int i2, NearbySyncData syncData, String str) {
                Intrinsics.checkNotNullParameter(syncData, "syncData");
                HashMap mapLIZIZ = C1005630cAQ.LIZIZ(null, syncData, str);
                if (i == 3) {
                    mapLIZIZ.put("sync_init_duration", String.valueOf(System.currentTimeMillis() - syncData.getSyncInitTime()));
                    C1005630cAQ.LIZLLL(0, 0, "not_register", mapLIZIZ);
                }
            }
        });
    }

    public static void LIZIZ(InterfaceC1005830cAk monitor) {
        Intrinsics.checkNotNullParameter(monitor, "monitor");
        CopyOnWriteArrayList<InterfaceC1005830cAk> copyOnWriteArrayList = LJII;
        if (!copyOnWriteArrayList.contains(monitor)) {
            copyOnWriteArrayList.add(monitor);
        }
    }

    public static void LIZJ(LifeNoticeStruct lifeNoticeStruct, NearbySyncData syncData) {
        Intrinsics.checkNotNullParameter(lifeNoticeStruct, "lifeNoticeStruct");
        Intrinsics.checkNotNullParameter(syncData, "syncData");
        Observable.just(lifeNoticeStruct).map(new AFunctionS456S0100000_23(new ALambdaS907S0100000_23(syncData, 187), 6)).observeOn((Scheduler) LJIIIZ.getValue()).subscribeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS496S0200000_23(lifeNoticeStruct, syncData, 27), 25));
    }

    public final synchronized void LIZ(int i, InterfaceC1005820cAj listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ConcurrentHashMap<Integer, CopyOnWriteArrayList<InterfaceC1005820cAj>> concurrentHashMap = LIZLLL;
        CopyOnWriteArrayList<InterfaceC1005820cAj> copyOnWriteArrayList = concurrentHashMap.get(Integer.valueOf(i));
        if (copyOnWriteArrayList == null) {
            CopyOnWriteArrayList<InterfaceC1005820cAj> copyOnWriteArrayList2 = new CopyOnWriteArrayList<>();
            copyOnWriteArrayList2.add(listener);
            BytesyncNoticeCacheManager bytesyncNoticeCacheManager = (BytesyncNoticeCacheManager) LJIIIIZZ.getValue();
            if (bytesyncNoticeCacheManager != null) {
                bytesyncNoticeCacheManager.LIZ(i, listener);
            }
            concurrentHashMap.put(Integer.valueOf(i), copyOnWriteArrayList2);
        } else if (!copyOnWriteArrayList.contains(listener)) {
            copyOnWriteArrayList.add(listener);
            BytesyncNoticeCacheManager bytesyncNoticeCacheManager2 = (BytesyncNoticeCacheManager) LJIIIIZZ.getValue();
            if (bytesyncNoticeCacheManager2 != null) {
                bytesyncNoticeCacheManager2.LIZ(i, listener);
            }
        }
    }

    public static boolean LJ(long j, Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (str == null) {
            return false;
        }
        try {
            byte[] bytes = str.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            InterfaceC1005860cAn interfaceC1005860cAn = (InterfaceC1005860cAn) ((LinkedHashMap) LJI).get(String.valueOf(j));
            if (interfaceC1005860cAn == null && (interfaceC1005860cAn = LJFF) == null) {
                return false;
            }
            return interfaceC1005860cAn.LIZ(context, bytes);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bas2.byt3.nea28", "senms", "java/lang/Throwable", ProfileManager.VERSION);
            CrashlyticsWrapper.log(4, "NearbyByteSyncManager", "sendMsg: encode byte error");
            return false;
        }
    }

    public static void LIZLLL(int i, int i2, NearbySyncData syncData, String str) {
        Intrinsics.checkNotNullParameter(syncData, "syncData");
        Iterator<InterfaceC1005830cAk> it = LJII.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            InterfaceC1005830cAk next = it.next();
            if (next.LIZ(i2)) {
                next.LIZJ(i, i2, syncData, str);
            }
        }
    }
}
