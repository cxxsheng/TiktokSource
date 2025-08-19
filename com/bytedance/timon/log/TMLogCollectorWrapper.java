package com.bytedance.timon.log;

import X.C1245370iP6;
import com.bytedance.timon.log.codec_v2.ApiCall;
import com.bytedance.timon.log.codec_v2.PageTrace;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS0S0112100_27;
import kotlin.jvm.internal.ALambdaS18S1200100_27;
import kotlin.jvm.internal.ALambdaS19S0101100_27;
import kotlin.jvm.internal.ALambdaS552S0200000_27;
import kotlin.jvm.internal.ALambdaS858S0100000_27;

/* loaded from: classes21.dex */
public final class TMLogCollectorWrapper extends TMLogCollector {
    public final LinkedList<Function0<Unit>> LJIIZILJ;
    public int LJIJ;
    public final AtomicBoolean LJIJI;
    public final int LJIJJ;

    public final void LJIIL(Function0<Unit> function0) {
        if (this.LIZ.get()) {
            function0.invoke();
            if (!this.LJIJI.compareAndSet(false, true)) {
                this.LJIILJJIL.LIZ(new ALambdaS858S0100000_27(this, 93));
                return;
            }
            return;
        }
        this.LJIILJJIL.LIZ(new ALambdaS552S0200000_27(this, function0, 16));
    }

    @Override // com.bytedance.timon.log.TMLogCollector
    public final void LJI(int i, long j) {
        LJIIL(new ALambdaS19S0101100_27(this, i, j, 1));
    }

    @Override // com.bytedance.timon.log.TMLogCollector
    public final void LJ(String str, PageTrace.Lifecycle lifecycle, long j) {
        LJIIL(new ALambdaS18S1200100_27(this, str, lifecycle, j, 1));
    }

    public TMLogCollectorWrapper(int i, C1245370iP6 c1245370iP6, Function1 function1, byte b) {
        super(c1245370iP6, function1, b);
        this.LJIJJ = i;
        this.LJIIZILJ = new LinkedList<>();
        this.LJIJI = new AtomicBoolean(false);
    }

    @Override // com.bytedance.timon.log.TMLogCollector
    public final void LJFF(int i, int i2, long j, boolean z) {
        if (this.LIZ.get()) {
            super.LJFF(i, i2, j, z);
        } else {
            this.LJIILJJIL.LIZ(new ALambdaS0S0112100_27(this, i, i2, z, j, 1));
        }
    }

    @Override // com.bytedance.timon.log.TMLogCollector, X.InterfaceC968670bCo
    public final void LIZ(int i, String str, boolean z, Map<String, String> map, String str2, int i2, ApiCall.TraceType traceType, List<? extends Throwable> list, int i3, long j, String str3) {
        if (this.LIZ.get()) {
            super.LIZ(i, str, z, map, str2, i2, traceType, list, i3, j, str3);
            if (!this.LJIJI.compareAndSet(false, true)) {
                this.LJIILJJIL.LIZ(new ALambdaS858S0100000_27(this, 90));
                return;
            }
            return;
        }
        this.LJIILJJIL.LIZ(new TMLogCollectorWrapper$logApiCall$2(this, i, str, z, map, str2, i2, traceType, list, i3, j, str3));
    }
}
