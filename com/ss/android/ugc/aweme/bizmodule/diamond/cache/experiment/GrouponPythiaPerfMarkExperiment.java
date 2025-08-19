package com.ss.android.ugc.aweme.bizmodule.diamond.cache.experiment;

import X.C975050bN6;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.HashSet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey("groupon_pythia_perf_mark_config")
/* loaded from: classes17.dex */
public final class GrouponPythiaPerfMarkExperiment {
    public static final HashSet<String> LIZ = new HashSet<>();

    @Group(isDefault = true, value = "对照组")
    public static final C975050bN6 LIZIZ = new C975050bN6(0, MapsKt__MapsKt.emptyMap());
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(331));

    /* JADX WARN: Removed duplicated region for block: B:26:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(java.lang.String r8) {
        /*
            kotlin.Lazy r1 = com.ss.android.ugc.aweme.bizmodule.diamond.cache.experiment.GrouponPythiaPerfMarkExperiment.LIZJ
            java.lang.Object r0 = r1.getValue()
            X.0bN6 r0 = (X.C975050bN6) r0
            java.lang.Integer r0 = r0.LIZ()
            r7 = 0
            if (r0 == 0) goto La9
            int r0 = r0.intValue()
            r5 = 1
            if (r0 != r5) goto La9
            java.lang.Object r0 = r1.getValue()
            X.0bN6 r0 = (X.C975050bN6) r0
            java.util.Map r0 = r0.LIZIZ()
            if (r0 == 0) goto La9
            java.lang.Object r4 = r0.get(r8)
            X.0bhN r4 = (X.C987620bhN) r4
            if (r4 == 0) goto La9
            boolean r0 = X.C987630bhO.LIZ
            if (r0 != 0) goto L37
            X.C987630bhO.LIZ = r5
            android.app.Application r0 = com.bytedance.locallife.aweme.groupon.basic.utils.ApplicationUtil.LIZ()
            X.C199997136y.LIZJ(r0)
        L37:
            X.0jHR r0 = X.AnonymousClass1373.LIZ()
            r1 = 0
            if (r0 == 0) goto La6
            X.0bhT r0 = (X.C987680bhT) r0
            X.0cMX r0 = r0.LIZ
            if (r0 == 0) goto La6
            float r6 = r0.LIZJ()
            int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r0 <= 0) goto La7
            r0 = 1120403456(0x42c80000, float:100.0)
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 >= 0) goto La7
            int r0 = r4.LIZ()
            float r0 = (float) r0
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 > 0) goto La7
            r3 = 1
        L5c:
            java.util.HashSet<java.lang.String> r1 = com.ss.android.ugc.aweme.bizmodule.diamond.cache.experiment.GrouponPythiaPerfMarkExperiment.LIZ
            boolean r0 = r1.contains(r8)
            if (r0 != 0) goto La5
            r1.add(r8)
            r0 = 4
            kotlin.Pair[] r2 = new kotlin.Pair[r0]
            java.lang.String r0 = "scene_name"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r8)
            r2[r7] = r0
            java.lang.String r1 = "instant_value"
            java.lang.String r0 = java.lang.String.valueOf(r6)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            r2[r5] = r0
            int r0 = r4.LIZ()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "threshold_value"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
            r0 = 2
            r2[r0] = r1
            java.lang.String r1 = "result"
            java.lang.String r0 = java.lang.String.valueOf(r3)
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            r0 = 3
            r2[r0] = r1
            java.util.Map r1 = kotlin.collections.MapsKt.mapOf(r2)
            java.lang.String r0 = "local_life_pythia_perf_mark"
            X.C1002310c54.LIZJ(r0, r1)
        La5:
            return r3
        La6:
            r6 = 0
        La7:
            r3 = 0
            goto L5c
        La9:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizmodule.diamond.cache.experiment.GrouponPythiaPerfMarkExperiment.LIZ(java.lang.String):boolean");
    }
}
