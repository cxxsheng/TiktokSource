package com.ss.android.ugc.aweme.closefriends.moment3.feed.component;

import X.C1328480kZ9;
import X.C1683720to7;
import X.C1683730to8;
import X.C1683740to9;
import X.InterfaceC1659530tB6;
import X.InterfaceC1669210tQi;
import X.InterfaceC20106713f4;
import X.InterfaceC20107713fE;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentBaseFeedComponent;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class MomentFeedControlComponent extends MomentBaseFeedComponent {
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentBaseFeedComponent
    public final void LJL(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "MomentFeedControlComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        Fragment fragment = getFragment();
        if (fragment != null) {
            InterfaceC1669210tQi interfaceC1669210tQiLIZ = C1328480kZ9.LIZ(fragment);
            interfaceC1669210tQiLIZ.LIZLLL(InterfaceC20106713f4.class, (C1683730to8) this.o.getValue());
            interfaceC1669210tQiLIZ.LIZLLL(InterfaceC20107713fE.class, (C1683720to7) this.p.getValue());
        }
        this.a.feedMobContext().LJIILIIL((C1683740to9) this.q.getValue());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentFeedControlComponent(InterfaceC1659530tB6 context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.o = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(88));
        this.p = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(89));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 178));
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentBaseFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Fragment fragment = getFragment();
        if (fragment != null) {
            InterfaceC1669210tQi interfaceC1669210tQiLIZ = C1328480kZ9.LIZ(fragment);
            interfaceC1669210tQiLIZ.LIZIZ(InterfaceC20106713f4.class, (C1683730to8) this.o.getValue());
            interfaceC1669210tQiLIZ.LIZIZ(InterfaceC20107713fE.class, (C1683720to7) this.p.getValue());
        }
        this.a.feedMobContext().LJIILJJIL((C1683740to9) this.q.getValue());
    }
}
