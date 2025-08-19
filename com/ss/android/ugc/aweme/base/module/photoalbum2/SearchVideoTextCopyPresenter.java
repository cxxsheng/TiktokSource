package com.ss.android.ugc.aweme.base.module.photoalbum2;

import X.AbstractC867200XtL;
import X.C865370XqO;
import X.C867210XtM;
import X.InterfaceC867220XtN;
import Y.AObjectS159S0100000_21;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchVideoTextCopyPresenter extends SearchBasePresenter {
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 62));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 61));
    public final AObjectS159S0100000_21 k = new AObjectS159S0100000_21(this, 44);
    public final AObjectS159S0100000_21 l = new AObjectS159S0100000_21(this, 45);

    /* renamed from: m, reason: collision with root package name */
    public final AObjectS159S0100000_21 f8632m = new AObjectS159S0100000_21(this, 43);

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Y(SearchCardParams model) {
        Intrinsics.checkNotNullParameter(model, "model");
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void a0() {
        Aweme aweme;
        SearchCardParams searchCardParams = this.h;
        if (searchCardParams != null) {
            aweme = searchCardParams.f8617m;
        } else {
            aweme = null;
        }
        if (C867210XtM.LIZIZ(aweme)) {
            ((AbstractC867200XtL) this.j.getValue()).LIZ(true);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void X() {
        super.X();
        C865370XqO c865370XqO = (C865370XqO) getQContext().vmOfManager(C865370XqO.class);
        if (c865370XqO != null) {
            c865370XqO.f.observe(getQContext().lifecycleOwner(), this.k);
            c865370XqO.d.observe(getQContext().lifecycleOwner(), this.l);
            c865370XqO.i.observe(getQContext().lifecycleOwner(), this.f8632m);
        }
    }

    public final void c0() {
        Aweme aweme;
        ViewGroup viewGroup;
        InterfaceC867220XtN interfaceC867220XtN;
        SearchCardParams searchCardParams = this.h;
        if (searchCardParams != null && (aweme = searchCardParams.f8617m) != null && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.w6n)) != null) {
            AbstractC867200XtL abstractC867200XtL = (AbstractC867200XtL) this.j.getValue();
            View view = (View) this.i.getValue();
            SearchCardParams searchCardParams2 = this.h;
            if (searchCardParams2 != null) {
                interfaceC867220XtN = searchCardParams2.x;
            } else {
                interfaceC867220XtN = null;
            }
            abstractC867200XtL.LIZLLL(viewGroup, view, aweme, "general_search", interfaceC867220XtN, null);
        }
    }
}
