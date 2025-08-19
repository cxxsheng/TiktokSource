package com.bytedance.ies.motion.core;

import X.C1HR2;
import X.C2354241Gyx;
import X.C2361671HQc;
import X.C2361701HQf;
import X.C2361721HQh;
import X.C2361771HQm;
import X.C2361801HQp;
import X.C2361891HQy;
import X.C789730Urg;
import X.InterfaceC20017713Dw;
import android.hardware.SensorManager;
import com.bytedance.ies.motion.MotionConfig;
import com.bytedance.ies.motion.core.RealSensor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class RealSensor {
    public final C2361701HQf LIZ;
    public SensorManager LIZIZ;
    public final C2361771HQm LIZJ;
    public C789730Urg LIZLLL;
    public long LJ;
    public long LJFF;
    public final long LJI;
    public int LJII;
    public final Lazy LJIIIIZZ;
    public final MotionConfig LJIIIZ;
    public final Function1<C2361721HQh, Unit> LJIIJ;

    public final void LIZ() {
        this.LJ = 0L;
        C2361701HQf c2361701HQf = this.LIZ;
        c2361701HQf.getClass();
        C2361801HQp.LIZIZ.getClass();
        C2361801HQp.LIZ("queue clear", 0);
        while (true) {
            C2361891HQy c2361891HQy = c2361701HQf.LIZJ;
            if (c2361891HQy == null) {
                break;
            }
            c2361701HQf.LIZJ = c2361891HQy.LIZLLL;
            C1HR2 c1hr2 = c2361701HQf.LIZIZ;
            c1hr2.getClass();
            c2361891HQy.LIZLLL = c1hr2.LIZ;
            c1hr2.LIZ = c2361891HQy;
        }
        c2361701HQf.LIZLLL = null;
        c2361701HQf.LJ = 0;
        c2361701HQf.LJFF = 0;
        c2361701HQf.LJI = 0;
        c2361701HQf.LJII = 0;
        Iterator it = ((ArrayList) c2361701HQf.LJIIL).iterator();
        while (it.hasNext()) {
            ((InterfaceC20017713Dw) it.next()).reset();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RealSensor(MotionConfig config, Function1<? super C2361721HQh, Unit> eventListener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(eventListener, "eventListener");
        this.LJIIIZ = config;
        this.LJIIJ = eventListener;
        this.LIZ = new C2361701HQf(config);
        new C2354241Gyx();
        this.LIZJ = new C2361771HQm(config);
        this.LJI = TimeUnit.MILLISECONDS.toNanos(config.getSensitivityParam().getSensorEventInterval());
        C2361671HQc eventCenter$motionkit_release = config.getEventCenter$motionkit_release();
        Runnable runnable = new Runnable() { // from class: X.1HQr
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RealSensor realSensor = this.a;
                C789730Urg c789730Urg = realSensor.LIZLLL;
                if (c789730Urg != null) {
                    c789730Urg.LIZ(new ALambdaS882S0100000_51(realSensor, 169));
                }
            }
        };
        eventCenter$motionkit_release.getClass();
        eventCenter$motionkit_release.LIZ.add(runnable);
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 170));
    }
}
