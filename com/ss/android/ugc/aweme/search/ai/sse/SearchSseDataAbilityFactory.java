package com.ss.android.ugc.aweme.search.ai.sse;

import X.AbstractC892640YtH;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.lynx.tasm.TemplateData;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchSseDataAbilityFactory implements ISearchDynamicAbility.IFactory {
    public static volatile SearchSseDataAbilityFactory LIZ;

    public static SearchSseDataAbilityFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchSseDataAbilityFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchSseDataAbilityFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final String getName() {
        return "SearchSseDataAbility";
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final int getScope() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final ISearchDynamicAbility create() {
        return new AbstractC892640YtH() { // from class: X.0YwA
            @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
            public final String getName() {
                return "SearchSseDataAbility";
            }

            @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
            public final void LJ(C893960YvP cardData) {
                String alaSrc;
                DynamicDocument dynamicDocument;
                InterfaceC892650YtI interfaceC892650YtI;
                List<String> listLJJJJZI;
                AnnieXLynxModel annieXLynxModel;
                TemplateData templateData;
                TemplateData templateData2;
                Long lValueOf;
                String str;
                String str2;
                Intrinsics.checkNotNullParameter(cardData, "cardData");
                this.b = cardData;
                Integer numLIZJ = C889660YoT.LIZJ(cardData);
                if (numLIZJ != null) {
                    int iIntValue = numLIZJ.intValue();
                    DynamicCardData dynamicCardDataLIZ = C889660YoT.LIZ(cardData);
                    Long lValueOf2 = null;
                    if (dynamicCardDataLIZ != null) {
                        alaSrc = dynamicCardDataLIZ.getAlaSrc();
                    } else {
                        alaSrc = null;
                    }
                    if (!Intrinsics.areEqual(alaSrc, "douyin_ai_search_realtime_answer")) {
                        return;
                    }
                    AnnieXLynxModel annieXLynxModel2 = cardData.LIZ;
                    if (annieXLynxModel2 != null && (templateData2 = annieXLynxModel2.getTemplateData()) != null) {
                        Pair[] pairArr = new Pair[2];
                        DynamicCardContext dynamicCardContextLJIIJJI = LJIIJJI();
                        if (dynamicCardContextLJIIJJI != null && (str2 = dynamicCardContextLJIIJJI.d) != null) {
                            lValueOf = Long.valueOf(C894450YwC.LIZIZ(str2));
                        } else {
                            lValueOf = null;
                        }
                        pairArr[0] = TuplesKt.to("searchStartTime", lValueOf);
                        DynamicCardContext dynamicCardContextLJIIJJI2 = LJIIJJI();
                        if (dynamicCardContextLJIIJJI2 != null && (str = dynamicCardContextLJIIJJI2.d) != null) {
                            lValueOf2 = Long.valueOf(C894450YwC.LIZ(str));
                        }
                        pairArr[1] = TuplesKt.to("requestStartTime", lValueOf2);
                        templateData2.put("performance", MapsKt__MapsKt.mapOf(pairArr));
                    }
                    DynamicCardContext dynamicCardContextLJIIJJI3 = LJIIJJI();
                    if (dynamicCardContextLJIIJJI3 != null && (dynamicDocument = dynamicCardContextLJIIJJI3.c) != null && (interfaceC892650YtI = dynamicDocument.d) != null && (listLJJJJZI = interfaceC892650YtI.LJJJJZI(iIntValue)) != null && !listLJJJJZI.isEmpty() && (annieXLynxModel = cardData.LIZ) != null && (templateData = annieXLynxModel.getTemplateData()) != null) {
                        templateData.put("bytesync_data", listLJJJJZI);
                    }
                }
            }
        };
    }
}
