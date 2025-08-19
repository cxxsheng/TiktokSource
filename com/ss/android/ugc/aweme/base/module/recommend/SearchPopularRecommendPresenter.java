package com.ss.android.ugc.aweme.base.module.recommend;

import X.C861140XjZ;
import X.C865370XqO;
import X.C870700Xyz;
import X.InterfaceC871420Y0j;
import Y.AObjectS159S0100000_21;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchPopularRecommendPresenter extends SearchBasePresenter {
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 128));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 129));
    public final AObjectS159S0100000_21 k = new AObjectS159S0100000_21(this, NitaOptAB.OPEN_ALL);
    public final AObjectS159S0100000_21 l = new AObjectS159S0100000_21(this, 128);

    /* renamed from: m, reason: collision with root package name */
    public final AObjectS159S0100000_21 f8657m = new AObjectS159S0100000_21(this, 129);
    public final AObjectS159S0100000_21 n = new AObjectS159S0100000_21(this, 130);
    public final AObjectS159S0100000_21 o = new AObjectS159S0100000_21(this, 132);
    public final AObjectS159S0100000_21 p = new AObjectS159S0100000_21(this, 131);

    public final InterfaceC871420Y0j c0() {
        return (InterfaceC871420Y0j) this.i.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void X() {
        super.X();
        C861140XjZ c861140XjZ = (C861140XjZ) this.j.getValue();
        if (c861140XjZ != null) {
            c861140XjZ.n.observe(getQContext().lifecycleOwner(), this.k);
        }
        C865370XqO c865370XqOU = U();
        if (c865370XqOU != null) {
            c865370XqOU.e.observe(getQContext().lifecycleOwner(), this.l);
            c865370XqOU.k.observe(getQContext().lifecycleOwner(), this.f8657m);
            c865370XqOU.o.observe(getQContext().lifecycleOwner(), this.n);
            c865370XqOU.d.observe(getQContext().lifecycleOwner(), this.o);
            c865370XqOU.f.observe(getQContext().lifecycleOwner(), this.p);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Y(SearchCardParams model) {
        InterfaceC871420Y0j interfaceC871420Y0jC0;
        Intrinsics.checkNotNullParameter(model, "model");
        Aweme aweme = model.f8617m;
        if (aweme != null && C870700Xyz.LJIILLIIL(aweme) && (interfaceC871420Y0jC0 = c0()) != null) {
            interfaceC871420Y0jC0.hide();
        }
    }
}
