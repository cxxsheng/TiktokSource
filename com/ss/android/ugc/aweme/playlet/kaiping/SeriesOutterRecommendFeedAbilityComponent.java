package com.ss.android.ugc.aweme.playlet.kaiping;

import X.C788130Up6;
import X.InterfaceC1659530tB6;
import X.InterfaceC1696770u9A;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SeriesOutterRecommendFeedAbilityComponent extends AbsFeedComponent implements InterfaceC1696770u9A {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "SeriesOutterRecommendFeedAbilityComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeriesOutterRecommendFeedAbilityComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        FragmentActivity fragmentActivityLJJLIIJ = LJJLIIJ();
        if (!fragmentActivityLJJLIIJ.isDestroyed()) {
            C788130Up6.LIZ.getClass();
            C788130Up6.LIZ(InterfaceC1696770u9A.class, this, fragmentActivityLJJLIIJ);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        super.onPageSelected(i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageSelected: ");
        sb.append(i);
        ALog.i("SeriesOutterRecommendFeedAbilityComponent", StringBuilderCache.release(sb));
    }
}
