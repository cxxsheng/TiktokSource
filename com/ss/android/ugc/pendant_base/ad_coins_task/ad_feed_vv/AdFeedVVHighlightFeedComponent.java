package com.ss.android.ugc.pendant_base.ad_coins_task.ad_feed_vv;

import X.C1134430fWA;
import X.C1690660tzJ;
import X.InterfaceC1132170fSW;
import X.InterfaceC1659530tB6;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.pendant.ability.GoldPendantService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class AdFeedVVHighlightFeedComponent extends AbsFeedComponent {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "AdFeedVVHighlightFeedComponent";
    }

    public final void LJJZ() {
        Aweme aweme;
        String aid;
        IFeedViewHolder currentViewHolderP = this.a.getCurrentViewHolderP();
        String title = null;
        if (currentViewHolderP != null) {
            aweme = currentViewHolderP.getAweme();
        } else {
            aweme = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme.aid=");
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", title=");
        if (aweme != null) {
            title = aweme.getTitle();
        }
        sb.append(title);
        StringBuilderCache.release(sb);
        if (aweme != null && aweme.isAd()) {
            C1134430fWA.LIZ.getClass();
            if (!C1134430fWA.LJIILLIIL.get()) {
                InterfaceC1132170fSW interfaceC1132170fSW = (InterfaceC1132170fSW) GoldPendantService.INSTANCE.query(InterfaceC1132170fSW.class);
                if (interfaceC1132170fSW != null) {
                    interfaceC1132170fSW.LLJJLIIIJLLLLLLLZ();
                    return;
                }
                return;
            }
        }
        InterfaceC1132170fSW interfaceC1132170fSW2 = (InterfaceC1132170fSW) GoldPendantService.INSTANCE.query(InterfaceC1132170fSW.class);
        if (interfaceC1132170fSW2 == null) {
            return;
        }
        interfaceC1132170fSW2.LLD();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        LJJZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdFeedVVHighlightFeedComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LJJZ();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        InterfaceC1132170fSW interfaceC1132170fSW = (InterfaceC1132170fSW) GoldPendantService.INSTANCE.query(InterfaceC1132170fSW.class);
        if (interfaceC1132170fSW != null) {
            interfaceC1132170fSW.LLD();
        }
    }
}
