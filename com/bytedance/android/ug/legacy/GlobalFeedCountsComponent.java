package com.bytedance.android.ug.legacy;

import X.C1104770ekK;
import X.C1108600eqV;
import X.C1108620eqX;
import X.C1108630eqY;
import X.C1108720eqh;
import X.InterfaceC1659530tB6;
import com.bytedance.android.ug.legacy.undertake_frame.UGUndertakeBizServerDataFetcher;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class GlobalFeedCountsComponent extends FeedCountsComponent {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "GlobalFeedCountsComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GlobalFeedCountsComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.bytedance.android.ug.legacy.FeedCountsComponent, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        C1108720eqh c1108720eqhLIZIZ;
        super.onPageSelected(i);
        boolean z = C1108620eqX.LIZIZ.get();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFeedPageChanged() called with: position = ");
        sb.append(i);
        sb.append(", launched = ");
        sb.append(z);
        CrashlyticsWrapper.log(4, "UGUndertakeFrame", StringBuilderCache.release(sb));
        if (z && C1108630eqY.LIZ.get()) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) UGUndertakeBizServerDataFetcher.LIZ();
            if (!concurrentHashMap.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                int i2 = i - C1108630eqY.LIZIZ;
                for (C1104770ekK c1104770ekK : concurrentHashMap.values()) {
                    C1108600eqV c1108600eqVLIZLLL = c1104770ekK.LIZLLL();
                    if (c1108600eqVLIZLLL != null && (c1108720eqhLIZIZ = c1108600eqVLIZLLL.LIZIZ()) != null && c1108720eqhLIZIZ.LIZ() == i2 && C1108630eqY.LIZ(c1104770ekK)) {
                        arrayList.add(c1104770ekK);
                    }
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onPageChanged() called with: position = ");
                sb2.append(i);
                sb2.append(", canTrigBizRequest=");
                sb2.append(arrayList);
                CrashlyticsWrapper.log(4, "UgUndertakeTrigListener", StringBuilderCache.release(sb2));
                C1108630eqY.LIZIZ(arrayList);
            }
        }
    }
}
