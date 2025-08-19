package com.ss.android.ugc.aweme.pizza_impl.db.cache;

import O.O;
import X.C1789640wYx;
import X.C1790270wZy;
import X.C1790560waR;
import android.app.ActivityManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.pizza_impl.setting.PizzaDBJournalCacheConfigAB;
import com.ss.android.ugc.aweme.pizza_impl.setting.PzDBMonitorMobAB;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.AFLambdaS393S0000000_35;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes30.dex */
public final class PzDBCacheManager {
    public static final PzDBCacheManager LIZ = new PzDBCacheManager();
    public static final AtomicReference<CacheData> LIZIZ = new AtomicReference<>(CacheData.LIZJ);
    public static final AtomicBoolean LIZJ = new AtomicBoolean(false);
    public static final Lazy LIZLLL;
    public static final boolean LJ;
    public static final boolean LJFF;
    public static final long LJI;
    public static long LJII;
    public static String LJIIIIZZ;
    public static PthreadHandlerThreadV2 LJIIIZ;
    public static TransmitHandler LJIIJ;
    public static final Lazy LJIIJJI;
    public static final Lazy LJIIL;

    public static final class CacheData {
        public static final CacheData LIZJ = new CacheData(State.UNINITIALIZED, null);
        public static final CacheData LIZLLL = new CacheData(State.IDLE, null);
        public static final CacheData LJ = new CacheData(State.LOADING, null);
        public static final CacheData LJFF = new CacheData(State.RELEASING, null);
        public static final CacheData LJI = new CacheData(State.DESTROYED, null);
        public final State LIZ;
        public final PzJournalCacheDatabase LIZIZ;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CacheData)) {
                return false;
            }
            CacheData cacheData = (CacheData) obj;
            return this.LIZ == cacheData.LIZ && Intrinsics.areEqual(this.LIZIZ, cacheData.LIZIZ);
        }

        public final int hashCode() {
            int iHashCode = this.LIZ.hashCode() * 31;
            PzJournalCacheDatabase pzJournalCacheDatabase = this.LIZIZ;
            return iHashCode + (pzJournalCacheDatabase == null ? 0 : pzJournalCacheDatabase.hashCode());
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CacheData(state=");
            sb.append(this.LIZ);
            sb.append(", database=");
            sb.append(this.LIZIZ);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class State {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ State[] $VALUES;
            public static final State DESTROYED;
            public static final State IDLE;
            public static final State IN_USE;
            public static final State LOADING;
            public static final State RELEASING;
            public static final State UNINITIALIZED;

            public static EnumEntries<State> getEntries() {
                return $ENTRIES;
            }

            public static State[] values() {
                return (State[]) $VALUES.clone();
            }

            static {
                State state = new State("UNINITIALIZED", 0);
                UNINITIALIZED = state;
                State state2 = new State("IDLE", 1);
                IDLE = state2;
                State state3 = new State("LOADING", 2);
                LOADING = state3;
                State state4 = new State("IN_USE", 3);
                IN_USE = state4;
                State state5 = new State("RELEASING", 4);
                RELEASING = state5;
                State state6 = new State("DESTROYED", 5);
                DESTROYED = state6;
                State[] stateArr = {state, state2, state3, state4, state5, state6};
                $VALUES = stateArr;
                $ENTRIES = EnumEntriesKt.enumEntries(stateArr);
            }

            public static State valueOf(String str) {
                return (State) Enum.valueOf(State.class, str);
            }

            public State(String str, int i) {
            }
        }

        public final PzJournalCacheDatabase LIZ() {
            if (this.LIZ == State.IN_USE) {
                return this.LIZIZ;
            }
            return null;
        }

        public CacheData(State state, PzJournalCacheDatabase pzJournalCacheDatabase) {
            Intrinsics.checkNotNullParameter(state, "state");
            this.LIZ = state;
            this.LIZIZ = pzJournalCacheDatabase;
        }

        public static void LIZIZ(CacheData cacheData, Function0 function0, Function0 function02, Function1 function1, int i) {
            if ((i & 1) != 0) {
                function0 = null;
            }
            if ((i & 2) != 0) {
                function02 = null;
            }
            if ((i & 4) != 0) {
                function1 = null;
            }
            switch (C1790270wZy.LIZ[cacheData.LIZ.ordinal()]) {
                case 1:
                    if (function0 != null) {
                        function0.invoke();
                        return;
                    }
                    return;
                case 2:
                    if (function02 != null) {
                        function02.invoke();
                        return;
                    }
                    return;
                case 3:
                    if (function1 != null) {
                        function1.invoke(cacheData.LIZ());
                        return;
                    }
                    return;
                case 4:
                case 5:
                case 6:
                    return;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }

    public static CacheData LIZ() {
        CacheData cacheData = LIZIZ.get();
        Intrinsics.checkNotNullExpressionValue(cacheData, "get(...)");
        return cacheData;
    }

    public static boolean LIZIZ() {
        try {
            Object systemService = AppContextManager.INSTANCE.getApplicationContext().getSystemService("activity");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
            return memoryInfo.lowMemory;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.piz.db.ca.pzd1", "chsysinlowmem2", "java/lang/Exception", ProfileManager.VERSION);
            C1790560waR.LIZ.LIZ("JournalCache", O.C("checkSystemInLowMemory error:", e.getMessage()));
            return false;
        }
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        LIZLLL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS333S0000000_35.get$arr$(191));
        LJ = PizzaDBJournalCacheConfigAB.LIZ().LJI();
        LJFF = PizzaDBJournalCacheConfigAB.LIZ().LIZ();
        LJI = PizzaDBJournalCacheConfigAB.LIZ().LIZJ() * 1000;
        LJIIIIZZ = "uninitialized";
        LJIIJJI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS333S0000000_35.get$arr$(188));
        LJIIL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS333S0000000_35.get$arr$(189));
    }

    public static void LJII() {
        long j = LJI;
        if (j > 0) {
            LJII = System.currentTimeMillis();
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("PzDBCacheManager");
            ThreadMethodProxy.start(pthreadHandlerThreadV2);
            TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
            QmiHandler.setName2(transmitHandler, "PzDBCacheManager_startCacheCleanTask_handler");
            TransmitHandler transmitHandler2 = transmitHandler;
            LJIIJ = transmitHandler2;
            if (transmitHandler2 != null) {
                transmitHandler2.postDelayed((Runnable) LJIIJJI.getValue(), j);
            }
            C1790560waR c1790560waR = C1790560waR.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("post delay cache clean task, interval:");
            sb.append(j);
            sb.append("ms");
            c1790560waR.LIZJ("JournalCache", StringBuilderCache.release(sb));
            LJIIIZ = pthreadHandlerThreadV2;
        }
    }

    public static void LIZLLL(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new PzDBCacheManager$loadJournalCache$1(from, null), 2, null);
    }

    public static void LJ(C1789640wYx c1789640wYx) {
        LIZJ(c1789640wYx, null);
        CacheData.LIZIZ(LIZ(), AFLambdaS333S0000000_35.get$arr$(BuildConfig.VERSION_CODE), null, AFLambdaS393S0000000_35.get$arr$(49), 2);
    }

    public static void LIZJ(C1789640wYx c1789640wYx, String str) {
        if (PzDBMonitorMobAB.LIZ() && c1789640wYx != null) {
            Map<String, String> map = c1789640wYx.LIZIZ;
            if (map != null) {
                map.put("cache_state", LIZ().LIZ.name());
            }
            Map<String, String> map2 = c1789640wYx.LIZIZ;
            if (map2 != null) {
                if (str == null) {
                    str = LJIIIIZZ;
                }
                map2.put("cache_desc", str);
            }
        }
    }

    public static Object LJFF(C1789640wYx c1789640wYx, Function0 function0) {
        try {
            return function0.invoke();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.piz.db.ca.pzd1", "reacad", "java/lang/Exception", ProfileManager.VERSION);
            C1790560waR.LIZ.LIZ("JournalCache", O.C("readCacheData error:", e.getMessage()));
            LIZJ(c1789640wYx, O.C("readCacheData. error:", e.getMessage()));
            return null;
        }
    }

    public static void LJIIIIZZ(C1789640wYx c1789640wYx, Function1 function1) {
        try {
            if (LIZ().LIZ == CacheData.State.IN_USE && c1789640wYx != null) {
                c1789640wYx.LIZ = true;
            }
            LIZJ(c1789640wYx, null);
            CacheData.LIZIZ(LIZ(), null, new ALambdaS866S0100000_35(function1, (Function1<? super PzJournalCacheDatabase, Unit>) 284), function1, 1);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.piz.db.ca.pzd1", "wrcad", "java/lang/Exception", ProfileManager.VERSION);
            C1790560waR c1790560waR = C1790560waR.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("writeCacheData error:");
            sb.append(e.getMessage());
            c1790560waR.LIZ("JournalCache", StringBuilderCache.release(sb));
            if (LIZ().LIZ == CacheData.State.IN_USE && c1789640wYx != null) {
                c1789640wYx.LIZ = true;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("writeCacheData error:");
            sb2.append(e.getMessage());
            LIZJ(c1789640wYx, StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("error:");
            sb3.append(e.getMessage());
            LJI("write_cache", StringBuilderCache.release(sb3), false);
        }
    }

    public static void LJI(String str, String str2, boolean z) {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new PzDBCacheManager$releaseJournalWithTagsCache$1(str, str2, z, null), 2, null);
    }
}
