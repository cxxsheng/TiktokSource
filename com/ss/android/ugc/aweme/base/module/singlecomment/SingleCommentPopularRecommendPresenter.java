package com.ss.android.ugc.aweme.base.module.singlecomment;

import X.C861140XjZ;
import X.C870700Xyz;
import X.InterfaceC871420Y0j;
import Y.AObjectS159S0100000_21;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SingleCommentPopularRecommendPresenter extends SearchBasePresenter {
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 130));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 131));
    public final AObjectS159S0100000_21 k = new AObjectS159S0100000_21(this, 133);

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void X() {
        super.X();
        C861140XjZ c861140XjZ = (C861140XjZ) this.j.getValue();
        if (c861140XjZ != null) {
            c861140XjZ.n.observe(getQContext().lifecycleOwner(), this.k);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Y(SearchCardParams model) {
        InterfaceC871420Y0j interfaceC871420Y0j;
        Intrinsics.checkNotNullParameter(model, "model");
        Aweme aweme = model.f8617m;
        if (aweme != null && C870700Xyz.LJIILLIIL(aweme) && (interfaceC871420Y0j = (InterfaceC871420Y0j) this.i.getValue()) != null) {
            interfaceC871420Y0j.hide();
        }
    }
}
