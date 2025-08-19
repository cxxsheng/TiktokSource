package com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.config;

import X.C03SW;
import X.C03TP;
import X.C03TT;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.RecommendClickCommentSequenceConfig;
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
public final class ClickCommentSingleColumnSequenceConfig implements ISingleColumnSequenceConfigProvider {
    public static ClickCommentSingleColumnSequenceConfig LIZ() {
        return new ClickCommentSingleColumnSequenceConfig();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.ISingleColumnSequenceConfigProvider
    public final C03TT provideSequenceConfig() {
        C03SW c03sw = RecommendClickCommentSequenceConfig.LIZ;
        if (!FeedSequenceAB.LIZ()) {
            Lazy lazy = RecommendClickCommentSequenceConfig.LIZIZ;
            if (((C03SW) lazy.getValue()).LIZJ() > 0 && ((C03SW) lazy.getValue()).LJI() > 0 && ((C03SW) lazy.getValue()).LJ().length != 0) {
                final C03SW c03sw2 = (C03SW) RecommendClickCommentSequenceConfig.LIZIZ.getValue();
                String strLJII = c03sw2.LJII();
                int iLJI = c03sw2.LJI();
                Set set = ArraysKt___ArraysKt.toSet(c03sw2.LIZIZ());
                Set set2 = ArraysKt___ArraysKt.toSet(c03sw2.LIZLLL());
                Set set3 = ArraysKt___ArraysKt.toSet(c03sw2.LJ());
                int iLIZ = c03sw2.LIZ();
                int iLJIIIIZZ = c03sw2.LJIIIIZZ();
                return new C03TT(strLJII, iLJI, iLIZ, new Function4<C03TP, String, Aweme, Map<String, ? extends Object>, Boolean>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.config.ClickCommentSingleColumnSequenceConfig.provideSequenceConfig.1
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
                        return Boolean.valueOf(ItemFilterHelper.LIZ(sequenceItem, tab, aweme2, c03sw2.LJFF(), null));
                    }
                }, set, set2, set3, null, c03sw2.LJFF(), iLJIIIIZZ, 1152);
            }
            return null;
        }
        return null;
    }
}
