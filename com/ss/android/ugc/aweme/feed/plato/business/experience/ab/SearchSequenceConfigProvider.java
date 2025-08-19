package com.ss.android.ugc.aweme.feed.plato.business.experience.ab;

import X.C03TP;
import X.C03TT;
import com.ss.android.ugc.aweme.feed.model.Aweme;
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
public final class SearchSequenceConfigProvider implements ISingleColumnSequenceConfigProvider {
    public static final SearchSequenceConfigProvider LIZIZ = new SearchSequenceConfigProvider();

    @Override // com.ss.android.ugc.aweme.feed.service.ISingleColumnSequenceConfigProvider
    public final C03TT provideSequenceConfig() {
        Lazy lazy = SearchSequenceConfig.LIZIZ;
        if (((SearchSequenceConfigData) lazy.getValue()).getEnable() && ((SearchSequenceConfigData) lazy.getValue()).getMaxLength() > 0 && ((SearchSequenceConfigData) lazy.getValue()).getFeatureList().length != 0) {
            final SearchSequenceConfigData searchSequenceConfigData = (SearchSequenceConfigData) lazy.getValue();
            String name = searchSequenceConfigData.getName();
            int maxLength = searchSequenceConfigData.getMaxLength();
            Set set = ArraysKt___ArraysKt.toSet(searchSequenceConfigData.getCustomFeatureList());
            Set set2 = ArraysKt___ArraysKt.toSet(searchSequenceConfigData.getExtraFeatureList());
            Set set3 = ArraysKt___ArraysKt.toSet(searchSequenceConfigData.getFeatureList());
            return new C03TT(name, maxLength, searchSequenceConfigData.getCrossSession(), new Function4<C03TP, String, Aweme, Map<String, ? extends Object>, Boolean>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.experience.ab.SearchSequenceConfigProvider.provideSequenceConfig.1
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
                    return Boolean.valueOf(ItemFilterHelper.LIZ(sequenceItem, tab, aweme2, searchSequenceConfigData.getFilter(), map));
                }
            }, set, set2, set3, null, null, searchSequenceConfigData.getOrder(), 1408);
        }
        return null;
    }
}
