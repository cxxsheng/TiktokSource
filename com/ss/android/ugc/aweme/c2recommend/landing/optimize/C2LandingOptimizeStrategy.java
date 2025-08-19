package com.ss.android.ugc.aweme.c2recommend.landing.optimize;

import X.C2317708vs;
import X.C774050UHw;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes42.dex */
public final class C2LandingOptimizeStrategy {
    public static final CoroutineScope LIZ = CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO());
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(191));

    public static Keva LIZJ() {
        return (Keva) LIZIZ.getValue();
    }

    public static void LIZIZ() {
        Long lValueOf = Long.valueOf(LIZJ().getLong("current_vid", 0L));
        if (lValueOf.longValue() <= 0) {
            lValueOf = null;
        }
        long jLJII = C2LandingOptimizeExp.LIZIZ().LJII();
        if (lValueOf == null || lValueOf.longValue() != jLJII) {
            LIZJ().storeBoolean("last_exit_in_c2", false);
            LIZJ().storeInt("consecutive_exit_time", 0);
            LIZJ().storeBoolean("enter_effective_status", false);
            LIZJ().storeLong("exit_protection_start_time", 0L);
            LIZJ().storeLong("exit_c2_time", 0L);
            LIZJ().storeStringSet("card_click_time_set", SetsKt__SetsKt.emptySet());
            LIZJ().storeLong("current_vid", C2LandingOptimizeExp.LIZIZ().LJII());
        }
    }

    public static void LIZLLL(boolean z) {
        BuildersKt__Builders_commonKt.launch$default(LIZ, null, null, new C2LandingOptimizeStrategy$updateConsumeFall$1(new C2317708vs(!z ? 1 : 0, System.currentTimeMillis() / 1000, C2LandingOptimizeExp.LIZIZ().LJII(), C2LandingOptimizeExp.LIZIZ().LIZJ(), C2LandingOptimizeExp.LIZIZ().LIZIZ(), C2LandingOptimizeExp.LIZIZ().LJ(), C2LandingOptimizeExp.LIZIZ().LIZ(), C2LandingOptimizeExp.LIZIZ().LJFF()), null), 3, null);
    }

    public static void LIZ(EffectiveConditionAction action) {
        long j;
        int i;
        Intrinsics.checkNotNullParameter(action, "action");
        LIZIZ();
        if (LIZJ().getBoolean("enter_effective_status", false)) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Set<String> stringSet = LIZJ().getStringSet("card_click_time_set", SetsKt__SetsKt.emptySet());
        Intrinsics.checkNotNullExpressionValue(stringSet, "getStringSet(...)");
        List listSorted = CollectionsKt___CollectionsKt.sorted(stringSet);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSorted) {
            if (jCurrentTimeMillis - Long.parseLong((String) obj) <= C2LandingOptimizeExp.LIZIZ().LIZJ() * 86400000) {
                arrayList.add(obj);
            }
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        mutableList.add(String.valueOf(jCurrentTimeMillis));
        if (mutableList.size() > C2LandingOptimizeExp.LIZIZ().LIZIZ()) {
            CollectionsKt__MutableCollectionsKt.removeFirst(mutableList);
        }
        Set<String> set = CollectionsKt___CollectionsKt.toSet(mutableList);
        int[] iArr = C774050UHw.LIZ;
        int i2 = iArr[action.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                j = jCurrentTimeMillis;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            j = LIZJ().getLong("exit_c2_time", 0L);
        }
        if (set.size() >= C2LandingOptimizeExp.LIZIZ().LIZIZ() && jCurrentTimeMillis - j <= C2LandingOptimizeExp.LIZIZ().LIZJ() * 86400000) {
            long j2 = LIZJ().getLong("exit_protection_start_time", 0L);
            if (jCurrentTimeMillis - j2 <= C2LandingOptimizeExp.LIZIZ().LJFF() * 86400000 && j2 > 0) {
                i = 1;
            } else {
                LIZJ().storeBoolean("enter_effective_status", true);
                LIZJ().storeStringSet("card_click_time_set", SetsKt__SetsKt.emptySet());
                LIZJ().storeLong("exit_c2_time", 0L);
                LIZLLL(true);
                return;
            }
        } else {
            i = 1;
        }
        int i3 = iArr[action.ordinal()];
        if (i3 != i) {
            if (i3 == 2) {
                LIZJ().storeLong("exit_c2_time", jCurrentTimeMillis);
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        LIZJ().storeStringSet("card_click_time_set", set);
    }
}
