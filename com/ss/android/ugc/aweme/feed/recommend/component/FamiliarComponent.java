package com.ss.android.ugc.aweme.feed.recommend.component;

import X.C1056350dUE;
import X.C1328480kZ9;
import X.C1683760toB;
import X.C1683770toC;
import X.C1683780toD;
import X.InterfaceC1659530tB6;
import X.InterfaceC1669210tQi;
import X.InterfaceC1683790toE;
import X.InterfaceC20106713f4;
import X.InterfaceC20107713fE;
import X.InterfaceC860803Hv;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FamiliarComponent extends AbsFeedComponent {
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10068m;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FamiliarComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        Fragment fragment = getFragment();
        if (fragment != null) {
            C1328480kZ9.LIZ(fragment).LIZ(InterfaceC1683790toE.class);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        Fragment fragment = getFragment();
        if (fragment != null) {
            InterfaceC1669210tQi interfaceC1669210tQiLIZ = C1328480kZ9.LIZ(fragment);
            interfaceC1669210tQiLIZ.LIZLLL(InterfaceC20106713f4.class, (C1683770toC) this.k.getValue());
            interfaceC1669210tQiLIZ.LIZLLL(InterfaceC20107713fE.class, (C1683760toB) this.l.getValue());
            interfaceC1669210tQiLIZ.LIZLLL(InterfaceC860803Hv.class, (C1056350dUE) this.f10068m.getValue());
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        Fragment fragment = getFragment();
        if (fragment != null) {
            C1328480kZ9.LIZ(fragment).LJ(InterfaceC1683790toE.class, (C1683780toD) this.j.getValue());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FamiliarComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 434));
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(396));
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(397));
        this.f10068m = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 543));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        Fragment fragment = getFragment();
        if (fragment != null) {
            InterfaceC1669210tQi interfaceC1669210tQiLIZ = C1328480kZ9.LIZ(fragment);
            interfaceC1669210tQiLIZ.LIZIZ(InterfaceC20106713f4.class, (C1683770toC) this.k.getValue());
            interfaceC1669210tQiLIZ.LIZIZ(InterfaceC20107713fE.class, (C1683760toB) this.l.getValue());
            interfaceC1669210tQiLIZ.LIZIZ(InterfaceC860803Hv.class, (C1056350dUE) this.f10068m.getValue());
        }
    }
}
