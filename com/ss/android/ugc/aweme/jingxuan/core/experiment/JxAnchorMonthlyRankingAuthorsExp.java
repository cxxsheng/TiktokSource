package com.ss.android.ugc.aweme.jingxuan.core.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("jx_anchor_monthly_ranking_authors_key")
/* loaded from: classes.dex */
public final class JxAnchorMonthlyRankingAuthorsExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((JxAnchorMonthlyRankingAuthorsExp$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.jingxuan.core.experiment.JxAnchorMonthlyRankingAuthorsExp$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            String stringValue = ABManager.getInstance().getStringValue(true, "jx_anchor_monthly_ranking_authors_key", 31744, "activity_type=monthly_ranking_authors");
            if (stringValue == null || stringValue.length() == 0) {
                return "activity_type=monthly_ranking_authors";
            }
            return stringValue;
        }
    });
}
