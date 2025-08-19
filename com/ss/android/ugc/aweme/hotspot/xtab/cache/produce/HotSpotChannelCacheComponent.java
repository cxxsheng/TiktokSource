package com.ss.android.ugc.aweme.hotspot.xtab.cache.produce;

import X.C1680020ti9;
import X.C1690660tzJ;
import X.InterfaceC1659530tB6;
import Y.ACallableS389S0100000_1;
import Y.AObserverS253S0100000_23;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.play.QPlayVM;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class HotSpotChannelCacheComponent extends AbsFeedComponent {
    public boolean j;
    public final Set<String> k;
    public final AObserverS253S0100000_23 l;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "HotSpotChannelCacheComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        C1680020ti9 c1680020ti9;
        Fragment fragmentP = this.a.getFragmentP();
        if (fragmentP != null && (c1680020ti9 = ((QPlayVM) ViewModelProviders.of(fragmentP).get(QPlayVM.class)).c) != null) {
            c1680020ti9.removeObserver(this.l);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotSpotChannelCacheComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.k = new LinkedHashSet();
        this.l = new AObserverS253S0100000_23(this, 19);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handlePauseP(params);
        this.j = true;
        Task.callInBackground(new ACallableS389S0100000_1(this, 11));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        C1680020ti9 c1680020ti9;
        Fragment fragmentP = this.a.getFragmentP();
        if (fragmentP != null && (c1680020ti9 = ((QPlayVM) ViewModelProviders.of(fragmentP).get(QPlayVM.class)).c) != null) {
            c1680020ti9.observe(fragmentP, this.l);
        }
    }
}
