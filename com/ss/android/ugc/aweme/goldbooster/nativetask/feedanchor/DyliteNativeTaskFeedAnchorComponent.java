package com.ss.android.ugc.aweme.goldbooster.nativetask.feedanchor;

import X.C034P;
import X.InterfaceC1659530tB6;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class DyliteNativeTaskFeedAnchorComponent extends AbsFeedComponent {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "DyliteNativeTaskFeedAnchorComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DyliteNativeTaskFeedAnchorComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJJJLZIJ(List<? extends Aweme> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        List<Aweme> list2 = C034P.LIZ;
        ((ArrayList) list2).clear();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleRefreshResult: itemCount ");
        sb.append(list.size());
        sb.append(' ');
        sb.append(ThreadMethodProxy.currentThread());
        ALog.i("AnchorFetchManager", StringBuilderCache.release(sb));
        ((ArrayList) list2).addAll(list);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJJLIIIJJI(List<? extends Aweme> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        List<Aweme> list2 = C034P.LIZ;
        ((ArrayList) list2).clear();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleLoadMore: itemCount ");
        sb.append(list.size());
        sb.append(' ');
        sb.append(ThreadMethodProxy.currentThread());
        ALog.i("AnchorFetchManager", StringBuilderCache.release(sb));
        ((ArrayList) list2).addAll(list);
    }
}
