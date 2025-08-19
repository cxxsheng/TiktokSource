package com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.config;

import X.C03SZ;
import X.C03T1;
import X.C03T6;
import X.C03TP;
import X.C03TT;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.NameMobActionMask;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.SequenceMobProviderConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.SequenceSkipConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.SkipSparseSequenceCollectConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.utils.SequenceStatisticsCenter;
import com.ss.android.ugc.aweme.feed.plato.business.experience.statistics.utils.InteractiveFeatureHelper;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.migrate.FeedSparseConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.migrate.FeedSparseSequenceAB;
import com.ss.android.ugc.aweme.feed.service.ISingleColumnSequenceConfigProvider;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SkipSparseSingleColumnSequenceConfig implements ISingleColumnSequenceConfigProvider {
    public static SkipSparseSingleColumnSequenceConfig LIZ() {
        return new SkipSparseSingleColumnSequenceConfig();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.ISingleColumnSequenceConfigProvider
    public final C03TT provideSequenceConfig() {
        C03SZ c03sz = SkipSparseSequenceCollectConfig.LIZ;
        if (!((FeedSparseConfig) FeedSparseSequenceAB.LIZIZ.getValue()).getFinish()) {
            Lazy lazy = SkipSparseSequenceCollectConfig.LIZIZ;
            if (((C03SZ) lazy.getValue()).LIZJ() > 0 && ((C03SZ) lazy.getValue()).LJI() > 0 && ((C03SZ) lazy.getValue()).LJ().length != 0) {
                final C03SZ c03sz2 = (C03SZ) SkipSparseSequenceCollectConfig.LIZIZ.getValue();
                String strLJII = c03sz2.LJII();
                int iLJI = c03sz2.LJI();
                Set set = ArraysKt___ArraysKt.toSet(c03sz2.LIZIZ());
                Set set2 = ArraysKt___ArraysKt.toSet(c03sz2.LIZLLL());
                Set set3 = ArraysKt___ArraysKt.toSet(c03sz2.LJ());
                return new C03TT(strLJII, iLJI, c03sz2.LIZ(), new Function4<C03TP, String, Aweme, Map<String, ? extends Object>, Boolean>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.config.SkipSparseSingleColumnSequenceConfig.provideSequenceConfig.1
                    {
                        super(4);
                    }

                    @Override // kotlin.jvm.functions.Function4
                    public /* bridge */ /* synthetic */ Boolean invoke(C03TP c03tp, String str, Aweme aweme, Map<String, ? extends Object> map) {
                        int iIntValue;
                        int iLIZLLL;
                        C03T1 c03t1;
                        String[] strArr;
                        Set set4;
                        C03T6 c03t6;
                        C03T6 c03t62;
                        C03TP sequenceItem = c03tp;
                        String tab = str;
                        Aweme aweme2 = aweme;
                        Intrinsics.checkNotNullParameter(sequenceItem, "sequenceItem");
                        Intrinsics.checkNotNullParameter(tab, "tab");
                        Intrinsics.checkNotNullParameter(aweme2, "aweme");
                        InteractiveFeatureHelper interactiveFeatureHelper = InteractiveFeatureHelper.a;
                        long jLJI = InteractiveFeatureHelper.LJI(aweme2);
                        SequenceStatisticsCenter sequenceStatisticsCenter = SequenceStatisticsCenter.a;
                        Lazy lazy2 = SequenceStatisticsCenter.c;
                        C03T1 c03t12 = (C03T1) lazy2.getValue();
                        boolean z = false;
                        if (c03t12 != null && (c03t62 = c03t12.LIZIZ.get("action_for_item_filter")) != null) {
                            iIntValue = c03t62.LIZIZ(aweme2.getAid()).intValue();
                        } else {
                            iIntValue = 0;
                        }
                        SequenceMobProviderConfig.LIZ.getClass();
                        NameMobActionMask nameMobActionMask = (NameMobActionMask) ((Map) SequenceMobProviderConfig.LIZLLL.getValue()).get("favourite");
                        if (nameMobActionMask != null) {
                            iLIZLLL = nameMobActionMask.LIZLLL();
                        } else {
                            iLIZLLL = 0;
                        }
                        if ((iIntValue & iLIZLLL) <= 0 && (((c03t1 = (C03T1) lazy2.getValue()) == null || (c03t6 = c03t1.LIZIZ.get("user_act")) == null || c03t6.LIZIZ(aweme2.getAid()).intValue() == 0) && sequenceItem.LJI() < SequenceSkipConfig.LIZ() && ((jLJI > SequenceSkipConfig.LIZ() || jLJI <= 0) && (strArr = c03sz2.LJFF().get("tab")) != null && (set4 = ArraysKt___ArraysKt.toSet(strArr)) != null && set4.contains(tab)))) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    }
                }, set, set2, set3, null, null, c03sz2.LJIIIIZZ(), 1408);
            }
            return null;
        }
        return null;
    }
}
