package com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.config;

import X.C03SX;
import X.C03TP;
import X.C03TT;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.FinishSparseSequenceCollectConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.utils.ItemFilterHelper;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.migrate.FeedSparseConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.migrate.FeedSparseSequenceAB;
import com.ss.android.ugc.aweme.feed.service.ISingleColumnSequenceConfigProvider;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FinishSparseSingleColumnSequenceConfig implements ISingleColumnSequenceConfigProvider {
    public static FinishSparseSingleColumnSequenceConfig LIZ() {
        return new FinishSparseSingleColumnSequenceConfig();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.ISingleColumnSequenceConfigProvider
    public final C03TT provideSequenceConfig() {
        C03SX c03sx = FinishSparseSequenceCollectConfig.LIZ;
        if (!((FeedSparseConfig) FeedSparseSequenceAB.LIZIZ.getValue()).getFinish()) {
            Lazy lazy = FinishSparseSequenceCollectConfig.LIZIZ;
            if (((C03SX) lazy.getValue()).LIZJ() > 0 && ((C03SX) lazy.getValue()).LJI() > 0 && ((C03SX) lazy.getValue()).LJ().length != 0) {
                final C03SX c03sx2 = (C03SX) FinishSparseSequenceCollectConfig.LIZIZ.getValue();
                String strLJII = c03sx2.LJII();
                int iLJI = c03sx2.LJI();
                Set set = ArraysKt___ArraysKt.toSet(c03sx2.LIZIZ());
                Set set2 = ArraysKt___ArraysKt.toSet(c03sx2.LIZLLL());
                Set set3 = ArraysKt___ArraysKt.toSet(c03sx2.LJ());
                return new C03TT(strLJII, iLJI, c03sx2.LIZ(), new Function4<C03TP, String, Aweme, Map<String, ? extends Object>, Boolean>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.config.FinishSparseSingleColumnSequenceConfig.provideSequenceConfig.1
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
                        return Boolean.valueOf(ItemFilterHelper.LIZ(sequenceItem, tab, aweme2, c03sx2.LJFF(), null));
                    }
                }, set, set2, set3, null, null, c03sx2.LJIIIIZZ(), 1408);
            }
            return null;
        }
        return null;
    }
}
