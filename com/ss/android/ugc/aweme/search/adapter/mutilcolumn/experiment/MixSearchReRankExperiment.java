package com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment;

import X.AbstractC881270Yaw;
import X.C881280Yax;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

@ABKey("general_search_single_column_inner_rerank")
/* loaded from: classes15.dex */
public final class MixSearchReRankExperiment {
    public static AbstractC881270Yaw LIZ = C881280Yax.LIZ;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(458));

    @ABKey("disable_general_inner_stream_backup")
    public static final class BlockScroll {
        public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(455));
    }

    @ABKey("general_search_single_column_inner_rerank_n")
    public static final class RerankN {
        public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(456));
    }

    @ABKey("general_inner_search_source_adjustment")
    public static final class SearchSourceAdjustment {
        public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(457));
    }

    @JvmStatic
    public static final boolean LIZ() {
        if (((Number) LIZIZ.getValue()).intValue() == 1) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZIZ() {
        if (!LIZ() || ((Number) RerankN.LIZ.getValue()).intValue() != 1) {
            return false;
        }
        return true;
    }
}
