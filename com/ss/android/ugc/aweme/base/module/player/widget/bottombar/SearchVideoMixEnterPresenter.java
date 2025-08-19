package com.ss.android.ugc.aweme.base.module.player.widget.bottombar;

import X.AbstractC864200XoV;
import X.C861490Xk8;
import X.C864720XpL;
import Y.AObjectS159S0100000_21;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.l;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS546S0200000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchVideoMixEnterPresenter extends AbstractC864200XoV {
    public TextView i;
    public ViewGroup j;
    public ImageView k;
    public TextView l;

    /* renamed from: m, reason: collision with root package name */
    public ImageView f8650m;
    public final AObjectS159S0100000_21 n = new AObjectS159S0100000_21(this, 111);

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void X() {
        QLiveData<Unit> qLiveData;
        super.X();
        C861490Xk8 c861490Xk8 = (C861490Xk8) getQContext().vmOfManager(C861490Xk8.class);
        if (c861490Xk8 != null && (qLiveData = c861490Xk8.e) != null) {
            qLiveData.observe(getQContext().lifecycleOwner(), this.n);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Y(SearchCardParams model) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(model, "model");
        this.i = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.rdj);
        this.j = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.req);
        this.k = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.p0o);
        this.l = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.rea);
        this.f8650m = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.rd0);
        Context context = getView().getContext();
        Aweme aweme = model.f8617m;
        View view = getView();
        TextView textView = this.i;
        String eventType = model.getEventType();
        if (eventType == null) {
            eventType = "";
        }
        l.LIZIZ(context, aweme, view, textView, eventType, true, new ALambdaS546S0200000_21(this, model, 13));
        View view2 = getView();
        if (view2 instanceof ViewGroup) {
            viewGroup = (ViewGroup) view2;
        } else {
            viewGroup = null;
        }
        c0(viewGroup, this.j, this.i, this.k, this.l, this.f8650m);
        C864720XpL c864720XpL = model.f8615J;
        if (c864720XpL != null) {
            c864720XpL.LJIJ(getView());
        }
    }
}
