package com.ss.android.mannor.method;

import X.AbstractC21494718xS;
import X.C1782890wO4;
import X.C1782920wO7;
import X.C1783230wOc;
import X.C21505818zF;
import X.InterfaceC1565110qio;
import X.InterfaceC21497418xt;
import X.InterfaceC21510018zv;
import android.content.Context;
import com.ss.android.mannor.api.bridgecontext.MannorContextProviderFactory;
import com.ss.android.mannor_data.model.AdData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class MannorOpenFeedbackPanelMethod extends AbstractC21494718xS {
    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "mannor.openFeedbackPanel";
    }

    @Override // X.AbstractC21494718xS, X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) {
        C21505818zF c21505818zF;
        Function3<? super Context, ? super C1783230wOc, ? super Function1<? super C1782890wO4, Unit>, Unit> function3;
        Context context;
        InterfaceC21497418xt interfaceC21497418xt;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        MannorContextProviderFactory mannorContextProviderFactory = this.LIZ;
        Long creativeId = null;
        if (mannorContextProviderFactory != null && (interfaceC21497418xt = (InterfaceC21497418xt) mannorContextProviderFactory.LIZIZ(InterfaceC21497418xt.class)) != null) {
            component.LJIIIZ().getType();
            interfaceC21497418xt.open();
            return;
        }
        MannorContextProviderFactory mannorContextProviderFactory2 = this.LIZ;
        if (mannorContextProviderFactory2 == null || (c21505818zF = (C21505818zF) mannorContextProviderFactory2.LIZIZ(C21505818zF.class)) == null || (function3 = C1782920wO7.LIZ) == null || (context = c21505818zF.LIZ) == null) {
            return;
        }
        C1783230wOc c1783230wOc = new C1783230wOc(0);
        c1783230wOc.LIZ = c21505818zF.LJ;
        AdData adData = c21505818zF.LIZIZ;
        if (adData != null) {
            creativeId = adData.getCreativeId();
        }
        c1783230wOc.LIZIZ = creativeId;
        function3.invoke(context, c1783230wOc, new ALambdaS919S0100000_35(iReturn, 122));
    }
}
