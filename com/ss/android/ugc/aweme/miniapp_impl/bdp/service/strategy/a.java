package com.ss.android.ugc.aweme.miniapp_impl.bdp.service.strategy;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes30.dex */
public final class a {
    public static final C0318a LIZ;
    public static long LIZIZ;
    public static long LIZJ;

    static {
        C0318a c0318a = new C0318a(0);
        LIZ = c0318a;
        LIZIZ = 30000L;
        c0318a.LIZLLL = Runtime.getRuntime().availableProcessors();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initialized successfully！cpu processor num is ");
        sb.append(c0318a.LIZLLL);
        BdpLogger.i("LoadAvgDeviceStatus", StringBuilderCache.release(sb));
    }

    /* renamed from: com.ss.android.ugc.aweme.miniapp_impl.bdp.service.strategy.a$a, reason: collision with other inner class name */
    public static final class C0318a {
        public float LIZ;
        public float LIZIZ;
        public float LIZJ;
        public int LIZLLL;
        public boolean LJ;

        public C0318a() {
            this(0);
        }

        public final Object[] LIZ() {
            return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof C0318a) {
                return CheckNpe.checkEqual(((C0318a) obj).LIZ(), LIZ());
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(LIZ());
        }

        public final String toString() {
            return CheckNpe.toStringFormat("LoadAvgDeviceStatus$LoadAvgFactor:%s,%s,%s,%s,%s", LIZ());
        }

        public C0318a(int i) {
            this.LIZ = 0.0f;
            this.LIZIZ = 0.0f;
            this.LIZJ = 0.0f;
            this.LIZLLL = 1;
            this.LJ = false;
        }
    }
}
