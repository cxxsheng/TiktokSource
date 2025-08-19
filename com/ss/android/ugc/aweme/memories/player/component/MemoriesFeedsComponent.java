package com.ss.android.ugc.aweme.memories.player.component;

import X.C1386710m54;
import X.InterfaceC1659530tB6;
import android.os.Bundle;
import android.view.View;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.memories.player.model.MemoriesFeedParams;
import com.ss.android.ugc.aweme.memories.utils.MemoriesPlayerMob;
import com.ss.android.ugc.aweme.memories.utils.MemoriesTimer;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MemoriesFeedsComponent extends AbsFeedComponent {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "MemoriesFeedsComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final boolean qJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        MemoriesFeedParams memoriesFeedParams;
        super.onDestroyView();
        FeedParam feedParamP = this.a.getFeedParamP();
        LaunchConfig launchConfig = null;
        if (feedParamP instanceof MemoriesFeedParams) {
            memoriesFeedParams = (MemoriesFeedParams) feedParamP;
        } else {
            memoriesFeedParams = null;
        }
        C1386710m54 c1386710m54 = (C1386710m54) ((LinkedHashMap) MemoriesTimer.LIZIZ).get("MemoriesFeedsComponent");
        if (c1386710m54 != null) {
            long jLIZ = c1386710m54.LIZ();
            if (memoriesFeedParams != null) {
                launchConfig = memoriesFeedParams.getLaunchConfig();
            }
            MemoriesPlayerMob.LJIIJJI(jLIZ, launchConfig);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoriesFeedsComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final boolean rq(Aweme aweme) {
        QLiveData<Boolean> qLiveData;
        QLiveData<Integer> qLiveData2;
        QLiveData<Boolean> qLiveData3;
        QLiveData<Integer> qLiveData4;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        IFeedViewHolder currentViewHolderP = this.a.getCurrentViewHolderP();
        if (this.a.feedPlayerContext().LJIJJLI(aweme)) {
            if (currentViewHolderP != null) {
                FeedItemFragmentVM feedVM = currentViewHolderP.getFeedVM();
                if (feedVM != null && (qLiveData4 = feedVM.g6) != null) {
                    qLiveData4.setValue(0);
                }
                FeedItemFragmentVM feedVM2 = currentViewHolderP.getFeedVM();
                if (feedVM2 != null && (qLiveData3 = feedVM2.i6) != null) {
                    qLiveData3.setValue(Boolean.TRUE);
                }
            }
        } else if (currentViewHolderP != null) {
            FeedItemFragmentVM feedVM3 = currentViewHolderP.getFeedVM();
            if (feedVM3 != null && (qLiveData2 = feedVM3.g6) != null) {
                qLiveData2.setValue(1);
            }
            FeedItemFragmentVM feedVM4 = currentViewHolderP.getFeedVM();
            if (feedVM4 != null && (qLiveData = feedVM4.i6) != null) {
                qLiveData.setValue(Boolean.FALSE);
            }
        }
        this.a.feedPlayerContext().LJIILLIIL(aweme, false, true);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        Map<String, C1386710m54> map = MemoriesTimer.LIZIZ;
        C1386710m54 c1386710m54 = (C1386710m54) ((LinkedHashMap) map).get("MemoriesFeedsComponent");
        if (c1386710m54 == null) {
            c1386710m54 = new C1386710m54("MemoriesFeedsComponent", false);
        }
        map.put("MemoriesFeedsComponent", c1386710m54);
        c1386710m54.LIZJ();
    }
}
