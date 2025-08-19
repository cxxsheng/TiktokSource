package com.ss.android.ugc.aweme.video.simkit.picker.exp.curve;

import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class DimensionBitrateCurveConfigCollector {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((DimensionBitrateCurveConfigCollector$enableConfigList$2) new Function0<List<? extends String>>() { // from class: com.ss.android.ugc.aweme.video.simkit.picker.exp.curve.DimensionBitrateCurveConfigCollector$enableConfigList$2
        /* JADX WARN: Removed duplicated region for block: B:25:0x0080 A[Catch: all -> 0x0087, TryCatch #0 {all -> 0x0087, blocks: (B:3:0x000c, B:5:0x0018, B:7:0x001e, B:9:0x0024, B:10:0x002d, B:12:0x0033, B:17:0x0050, B:15:0x004a, B:18:0x0054, B:19:0x0063, B:21:0x0069, B:22:0x0079, B:25:0x0080, B:13:0x003a), top: B:31:0x000c, inners: #1 }] */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0086 A[RETURN] */
        @Override // kotlin.jvm.functions.Function0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public /* bridge */ /* synthetic */ java.util.List<? extends java.lang.String> invoke() {
            /*
                r9 = this;
                java.lang.String r6 = "1"
                java.lang.String r5 = "java/lang/Throwable"
                java.lang.String r4 = "inv1"
                java.lang.String r3 = "c.s.a.u.aw.vi.sim2.pic.exp1.curve.DimensionBitrateCurveConfigCollector$enableConfigList$2"
                java.util.List r8 = kotlin.collections.CollectionsKt.emptyList()
                kotlin.Lazy r0 = com.ss.android.ugc.aweme.video.simkit.picker.exp.curve.DimensionBitrateCurveConfigMapExp.LIZ     // Catch: java.lang.Throwable -> L87
                kotlin.Lazy r0 = com.ss.android.ugc.aweme.video.simkit.picker.exp.curve.DimensionBitrateCurveConfigMapExp.LIZ     // Catch: java.lang.Throwable -> L87
                java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L87
                com.google.gson.JsonElement r0 = (com.google.gson.JsonElement) r0     // Catch: java.lang.Throwable -> L87
                if (r0 == 0) goto L80
                com.google.gson.JsonObject r0 = r0.getAsJsonObject()     // Catch: java.lang.Throwable -> L87
                if (r0 == 0) goto L80
                java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> L87
                if (r0 == 0) goto L80
                java.util.ArrayList r7 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L87
                r7.<init>()     // Catch: java.lang.Throwable -> L87
                java.util.Iterator r2 = r0.iterator()     // Catch: java.lang.Throwable -> L87
            L2d:
                boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> L87
                if (r0 == 0) goto L54
                java.lang.Object r1 = r2.next()     // Catch: java.lang.Throwable -> L87
                r0 = r1
                java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Throwable -> L87
                java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L49
                com.google.gson.JsonElement r0 = (com.google.gson.JsonElement) r0     // Catch: java.lang.Throwable -> L49
                com.google.gson.JsonPrimitive r0 = r0.getAsJsonPrimitive()     // Catch: java.lang.Throwable -> L49
                boolean r0 = r0.getAsBoolean()     // Catch: java.lang.Throwable -> L49
                goto L4e
            L49:
                r0 = move-exception
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L87
                r0 = 0
            L4e:
                if (r0 == 0) goto L2d
                r7.add(r1)     // Catch: java.lang.Throwable -> L87
                goto L2d
            L54:
                java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L87
                r0 = 10
                int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r7, r0)     // Catch: java.lang.Throwable -> L87
                r2.<init>(r0)     // Catch: java.lang.Throwable -> L87
                java.util.Iterator r1 = r7.iterator()     // Catch: java.lang.Throwable -> L87
            L63:
                boolean r0 = r1.hasNext()     // Catch: java.lang.Throwable -> L87
                if (r0 == 0) goto L79
                java.lang.Object r0 = r1.next()     // Catch: java.lang.Throwable -> L87
                java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Throwable -> L87
                java.lang.Object r0 = r0.getKey()     // Catch: java.lang.Throwable -> L87
                java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L87
                r2.add(r0)     // Catch: java.lang.Throwable -> L87
                goto L63
            L79:
                java.util.List r0 = kotlin.collections.CollectionsKt.toList(r2)     // Catch: java.lang.Throwable -> L87
                if (r0 == 0) goto L80
                goto L84
            L80:
                java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()     // Catch: java.lang.Throwable -> L87
            L84:
                if (r0 == 0) goto L8b
                return r0
            L87:
                r0 = move-exception
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
            L8b:
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.video.simkit.picker.exp.curve.DimensionBitrateCurveConfigCollector$enableConfigList$2.invoke():java.lang.Object");
        }
    });
}
