package com.bytedance.ies.ugc.aweme.photos.feed.component;

import X.C1328480kZ9;
import X.C1659510tB4;
import X.C1659520tB5;
import X.C1664850tJg;
import X.InterfaceC1659530tB6;
import X.InterfaceC1669210tQi;
import X.InterfaceC20106713f4;
import X.InterfaceC20107713fE;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class CategoryComponent extends AbsFeedComponent {
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "CategoryComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        Fragment fragment = getFragment();
        if (fragment != null) {
            InterfaceC1669210tQi interfaceC1669210tQiLIZ = C1328480kZ9.LIZ(fragment);
            interfaceC1669210tQiLIZ.LIZLLL(InterfaceC20107713fE.class, (C1664850tJg) this.k.getValue());
            interfaceC1669210tQiLIZ.LIZLLL(InterfaceC20106713f4.class, (C1659520tB5) this.j.getValue());
        }
        this.a.feedMobContext().LJIILIIL((C1659510tB4) this.l.getValue());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CategoryComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 107));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 108));
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(50));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        Fragment fragment = getFragment();
        if (fragment != null) {
            InterfaceC1669210tQi interfaceC1669210tQiLIZ = C1328480kZ9.LIZ(fragment);
            interfaceC1669210tQiLIZ.LIZIZ(InterfaceC20107713fE.class, (C1664850tJg) this.k.getValue());
            interfaceC1669210tQiLIZ.LIZIZ(InterfaceC20106713f4.class, (C1659520tB5) this.j.getValue());
        }
        this.a.feedMobContext().LJIILJJIL((C1659510tB4) this.l.getValue());
    }
}
