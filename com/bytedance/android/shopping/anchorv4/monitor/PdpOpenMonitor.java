package com.bytedance.android.shopping.anchorv4.monitor;

import X.C328250Cn6;
import X.RunnableC328230Cn4;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PdpOpenMonitor {
    public static final Lazy<Integer> LJ;
    public static final boolean LJFF;
    public static final boolean LJI;
    public final AnchorV4VM LIZ;
    public String LIZIZ;
    public RunnableC328230Cn4 LIZJ;
    public int LIZLLL;

    static {
        boolean z;
        new C328250Cn6();
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(316));
        int ec_pdp_enable_open_monitor = ECSettingKeys.getEC_PDP_ENABLE_OPEN_MONITOR();
        boolean z2 = false;
        if (ec_pdp_enable_open_monitor != 1 && ec_pdp_enable_open_monitor != 2) {
            z = false;
        } else {
            z = true;
        }
        LJFF = z;
        if (ec_pdp_enable_open_monitor == 1 || ec_pdp_enable_open_monitor == 3) {
            z2 = true;
        }
        LJI = z2;
    }

    public PdpOpenMonitor(AnchorV4VM vm) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        this.LIZ = vm;
    }

    public final void LIZ(String message, boolean z) {
        Intrinsics.checkNotNullParameter(message, "message");
        C328250Cn6.LIZ(message, this.LIZIZ, z);
    }
}
