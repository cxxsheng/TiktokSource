package com.ss.android.ugc.aweme.flashmob;

import X.C03EU;
import X.C1328480kZ9;
import X.C846703Ck;
import X.C860403Hr;
import X.InterfaceC1659530tB6;
import X.InterfaceC20106713f4;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FlashMobFeedPlayComponent extends AbsFeedComponent {
    public boolean j;
    public final Lazy k;
    public final Lazy l;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FlashMobFeedPlayComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        Fragment fragment = getFragment();
        if (fragment != null) {
            C1328480kZ9.LIZ(fragment).LIZLLL(InterfaceC20106713f4.class, (C860403Hr) this.l.getValue());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlashMobFeedPlayComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 258));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 259));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        C846703Ck c846703Ck;
        Fragment fragment = getFragment();
        if (fragment != null && (c846703Ck = (C846703Ck) this.k.getValue()) != null) {
            c846703Ck.b.observe(fragment, new C03EU(new ALambdaS885S0100000_1(this, 177)));
        }
        Fragment fragment2 = getFragment();
        if (fragment2 != null) {
            C1328480kZ9.LIZ(fragment2).LIZIZ(InterfaceC20106713f4.class, (C860403Hr) this.l.getValue());
        }
    }
}
