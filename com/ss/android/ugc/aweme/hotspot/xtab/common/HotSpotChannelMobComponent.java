package com.ss.android.ugc.aweme.hotspot.xtab.common;

import X.C1009230cGE;
import X.C1009390cGU;
import X.C1022950ccM;
import X.C1022960ccN;
import X.C1690660tzJ;
import X.InterfaceC1659530tB6;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class HotSpotChannelMobComponent extends AbsFeedComponent {
    public C1009230cGE j;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "HotSpotChannelMobComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotSpotChannelMobComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        Aweme aweme;
        Intrinsics.checkNotNullParameter(params, "params");
        super.handlePauseP(params);
        IFeedViewHolder currentViewHolderP = this.a.getCurrentViewHolderP();
        if (currentViewHolderP != null) {
            aweme = currentViewHolderP.getAweme();
        } else {
            aweme = null;
        }
        C1022960ccN.LIZ = null;
        C1022950ccM.LIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        Aweme aweme;
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        IFeedViewHolder currentViewHolderP = this.a.getCurrentViewHolderP();
        if (currentViewHolderP != null) {
            aweme = currentViewHolderP.getAweme();
        } else {
            aweme = null;
        }
        if (C1022960ccN.LIZIZ) {
            C1022960ccN.LIZ(aweme);
            if (!Intrinsics.areEqual(aweme, C1022950ccM.LIZ)) {
                C1022950ccM.LIZ = aweme;
                C1022950ccM.LIZIZ = System.currentTimeMillis();
            }
        }
        C1009230cGE c1009230cGE = this.j;
        if (c1009230cGE != null && c1009230cGE.b && !c1009230cGE.a) {
            C1009390cGU.LIZIZ(aweme);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        Aweme aweme;
        super.onPageSelected(i);
        IFeedViewHolder currentViewHolderP = this.a.getCurrentViewHolderP();
        if (currentViewHolderP != null) {
            aweme = currentViewHolderP.getAweme();
        } else {
            aweme = null;
        }
        C1009230cGE c1009230cGE = this.j;
        if (c1009230cGE != null && c1009230cGE.b && !c1009230cGE.a) {
            C1009390cGU.LIZIZ(aweme);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        Fragment fragmentP = this.a.getFragmentP();
        if (fragmentP != null) {
            this.j = (C1009230cGE) ViewModelProviders.of(fragmentP).get(C1009230cGE.class);
        }
    }
}
