package com.ss.android.ugc.aweme.ml.video.channel.repository.filter;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class DataFilterManager {
    public final String LIZ;
    public final boolean LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0063, code lost:
    
        r2.add(r6);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> LIZ(java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme> r9) {
        /*
            r8 = this;
            java.lang.String r0 = "source"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r7 = r9.iterator()
        Le:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L67
            java.lang.Object r6 = r7.next()
            r5 = r6
            com.ss.android.ugc.aweme.feed.model.Aweme r5 = (com.ss.android.ugc.aweme.feed.model.Aweme) r5
            kotlin.Lazy r0 = r8.LIZLLL
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            java.util.Iterator r4 = r0.iterator()
        L27:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L63
            java.lang.Object r3 = r4.next()
            r1 = r3
            com.ss.android.ugc.aweme.ml.video.channel.repository.filter.IDataFilter r1 = (com.ss.android.ugc.aweme.ml.video.channel.repository.filter.IDataFilter) r1
            boolean r0 = r1.isMeetCondition(r5)
            if (r0 == 0) goto L27
            boolean r0 = r1.LIZ(r5)
            if (r0 == 0) goto L27
            if (r3 == 0) goto L63
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "DataFilterManager: "
            r1.append(r0)
            java.lang.String r0 = r5.getAid()
            r1.append(r0)
            java.lang.String r0 = ", isFilter: "
            r1.append(r0)
            r0 = 1
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C21331418Td.LJFF(r0)
            goto Le
        L63:
            r2.add(r6)
            goto Le
        L67:
            kotlin.Lazy r0 = r8.LIZJ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L7c
            boolean r0 = r8.LIZIZ
            if (r0 == 0) goto L7c
            X.C0MF4.LIZIZ(r9)
        L7c:
            int r1 = r2.size()
            int r0 = r9.size()
            int r1 = r1 - r0
            X.C1B4R.LIZIZ = r1
            int r1 = r2.size()
            int r0 = r9.size()
            int r1 = r1 - r0
            X.C1B4R.LJI = r1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.channel.repository.filter.DataFilterManager.LIZ(java.util.List):java.util.List");
    }

    public DataFilterManager(String type, boolean z) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = z;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(721));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 354));
    }
}
