package com.bytedance.badger.e;

import X.C0IIR;
import X.C20305114Qk;
import X.C2353401Gxb;
import X.C2353411Gxc;
import X.C465230I6c;
import android.os.SystemClock;
import com.bytedance.badger.BadgerCore;
import com.bytedance.badger.monitor.TriggerStage;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* loaded from: classes48.dex */
public final class b extends Lambda implements Function0 {
    public final /* synthetic */ long a;
    public final /* synthetic */ TriggerStage b;
    public final /* synthetic */ C20305114Qk c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(long j, TriggerStage triggerStage, C20305114Qk c20305114Qk) {
        super(0);
        this.a = j;
        this.b = triggerStage;
        this.c = c20305114Qk;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() throws InterruptedException {
        long j = this.a;
        if (j > 0) {
            Thread.sleep(j);
        }
        if (this.b == TriggerStage.recollect) {
            this.c.LIZLLL = System.currentTimeMillis();
            C20305114Qk c20305114Qk = this.c;
            BadgerCore.Companion.getClass();
            c20305114Qk.LIZJ = C465230I6c.LIZ().getDeviceId();
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C2353411Gxc.LJIIL.getClass();
        C0IIR c0iir = C2353411Gxc.LJ;
        KProperty[] kPropertyArr = C2353411Gxc.LIZ;
        int iIntValue = ((Number) c0iir.LIZ()).intValue();
        try {
            d.LIZJ(this.c, iIntValue, this.b);
        } catch (Throwable th) {
            C2353401Gxb.LIZ(this.b, iIntValue, SystemClock.elapsedRealtime() - jElapsedRealtime, th, this.c);
        }
        return Unit.INSTANCE;
    }
}
