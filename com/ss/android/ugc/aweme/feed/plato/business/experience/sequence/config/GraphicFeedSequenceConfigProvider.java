package com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.config;

import X.C03TP;
import X.C03TT;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.GraphicsFeedSequenceConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.GraphicsFeedSequenceConfigData;
import com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.utils.ItemFilterHelper;
import com.ss.android.ugc.aweme.feed.service.ISingleColumnSequenceConfigProvider;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class GraphicFeedSequenceConfigProvider implements ISingleColumnSequenceConfigProvider {
    public static GraphicFeedSequenceConfigProvider LIZ() {
        return new GraphicFeedSequenceConfigProvider();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.ISingleColumnSequenceConfigProvider
    public final C03TT provideSequenceConfig() {
        Lazy lazy = GraphicsFeedSequenceConfig.LIZIZ;
        if (((GraphicsFeedSequenceConfigData) lazy.getValue()).getEnable() && ((GraphicsFeedSequenceConfigData) lazy.getValue()).getMaxLength() > 0 && ((GraphicsFeedSequenceConfigData) lazy.getValue()).getFeatureList().length != 0) {
            final GraphicsFeedSequenceConfigData graphicsFeedSequenceConfigData = (GraphicsFeedSequenceConfigData) lazy.getValue();
            String name = graphicsFeedSequenceConfigData.getName();
            int maxLength = graphicsFeedSequenceConfigData.getMaxLength();
            Set set = ArraysKt___ArraysKt.toSet(graphicsFeedSequenceConfigData.getCustomFeatureList());
            Set set2 = ArraysKt___ArraysKt.toSet(graphicsFeedSequenceConfigData.getExtraFeatureList());
            Set set3 = ArraysKt___ArraysKt.toSet(graphicsFeedSequenceConfigData.getFeatureList());
            return new C03TT(name, maxLength, graphicsFeedSequenceConfigData.getCrossSession(), new Function4<C03TP, String, Aweme, Map<String, ? extends Object>, Boolean>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.config.GraphicFeedSequenceConfigProvider.provideSequenceConfig.1
                {
                    super(4);
                }

                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Boolean invoke(C03TP c03tp, String str, Aweme aweme, Map<String, ? extends Object> map) {
                    C03TP sequenceItem = c03tp;
                    String tab = str;
                    Aweme aweme2 = aweme;
                    Intrinsics.checkNotNullParameter(sequenceItem, "sequenceItem");
                    Intrinsics.checkNotNullParameter(tab, "tab");
                    Intrinsics.checkNotNullParameter(aweme2, "aweme");
                    Map<String, Function1<Aweme, Integer>> map2 = ItemFilterHelper.LIZ;
                    return Boolean.valueOf(ItemFilterHelper.LIZ(sequenceItem, tab, aweme2, graphicsFeedSequenceConfigData.getFilter(), null));
                }
            }, set, set2, set3, null, null, graphicsFeedSequenceConfigData.getOrder(), 1408);
        }
        return null;
    }
}
