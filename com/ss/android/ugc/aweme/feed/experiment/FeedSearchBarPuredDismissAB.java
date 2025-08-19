package com.ss.android.ugc.aweme.feed.experiment;

import X.C21578319Qc;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BottomBarInfo;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;

@ABKey("feed_search_bar_pure_dismiss")
/* loaded from: classes22.dex */
public final class FeedSearchBarPuredDismissAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(303));

    @JvmStatic
    public static final boolean LIZ(Aweme aweme, Boolean bool) {
        Integer numValueOf;
        boolean z;
        BottomBarInfo bottomBarInfoLIZIZ = C21578319Qc.LIZIZ(aweme);
        if (bottomBarInfoLIZIZ != null) {
            numValueOf = Integer.valueOf(bottomBarInfoLIZIZ.viewType);
        } else {
            numValueOf = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pure dismiss: 命中底 bar 纯净模式, 是否广告: ");
        if (aweme != null && aweme.isAd()) {
            z = true;
        } else {
            z = false;
        }
        sb.append(!z);
        sb.append(", 相关搜索类型 viewType: ");
        sb.append(numValueOf);
        StringBuilderCache.release(sb);
        if (!((Boolean) LIZ.getValue()).booleanValue()) {
            return false;
        }
        if ((numValueOf == null || 3 != numValueOf.intValue()) && !Intrinsics.areEqual(bool, Boolean.TRUE)) {
            return false;
        }
        return true;
    }
}
