package com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.config;

import X.C03SV;
import X.C03TP;
import X.C03TT;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.LongFeedSequenceConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.utils.ItemFilterHelper;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.migrate.FeedSequenceAB;
import com.ss.android.ugc.aweme.feed.service.ISingleColumnSequenceConfigProvider;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LongSingleColumnSequenceConfig implements ISingleColumnSequenceConfigProvider {
    public static LongSingleColumnSequenceConfig LIZ() {
        return new LongSingleColumnSequenceConfig();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.ISingleColumnSequenceConfigProvider
    public final C03TT provideSequenceConfig() {
        C03SV c03sv = LongFeedSequenceConfig.LIZ;
        if (!FeedSequenceAB.LIZ()) {
            Lazy lazy = LongFeedSequenceConfig.LIZIZ;
            if (((C03SV) lazy.getValue()).LIZJ() > 0 && ((C03SV) lazy.getValue()).LJI() > 0 && ((C03SV) lazy.getValue()).LJ().length != 0) {
                final C03SV c03sv2 = (C03SV) LongFeedSequenceConfig.LIZIZ.getValue();
                String strLJII = c03sv2.LJII();
                int iLJI = c03sv2.LJI();
                Set set = ArraysKt___ArraysKt.toSet(c03sv2.LIZIZ());
                Set set2 = ArraysKt___ArraysKt.toSet(c03sv2.LIZLLL());
                Set set3 = ArraysKt___ArraysKt.toSet(c03sv2.LJ());
                return new C03TT(strLJII, iLJI, c03sv2.LIZ(), new Function4<C03TP, String, Aweme, Map<String, ? extends Object>, Boolean>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.config.LongSingleColumnSequenceConfig.provideSequenceConfig.1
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
                        return Boolean.valueOf(ItemFilterHelper.LIZ(sequenceItem, tab, aweme2, c03sv2.LJFF(), null));
                    }
                }, set, set2, set3, null, null, c03sv2.LJIIIIZZ(), 1408);
            }
            return null;
        }
        return null;
    }
}
