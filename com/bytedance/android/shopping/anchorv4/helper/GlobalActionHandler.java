package com.bytedance.android.shopping.anchorv4.helper;

import X.C328650Cnk;
import X.C337140D3l;
import X.InterfaceC330420Cqb;
import android.view.View;
import com.bytedance.android.ec.core.monitor.ECProcessMonitor;
import com.bytedance.android.ecom.arch.slice.SlcContext;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.slices.SlcBaseViewHolderKt;
import com.bytedance.android.shopping.anchorv4.dto.ScrollNode;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4State;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class GlobalActionHandler {
    public static final /* synthetic */ int LIZLLL = 0;
    public final AnchorV4VM LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;

    public final void LJ() {
        this.LIZ.yl1(new ALambdaS891S0100000_7(this, 161));
    }

    public final void LJFF() {
        this.LIZ.yl1(new ALambdaS891S0100000_7(this, 162));
    }

    public final void LIZJ() {
        if (C337140D3l.LIZLLL()) {
            return;
        }
        this.LIZ.yl1(new ALambdaS891S0100000_7(this, 159));
    }

    public final void LIZLLL() {
        if (!C337140D3l.LIZLLL()) {
            return;
        }
        this.LIZ.yl1(new ALambdaS891S0100000_7(this, BalanceExecutionNormalLow.ID));
    }

    public GlobalActionHandler(AnchorV4VM viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.LIZ = viewModel;
    }

    public final void LIZ(C328650Cnk c328650Cnk) {
        if (this.LIZIZ) {
            return;
        }
        this.LIZIZ = true;
        if (c328650Cnk.LIZIZ() != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            LIZIZ(c328650Cnk.LIZIZ());
            ECProcessMonitor eCProcessMonitor = ECProcessMonitor.LIZ;
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            eCProcessMonitor.getClass();
            ECProcessMonitor.LJIIIIZZ("ec_product_detail", "pdp_before_render", jCurrentTimeMillis2, null, null);
        }
    }

    public final void LIZIZ(IAction iAction) {
        InterfaceC330420Cqb interfaceC330420CqbMl1;
        if (iAction != null && (interfaceC330420CqbMl1 = this.LIZ.ml1()) != null) {
            SlcContext slcContext = interfaceC330420CqbMl1.G5().LIZJ;
            if ((slcContext instanceof SlcContext) && slcContext != null) {
                SlcBaseViewHolderKt.handleAction(slcContext, null, iAction, new View(interfaceC330420CqbMl1.getContext()), null);
            }
        }
    }

    public final void LJI(final int i, final int i2, final List<ScrollNode> list) {
        if (!this.LIZ.P2.LIZ) {
            return;
        }
        this.LIZ.yl1(new Function1<AnchorV4State, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.helper.GlobalActionHandler$tryHandleScrollAction$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Removed duplicated region for block: B:21:0x0051  */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.bytedance.android.shopping.anchorv4.vm.AnchorV4State r7) {
                /*
                    r6 = this;
                    com.bytedance.android.shopping.anchorv4.vm.AnchorV4State r7 = (com.bytedance.android.shopping.anchorv4.vm.AnchorV4State) r7
                    java.lang.String r0 = "state"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    X.0Cnk r2 = r7.getGlobalAction()
                    if (r2 == 0) goto L4c
                    com.bytedance.android.ecom.arch.slice.action.IAction r0 = r2.LJ()
                    r4 = 0
                    if (r0 == 0) goto L51
                    int r1 = r2
                    com.bytedance.android.shopping.anchorv4.helper.GlobalActionHandler r0 = r3
                    com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM r0 = r0.LIZ
                    com.bytedance.android.shopping.anchorv4.dto.Control r0 = r0.v
                    if (r0 == 0) goto L4f
                    int r0 = r0.getPageSlideActionsOffset()
                L22:
                    if (r1 <= r0) goto L51
                    com.bytedance.android.ecom.arch.slice.action.IAction r5 = r2.LJ()
                L28:
                    if (r5 == 0) goto L4c
                    com.bytedance.android.shopping.anchorv4.helper.GlobalActionHandler r0 = r3
                    com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM r0 = r0.LIZ
                    X.0Cqb r3 = r0.ml1()
                    if (r3 == 0) goto L4c
                    X.0Cjb r0 = r3.G5()
                    com.bytedance.android.ecom.arch.slice.SlcContext r2 = r0.LIZJ
                    boolean r0 = r2 instanceof com.bytedance.android.ecom.arch.slice.SlcContext
                    if (r0 == 0) goto L4c
                    if (r2 == 0) goto L4c
                    android.view.View r1 = new android.view.View
                    android.content.Context r0 = r3.getContext()
                    r1.<init>(r0)
                    com.bytedance.android.ecom.arch.slice.slices.SlcBaseViewHolderKt.handleAction(r2, r4, r5, r1, r4)
                L4c:
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                    return r0
                L4f:
                    r0 = 0
                    goto L22
                L51:
                    com.bytedance.android.ecom.arch.slice.action.IAction r0 = r2.LJFF()
                    if (r0 == 0) goto L4c
                    java.util.List<com.bytedance.android.shopping.anchorv4.dto.ScrollNode> r1 = r4
                    if (r1 == 0) goto L76
                    int r0 = r5
                    java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r1, r0)
                    com.bytedance.android.shopping.anchorv4.dto.ScrollNode r0 = (com.bytedance.android.shopping.anchorv4.dto.ScrollNode) r0
                    if (r0 == 0) goto L76
                    java.lang.String r1 = r0.getId()
                L69:
                    java.lang.String r0 = "id_comments"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto L4c
                    com.bytedance.android.ecom.arch.slice.action.IAction r5 = r2.LJFF()
                    goto L28
                L76:
                    r1 = r4
                    goto L69
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.helper.GlobalActionHandler$tryHandleScrollAction$1.invoke(java.lang.Object):java.lang.Object");
            }
        });
    }
}
