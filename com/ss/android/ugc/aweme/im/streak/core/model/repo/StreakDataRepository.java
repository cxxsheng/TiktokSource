package com.ss.android.ugc.aweme.im.streak.core.model.repo;

import X.C098S;
import X.C15N6;
import X.C15NA;
import X.C15NB;
import X.C15NF;
import X.C15NG;
import X.C15NN;
import X.C1720320ul9;
import X.C1737530vCu;
import X.C1747830vTW;
import X.C1748600vUl;
import X.C20551015Mz;
import X.C20568815Tv;
import X.C792960Uwt;
import X.InterfaceC20430614qD;
import androidx.collection.RenamedLruCache;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.extension.ThreadExtensionKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.streak.constant.StreakLevel;
import com.ss.android.ugc.aweme.im.streak.constant.StreakState;
import com.ss.android.ugc.aweme.im.streak.core.model.chain.StreakBizDataGeneratorChain;
import com.ss.android.ugc.aweme.im.streak.core.model.datasource.StreakFakeNewDataSource;
import com.ss.android.ugc.aweme.im.streak.core.model.repo.StreakDataRepository;
import com.ss.android.ugc.aweme.im.streak.fake.config.ConsecutiveChatFakeControl;
import com.ss.android.ugc.aweme.im.streak.settings.IMStreakShowReportSettings;
import com.ss.android.ugc.aweme.im.streak.settings.StreakFpsOpt;
import com.ss.android.ugc.aweme.im.thread.IMGrowthAsyncExtKt;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes38.dex */
public final class StreakDataRepository {
    public static final ConcurrentHashMap<String, ConcurrentHashSet<C15NF>> LIZ = new ConcurrentHashMap<>();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(953));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(955));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(954));
    public static final StreakBizDataGeneratorChain LJ;
    public static long LJFF;

    public static RenamedLruCache LIZJ() {
        return (RenamedLruCache) LIZIZ.getValue();
    }

    public static void LJIIIZ() {
        long jLIZ = C20568815Tv.LIZ();
        if (jLIZ != LJFF) {
            LJFF = jLIZ;
            IMGrowthAsyncExtKt.LIZ(EmptyCoroutineContext.INSTANCE, new StreakDataRepository$tryUpdateCache$1(null));
        }
    }

    static {
        final StreakBizDataGeneratorChain streakBizDataGeneratorChain = new StreakBizDataGeneratorChain();
        LJ = streakBizDataGeneratorChain;
        LJFF = C20568815Tv.LIZ();
        final C15NN generator = C15NN.LIZ;
        Intrinsics.checkNotNullParameter(generator, "generator");
        streakBizDataGeneratorChain.LIZIZ.submit(new Runnable() { // from class: X.15NC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                streakBizDataGeneratorChain.LIZ.add(generator);
            }
        });
        InterfaceC20430614qD interfaceC20430614qD = new InterfaceC20430614qD() { // from class: X.15ND
            @Override // X.InterfaceC20430614qD
            public final void LIZ(String conversationId) {
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                C1748600vUl.LJFF(C1748600vUl.LIZ, "ext onDataUpdate:", conversationId, 4);
                StreakDataRepository.LJII(conversationId, false);
            }
        };
        CopyOnWriteArrayList<InterfaceC20430614qD> copyOnWriteArrayList = C15NN.LIZIZ;
        if (!copyOnWriteArrayList.contains(interfaceC20430614qD)) {
            copyOnWriteArrayList.add(interfaceC20430614qD);
        }
        Lazy lazy = ConsecutiveChatFakeControl.LIZIZ;
        if (((C792960Uwt) lazy.getValue()).LIZJ() && ((C792960Uwt) lazy.getValue()).LIZIZ()) {
            final StreakFakeNewDataSource generator2 = StreakFakeNewDataSource.LIZ;
            Intrinsics.checkNotNullParameter(generator2, "generator");
            streakBizDataGeneratorChain.LIZIZ.submit(new Runnable() { // from class: X.15NC
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    streakBizDataGeneratorChain.LIZ.add(generator2);
                }
            });
            InterfaceC20430614qD interfaceC20430614qD2 = new InterfaceC20430614qD() { // from class: X.15NE
                @Override // X.InterfaceC20430614qD
                public final void LIZ(String conversationId) {
                    Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                    C1748600vUl.LJFF(C1748600vUl.LIZ, "fake onDataUpdate:", conversationId, 4);
                    StreakDataRepository.LJII(conversationId, false);
                }
            };
            generator2.getClass();
            CopyOnWriteArrayList<InterfaceC20430614qD> copyOnWriteArrayList2 = StreakFakeNewDataSource.LIZIZ;
            if (!copyOnWriteArrayList2.contains(interfaceC20430614qD2)) {
                copyOnWriteArrayList2.add(interfaceC20430614qD2);
            }
        }
    }

    public static StreakState LJI(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        C15NB c15nbLIZLLL = LIZLLL(conversationId);
        if (c15nbLIZLLL != null) {
            return c15nbLIZLLL.a;
        }
        return null;
    }

    public static String LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(C20568815Tv.LIZ());
        return StringBuilderCache.release(sb);
    }

    public static C15NB LIZLLL(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        C15N6 c15n6 = (C15N6) LIZJ().get(LIZ(conversationId));
        if (c15n6 != null) {
            return c15n6.LIZ;
        }
        return null;
    }

    public static StreakState LIZIZ(String conversationId) {
        StreakState streakState;
        StreakState streakState2;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("zyh ttt getRealStreakCacheBizData ");
        C15N6 c15n6 = (C15N6) LIZJ().get(LIZ(conversationId));
        if (c15n6 == null || (streakState = c15n6.LJ) == null) {
            streakState = StreakState.LIGHT_DOWN;
        }
        sb.append(streakState);
        IMLog.LIZ(StringBuilderCache.release(sb));
        C15N6 c15n62 = (C15N6) LIZJ().get(LIZ(conversationId));
        if (c15n62 == null || (streakState2 = c15n62.LJ) == null) {
            return StreakState.LIGHT_DOWN;
        }
        return streakState2;
    }

    public static void LJ(final String conversationId, final Function1 function1) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        C15NB c15nbLIZLLL = LIZLLL(conversationId);
        if (c15nbLIZLLL != null) {
            if (function1 != null) {
                function1.invoke(c15nbLIZLLL);
                return;
            }
            return;
        }
        LJ.LIZIZ(conversationId, new C15NA() { // from class: X.15N3
            @Override // X.C15NA
            public final void LIZ(C15N6 data) {
                Intrinsics.checkNotNullParameter(data, "data");
                ConcurrentHashMap<String, ConcurrentHashSet<C15NF>> concurrentHashMap = StreakDataRepository.LIZ;
                StreakDataRepository.LJIIJ(conversationId, data, false);
                Function1<C15NB, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(data.LIZ);
                }
            }
        }, true);
    }

    public static void LJFF(final String conversationId, final Function1 callback) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C15NB c15nbLIZLLL = LIZLLL(conversationId);
        if (c15nbLIZLLL != null) {
            callback.invoke(c15nbLIZLLL);
        } else {
            LJ.LIZIZ(conversationId, new C15NA() { // from class: X.15N4
                @Override // X.C15NA
                public final void LIZ(C15N6 data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    ConcurrentHashMap<String, ConcurrentHashSet<C15NF>> concurrentHashMap = StreakDataRepository.LIZ;
                    StreakDataRepository.LJIIJ(conversationId, data, false);
                    callback.invoke(data.LIZ);
                }
            }, false);
        }
    }

    public static void LJIIJJI(String conversationId, C15NF listener) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        ConcurrentHashSet<C15NF> concurrentHashSet = LIZ.get(conversationId);
        if (concurrentHashSet != null) {
            concurrentHashSet.remove(listener);
        }
    }

    public static void LJII(final String str, final boolean z) {
        LJIIIZ();
        if (LIZ.get(str) == null) {
            C15N6 c15n6 = (C15N6) LIZJ().get(LIZ(str));
            if (c15n6 != null) {
                c15n6.LJII = true;
                return;
            }
            return;
        }
        LJ.LIZIZ(str, new C15NA() { // from class: X.15N5
            @Override // X.C15NA
            public final void LIZ(C15N6 data) {
                Intrinsics.checkNotNullParameter(data, "data");
                ConcurrentHashMap<String, ConcurrentHashSet<C15NF>> concurrentHashMap = StreakDataRepository.LIZ;
                StreakDataRepository.LJIIJ(str, data, z);
            }
        }, true);
    }

    public static void LJIIIIZZ(String conversationId, C15NF listener, boolean z) {
        ConcurrentHashSet<C15NF> concurrentHashSet;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        ConcurrentHashMap<String, ConcurrentHashSet<C15NF>> concurrentHashMap = LIZ;
        if (concurrentHashMap.get(conversationId) == null) {
            concurrentHashMap.put(conversationId, new ConcurrentHashSet<>());
        }
        ConcurrentHashSet<C15NF> concurrentHashSet2 = concurrentHashMap.get(conversationId);
        if ((concurrentHashSet2 == null || !concurrentHashSet2.contains(listener)) && (concurrentHashSet = concurrentHashMap.get(conversationId)) != null) {
            concurrentHashSet.add(listener);
        }
        if (z) {
            LJII(conversationId, true);
        }
    }

    public static void LJIIJ(final String str, final C15N6 c15n6, final boolean z) {
        boolean z2;
        C15N6 c15n62 = (C15N6) LIZJ().get(LIZ(str));
        C20551015Mz.LIZJ(c15n6);
        C1748600vUl c1748600vUl = C1748600vUl.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyStreakDataUpdate： cacheBizData==");
        sb.append(c15n62);
        sb.append(", newBizData==");
        sb.append(c15n6);
        C1748600vUl.LJFF(c1748600vUl, StringBuilderCache.release(sb), str, 4);
        if (!Intrinsics.areEqual(c15n62, c15n6)) {
            EventBusWrapper.post(new C1720320ul9("key_refresh_actionbar", null, true, false, null, false, 58));
        }
        if (!Intrinsics.areEqual(c15n62, c15n6) || z) {
            if (StreakFpsOpt.LIZJ) {
                C1748600vUl.LJFF(c1748600vUl, "notifyStreakDataUpdate： put  newBizData", str, 4);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("notifyStreakDataUpdate： put  newBizData==");
                sb2.append(c15n6);
                C1748600vUl.LJFF(c1748600vUl, StringBuilderCache.release(sb2), str, 4);
            }
            if (c15n62 != null && c15n62.LIZIZ == c15n6.LIZIZ) {
                c15n6.LJFF = c15n62.LJFF;
                c15n6.LJI = c15n62.LJI;
            } else {
                c15n6.LJFF = C1737530vCu.LIZ();
                if (c15n62 == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                c15n6.LJI = z2;
                if (c15n62 != null && C098S.LIZ(Boolean.valueOf(c15n62.LJII)) && ((C15NG) IMStreakShowReportSettings.LIZIZ.getValue()).LIZLLL()) {
                    StreakDataRepository$reportStreakSyncShow$1 streakDataRepository$reportStreakSyncShow$1 = new StreakDataRepository$reportStreakSyncShow$1(c15n62, c15n6, str, null);
                    ConcurrentHashMap<String, CoroutineScope> concurrentHashMap = IMGrowthAsyncExtKt.LIZ;
                    BuildersKt__Builders_commonKt.launch$default((CoroutineScope) IMGrowthAsyncExtKt.LIZIZ.getValue(), Dispatchers.getUnconfined(), null, streakDataRepository$reportStreakSyncShow$1, 2, null);
                }
            }
            c15n6.LJII = false;
            String strLIZ = LIZ(str);
            LIZJ().put(strLIZ, c15n6);
            if (c15n6.LIZ.c.length() != 0 && !Intrinsics.areEqual(c15n6.LIZ.c, StreakLevel.LEVEL_NO_LEVEL.getLevel())) {
                ((RenamedLruCache) LIZJ.getValue()).put(strLIZ, c15n6);
            } else {
                ((RenamedLruCache) LIZJ.getValue()).remove(strLIZ);
            }
            if (C1747830vTW.LIZIZ(c15n6.LIZ) != null) {
                ((RenamedLruCache) LIZLLL.getValue()).put(strLIZ, c15n6);
            } else {
                ((RenamedLruCache) LIZLLL.getValue()).remove(strLIZ);
            }
            ThreadExtensionKt.LIZ(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.im.streak.core.model.repo.StreakDataRepository$notifyListeners$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    ConcurrentHashSet<C15NF> concurrentHashSet = StreakDataRepository.LIZ.get(str);
                    if (concurrentHashSet != null) {
                        String str2 = str;
                        C15N6 c15n63 = c15n6;
                        boolean z3 = z;
                        Iterator<C15NF> it = concurrentHashSet.iterator();
                        while (it.hasNext()) {
                            C15NF next = it.next();
                            C15NB c15nb = c15n63.LIZ;
                            if (z3) {
                                c15nb.s = true;
                            }
                            next.LIZ(str2, c15nb);
                        }
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }
}
