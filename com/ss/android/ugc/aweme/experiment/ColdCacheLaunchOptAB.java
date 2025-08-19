package com.ss.android.ugc.aweme.experiment;

import X.C1238780iET;
import X.C1238850iEa;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.ss.android.ugc.aweme.utils.PlaytimeEvaluatorHelper;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

@ABKey("cold_cache_launch_opt_ab")
/* loaded from: classes21.dex */
public final class ColdCacheLaunchOptAB {

    @Group(isDefault = true, value = "不开启")
    public static final C1238850iEa LIZ = new C1238850iEa();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(628));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(629));

    public static final C1238780iET LIZJ() {
        return (C1238780iET) LIZJ.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005d A[PHI: r1 r3
      0x005d: PHI (r1v6 X.0iET) = (r1v4 X.0iET), (r1v7 X.0iET) binds: [B:19:0x005b, B:15:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x005d: PHI (r3v5 int) = (r3v4 int), (r3v3 int) binds: [B:19:0x005b, B:15:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJ() {
        /*
            com.bytedance.ies.abmock.ABManager r0 = com.bytedance.ies.abmock.ABManager.getInstance()
            r1 = 1
            java.lang.String r2 = "cold_cache_launch_opt_ab"
            r3 = 31744(0x7c00, float:4.4483E-41)
            java.lang.Class<X.0iEa> r4 = X.C1238850iEa.class
            X.0iEa r5 = com.ss.android.ugc.aweme.experiment.ColdCacheLaunchOptAB.LIZ
            java.lang.Object r4 = r0.getValueSafely(r1, r2, r3, r4, r5)
            X.0iEa r4 = (X.C1238850iEa) r4
            if (r4 != 0) goto L16
            r4 = r5
        L16:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r4)
            java.lang.String r6 = "cold_cache_launch_opt_repo"
            r5 = 0
            if (r0 == 0) goto L27
            com.bytedance.keva.Keva r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(r6, r5)
            r0.clear()
            return
        L27:
            com.ss.android.ugc.aweme.service.IPerfService$Companion r0 = com.ss.android.ugc.aweme.service.IPerfService.Companion
            r0.getClass()
            com.ss.android.ugc.aweme.service.IPerfService r0 = com.ss.android.ugc.aweme.service.IPerfService.Companion.LIZ()
            com.ss.android.ugc.aweme.interfaces.IDeviceTypeInfo r1 = r0.getDeviceTypeInfo()
            boolean r0 = r1.isPerformancePoor()
            if (r0 == 0) goto L7e
            r3 = 3
        L3b:
            java.util.Map r1 = r4.LIZ()
            r2 = 0
            if (r1 == 0) goto L4c
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            java.lang.Object r1 = r1.get(r0)
            if (r1 != 0) goto L5d
        L4c:
            java.util.Map r1 = r4.LIZ()
            if (r1 == 0) goto L69
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            java.lang.Object r1 = r1.get(r0)
            r3 = 0
            if (r1 == 0) goto L69
        L5d:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            java.util.Map r2 = kotlin.collections.MapsKt.mapOf(r0)
        L69:
            r4.LIZJ(r2)
            com.bytedance.keva.Keva r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(r6, r5)
            com.google.gson.Gson r0 = com.ss.android.ugc.aweme.utils.GsonUtil.getGson()
            java.lang.String r1 = com.bytedance.mt.protector.impl.GsonProtectorUtils.toJson(r0, r4)
            java.lang.String r0 = "config"
            r2.storeString(r0, r1)
            return
        L7e:
            boolean r0 = r1.isPerformanceMedium()
            if (r0 == 0) goto L86
            r3 = 2
            goto L3b
        L86:
            r3 = 1
            goto L3b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.experiment.ColdCacheLaunchOptAB.LJ():void");
    }

    @JvmStatic
    public static final boolean LIZLLL(int i) {
        if (((C1238850iEa) LIZIZ.getValue()).LIZIZ() && (i & LIZJ().LIZLLL()) > 0) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final long LIZ(int i) {
        Map<Integer, Long> mapLIZIZ;
        Long l;
        int i2 = 0;
        while (i > 0) {
            i2++;
            i >>= 1;
        }
        Map<Integer, Long> mapLIZIZ2 = LIZJ().LIZIZ();
        if ((mapLIZIZ2 != null && (l = mapLIZIZ2.get(Integer.valueOf(i2))) != null) || ((mapLIZIZ = LIZJ().LIZIZ()) != null && (l = mapLIZIZ.get(0)) != null)) {
            return l.longValue();
        }
        return 0L;
    }

    @JvmStatic
    public static final long LIZIZ(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        if ((LIZJ().LIZLLL() & LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP) > 0) {
            return PlaytimeEvaluatorHelper.LIZLLL(0, id);
        }
        if ((LIZJ().LIZLLL() & 131072) > 0) {
            return PlaytimeEvaluatorHelper.LIZLLL(1, id);
        }
        return 0L;
    }
}
