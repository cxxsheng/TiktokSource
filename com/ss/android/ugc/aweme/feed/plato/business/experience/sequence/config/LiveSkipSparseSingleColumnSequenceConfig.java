package com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.config;

import X.C03TP;
import X.C03TT;
import X.C887403Sb;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.LiveSequenceSkipConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.LiveSkipSparseSequenceCollectConfig;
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
public final class LiveSkipSparseSingleColumnSequenceConfig implements ISingleColumnSequenceConfigProvider {
    public static LiveSkipSparseSingleColumnSequenceConfig LIZ() {
        return new LiveSkipSparseSingleColumnSequenceConfig();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.ISingleColumnSequenceConfigProvider
    public final C03TT provideSequenceConfig() {
        Lazy lazy = LiveSkipSparseSequenceCollectConfig.LIZIZ;
        if (((C887403Sb) lazy.getValue()).LIZJ() > 0 && ((C887403Sb) lazy.getValue()).LJI() > 0 && ((C887403Sb) lazy.getValue()).LJ().length != 0) {
            final C887403Sb c887403Sb = (C887403Sb) lazy.getValue();
            String strLJII = c887403Sb.LJII();
            int iLJI = c887403Sb.LJI();
            Set set = ArraysKt___ArraysKt.toSet(c887403Sb.LIZIZ());
            Set set2 = ArraysKt___ArraysKt.toSet(c887403Sb.LIZLLL());
            Set set3 = ArraysKt___ArraysKt.toSet(c887403Sb.LJ());
            return new C03TT(strLJII, iLJI, c887403Sb.LIZ(), new Function4<C03TP, String, Aweme, Map<String, ? extends Object>, Boolean>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.config.LiveSkipSparseSingleColumnSequenceConfig.provideSequenceConfig.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(4);
                }

                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Boolean invoke(C03TP c03tp, String str, Aweme aweme, Map<String, ? extends Object> map) {
                    Long l;
                    long jLongValue;
                    Long l2;
                    C03TP sequenceItem = c03tp;
                    String tab = str;
                    Aweme aweme2 = aweme;
                    Intrinsics.checkNotNullParameter(sequenceItem, "sequenceItem");
                    Intrinsics.checkNotNullParameter(tab, "tab");
                    Intrinsics.checkNotNullParameter(aweme2, "aweme");
                    Map<String, Function1<Aweme, Integer>> map2 = ItemFilterHelper.LIZ;
                    boolean z = false;
                    if (ItemFilterHelper.LIZ(sequenceItem, tab, aweme2, c887403Sb.LJFF(), null)) {
                        this.getClass();
                        Object obj = sequenceItem.LIZJ().get("live_window_stay_duration");
                        if (obj instanceof Long) {
                            l = (Long) obj;
                        } else {
                            l = null;
                        }
                        long jLongValue2 = 0;
                        if (l != null) {
                            jLongValue = l.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        Object obj2 = sequenceItem.LIZJ().get("live_duration");
                        if ((obj2 instanceof Long) && (l2 = (Long) obj2) != null) {
                            jLongValue2 = l2.longValue();
                        }
                        if (jLongValue + jLongValue2 < ((Number) LiveSequenceSkipConfig.LIZ.getValue()).intValue()) {
                            z = true;
                        }
                    }
                    return Boolean.valueOf(z);
                }
            }, set, set2, set3, null, null, c887403Sb.LJIIIIZZ(), 1408);
        }
        return null;
    }
}
