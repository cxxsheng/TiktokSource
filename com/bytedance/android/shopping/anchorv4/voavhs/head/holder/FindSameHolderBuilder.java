package com.bytedance.android.shopping.anchorv4.voavhs.head.holder;

import X.AbstractC321350Cby;
import X.C0CWP;
import X.C0CWR;
import X.C320660Car;
import X.C321090CbY;
import X.C321760Ccd;
import X.InterfaceC321340Cbx;
import android.content.Context;
import android.view.View;
import com.bytedance.android.ec.core.opt.ab.BusinessSample;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class FindSameHolderBuilder extends AbstractC321350Cby<C0CWP> {
    public C321760Ccd i;

    @Override // X.InterfaceC321470CcA
    public final C0CWR LJIIJJI(C320660Car nodeVO) {
        Intrinsics.checkNotNullParameter(nodeVO, "nodeVO");
        return new C0CWP(nodeVO.LJIJJ, this.c);
    }

    @Override // X.AbstractC321350Cby
    public final View LJIJJLI(C0CWR c0cwr) {
        C321760Ccd c321760Ccd = new C321760Ccd(this.b, (C0CWP) c0cwr, this.c);
        this.i = c321760Ccd;
        return c321760Ccd;
    }

    @Override // X.AbstractC321350Cby, X.C0CXC
    public final void LJIIIZ(final C320660Car nodeVO) {
        Intrinsics.checkNotNullParameter(nodeVO, "nodeVO");
        C321090CbY.LIZ.getClass();
        if (BusinessSample.getIESEC_HEAD_COMPONENT_OPT()) {
            Function0<Unit> function0 = new Function0<Unit>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.head.holder.FindSameHolderBuilder$updateViewHolders$action$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    C321760Ccd c321760Ccd = this.this$0.i;
                    if ((c321760Ccd instanceof C321760Ccd) && c321760Ccd != null) {
                        c321760Ccd.D1(nodeVO);
                    }
                    return Unit.INSTANCE;
                }
            };
            C321760Ccd c321760Ccd = this.i;
            if ((c321760Ccd instanceof C321760Ccd) && c321760Ccd != null) {
                function0.invoke();
                return;
            } else {
                if (((ArrayList) this.f).size() <= 0) {
                    return;
                }
                ((ArrayList) this.f).set(0, function0);
                return;
            }
        }
        C321760Ccd c321760Ccd2 = this.i;
        if (!(c321760Ccd2 instanceof C321760Ccd) || c321760Ccd2 == null) {
            return;
        }
        c321760Ccd2.D1(nodeVO);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FindSameHolderBuilder(Context context, InterfaceC321340Cbx interfaceC321340Cbx) {
        super(context, interfaceC321340Cbx);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
