package com.bytedance.bdp.app.miniapp.reader.util;

import X.C2222801BsR;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* loaded from: classes43.dex */
public final class PerformanceMonitor {
    public static final Lazy<PerformanceMonitor> LJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS345S0000000_47.get$arr$(26));
    public final ConcurrentHashMap<String, C2222801BsR> LIZ = new ConcurrentHashMap<>();
    public String LIZIZ;
    public long LIZJ;
    public long LIZLLL;

    public enum Type {
        RE_RENDER(4),
        FIRST(3),
        UPDATE(2),
        NATIVE_READ(1),
        NOT_STARTED(0);

        public final int level;

        public final int getLevel() {
            return this.level;
        }

        Type(int i) {
            this.level = i;
        }
    }

    public final void LIZ() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LIZJ = 0L;
        this.LIZLLL = 0L;
        this.LIZ.clear();
        BdpLogger.i("PerformanceMonitor", "insertNativeStart");
        this.LIZJ = jCurrentTimeMillis;
    }

    public final void LIZIZ(String contentId) {
        Intrinsics.checkNotNullParameter(contentId, "contentId");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.LIZ.containsKey(contentId)) {
            C2222801BsR c2222801BsR = this.LIZ.get(contentId);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("layoutDataEnd: ");
            sb.append(contentId);
            sb.append(", ");
            sb.append(c2222801BsR);
            BdpLogger.i("PerformanceMonitor", StringBuilderCache.release(sb));
            if (c2222801BsR != null && c2222801BsR.LJIIIIZZ == 0) {
                this.LIZ.put(contentId, C2222801BsR.LIZ(c2222801BsR, 0L, 0L, 0L, 0L, 0L, jCurrentTimeMillis, 0L, 0L, 0, 0, null, 16127));
            }
        }
    }

    public final void LIZJ(String contentId) {
        Intrinsics.checkNotNullParameter(contentId, "contentId");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.LIZ.containsKey(contentId)) {
            C2222801BsR c2222801BsR = this.LIZ.get(contentId);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadingDataStart: ");
            sb.append(contentId);
            sb.append(", ");
            sb.append(c2222801BsR);
            BdpLogger.i("PerformanceMonitor", StringBuilderCache.release(sb));
            if (c2222801BsR != null && c2222801BsR.LJ == 0) {
                this.LIZ.put(contentId, C2222801BsR.LIZ(c2222801BsR, 0L, jCurrentTimeMillis, 0L, 0L, 0L, 0L, 0L, 0L, 0, 0, null, 16367));
            }
        }
    }

    public final void LIZLLL(String contentId) {
        Intrinsics.checkNotNullParameter(contentId, "contentId");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.LIZ.containsKey(contentId)) {
            C2222801BsR c2222801BsR = this.LIZ.get(contentId);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("renderDataEnd: ");
            sb.append(contentId);
            sb.append(", ");
            sb.append(c2222801BsR);
            BdpLogger.i("PerformanceMonitor", StringBuilderCache.release(sb));
            if (c2222801BsR != null && c2222801BsR.LJIIJ == 0) {
                this.LIZ.put(contentId, C2222801BsR.LIZ(c2222801BsR, 0L, 0L, 0L, 0L, 0L, 0L, 0L, jCurrentTimeMillis, 0, 0, null, 15359));
            }
        }
    }

    public final void LJ(String contentId, IntRange range) {
        Intrinsics.checkNotNullParameter(contentId, "contentId");
        Intrinsics.checkNotNullParameter(range, "range");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.LIZ.containsKey(contentId)) {
            C2222801BsR c2222801BsR = this.LIZ.get(contentId);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("renderDataStart: ");
            sb.append(contentId);
            sb.append(", ");
            sb.append(c2222801BsR);
            BdpLogger.i("PerformanceMonitor", StringBuilderCache.release(sb));
            if (c2222801BsR != null && c2222801BsR.LJIIIZ == 0) {
                this.LIZ.put(contentId, C2222801BsR.LIZ(c2222801BsR, 0L, 0L, 0L, 0L, 0L, 0L, jCurrentTimeMillis, 0L, range.getFirst(), range.getLast(), null, 9727));
            }
        }
    }

    public final C2222801BsR LJFF(String contentId, boolean z) {
        Intrinsics.checkNotNullParameter(contentId, "contentId");
        if (!this.LIZ.containsKey(contentId)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("submit error, performance track data not found, contentId: ");
            sb.append(contentId);
            BdpLogger.e("PerformanceMonitor", StringBuilderCache.release(sb));
            this.LIZ.remove(contentId);
            return null;
        }
        C2222801BsR c2222801BsR = this.LIZ.get(contentId);
        if (c2222801BsR == null) {
            return null;
        }
        this.LIZ.remove(contentId);
        if (z) {
            return C2222801BsR.LIZ(c2222801BsR, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0, 0, Type.RE_RENDER, 8191);
        }
        return c2222801BsR;
    }
}
