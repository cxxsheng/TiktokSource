package com.ss.android.ugc.aweme.search.dynamic.ability.live;

import X.AbstractC892640YtH;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class LiveAutoPlayAbilityFactory implements ISearchDynamicAbility.IFactory {
    public static volatile LiveAutoPlayAbilityFactory LIZ;

    public static LiveAutoPlayAbilityFactory LIZ() {
        if (LIZ == null) {
            synchronized (LiveAutoPlayAbilityFactory.class) {
                if (LIZ == null) {
                    LIZ = new LiveAutoPlayAbilityFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final String getName() {
        return "LiveAutoPlayAbility";
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final int getScope() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final ISearchDynamicAbility create() {
        return new AbstractC892640YtH() { // from class: X.0Yo5
            @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
            public final String getName() {
                return "LiveAutoPlayAbility";
            }

            public final AbsSearchViewHolder LJIILL() {
                InterfaceC889970Yoy interfaceC889970YoyLIZJ;
                InterfaceC889820Yoj interfaceC889820YojLJIIJ = LJIIJ();
                if (interfaceC889820YojLJIIJ != null) {
                    interfaceC889970YoyLIZJ = interfaceC889820YojLJIIJ.LIZJ();
                } else {
                    interfaceC889970YoyLIZJ = null;
                }
                if (!(interfaceC889970YoyLIZJ instanceof AbsSearchViewHolder)) {
                    return null;
                }
                return (AbsSearchViewHolder) interfaceC889970YoyLIZJ;
            }

            @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
            public final void LJII() {
                SearchDynamicPatch searchDynamicPatchLIZIZ;
                AbsSearchViewHolder absSearchViewHolderLJIILL;
                DynamicCardContext dynamicCardContextLJIIJJI = LJIIJJI();
                Intrinsics.checkNotNull(dynamicCardContextLJIIJJI);
                if (C218200m1.LIZ) {
                    C893960YvP c893960YvP = this.b;
                    a0 a0VarL2 = null;
                    if (c893960YvP != null) {
                        searchDynamicPatchLIZIZ = C889660YoT.LIZIZ(c893960YvP);
                    } else {
                        searchDynamicPatchLIZIZ = null;
                    }
                    Intrinsics.checkNotNull(searchDynamicPatchLIZIZ);
                    boolean zLIZ = C882110YcI.LIZ(searchDynamicPatchLIZIZ, dynamicCardContextLJIIJJI.d);
                    AbsSearchViewHolder absSearchViewHolderLJIILL2 = LJIILL();
                    if (absSearchViewHolderLJIILL2 != null) {
                        AbsSearchViewHolder absSearchViewHolderLJIILL3 = LJIILL();
                        if (absSearchViewHolderLJIILL3 != null) {
                            a0VarL2 = absSearchViewHolderLJIILL3.l2();
                        }
                        absSearchViewHolderLJIILL2.h2(a0VarL2);
                    }
                    if (!zLIZ && (absSearchViewHolderLJIILL = LJIILL()) != null) {
                        absSearchViewHolderLJIILL.p2();
                    }
                }
            }

            @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
            public final void LJ(C893960YvP cardData) {
                AbsSearchViewHolder absSearchViewHolderLJIILL;
                Intrinsics.checkNotNullParameter(cardData, "cardData");
                this.b = cardData;
                DynamicCardContext dynamicCardContextLJIIJJI = LJIIJJI();
                Intrinsics.checkNotNull(dynamicCardContextLJIIJJI);
                DynamicDocument dynamicDocument = dynamicCardContextLJIIJJI.c;
                Intrinsics.checkNotNullParameter(dynamicDocument, "<this>");
                a0 a0Var = (a0) dynamicDocument.LIZ("extra_value_auto_play_manager");
                if (a0Var != null && (absSearchViewHolderLJIILL = LJIILL()) != null) {
                    absSearchViewHolderLJIILL.r2(a0Var);
                }
            }
        };
    }
}
