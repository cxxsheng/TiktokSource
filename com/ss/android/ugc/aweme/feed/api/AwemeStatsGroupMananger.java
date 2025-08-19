package com.ss.android.ugc.aweme.feed.api;

import X.C1102470egc;
import X.C960470aza;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;

/* loaded from: classes19.dex */
public final class AwemeStatsGroupMananger {
    public static Job LIZJ;
    public static String LIZLLL;
    public static volatile boolean LJII;
    public static final List<Map<String, String>> LIZ = new ArrayList();
    public static final List<String> LIZIZ = new ArrayList();
    public static String LJ = "";
    public static String LJFF = "";
    public static final C960470aza LJI = new C960470aza();
    public static final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(255));
    public static final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(254));
    public static String LJIIJ = AccountProxyService.userService().getCurUserId();

    public static boolean LIZIZ() {
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (!Intrinsics.areEqual(LJIIJ, curUserId)) {
            LJIIJ = curUserId;
            ((ArrayList) LIZ).clear();
            ((ArrayList) LIZIZ).clear();
            return true;
        }
        return false;
    }

    public static void LIZJ() {
        if (((ArrayList) LIZ).size() != 0 && !LJII) {
            LJII = true;
            LJI.LIZIZ = System.currentTimeMillis();
            Job job = LIZJ;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            LIZJ = null;
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AwemeStatsGroupMananger$report$1(null), 3, null);
        }
    }

    public static void LIZ(String str, Map map) {
        Intrinsics.checkNotNullParameter(map, "map");
        LIZIZ();
        ((ArrayList) LIZ).add(map);
        List<String> list = LIZIZ;
        HashMap map2 = (HashMap) map;
        Object obj = map2.get("item_id");
        if (obj == null) {
            obj = "";
        }
        ((ArrayList) list).add(obj);
        LIZLLL = str;
        LJ = (String) map2.get("tab_type");
        LJFF = (String) map2.get("aweme_type");
        if (LIZJ == null) {
            LJI.LIZ = System.currentTimeMillis();
            LIZJ = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault()), null, null, new AwemeStatsGroupMananger$startTimer$1(null), 3, null);
        }
        if (r3.size() >= C1102470egc.LIZ.LIZ()) {
            LIZJ();
        }
    }
}
