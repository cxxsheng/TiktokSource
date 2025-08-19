package com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.config;

import X.C03TP;
import X.C03TT;
import X.C887303Sa;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.NearbyFeedSequenceUploadConfig;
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
public final class NearbySingleColumnSequenceConfig implements ISingleColumnSequenceConfigProvider {
    public static NearbySingleColumnSequenceConfig LIZ() {
        return new NearbySingleColumnSequenceConfig();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.ISingleColumnSequenceConfigProvider
    public final C03TT provideSequenceConfig() {
        Lazy lazy = NearbyFeedSequenceUploadConfig.LIZIZ;
        if (((C887303Sa) lazy.getValue()).LIZJ() > 0 && ((C887303Sa) lazy.getValue()).LJI() > 0 && ((C887303Sa) lazy.getValue()).LJ().length != 0) {
            final C887303Sa c887303Sa = (C887303Sa) lazy.getValue();
            String strLJII = c887303Sa.LJII();
            int iLJI = c887303Sa.LJI();
            Set set = ArraysKt___ArraysKt.toSet(c887303Sa.LIZIZ());
            Set set2 = ArraysKt___ArraysKt.toSet(c887303Sa.LIZLLL());
            Set set3 = ArraysKt___ArraysKt.toSet(c887303Sa.LJ());
            return new C03TT(strLJII, iLJI, c887303Sa.LIZ(), new Function4<C03TP, String, Aweme, Map<String, ? extends Object>, Boolean>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.config.NearbySingleColumnSequenceConfig.provideSequenceConfig.1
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
                    return Boolean.valueOf(ItemFilterHelper.LIZ(sequenceItem, tab, aweme2, c887303Sa.LJFF(), null));
                }
            }, set, set2, set3, null, null, c887303Sa.LJIIIIZZ(), 1408);
        }
        return null;
    }
}
