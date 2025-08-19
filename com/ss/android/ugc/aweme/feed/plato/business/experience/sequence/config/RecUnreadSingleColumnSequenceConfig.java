package com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.config;

import X.C03TP;
import X.C03TT;
import X.C887603Sd;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.RecommendUnreadSequenceUploadConfig;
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
public final class RecUnreadSingleColumnSequenceConfig implements ISingleColumnSequenceConfigProvider {
    public static RecUnreadSingleColumnSequenceConfig LIZ() {
        return new RecUnreadSingleColumnSequenceConfig();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.ISingleColumnSequenceConfigProvider
    public final C03TT provideSequenceConfig() {
        Lazy lazy = RecommendUnreadSequenceUploadConfig.LIZIZ;
        if (((C887603Sd) lazy.getValue()).LIZJ() > 0 && ((C887603Sd) lazy.getValue()).LJI() > 0 && ((C887603Sd) lazy.getValue()).LJ().length != 0) {
            final C887603Sd c887603Sd = (C887603Sd) lazy.getValue();
            String strLJII = c887603Sd.LJII();
            int iLJI = c887603Sd.LJI();
            Set set = ArraysKt___ArraysKt.toSet(c887603Sd.LIZIZ());
            Set set2 = ArraysKt___ArraysKt.toSet(c887603Sd.LIZLLL());
            Set set3 = ArraysKt___ArraysKt.toSet(c887603Sd.LJ());
            int iLIZ = c887603Sd.LIZ();
            int iLJIIIIZZ = c887603Sd.LJIIIIZZ();
            return new C03TT(strLJII, iLJI, iLIZ, new Function4<C03TP, String, Aweme, Map<String, ? extends Object>, Boolean>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.config.RecUnreadSingleColumnSequenceConfig.provideSequenceConfig.1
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
                    return Boolean.valueOf(ItemFilterHelper.LIZ(sequenceItem, tab, aweme2, c887603Sd.LJFF(), null));
                }
            }, set, set2, set3, c887603Sd.LJIIIZ(), c887603Sd.LJFF(), iLJIIIIZZ, 1024);
        }
        return null;
    }
}
