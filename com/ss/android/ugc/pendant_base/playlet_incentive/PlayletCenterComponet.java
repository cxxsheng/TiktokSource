package com.ss.android.ugc.pendant_base.playlet_incentive;

import X.C1134430fWA;
import X.C1690660tzJ;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class PlayletCenterComponet extends AbsFeedComponent {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "PlayletCenterComponet";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayletCenterComponet(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C1134430fWA.LIZ.getClass();
        C1134430fWA.LJIJJ.set(false);
    }
}
