package com.ss.android.ugc.aweme.pizza_impl.mob;

import X.C0UMM;
import X.C1790350wa6;
import X.C1790480waJ;
import X.C1790590waU;
import X.C1790680wad;
import X.C1790700waf;
import X.C1790720wah;
import X.C968690bCq;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.apm.util.ThreadUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.pizza_impl.component.PzComponent;
import com.ss.android.ugc.aweme.pizza_impl.data.PzConfigDataManager;
import com.ss.android.ugc.aweme.pizza_impl.domain.PzDomain;
import com.ss.android.ugc.aweme.pizza_impl.domain.PzDomainsManager;
import com.ss.android.ugc.aweme.pizza_impl.setting.PizzaAddStrategyOptimizeMobAB;
import com.ss.android.ugc.aweme.pizza_impl.setting.PizzaDomainConfigLoadMobAB;
import com.ss.android.ugc.aweme.pizza_impl.setting.PzActionMobOpt;
import com.ss.android.ugc.aweme.pizza_impl.setting.PzMobForbid;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes30.dex */
public final class PzMobHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LJI(String str, Map map) {
        if (((Boolean) PzMobForbid.LIZ.getValue()).booleanValue()) {
            C1790590waU.LIZ.LJI("Mob", "forbid report. event:".concat(str));
        } else {
            TrackerAttributionWrapper.mobClickHelperOnEventV3(str, (Map<String, String>) map, "com.ss.android.ugc.aweme.pizza_impl.mob.PzMobHelper", "com.ss.android.ugc.aweme.pizza_impl.mob.PzMobHelper", "report", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
        }
    }

    public static void LIZLLL(PzComponent component, C1790480waJ strategy, long j) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        if (!((Boolean) PizzaAddStrategyOptimizeMobAB.LIZ.getValue()).booleanValue()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new PzMobHelper$mobVerifyCostTime$1(component, strategy, (int) (SystemClock.elapsedRealtime() - j), null), 2, null);
    }

    public static void LJ(PzComponent component, long j, String invokeType) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(invokeType, "invokeType");
        if (!((Boolean) PizzaAddStrategyOptimizeMobAB.LIZ.getValue()).booleanValue()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new PzMobHelper$mobVerifyDelayTime$1(component, (int) (SystemClock.elapsedRealtime() - j), invokeType, null), 2, null);
    }

    public static void LJFF(int i, PzComponent component, String actionType, String fromState) {
        long j;
        boolean z;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(fromState, "fromState");
        if (!((Boolean) PzActionMobOpt.LIZ.getValue()).booleanValue()) {
            return;
        }
        String strId = component.id();
        String strType = component.type();
        String strDomain = component.domain();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C1790700waf c1790700waf = component.LIZLLL;
        if (c1790700waf != null) {
            j = c1790700waf.LIZLLL;
        } else {
            j = 0;
        }
        long j2 = jElapsedRealtime - j;
        C1790680wad c1790680wad = component.LIZIZ;
        if (c1790680wad != null) {
            z = c1790680wad.LIZJ;
        } else {
            z = false;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new PzMobHelper$onComponentAction$1(i, actionType, strId, strType, strDomain, fromState, j2, z, null), 2, null);
    }

    public static void LIZ(PzComponent component, PzDomain pzDomain, C968690bCq registryVerifyMobParams, C1790720wah c1790720wah) {
        int i;
        String strLIZJ;
        int i2;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(pzDomain, "pzDomain");
        Intrinsics.checkNotNullParameter(registryVerifyMobParams, "registryVerifyMobParams");
        ConcurrentHashMap<String, PzDomain> concurrentHashMap = PzDomainsManager.LIZ;
        Intrinsics.checkNotNullParameter(pzDomain.LIZ, "domainName");
        if (!(!Intrinsics.areEqual(((Map) PzDomainsManager.LIZJ.getValue()).get(r1), Boolean.FALSE))) {
            return;
        }
        String strId = component.id();
        String strType = component.type();
        String domainName = pzDomain.LIZ;
        C1790350wa6 c1790350wa6 = pzDomain.LIZIZ;
        int iIntValue = -1;
        if (c1790350wa6 != null) {
            i = c1790350wa6.LJIIIZ;
        } else {
            i = -1;
        }
        C1790350wa6 c1790350wa62 = pzDomain.LIZIZ;
        if (c1790350wa62 == null || (strLIZJ = c1790350wa62.LIZJ()) == null) {
            strLIZJ = "null";
        }
        Intrinsics.checkNotNullParameter(domainName, "domainName");
        Integer num = PzConfigDataManager.LJIIJ.get(domainName);
        if (num != null && (iIntValue = num.intValue()) == 6) {
            iIntValue = 2;
        }
        C1790680wad c1790680wad = component.LIZIZ;
        if (c1790680wad != null && c1790680wad.LJII) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new PzMobHelper$componentVerify$1(domainName, i, iIntValue, strLIZJ, strId, strType, registryVerifyMobParams, i2, ThreadUtils.isMainThread(), component, c1790720wah, null), 2, null);
    }

    public static void LIZJ(C0UMM from, long j, long j2, String domain, int i) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(domain, "domain");
        if (!((Boolean) PizzaDomainConfigLoadMobAB.LIZ.getValue()).booleanValue()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new PzMobHelper$mobPizzaDomainConfigLoad$1(domain, j, i, from, ThreadUtils.isMainThread(), j2, null), 2, null);
    }

    public static void LIZIZ(int i, int i2, long j, String method, String str, Map map, boolean z) {
        Intrinsics.checkNotNullParameter(method, "method");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new PzMobHelper$mobDbTrace$1(map, method, z, i, j, i2, str, null), 2, null);
    }
}
