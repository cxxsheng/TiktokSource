package com.ss.android.ugc.aweme.longvideoplus.feed.component;

import X.C1065290die;
import X.C1328480kZ9;
import X.C1688970twa;
import X.C1689010twe;
import X.C1689020twf;
import X.C1690950tzm;
import X.InterfaceC1659530tB6;
import X.InterfaceC1669210tQi;
import X.InterfaceC1690480tz1;
import X.InterfaceC20106713f4;
import X.InterfaceC860803Hv;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class LongVideoComponent extends AbsFeedComponent {
    public final String j;
    public boolean k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f11126m;
    public Pair<String, Integer> n;
    public long o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f11127t;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "LongVideoComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        Fragment fragment = getFragment();
        if (fragment != null) {
            InterfaceC1669210tQi interfaceC1669210tQiLIZ = C1328480kZ9.LIZ(fragment);
            interfaceC1669210tQiLIZ.LIZLLL(InterfaceC20106713f4.class, (C1690950tzm) this.p.getValue());
            interfaceC1669210tQiLIZ.LIZLLL(InterfaceC1690480tz1.class, (C1689010twe) this.q.getValue());
            this.a.feedPlayerContext().removeObserverForever((C1688970twa) this.r.getValue());
            interfaceC1669210tQiLIZ.LIZLLL(InterfaceC860803Hv.class, (C1065290die) this.f11127t.getValue());
        }
        this.a.feedMobContext().LJIILIIL((C1689020twf) this.s.getValue());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LongVideoComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = "LongVideoComponent";
        this.l = "";
        this.f11126m = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(feedContext, 467));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 515));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 512));
        this.f11127t = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(548));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        Fragment fragment = getFragment();
        if (fragment != null) {
            InterfaceC1669210tQi interfaceC1669210tQiLIZ = C1328480kZ9.LIZ(fragment);
            interfaceC1669210tQiLIZ.LIZIZ(InterfaceC20106713f4.class, (C1690950tzm) this.p.getValue());
            interfaceC1669210tQiLIZ.LIZIZ(InterfaceC1690480tz1.class, (C1689010twe) this.q.getValue());
            this.a.feedPlayerContext().observerForever((C1688970twa) this.r.getValue());
            interfaceC1669210tQiLIZ.LIZIZ(InterfaceC860803Hv.class, (C1065290die) this.f11127t.getValue());
        }
        this.a.feedMobContext().LJIILJJIL((C1689020twf) this.s.getValue());
    }
}
