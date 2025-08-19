package com.bytedance.android.shopping.skubuy.module.monitor;

import X.AbstractC356710Dru;
import X.C355550Dq2;
import X.C355810DqS;
import X.C355940Dqf;
import X.InterfaceC354840Dot;
import X.InterfaceC355460Dpt;
import X.InterfaceC356900DsD;
import com.bytedance.android.shopping.model.abscontainer.OrderPerformancePointType;
import com.bytedance.android.shopping.skubuy.module.monitor.PerformanceModule;
import com.bytedance.ttnet.http.HttpRequestInfo;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PerformanceModule<STATE extends InterfaceC354840Dot & InterfaceC355460Dpt, PROPS extends C355810DqS> extends AbstractC356710Dru<STATE, PROPS> {
    public final String LIZIZ;
    public final Map<String, String> LIZJ;
    public final int LIZLLL;
    public HttpRequestInfo LJ;
    public String LJFF;
    public final Map<String, Long> LJI;
    public final Map<String, Object> LJII;

    @Override // X.AbstractC356710Dru
    public final String LJII() {
        return this.LIZIZ;
    }

    @Override // X.AbstractC356710Dru
    public final void LIZ() {
        this.LIZ.LIZLLL.LJI().LIZIZ(new PerformanceModule$flowFirstScreenRenderFinished$1(this, null));
    }

    @Override // X.AbstractC356710Dru
    public final void LJIJ() {
        ((InterfaceC355460Dpt) this.LIZ.LIZ).LJI().LIZ(new InterfaceC356900DsD(this) { // from class: X.0Doh
            public final /* synthetic */ PerformanceModule<STATE, PROPS> LIZ;

            {
                this.LIZ = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:40:0x00c3  */
            /* JADX WARN: Removed duplicated region for block: B:47:0x00de  */
            /* JADX WARN: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
            @Override // X.InterfaceC356900DsD
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onChanged(java.lang.Object r9) {
                /*
                    Method dump skipped, instructions count: 361
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C354720Doh.onChanged(java.lang.Object):void");
            }
        });
    }

    @Override // X.AbstractC356710Dru
    public final void LIZLLL(C355940Dqf response) {
        Intrinsics.checkNotNullParameter(response, "response");
        this.LJ = response.LIZJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PerformanceModule(C355550Dq2<STATE, PROPS> containerContext) {
        super(containerContext);
        Intrinsics.checkNotNullParameter(containerContext, "containerContext");
        this.LIZIZ = "PerformanceModule";
        this.LIZJ = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("type", "PERFORMANCE_LOG"));
        this.LIZLLL = 50000;
        this.LJI = new LinkedHashMap();
        this.LJII = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("btm", "a1.b7411.c5642.d1959"), TuplesKt.to("order_type", ""), TuplesKt.to("involved_pay", ""), TuplesKt.to("pay_type", ""), TuplesKt.to("order_check_loop_count", ""), TuplesKt.to("result", ""), TuplesKt.to("no_password_pay", 0), TuplesKt.to("new_bind_card", 0));
    }

    public static void LJIJJLI(PerformanceModule performanceModule, OrderPerformancePointType orderPerformancePointType) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (performanceModule.LJI.containsKey(orderPerformancePointType.getValue())) {
            performanceModule.LJFF = orderPerformancePointType.getValue();
        } else {
            performanceModule.LJI.put(orderPerformancePointType.getValue(), Long.valueOf(jCurrentTimeMillis));
        }
    }
}
