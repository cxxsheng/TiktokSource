package com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.loader;

import com.bytedance.keva.Keva;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes12.dex */
public final class KevaSequenceLoader {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(437));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(436));

    public final Keva LIZ() {
        Object value = this.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Keva) value;
    }

    public final boolean LIZIZ(String key) {
        Integer num;
        Intrinsics.checkNotNullParameter(key, "key");
        if (StringsKt__StringsKt.isBlank(key) || (num = (Integer) ((ConcurrentHashMap) this.LIZ.getValue()).get(key)) == null || num.intValue() <= 0) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00e2 A[Catch: all -> 0x013f, PHI: r5
      0x00e2: PHI (r5v3 java.lang.Object) = (r5v0 java.lang.Object), (r5v1 java.lang.Object), (r5v0 java.lang.Object), (r5v2 java.lang.Object) binds: [B:17:0x009d, B:22:0x00b8, B:19:0x00a3, B:20:0x00a5] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {, blocks: (B:4:0x0003, B:8:0x0017, B:10:0x0037, B:12:0x003d, B:16:0x007f, B:18:0x009f, B:20:0x00a5, B:23:0x00e2, B:25:0x00e6, B:28:0x00ee, B:30:0x00f4, B:31:0x0102, B:33:0x0108, B:35:0x0116, B:36:0x011a, B:38:0x0124, B:39:0x0127, B:40:0x012c, B:22:0x00b8, B:14:0x0050), top: B:50:0x0003, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0108 A[Catch: all -> 0x013f, TryCatch #2 {, blocks: (B:4:0x0003, B:8:0x0017, B:10:0x0037, B:12:0x003d, B:16:0x007f, B:18:0x009f, B:20:0x00a5, B:23:0x00e2, B:25:0x00e6, B:28:0x00ee, B:30:0x00f4, B:31:0x0102, B:33:0x0108, B:35:0x0116, B:36:0x011a, B:38:0x0124, B:39:0x0127, B:40:0x012c, B:22:0x00b8, B:14:0x0050), top: B:50:0x0003, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0124 A[Catch: all -> 0x013f, TryCatch #2 {, blocks: (B:4:0x0003, B:8:0x0017, B:10:0x0037, B:12:0x003d, B:16:0x007f, B:18:0x009f, B:20:0x00a5, B:23:0x00e2, B:25:0x00e6, B:28:0x00ee, B:30:0x00f4, B:31:0x0102, B:33:0x0108, B:35:0x0116, B:36:0x011a, B:38:0x0124, B:39:0x0127, B:40:0x012c, B:22:0x00b8, B:14:0x0050), top: B:50:0x0003, inners: #0, #1 }] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void LIZJ(X.C03TT r11, java.util.concurrent.ConcurrentHashMap<java.lang.String, com.ss.android.ugc.aweme.commercialize.feed.ThreadSafeLinkedHashMap<java.lang.String, X.C03TP>> r12) {
        /*
            Method dump skipped, instructions count: 322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.loader.KevaSequenceLoader.LIZJ(X.03TT, java.util.concurrent.ConcurrentHashMap):void");
    }
}
