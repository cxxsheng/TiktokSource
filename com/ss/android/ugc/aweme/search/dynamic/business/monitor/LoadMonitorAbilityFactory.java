package com.ss.android.ugc.aweme.search.dynamic.business.monitor;

import X.AbstractC892640YtH;
import Y.ACallableS12S1100000_21;
import Y.ACallableS408S0100000_21;
import android.net.Uri;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility;
import com.ss.android.ugc.aweme.search.dynamic.core.render.loader.ReuseRenderLoader;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.android.ugc.aweme.search.utils.SearchDynamicTools;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class LoadMonitorAbilityFactory implements ISearchDynamicAbility.IFactory {
    public static volatile LoadMonitorAbilityFactory LIZ;

    public static LoadMonitorAbilityFactory LIZ() {
        if (LIZ == null) {
            synchronized (LoadMonitorAbilityFactory.class) {
                if (LIZ == null) {
                    LIZ = new LoadMonitorAbilityFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final String getName() {
        return "LoadMonitorAbility";
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final int getScope() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final ISearchDynamicAbility create() {
        return new AbstractC892640YtH() { // from class: X.0Ywg
            @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
            public final String getName() {
                return "LoadMonitorAbility";
            }

            @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
            public final void LJII() {
                Uri originalUri;
                Integer numValueOf;
                C894160Yvj c894160YvjLJFF;
                AnnieXLynxModel annieXLynxModel;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("bind: ");
                C893960YvP c893960YvP = this.b;
                InterfaceC894070Yva interfaceC894070Yva = null;
                if (c893960YvP != null && (annieXLynxModel = c893960YvP.LIZ) != null) {
                    originalUri = annieXLynxModel.getOriginalUri();
                } else {
                    originalUri = null;
                }
                sb.append(originalUri);
                sb.append(", sessionid: ");
                DynamicCardContext dynamicCardContextLJIIJJI = LJIIJJI();
                if (dynamicCardContextLJIIJJI != null) {
                    numValueOf = Integer.valueOf(dynamicCardContextLJIIJJI.LIZLLL());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(", isReuse: ");
                InterfaceC889820Yoj interfaceC889820YojLJIIJ = LJIIJ();
                if (interfaceC889820YojLJIIJ != null && (c894160YvjLJFF = interfaceC889820YojLJIIJ.LJFF()) != null) {
                    interfaceC894070Yva = c894160YvjLJFF.i;
                }
                sb.append(interfaceC894070Yva instanceof ReuseRenderLoader);
                C1181120gjT.LIZLLL("DynamicCardEngine", StringBuilderCache.release(sb));
            }

            @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
            public final void LJ(C893960YvP cardData) {
                String str;
                Intrinsics.checkNotNullParameter(cardData, "cardData");
                this.b = cardData;
                SearchDynamicTools.LIZIZ(new ACallableS408S0100000_21((DynamicPatch) C889670YoU.LIZ(cardData), 22));
                DynamicPatch dynamicPatch = (DynamicPatch) C889670YoU.LIZ(cardData);
                DynamicCardContext dynamicCardContextLJIIJJI = LJIIJJI();
                if (dynamicCardContextLJIIJJI != null) {
                    str = dynamicCardContextLJIIJJI.d;
                } else {
                    str = null;
                }
                SearchDynamicTools.LIZIZ(new ACallableS12S1100000_21(dynamicPatch, str, 6));
            }

            @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
            public final void onLoadUriSuccess(Uri uri, AnnieXLynxView annieXLynxView) {
                Uri originalUri;
                int height;
                InterfaceC889010YnQ interfaceC889010YnQ;
                AnnieXLynxView annieXLynxViewLIZLLL;
                AnnieXLynxModel annieXLynxModel;
                SearchDynamicTools searchDynamicTools = SearchDynamicTools.LIZ;
                C893960YvP c893960YvP = this.b;
                SearchDynamicPatch searchDynamicPatchLIZIZ = null;
                if (c893960YvP != null && (annieXLynxModel = c893960YvP.LIZ) != null) {
                    originalUri = annieXLynxModel.getOriginalUri();
                } else {
                    originalUri = null;
                }
                SearchDynamicTools.LJIIZILJ(originalUri);
                C895530Yxw c895530Yxw = C895530Yxw.LIZ;
                C893960YvP c893960YvP2 = this.b;
                if (c893960YvP2 != null) {
                    searchDynamicPatchLIZIZ = C889660YoT.LIZIZ(c893960YvP2);
                }
                DynamicCardContext dynamicCardContextLJIIJJI = LJIIJJI();
                if (dynamicCardContextLJIIJJI != null && (interfaceC889010YnQ = dynamicCardContextLJIIJJI.o) != null && (annieXLynxViewLIZLLL = interfaceC889010YnQ.LIZLLL()) != null) {
                    height = annieXLynxViewLIZLLL.getHeight();
                } else {
                    height = 0;
                }
                c895530Yxw.LIZLLL(height, searchDynamicPatchLIZIZ, "success");
            }
        };
    }
}
