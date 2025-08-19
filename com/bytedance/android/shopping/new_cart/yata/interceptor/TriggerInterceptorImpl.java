package com.bytedance.android.shopping.new_cart.yata.interceptor;

import X.C0E68;
import X.C0E6Y;
import X.C1GLU;
import X.C358760DvD;
import X.C360930Dyi;
import com.bytedance.android.shopping.new_cart.viewmodel.CartViewModel;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class TriggerInterceptorImpl implements C1GLU {
    public final C360930Dyi LIZ;
    public final AtomicBoolean LIZIZ;
    public long LIZJ;
    public final AtomicBoolean LIZLLL;
    public final Lazy LJ;

    public TriggerInterceptorImpl(C360930Dyi objectContainer) {
        Intrinsics.checkNotNullParameter(objectContainer, "objectContainer");
        this.LIZ = objectContainer;
        this.LIZIZ = new AtomicBoolean(false);
        this.LIZLLL = new AtomicBoolean(false);
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 759));
    }

    @Override // X.C1GLU
    public final C358760DvD LIZ(C0E68 eventTriggerInfo) {
        String strLJIJ;
        Intrinsics.checkNotNullParameter(eventTriggerInfo, "eventTriggerInfo");
        if (this.LIZ.LIZIZ.LJI.LIZ) {
            Pair[] pairArr = new Pair[2];
            pairArr[0] = TuplesKt.to("triggerType", String.valueOf(eventTriggerInfo.LIZIZ.LIZLLL));
            C0E6Y c0e6yLIZ = eventTriggerInfo.LIZ();
            if (c0e6yLIZ != null) {
                strLJIJ = c0e6yLIZ.LJIJ();
            } else {
                strLJIJ = null;
            }
            pairArr[1] = TuplesKt.to("renderNodeName", String.valueOf(strLJIJ));
            ((CartViewModel) this.LJ.getValue()).Zk1("cart_trigger_intercept", null, MapsKt__MapsKt.mapOf(pairArr));
            if (this.LIZIZ.compareAndSet(false, true)) {
                this.LIZJ = System.currentTimeMillis();
            }
            if (Intrinsics.areEqual(eventTriggerInfo.LIZIZ.LIZLLL, "asyncFetch")) {
                return new C358760DvD(false);
            }
            return new C358760DvD(true);
        }
        if (this.LIZIZ.get() && this.LIZLLL.compareAndSet(false, true)) {
            ((CartViewModel) this.LJ.getValue()).Zk1("cart_trigger_intercept", null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("duration", String.valueOf(System.currentTimeMillis() - this.LIZJ))));
        }
        return new C358760DvD(false);
    }
}
