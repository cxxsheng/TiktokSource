package com.ss.android.ugc.aweme.search.intermediate.dynamic.ability;

import X.AbstractC892640YtH;
import X.C1169710gR4;
import X.C1186340grt;
import X.C893960YvP;
import X.C896070Yyo;
import X.InterfaceC1168100gOT;
import X.InterfaceC1169700gR3;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.TemplateData;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchIntermediateDecodeStandaloneAbility extends AbstractC892640YtH {
    public final String c = "SearchIntermediateDecodeStandaloneAbility";
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 921));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 922));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 924));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 923));

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final String getName() {
        return this.c;
    }

    public final void LJIILL() {
        C1169710gR4 c1169710gR4LIZIZ;
        DynamicCardContext dynamicCardContextLJIIJJI;
        ContextProviderFactory contextProviderFactoryLIZJ;
        AnnieXLynxModel annieXLynxModel;
        TemplateData globalProps;
        InterfaceC1169700gR3 interfaceC1169700gR3LJJIIZ = ((InterfaceC1168100gOT) this.f.getValue()).LJJIIZ();
        if (interfaceC1169700gR3LJJIIZ != null && (c1169710gR4LIZIZ = interfaceC1169700gR3LJJIIZ.LIZIZ()) != null && (dynamicCardContextLJIIJJI = LJIIJJI()) != null && (contextProviderFactoryLIZJ = dynamicCardContextLJIIJJI.LIZJ()) != null) {
            contextProviderFactoryLIZJ.registerHolder(TemplateBundle.class, c1169710gR4LIZIZ.LIZ);
            C893960YvP c893960YvP = this.b;
            if (c893960YvP != null && (annieXLynxModel = c893960YvP.LIZ) != null && (globalProps = annieXLynxModel.getGlobalProps()) != null) {
                globalProps.put("templateGeckoId", c1169710gR4LIZIZ.LIZJ);
            }
            C1186340grt.LIZIZ("qqq#registerHolderTemplateBundle");
        }
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void LJ(C893960YvP cardData) {
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        this.b = cardData;
        if (!((C896070Yyo) this.g.getValue()).LJ) {
            LJIILL();
        }
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void LJIIIZ(AnnieXLynxView annieXLynxView) {
        if (((C896070Yyo) this.g.getValue()).LJ) {
            if (annieXLynxView != null && annieXLynxView.getIsFromEngine()) {
                return;
            }
            LJIILL();
        }
    }
}
