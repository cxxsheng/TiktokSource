package com.tt.miniapp.trust.order;

import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import kotlin.jvm.internal.ALambdaS187S1100000_11;
import kotlin.jvm.internal.ALambdaS33S1101000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class OrderCommentEventHelper {
    public static final OrderCommentEventHelper INSTANCE = new OrderCommentEventHelper();

    public final void mpReviewPromptShow(BdpAppContext bdpAppContext, String str) {
        BdpPool.execute(BdpTask.TaskType.CPU, new ALambdaS187S1100000_11(bdpAppContext, str, 39));
    }

    public final void mpReviewPromptClick(BdpAppContext bdpAppContext, String str, int i) {
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
        BdpPool.execute(BdpTask.TaskType.CPU, new ALambdaS33S1101000_11(bdpAppContext, str, i, 5));
    }

    public final void mpReviewPromptClose(BdpAppContext bdpAppContext, String str, int i) {
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
        BdpPool.execute(BdpTask.TaskType.CPU, new ALambdaS33S1101000_11(bdpAppContext, str, i, 6));
    }
}
