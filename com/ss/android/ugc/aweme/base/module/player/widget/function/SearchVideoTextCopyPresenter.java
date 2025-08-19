package com.ss.android.ugc.aweme.base.module.player.widget.function;

import X.AbstractC865050Xps;
import X.AbstractC867200XtL;
import X.C0G0D;
import X.C21629519e6;
import X.C864720XpL;
import X.C865370XqO;
import X.C867210XtM;
import X.InterfaceC867220XtN;
import Y.AObjectS159S0100000_21;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.discover.absettings.SoDesignVideoPlayerExp;
import com.ss.android.ugc.aweme.discover.absettings.TextCopyFixAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.videoabstract.detailbutton.SearchAiRefineHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchVideoTextCopyPresenter extends AbstractC865050Xps {
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 123));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 122));
    public final AObjectS159S0100000_21 l = new AObjectS159S0100000_21(this, 118);

    /* renamed from: m, reason: collision with root package name */
    public final AObjectS159S0100000_21 f8653m = new AObjectS159S0100000_21(this, 119);
    public final AObjectS159S0100000_21 n = new AObjectS159S0100000_21(this, 117);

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
            ((AbstractC867200XtL) this.k.getValue()).LIZ(true);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void X() {
        super.X();
        C865370XqO c865370XqO = (C865370XqO) getQContext().vmOfManager(C865370XqO.class);
        if (c865370XqO != null) {
            c865370XqO.f.observe(getQContext().lifecycleOwner(), this.l);
            c865370XqO.d.observe(getQContext().lifecycleOwner(), this.f8653m);
            c865370XqO.i.observe(getQContext().lifecycleOwner(), this.n);
        }
    }

    public final void c0() {
        Aweme aweme;
        Aweme aweme2;
        ViewGroup viewGroup;
        RelativeLayout.LayoutParams layoutParams;
        RelativeLayout.LayoutParams layoutParams2;
        TransmitHandler transmitHandler = SearchAiRefineHelper.LIZ;
        SearchCardParams searchCardParams = this.h;
        InterfaceC867220XtN interfaceC867220XtN = null;
        if (searchCardParams != null) {
            aweme = searchCardParams.f8617m;
        } else {
            aweme = null;
        }
        if (SearchAiRefineHelper.LIZ(aweme)) {
            return;
        }
        View viewFindViewByIdFromParent = getQuery().findViewByIdFromParent(R.id.od7);
        View viewFindViewByIdFromParent2 = getQuery().findViewByIdFromParent(R.id.ruu);
        View viewFindViewByIdFromParent3 = getQuery().findViewByIdFromParent(R.id.a29);
        if (viewFindViewByIdFromParent == null || viewFindViewByIdFromParent.getVisibility() != 0) {
            if (viewFindViewByIdFromParent2 != null && viewFindViewByIdFromParent2.getVisibility() == 0) {
                viewFindViewByIdFromParent = viewFindViewByIdFromParent2;
            } else if (viewFindViewByIdFromParent3 != null && viewFindViewByIdFromParent3.getVisibility() == 0) {
                viewFindViewByIdFromParent = viewFindViewByIdFromParent3;
            } else {
                viewFindViewByIdFromParent = null;
            }
        }
        SearchCardParams searchCardParams2 = this.h;
        if (searchCardParams2 != null && (aweme2 = searchCardParams2.f8617m) != null && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.w6n)) != null) {
            float f = 0.0f;
            if (((Boolean) TextCopyFixAB.LIZ.getValue()).booleanValue()) {
                ViewGroup.LayoutParams layoutParams3 = viewGroup.getLayoutParams();
                if ((layoutParams3 instanceof RelativeLayout.LayoutParams) && (layoutParams2 = (RelativeLayout.LayoutParams) layoutParams3) != null) {
                    layoutParams2.bottomMargin = (int) UIUtils.dip2Px(getQContext().context(), 0.0f);
                }
            } else {
                ViewGroup.LayoutParams layoutParams4 = viewGroup.getLayoutParams();
                if ((layoutParams4 instanceof RelativeLayout.LayoutParams) && (layoutParams = (RelativeLayout.LayoutParams) layoutParams4) != null) {
                    Context context = getQContext().context();
                    if (C21629519e6.LJJJIL(aweme2) && C0G0D.LIZIZ(aweme2.images).size() > 1) {
                        f = 20.0f;
                    } else if (!SoDesignVideoPlayerExp.LIZ()) {
                        f = 8.0f;
                    }
                    layoutParams.bottomMargin = (int) UIUtils.dip2Px(context, f);
                }
            }
            SearchCardParams searchCardParams3 = this.h;
            if (searchCardParams3 != null && searchCardParams3.f8615J != null) {
                C864720XpL.LJIIZILJ(viewGroup);
            }
            AbstractC867200XtL abstractC867200XtL = (AbstractC867200XtL) this.k.getValue();
            View view = (View) this.j.getValue();
            SearchCardParams searchCardParams4 = this.h;
            if (searchCardParams4 != null) {
                interfaceC867220XtN = searchCardParams4.x;
            }
            abstractC867200XtL.LIZLLL(viewGroup, view, aweme2, "general_search", interfaceC867220XtN, viewFindViewByIdFromParent);
        }
    }
}
