package com.ss.android.ugc.aweme.feed.monitor;

import X.C921740Zz7;
import androidx.collection.RenamedLruCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

/* loaded from: classes16.dex */
public final class LivePreviewTraceData {
    public static final RenamedLruCache<Long, C921740Zz7> LIZ = new RenamedLruCache<>(20);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(118));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(117));

    public static final class MaxSizeConcurrentLinkedQueue<T> extends ConcurrentLinkedQueue<T> {
        public final int capacity;

        public /* bridge */ int getSize() {
            return super.size();
        }

        @Override // java.util.concurrent.ConcurrentLinkedQueue, java.util.AbstractCollection, java.util.Collection
        public final /* bridge */ int size() {
            return getSize();
        }

        public MaxSizeConcurrentLinkedQueue(int i) {
            this.capacity = i;
        }

        @Override // java.util.concurrent.ConcurrentLinkedQueue, java.util.Queue
        public boolean offer(T t2) {
            if (size() + 1 > this.capacity) {
                poll();
            }
            return super.offer(t2);
        }
    }

    public static Map LIZ(Aweme aweme) {
        Map map;
        C921740Zz7 c921740Zz7LIZJ = LIZJ(aweme, null, null, 4);
        if (c921740Zz7LIZJ == null || (map = MapsKt__MapsKt.toMap(c921740Zz7LIZJ.LIZJ)) == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        return map;
    }

    public static Map LIZIZ(Aweme aweme) {
        Map<String, String> map;
        C921740Zz7 c921740Zz7LIZJ = LIZJ(aweme, null, null, 4);
        if (c921740Zz7LIZJ == null || (map = c921740Zz7LIZJ.LIZIZ) == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        return map;
    }

    public static String LIZLLL(Boolean bool) {
        if (bool != null) {
            bool.booleanValue();
            if (bool.booleanValue()) {
                return ProfileManager.VERSION;
            }
            return "0";
        }
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C921740Zz7 LIZJ(com.ss.android.ugc.aweme.feed.model.Aweme r10, com.bytedance.android.livesdkapi.depend.model.live.Room r11, java.lang.String r12, int r13) {
        /*
            r0 = r13 & 1
            r5 = 0
            if (r0 == 0) goto L6
            r10 = r5
        L6:
            r0 = r13 & 2
            if (r0 == 0) goto Lb
            r11 = r5
        Lb:
            r0 = r13 & 4
            if (r0 == 0) goto L10
            r12 = r5
        L10:
            java.lang.String r7 = "1"
            java.lang.String r6 = "java/lang/Throwable"
            java.lang.String r4 = "gtra1d"
            java.lang.String r3 = "c.s.a.u.aw.f.mon.liv193"
            if (r10 == 0) goto L96
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.monitor.LivePreviewTraceData.LIZIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L96
            r9 = 0
            androidx.collection.RenamedLruCache<java.lang.Long, X.0Zz7> r2 = com.ss.android.ugc.aweme.feed.monitor.LivePreviewTraceData.LIZ     // Catch: java.lang.Throwable -> L49
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt.LIZ(r10)     // Catch: java.lang.Throwable -> L49
            if (r0 != 0) goto L36
            r0 = r11
            if (r0 != 0) goto L36
            r0 = 0
            goto L3a
        L36:
            int r0 = r0.hashCode()     // Catch: java.lang.Throwable -> L49
        L3a:
            long r0 = (long) r0     // Catch: java.lang.Throwable -> L49
            java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Throwable -> L49
            java.lang.Object r1 = r2.get(r0)     // Catch: java.lang.Throwable -> L49
            X.0Zz7 r1 = (X.C921740Zz7) r1     // Catch: java.lang.Throwable -> L49
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L49
            goto L54
        L49:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r6, r7)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r1)
        L54:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 == 0) goto L5b
            r1 = r5
        L5b:
            X.0Zz7 r1 = (X.C921740Zz7) r1
            if (r1 != 0) goto L95
            X.0Zz7 r8 = new X.0Zz7     // Catch: java.lang.Throwable -> L80
            r8.<init>(r10, r12)     // Catch: java.lang.Throwable -> L80
            androidx.collection.RenamedLruCache<java.lang.Long, X.0Zz7> r2 = com.ss.android.ugc.aweme.feed.monitor.LivePreviewTraceData.LIZ     // Catch: java.lang.Throwable -> L80
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt.LIZ(r10)     // Catch: java.lang.Throwable -> L80
            if (r0 != 0) goto L6f
            if (r11 == 0) goto L74
            goto L70
        L6f:
            r11 = r0
        L70:
            int r9 = r11.hashCode()     // Catch: java.lang.Throwable -> L80
        L74:
            long r0 = (long) r9     // Catch: java.lang.Throwable -> L80
            java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Throwable -> L80
            r2.put(r0, r8)     // Catch: java.lang.Throwable -> L80
            kotlin.Result.m1866constructorimpl(r8)     // Catch: java.lang.Throwable -> L80
            goto L8b
        L80:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r6, r7)
            java.lang.Object r8 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r8)
        L8b:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r8)
            if (r0 != 0) goto L92
            r5 = r8
        L92:
            X.0Zz7 r5 = (X.C921740Zz7) r5
            return r5
        L95:
            return r1
        L96:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.monitor.LivePreviewTraceData.LIZJ(com.ss.android.ugc.aweme.feed.model.Aweme, com.bytedance.android.livesdkapi.depend.model.live.Room, java.lang.String, int):X.0Zz7");
    }
}
