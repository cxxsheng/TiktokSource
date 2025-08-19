package com.ss.android.ugc.aweme.projectscreen_impl.component;

import X.C1328480kZ9;
import X.C1659790tBW;
import X.C1659800tBX;
import X.InterfaceC1659530tB6;
import X.InterfaceC20106713f4;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class CastServiceComponent extends AbsFeedComponent {
    public final Lazy j;
    public final Lazy k;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "CastServiceComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        Fragment fragment = getFragment();
        if (fragment != null) {
            C1328480kZ9.LIZ(fragment).LIZLLL(InterfaceC20106713f4.class, (C1659790tBW) this.j.getValue());
        }
        this.a.feedMobContext().LJIILIIL((C1659800tBX) this.k.getValue());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CastServiceComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(feedContext, 983));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 982));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        Fragment fragment = getFragment();
        if (fragment != null) {
            C1328480kZ9.LIZ(fragment).LIZIZ(InterfaceC20106713f4.class, (C1659790tBW) this.j.getValue());
        }
        this.a.feedMobContext().LJIILJJIL((C1659800tBX) this.k.getValue());
    }
}
