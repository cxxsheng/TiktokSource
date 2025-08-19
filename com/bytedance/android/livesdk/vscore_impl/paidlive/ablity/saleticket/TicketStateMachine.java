package com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.saleticket;

import X.AbstractC2371261HlJ;
import X.AbstractC2371361HlT;
import X.AbstractC2383901IDp;
import X.C909600ZfX;
import X.C929640aBr;
import X.InterfaceC2371351HlS;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.StateMachine;
import com.bytedance.android.livesdkapi.paidlive.IPaidLiveTraceMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS936S0100000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class TicketStateMachine {
    public final StateMachine<AbstractC2383901IDp, AbstractC2371261HlJ, AbstractC2371361HlT> LIZ;

    public TicketStateMachine(InterfaceC2371351HlS controller) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.LIZ = C909600ZfX.LIZ(new ALambdaS936S0100000_52(controller, 77));
    }

    public final void LIZ(AbstractC2371261HlJ event) {
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive event: ");
        sb.append(event.LIZ);
        ALogger.i("PaidLiveTicketSaleTracer", StringBuilderCache.release(sb));
        IPaidLiveTraceMonitor.DefaultImpls.trace$default(C929640aBr.LIZIZ, IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_TICKET_TICKET_SALE_STATE_CHANGE, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("ticket_sale_state", event.LIZ)), null, null, null, 28, null);
        this.LIZ.transition(event, null);
    }
}
