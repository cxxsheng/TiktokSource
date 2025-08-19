package com.ss.android.ugc.aweme.shortvideo.performance.monitor.fps;

import X.C1289940jYz;
import X.C1349390l6s;
import X.C1DSV;
import X.C2311171FRw;
import X.InterfaceC1287800jVX;
import X.InterfaceC2311201FRz;
import com.bytedance.apm.trace.fps.FpsTracer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class DelegateFpsCallback implements InterfaceC1287800jVX, FpsTracer.IFPSCallBack, FpsTracer.IDropFrameCallback {
    public final C1349390l6s LIZ;
    public final long LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public long LJ;
    public InterfaceC2311201FRz LJFF;

    public final void LIZJ(int i) {
        if (i != 2) {
            return;
        }
        ((C2311171FRw) this.LIZLLL.getValue()).LIZ = this.LJ - this.LIZIZ;
        InterfaceC2311201FRz interfaceC2311201FRz = this.LJFF;
        if (interfaceC2311201FRz != null) {
            interfaceC2311201FRz.LIZ(this.LIZ, (C2311171FRw) this.LIZLLL.getValue());
        }
    }

    @Override // com.bytedance.apm.trace.fps.FpsTracer.IFPSCallBack
    public final void fpsCallBack(double d) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[DelegateFpsCallback:fpsCallBack] ");
        sb.append(d);
        C1DSV.LIZ(StringBuilderCache.release(sb));
        ((C2311171FRw) this.LIZLLL.getValue()).LIZIZ = d;
        LIZJ(((AtomicInteger) this.LIZJ.getValue()).incrementAndGet());
    }

    @Override // com.bytedance.apm.trace.fps.FpsTracer.IDropFrameCallback
    public final void LIZ(JSONObject jSONObject) throws NumberFormatException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[DelegateFpsCallback:dropFrame] ");
        sb.append(jSONObject);
        C1DSV.LIZ(StringBuilderCache.release(sb));
        C2311171FRw c2311171FRw = (C2311171FRw) this.LIZLLL.getValue();
        if (jSONObject != null) {
            try {
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                float f = C1289940jYz.LIZ;
                int i = 0;
                int i2 = 0;
                int i3 = 0;
                int i4 = 0;
                int i5 = 0;
                int i6 = 0;
                int i7 = 0;
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    int i8 = Integer.parseInt(next);
                    int iOptInt = jSONObject.optInt(next);
                    if (iOptInt > 0) {
                        if (i3 < i8) {
                            i3 = i8;
                        }
                        if (i8 >= 3) {
                            i2 += (int) (iOptInt * i8 * f);
                        } else {
                            if (i8 != 0) {
                                if (i8 < 3) {
                                    i4 += iOptInt;
                                }
                            }
                            i += iOptInt;
                        }
                        if (i8 < 7) {
                            i5 += iOptInt;
                        } else if (i8 < 14) {
                            i6 += iOptInt;
                        } else {
                            i7 += iOptInt;
                        }
                        i += iOptInt;
                    }
                }
                c2311171FRw.LIZJ = i;
                c2311171FRw.LIZLLL = i2;
                c2311171FRw.LJ = i3;
                c2311171FRw.LJFF = 0 + i5 + i6 + i7;
                c2311171FRw.LJI = i4;
                c2311171FRw.LJII = i5;
                c2311171FRw.LJIIIIZZ = i6;
                c2311171FRw.LJIIIZ = i7;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.pe.mon.fp.del9", "padrofra", "java/lang/Exception", ProfileManager.VERSION);
                C1DSV.LIZIZ("[AVFpsManager:parseDropFrame] " + e.getMessage());
            }
        }
        LIZJ(((AtomicInteger) this.LIZJ.getValue()).incrementAndGet());
    }

    public DelegateFpsCallback(C1349390l6s scene, long j) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = scene;
        this.LIZIZ = j;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(453));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(452));
    }

    @Override // X.InterfaceC1287800jVX
    public final void LIZIZ(int i, long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[DelegateFpsCallback:blockTimeCallBack] ");
        sb.append(j);
        sb.append(", ");
        sb.append(i);
        C1DSV.LIZ(StringBuilderCache.release(sb));
        InterfaceC2311201FRz interfaceC2311201FRz = this.LJFF;
        if (interfaceC2311201FRz != null) {
            interfaceC2311201FRz.LIZIZ();
        }
    }
}
