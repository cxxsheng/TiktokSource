package com.ss.android.ugc.aweme.miniapp_impl.bdp.service.strategy;

import X.InterfaceC1276120jCh;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class WatsonDeviceStatus {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS325S0000000_27.get$arr$(1300));
    public static long LIZIZ = 30000;
    public static long LIZJ;
    public static final a LIZLLL;

    public static InterfaceC1276120jCh LIZ() {
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (InterfaceC1276120jCh) value;
    }

    static {
        a aVar = new a(0);
        LIZLLL = aVar;
        LIZ().start();
        String strLJIIIIZZ = LIZ().LJIIIIZZ();
        Intrinsics.checkNotNullExpressionValue(strLJIIIIZZ, "getCpuHardwareFromProp(...)");
        aVar.LIZ = strLJIIIIZZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initialized successfully！ CPU is ");
        sb.append(aVar.LIZ);
        sb.append(' ');
        BdpLogger.i("WatsonDeviceStatus", StringBuilderCache.release(sb));
    }

    /* loaded from: classes17.dex */
    public static final class a {
        public String LIZ;
        public float LIZIZ;
        public int LIZJ;
        public boolean LIZLLL;
        public int LJ;
        public double LJFF;

        public a() {
            this(0);
        }

        public final Object[] LIZ() {
            return new Object[]{this.LIZ, Float.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Double.valueOf(this.LJFF)};
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof a) {
                return CheckNpe.checkEqual(((a) obj).LIZ(), LIZ());
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(LIZ());
        }

        public final String toString() {
            return CheckNpe.toStringFormat("WatsonDeviceStatus$DeviceStatus:%s,%s,%s,%s,%s,%s", LIZ());
        }

        public a(int i) {
            this.LIZ = "";
            this.LIZIZ = 0.0f;
            this.LIZJ = 0;
            this.LIZLLL = false;
            this.LJ = 0;
            this.LJFF = 0.0d;
        }
    }
}
