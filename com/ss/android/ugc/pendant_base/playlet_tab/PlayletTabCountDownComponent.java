package com.ss.android.ugc.pendant_base.playlet_tab;

import X.AbstractC21647719h2;
import X.C03EM;
import X.C1129840fOl;
import X.C1133560fUl;
import X.C1136350fZG;
import X.C1397390mMI;
import X.C565630M0g;
import X.InterfaceC1659530tB6;
import Y.AObserverS255S0100000_25;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes19.dex */
public final class PlayletTabCountDownComponent extends AbsFeedComponent {
    public String j;
    public final Lazy k;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "PlayletTabCountDownComponent";
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onPlayletTabPendantCountEvent(C1136350fZG c1136350fZG) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        EventBusWrapper.unregister(this);
    }

    public final boolean LJJZ() {
        return SetsKt__SetsKt.setOf((Object[]) new String[]{"homepage_playlet_stream", "playlet_center_page_stream", "playlet"}).contains(this.a.getFeedParamP().getEventType());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayletTabCountDownComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 463));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        if (!EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.register(this);
        }
        C1129840fOl.LIZJ("PlayletTabCountDownComponent", "onViewCreated is called.");
        this.a.feedPlayerContext().observer(LJJLIIJ(), (C1397390mMI) this.k.getValue());
        if (LJJLIIJ() instanceof IMainActivity) {
            C565630M0g c565630M0g = AbstractC21647719h2.w;
            FragmentActivity fragmentActivityLJJLIIJ = LJJLIIJ();
            c565630M0g.getClass();
            C565630M0g.LIZ(fragmentActivityLJJLIIJ).Cl1(LJJLIIJ(), new AObserverS255S0100000_25(this, 12));
        }
        C1133560fUl.LIZIZ.observeForever(new C03EM(AFLambdaS383S0000000_25.get$arr$(641)));
        C1133560fUl.LIZ.observeForever(new C03EM(AFLambdaS383S0000000_25.get$arr$(642)));
    }
}
