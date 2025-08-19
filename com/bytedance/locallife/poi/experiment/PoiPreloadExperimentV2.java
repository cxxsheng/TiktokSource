package com.bytedance.locallife.poi.experiment;

import com.ss.android.ugc.aweme.poi.perf.PoiLynxPreloadRule;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes32.dex */
public final class PoiPreloadExperimentV2 {
    public static final Map<String, List<PoiLynxPreloadRule>> LIZ = new LinkedHashMap();

    /* loaded from: classes26.dex */
    public enum Type {
        LIBRA("libra"),
        SETTINGS("settings");

        public final String value;

        public final String getValue() {
            return this.value;
        }

        Type(String str) {
            this.value = str;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LIZ(java.lang.String r6, com.bytedance.locallife.poi.experiment.PoiPreloadExperimentV2.Type r7) {
        /*
            r2 = 1
            r5 = 0
            int[] r1 = X.C1499260p0b.LIZ     // Catch: java.lang.Throwable -> L84
            int r0 = r7.ordinal()     // Catch: java.lang.Throwable -> L84
            r1 = r1[r0]     // Catch: java.lang.Throwable -> L84
            if (r1 == r2) goto L10
            r0 = 2
            if (r1 != r0) goto L38
            goto L3a
        L10:
            com.bytedance.locallife.dito.Dito r0 = com.bytedance.locallife.dito.Dito.LIZ     // Catch: java.lang.Throwable -> L84
            X.0cCw r0 = X.C1912680zlP.LIZ()     // Catch: java.lang.Throwable -> L84
            if (r0 == 0) goto L38
            X.0zZL r0 = (X.C1905200zZL) r0     // Catch: java.lang.Throwable -> L84
            java.lang.Object r0 = r0.LIZIZ(r6)     // Catch: java.lang.Throwable -> L84
            if (r0 == 0) goto L38
            java.lang.String r2 = r0.toString()     // Catch: java.lang.Throwable -> L84
            X.0w9O r0 = new X.0w9O     // Catch: java.lang.Throwable -> L84
            r0.<init>()     // Catch: java.lang.Throwable -> L84
            java.lang.reflect.Type r1 = r0.getType()     // Catch: java.lang.Throwable -> L84
            com.google.gson.Gson r0 = X.C02A8.LIZIZ()     // Catch: java.lang.Throwable -> L84
            java.lang.Object r1 = com.bytedance.mt.protector.impl.GsonProtectorUtils.fromJson(r0, r2, r1)     // Catch: java.lang.Throwable -> L84
            java.util.List r1 = (java.util.List) r1     // Catch: java.lang.Throwable -> L84
            goto L80
        L38:
            r1 = r5
            goto L80
        L3a:
            com.bytedance.locallife.dito.Dito r0 = com.bytedance.locallife.dito.Dito.LIZ     // Catch: java.lang.Throwable -> L84
            X.0cCw r1 = X.C1912680zlP.LIZ()     // Catch: java.lang.Throwable -> L84
            if (r1 == 0) goto L38
            java.lang.String r0 = "poi_lynx_opt"
            X.0zZL r1 = (X.C1905200zZL) r1     // Catch: java.lang.Throwable -> L84
            java.lang.Object r0 = r1.LIZIZ(r0)     // Catch: java.lang.Throwable -> L84
            if (r0 == 0) goto L38
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L84
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L84
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L84
            java.util.Iterator r1 = r2.keys()     // Catch: java.lang.Throwable -> L84
        L59:
            boolean r0 = r1.hasNext()     // Catch: java.lang.Throwable -> L84
            if (r0 == 0) goto L38
            java.lang.Object r0 = r1.next()     // Catch: java.lang.Throwable -> L84
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)     // Catch: java.lang.Throwable -> L84
            if (r0 == 0) goto L59
            java.lang.String r2 = r2.optString(r6)     // Catch: java.lang.Throwable -> L84
            X.0w9P r0 = new X.0w9P     // Catch: java.lang.Throwable -> L84
            r0.<init>()     // Catch: java.lang.Throwable -> L84
            java.lang.reflect.Type r1 = r0.getType()     // Catch: java.lang.Throwable -> L84
            com.google.gson.Gson r0 = X.C02A8.LIZIZ()     // Catch: java.lang.Throwable -> L84
            java.lang.Object r1 = com.bytedance.mt.protector.impl.GsonProtectorUtils.fromJson(r0, r2, r1)     // Catch: java.lang.Throwable -> L84
            java.util.List r1 = (java.util.List) r1     // Catch: java.lang.Throwable -> L84
        L80:
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L84
            goto L97
        L84:
            r4 = move-exception
            java.lang.String r3 = "c.b.lo.p.ex.poi127"
            java.lang.String r2 = "gconf"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L97:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 == 0) goto L9e
            r1 = r5
        L9e:
            java.util.List r1 = (java.util.List) r1
            if (r1 == 0) goto La6
            java.util.List r5 = kotlin.collections.CollectionsKt.filterNotNull(r1)
        La6:
            if (r5 == 0) goto Lfc
            java.util.Iterator r4 = r5.iterator()
        Lac:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto Lfc
            java.lang.Object r0 = r4.next()
            com.ss.android.ugc.aweme.poi.perf.PoiLynxPreloadRule r0 = (com.ss.android.ugc.aweme.poi.perf.PoiLynxPreloadRule) r0
            java.util.List r0 = r0.LIZLLL()
            if (r0 == 0) goto Lac
            java.util.Iterator r3 = r0.iterator()
        Lc2:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Lac
            java.lang.Object r0 = r3.next()
            com.ss.android.ugc.aweme.poi.perf.PoiLynxPreloadUrlConfig r0 = (com.ss.android.ugc.aweme.poi.perf.PoiLynxPreloadUrlConfig) r0
            java.lang.String r2 = r0.LJ()
            if (r2 == 0) goto Lc2
            int r1 = r0.LIZLLL()
            com.bytedance.locallife.cube.api.config.LoadType r0 = com.bytedance.locallife.cube.api.config.LoadType.NEW_PRELOAD_WITH_DATA
            int r0 = r0.ordinal()
            if (r1 != r0) goto Lc2
            X.1GFA r0 = X.C1GFA.LIZ
            r0.getClass()
            java.lang.String r1 = X.C1GFA.LJII(r2)
            if (r1 == 0) goto Lfa
            int r0 = r1.length()
            if (r0 == 0) goto Lfa
            r0 = 0
        Lf2:
            if (r0 != 0) goto Lfc
            X.0jCl<com.bytedance.locallife.cube.api.i.ICubeGlobalListener> r0 = com.bytedance.locallife.cube.Cube.LIZ
            com.bytedance.locallife.cube.Cube.LJIIIZ(r1)
            goto Lc2
        Lfa:
            r0 = 1
            goto Lf2
        Lfc:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.poi.experiment.PoiPreloadExperimentV2.LIZ(java.lang.String, com.bytedance.locallife.poi.experiment.PoiPreloadExperimentV2$Type):java.util.List");
    }
}
