package com.bytedance.locallife.biz.collect.guide;

import X.InterfaceC1918020zu1;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class TimeScheduleUtil {
    public final int LIZ;
    public final Function0<Unit> LIZIZ;
    public final Lazy LIZJ;
    public long LIZLLL;
    public long LJ;
    public volatile boolean LJFF;
    public final Lazy LJI;

    public final void LIZ() {
        InterfaceC1918020zu1 interfaceC1918020zu1LIZ = HostServiceUtilsKt.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resume ended: ");
        sb.append(this.LJFF);
        sb.append(" remainedTime:  ");
        sb.append(this.LIZLLL);
        interfaceC1918020zu1LIZ.log("TimeScheduleUtil", StringBuilderCache.release(sb));
        if (this.LJFF) {
            return;
        }
        if (this.LIZLLL > 0) {
            this.LJ = System.currentTimeMillis();
            QmiHandler.removeCallbacks2((Handler) this.LIZJ.getValue(), (Runnable) this.LJI.getValue());
            ((Handler) this.LIZJ.getValue()).postDelayed((Runnable) this.LJI.getValue(), this.LIZLLL);
        } else {
            if (this.LJFF) {
                return;
            }
            ((Runnable) this.LJI.getValue()).run();
        }
    }

    public TimeScheduleUtil(int i, Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.LIZ = i;
        this.LIZIZ = action;
        this.LIZJ = LazyKt__LazyJVMKt.lazy((TimeScheduleUtil$handler$2) new Function0<Handler>() { // from class: com.bytedance.locallife.biz.collect.guide.TimeScheduleUtil$handler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "TimeScheduleUtil$handler$2_invoke");
                return transmitHandler;
            }
        });
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 94));
    }
}
