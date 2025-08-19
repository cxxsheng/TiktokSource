package com.ss.android.ugc.aweme.xtab.newtab.strategy;

import X.C932530aGW;
import X.C932770aGu;
import X.C932970aHE;
import X.InterfaceC932980aHF;
import Y.AConsumerS109S0100000_22;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabRevisitAreaLazyLoadExp;
import io.reactivex.Observable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveTabRevisitLoadStrategyManager {
    public static final LiveTabRevisitLoadStrategyManager LIZ = new LiveTabRevisitLoadStrategyManager();
    public static final List<InterfaceC932980aHF> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC932980aHF[]{new InterfaceC932980aHF() { // from class: X.0aHD
        @Override // X.InterfaceC932980aHF
        public final boolean LIZIZ(C932770aGu factors) {
            Intrinsics.checkNotNullParameter(factors, "factors");
            return false;
        }

        @Override // X.InterfaceC932980aHF
        public final String LLIZ() {
            return "NormalRequestLazyDrawStrategy";
        }

        @Override // X.InterfaceC932980aHF
        public final boolean LIZ(C932770aGu factors) {
            Intrinsics.checkNotNullParameter(factors, "factors");
            if (factors.LIZ == 1) {
                return true;
            }
            return false;
        }

        @Override // X.InterfaceC932980aHF
        public final boolean LIZJ(C932770aGu factors) {
            Intrinsics.checkNotNullParameter(factors, "factors");
            if (factors.LIZLLL != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("NormalRequestLazyDrawStrategy");
                sb.append(" first frame has show, not suppressDataDispatch");
                C932530aGW.LJ("LiveTabRevisitLoadStrategyManager", StringBuilderCache.release(sb));
                return false;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("NormalRequestLazyDrawStrategy");
            sb2.append(" on suppressDataDispatch: ");
            sb2.append(factors);
            C932530aGW.LIZIZ("LiveTabRevisitLoadStrategyManager", StringBuilderCache.release(sb2));
            if (!factors.LIZIZ && factors.LIZJ) {
                return false;
            }
            return true;
        }
    }, new InterfaceC932980aHF() { // from class: X.0aHC
        @Override // X.InterfaceC932980aHF
        public final boolean LIZJ(C932770aGu factors) {
            Intrinsics.checkNotNullParameter(factors, "factors");
            return false;
        }

        @Override // X.InterfaceC932980aHF
        public final String LLIZ() {
            return "LazyRequestLazyDrawStrategy";
        }

        @Override // X.InterfaceC932980aHF
        public final boolean LIZ(C932770aGu factors) {
            Intrinsics.checkNotNullParameter(factors, "factors");
            if (factors.LIZ == 2) {
                return true;
            }
            return false;
        }

        @Override // X.InterfaceC932980aHF
        public final boolean LIZIZ(C932770aGu factors) {
            Intrinsics.checkNotNullParameter(factors, "factors");
            if (factors.LIZLLL != null) {
                C932530aGW.LJ("LazyRequestLazyDrawStrategy", "first frame has show, not suppressDataDispatch");
                return false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LazyRequestLazyDrawStrategy");
            sb.append(" on suppressRequest: ");
            sb.append(factors);
            C932530aGW.LIZIZ("LiveTabRevisitLoadStrategyManager", StringBuilderCache.release(sb));
            if (!factors.LIZIZ && factors.LIZJ) {
                return false;
            }
            return true;
        }
    }});
    public static final int LIZJ;
    public static final long LIZLLL;
    public static final C932770aGu LJ;
    public static final Lazy LJFF;

    public static BehaviorSubject LIZ() {
        Object value = LJFF.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (BehaviorSubject) value;
    }

    public static Observable LIZIZ() {
        if (!((C932970aHE) LiveTabRevisitAreaLazyLoadExp.LIZIZ.getValue()).LIZIZ()) {
            return null;
        }
        Observable<T> observableTimeout = LIZ().timeout(LIZJ, TimeUnit.SECONDS);
        Intrinsics.checkNotNullExpressionValue(observableTimeout, "timeout(...)");
        return RxExtKt.LIZ(observableTimeout).doOnError(new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(255), 253));
    }

    static {
        Lazy lazy = LiveTabRevisitAreaLazyLoadExp.LIZIZ;
        LIZJ = ((C932970aHE) lazy.getValue()).LIZJ();
        LIZLLL = ((C932970aHE) lazy.getValue()).LIZ() * 1000;
        C932770aGu c932770aGu = new C932770aGu(0);
        c932770aGu.LIZ = ((C932970aHE) lazy.getValue()).LIZLLL();
        LJ = c932770aGu;
        LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(1031));
    }

    public static boolean LIZJ(String caller) {
        Object next;
        Intrinsics.checkNotNullParameter(caller, "caller");
        if (!((C932970aHE) LiveTabRevisitAreaLazyLoadExp.LIZIZ.getValue()).LIZIZ()) {
            return false;
        }
        Iterator<T> it = LIZIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((InterfaceC932980aHF) next).LIZ(LJ)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InterfaceC932980aHF interfaceC932980aHF = (InterfaceC932980aHF) next;
        if (interfaceC932980aHF != null) {
            C932770aGu c932770aGu = LJ;
            boolean zLIZJ = interfaceC932980aHF.LIZJ(c932770aGu);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("caller: ");
            sb.append(caller);
            sb.append(" --- hit suppressDataDispatch strategy: ");
            sb.append(interfaceC932980aHF.LLIZ());
            sb.append(", result: ");
            sb.append(zLIZJ);
            sb.append(", factors: ");
            sb.append(c932770aGu);
            C932530aGW.LJ("LiveTabRevisitLoadStrategyManager", StringBuilderCache.release(sb));
            return zLIZJ;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("on suppressDataDispatch --- strategyList size: ");
        sb2.append(LIZIZ.size());
        sb2.append(' ');
        C932530aGW.LIZIZ("LiveTabRevisitLoadStrategyManager", StringBuilderCache.release(sb2));
        return false;
    }

    public static boolean LIZLLL(String caller) {
        Object next;
        Intrinsics.checkNotNullParameter(caller, "caller");
        if (!((C932970aHE) LiveTabRevisitAreaLazyLoadExp.LIZIZ.getValue()).LIZIZ()) {
            return false;
        }
        Iterator<T> it = LIZIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((InterfaceC932980aHF) next).LIZ(LJ)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InterfaceC932980aHF interfaceC932980aHF = (InterfaceC932980aHF) next;
        if (interfaceC932980aHF != null) {
            C932770aGu c932770aGu = LJ;
            boolean zLIZIZ = interfaceC932980aHF.LIZIZ(c932770aGu);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("caller: ");
            sb.append(caller);
            sb.append(" --- hit suppressRequest strategy: ");
            sb.append(interfaceC932980aHF.LLIZ());
            sb.append(", result: ");
            sb.append(zLIZIZ);
            sb.append(", factors: ");
            sb.append(c932770aGu);
            C932530aGW.LJ("LiveTabRevisitLoadStrategyManager", StringBuilderCache.release(sb));
            return zLIZIZ;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("on suppressRequest --- strategyList size: ");
        sb2.append(LIZIZ.size());
        sb2.append(' ');
        C932530aGW.LIZIZ("LiveTabRevisitLoadStrategyManager", StringBuilderCache.release(sb2));
        return false;
    }
}
