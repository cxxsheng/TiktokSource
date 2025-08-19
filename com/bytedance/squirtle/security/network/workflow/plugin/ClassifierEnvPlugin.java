package com.bytedance.squirtle.security.network.workflow.plugin;

/* loaded from: classes.dex */
public final class ClassifierEnvPlugin {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object LIZ(final com.bytedance.squirtle.security.network.workflow.data.NetTrafficEvent r6, java.util.List r7) {
        /*
            com.bytedance.squirtle.security.network.workflow.plugin.ClassifierEnvPlugin$value$bodyParsed$2 r0 = new com.bytedance.squirtle.security.network.workflow.plugin.ClassifierEnvPlugin$value$bodyParsed$2
            r0.<init>()
            kotlin.Lazy r3 = kotlin.LazyKt__LazyJVMKt.lazy(r0)
            boolean r0 = r7.isEmpty()
            r5 = 0
            r4 = 1
            if (r0 != 0) goto L26
            r1 = r7
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            int r0 = r1.size()
            if (r0 != r4) goto L7f
            java.lang.Object r1 = r1.get(r5)
            java.lang.String r0 = "all"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L7f
        L26:
            r0 = 4
            kotlin.Pair[] r2 = new kotlin.Pair[r0]
            java.util.Map<java.lang.String, java.util.List<java.lang.String>> r0 = r6.LJFF
            X.021d r1 = X.C5628021f.LIZ(r0)
            java.lang.String r0 = "header"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            r2[r5] = r0
            java.lang.String r0 = r6.LJIIJ
            X.021d r1 = X.C5628021f.LIZ(r0)
            java.lang.String r0 = "path"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            r2[r4] = r0
            java.util.Map<java.lang.String, java.util.List<java.lang.String>> r0 = r6.LJIIIIZZ
            X.021d r1 = X.C5628021f.LIZ(r0)
            java.lang.String r0 = "query"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
            r0 = 2
            r2[r0] = r1
            java.lang.Object r0 = r3.getValue()
            X.021d r1 = X.C5628021f.LIZ(r0)
            java.lang.String r0 = "body"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
            r0 = 3
            r2[r0] = r1
            java.util.Map r0 = kotlin.collections.MapsKt.mapOf(r2)
        L6b:
            kotlin.sequences.Sequence r1 = kotlin.collections.MapsKt.asSequence(r0)
            com.bytedance.squirtle.security.network.workflow.plugin.ClassifierEnvPlugin$value$1 r0 = new com.bytedance.squirtle.security.network.workflow.plugin.ClassifierEnvPlugin$value$1
            r0.<init>()
            com.bytedance.squirtle.security.network.workflow.plugin.ClassifierEnvPlugin$value$1 r0 = (com.bytedance.squirtle.security.network.workflow.plugin.ClassifierEnvPlugin$value$1) r0
            kotlin.sequences.Sequence r0 = kotlin.sequences.SequencesKt.map(r1, r0)
            java.util.Map r0 = kotlin.collections.MapsKt.toMap(r0)
            return r0
        L7f:
            kotlin.sequences.Sequence r2 = kotlin.collections.CollectionsKt.asSequence(r7)
            com.bytedance.squirtle.security.network.workflow.plugin.ClassifierEnvPlugin$value$queries$1 r1 = new com.bytedance.squirtle.security.network.workflow.plugin.ClassifierEnvPlugin$value$queries$1
            r0 = 0
            r1.<init>()
            kotlin.sequences.Sequence r0 = kotlin.sequences.SequencesKt.mapNotNull(r2, r1)
            java.util.Map r0 = kotlin.collections.MapsKt.toMap(r0)
            goto L6b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.squirtle.security.network.workflow.plugin.ClassifierEnvPlugin.LIZ(com.bytedance.squirtle.security.network.workflow.data.NetTrafficEvent, java.util.List):java.lang.Object");
    }
}
