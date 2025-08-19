package com.bytedance.android.shopping.skubuy.module;

import X.AbstractC356380DrN;
import X.AbstractC356710Dru;
import X.C319380CXd;
import X.C355550Dq2;
import X.C355770DqO;
import X.C355810DqS;
import X.InterfaceC355890Dqa;
import com.bytedance.android.ec.model.sku.HalfPageFloatContainerManager;
import com.bytedance.android.ec.model.sku.IHalfPageFloatContainerListener;
import com.bytedance.android.shopping.abscontainer.commonbiz.constant.WidgetName;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class TopBannerModule<STATE extends InterfaceC355890Dqa, PROPS extends C355810DqS> extends AbstractC356710Dru<STATE, PROPS> {
    public final String LIZIZ;
    public Function1<? super Boolean, Unit> LIZJ;
    public C355770DqO LIZLLL;

    @Override // X.AbstractC356710Dru
    public final String LJII() {
        return this.LIZIZ;
    }

    @Override // X.AbstractC356710Dru
    public final void LJIJJ() {
        Function1<? super Boolean, Unit> function1;
        IHalfPageFloatContainerListener iHalfPageFloatContainerListener;
        if (this.LIZLLL != null && (function1 = this.LIZJ) != null && (iHalfPageFloatContainerListener = (IHalfPageFloatContainerListener) ((LinkedHashMap) C319380CXd.LIZ).get(function1)) != null) {
            HalfPageFloatContainerManager.INSTANCE.removeContainerListener(iHalfPageFloatContainerListener);
        }
    }

    @Override // X.AbstractC356710Dru
    public final void LJIJ() {
        C355770DqO c355770DqO;
        AbstractC356380DrN abstractC356380DrN = this.LIZ.LJ.LJI.get(WidgetName.TOP.getValue());
        if ((abstractC356380DrN instanceof C355770DqO) && (c355770DqO = (C355770DqO) abstractC356380DrN) != null) {
            this.LIZLLL = c355770DqO;
            final ALambdaS891S0100000_7 aLambdaS891S0100000_7 = new ALambdaS891S0100000_7(this, 484);
            this.LIZJ = aLambdaS891S0100000_7;
            IHalfPageFloatContainerListener iHalfPageFloatContainerListener = new IHalfPageFloatContainerListener() { // from class: X.0Dqn
                @Override // com.bytedance.android.ec.model.sku.IHalfPageFloatContainerListener
                public final void showResult(boolean z) {
                    aLambdaS891S0100000_7.invoke(Boolean.valueOf(z));
                }
            };
            C319380CXd.LIZ.put(aLambdaS891S0100000_7, iHalfPageFloatContainerListener);
            HalfPageFloatContainerManager.INSTANCE.requireToShow(iHalfPageFloatContainerListener);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TopBannerModule(C355550Dq2<STATE, PROPS> containerContext) {
        super(containerContext);
        Intrinsics.checkNotNullParameter(containerContext, "containerContext");
        this.LIZIZ = "TopStrandModule";
    }
}
