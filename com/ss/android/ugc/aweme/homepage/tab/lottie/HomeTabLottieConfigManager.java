package com.ss.android.ugc.aweme.homepage.tab.lottie;

import X.C1BXY;
import X.C1FEP;
import X.C2307601FEd;
import X.C561660Lth;
import X.C807102yo;
import X.InterfaceC415110G9i;
import X.InterfaceC561550LtW;
import bytekn.foundation.concurrent.CurrentThreadKt;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* loaded from: classes47.dex */
public final class HomeTabLottieConfigManager {
    public static volatile C807102yo LIZ;
    public static final Lazy LIZIZ;
    public static final CopyOnWriteArrayList<WeakReference<InterfaceC415110G9i>> LIZJ;
    public static final long LIZLLL;
    public static boolean LJ;
    public static boolean LJFF;
    public static boolean LJI;
    public static final Job LJII;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(343));
        LIZIZ = lazy;
        LIZJ = new CopyOnWriteArrayList<>();
        LIZLLL = ((Number) HomeTabLottieConfigLatencyTime.LIZ.getValue()).intValue() * 1000;
        C561660Lth c561660Lth = C561660Lth.LIZIZ;
        LIZ = (C807102yo) c561660Lth.LIZLLL("tab_lottie");
        c561660Lth.LIZIZ((InterfaceC561550LtW) lazy.getValue());
        c561660Lth.LJ();
        C1BXY homeTabPzAbility = EzHomePage.INSTANCE.getHomeTabPzAbility();
        if (homeTabPzAbility != null) {
            homeTabPzAbility.gP();
        }
        LJII = BuildersKt__Builders_commonKt.launch$default((CoroutineScope) TabLottieScope.LIZ.getValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new AnonymousClass3(null), 2, null);
    }

    public static Map LIZIZ() {
        Map<String, C1FEP> mapLIZ;
        C2307601FEd c2307601FEdLIZLLL;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C807102yo c807102yo = LIZ;
        if (c807102yo != null && (mapLIZ = c807102yo.LIZ()) != null) {
            for (Map.Entry<String, C1FEP> entry : mapLIZ.entrySet()) {
                C1FEP value = entry.getValue();
                if (value != null && (c2307601FEdLIZLLL = value.LIZLLL()) != null) {
                    String[] strArr = new String[4];
                    String strLJI = c2307601FEdLIZLLL.LJI();
                    String str = "";
                    if (strLJI == null) {
                        strLJI = "";
                    }
                    strArr[0] = strLJI;
                    String strLJ = c2307601FEdLIZLLL.LJ();
                    if (strLJ == null) {
                        strLJ = "";
                    }
                    strArr[1] = strLJ;
                    String strLJII = c2307601FEdLIZLLL.LJII();
                    if (strLJII == null) {
                        strLJII = "";
                    }
                    strArr[2] = strLJII;
                    String strLJFF = c2307601FEdLIZLLL.LJFF();
                    if (strLJFF != null) {
                        str = strLJFF;
                    }
                    strArr[3] = str;
                    linkedHashMap.put(entry.getKey(), CollectionsKt__CollectionsKt.listOf((Object[]) strArr));
                }
            }
        }
        Lazy lazy = TabLottieScope.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getAllUrls: ");
        sb.append(linkedHashMap);
        TabLottieScope.LIZ(StringBuilderCache.release(sb));
        return linkedHashMap;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.tab.lottie.HomeTabLottieConfigManager$3", f = "HomeTabLottieConfigManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.homepage.tab.lottie.HomeTabLottieConfigManager$3, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws InterruptedException {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CurrentThreadKt.sleep(HomeTabLottieConfigManager.LIZLLL);
                HomeTabLottieConfigManager.LJ(3);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public static void LIZ(InterfaceC415110G9i listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if ((LJ && LJFF) || LJI) {
            listener.LIZ();
        }
        LIZJ.add(new WeakReference<>(listener));
    }

    public static C1FEP LIZJ(String bizId) {
        Map<String, C1FEP> mapLIZ;
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        C807102yo c807102yo = LIZ;
        if (c807102yo != null && (mapLIZ = c807102yo.LIZ()) != null) {
            return mapLIZ.get(bizId);
        }
        return null;
    }

    public static void LJ(int i) {
        Lazy lazy = TabLottieScope.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyRequestFinished, event: ");
        sb.append(i);
        TabLottieScope.LIZ(StringBuilderCache.release(sb));
        BuildersKt__Builders_commonKt.launch$default((CoroutineScope) TabLottieScope.LIZ.getValue(), null, null, new HomeTabLottieConfigManager$notifyRequestFinished$1(i, null), 3, null);
    }

    public static boolean LIZLLL(String lottieId, boolean z) {
        Intrinsics.checkNotNullParameter(lottieId, "lottieId");
        C1FEP c1fepLIZJ = LIZJ(lottieId);
        if (z) {
            if (c1fepLIZJ == null) {
                return false;
            }
        } else {
            if (c1fepLIZJ != null) {
            }
            return true;
        }
        if (Intrinsics.areEqual(c1fepLIZJ.LIZIZ(), Boolean.TRUE)) {
            return false;
        }
        return true;
    }
}
