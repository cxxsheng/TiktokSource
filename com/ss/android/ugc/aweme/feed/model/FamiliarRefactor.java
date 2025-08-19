package com.ss.android.ugc.aweme.feed.model;

import X.InterfaceC1020310cY6;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class FamiliarRefactor {
    public static final FamiliarRefactor INSTANCE = new FamiliarRefactor();

    public static void LIZ(FamiliarRefactor familiarRefactor, InterfaceC1020310cY6 node, String str) {
        familiarRefactor.getClass();
        Intrinsics.checkNotNullParameter(node, "node");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(node.getClass().getSimpleName());
        sb.append(" - ");
        sb.append(str);
        sb.append(" Thread = ");
        sb.append(ThreadMethodProxy.currentThread());
        CrashlyticsWrapper.log(4, "FamiliarFeedModelV2", StringBuilderCache.release(sb));
    }
}
