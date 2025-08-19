package com.ss.android.ugc.aweme.feed.detail_page_panel.utils;

import X.C10K4;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.c2feed.helper.AbsVideoCoverShrinkUtil;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

/* loaded from: classes20.dex */
public final class DPPC2FeedVideoCoverShrinkUtil extends AbsVideoCoverShrinkUtil {
    public static final DPPC2FeedVideoCoverShrinkUtil LIZJ = new DPPC2FeedVideoCoverShrinkUtil();
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(316));

    @Override // com.ss.android.ugc.aweme.c2feed.helper.AbsVideoCoverShrinkUtil
    public final void LIZIZ() {
    }

    public static String LIZJ() {
        int[] iArrLIZ;
        if (((Number) DPPC2ShrinkCoverOpt.LIZ.getValue()).intValue() == 2) {
            iArrLIZ = (int[]) LIZLLL.getValue();
        } else {
            iArrLIZ = C10K4.LIZ(201);
        }
        if (iArrLIZ == null) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(iArrLIZ[0]);
        sb.append('_');
        sb.append(iArrLIZ[1]);
        return StringBuilderCache.release(sb);
    }
}
