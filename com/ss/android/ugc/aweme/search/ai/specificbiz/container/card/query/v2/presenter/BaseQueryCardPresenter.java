package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.presenter;

import X.C1181130gjU;
import X.C1184770gpM;
import X.C1205740hNB;
import X.C1205910hNS;
import X.C1206120hNn;
import X.C1206130hNo;
import X.C1207240hPb;
import X.C882050YcC;
import X.InterfaceC1206070hNi;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.AiQueryCardState;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.SearchAiQueryData;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.viewmodule.QueryBindingStateViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class BaseQueryCardPresenter extends C882050YcC<C1207240hPb<SearchAiQueryData>> {
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 621));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 622));
    public final C1206120hNn e = new C1206120hNn(this);
    public final C1206130hNo f = new C1206130hNo(this);

    public void X(C1205740hNB event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    public void Y(QueryBindingStateViewModel.BindStat data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    public final SearchAiQueryData U() {
        InterfaceC1206070hNi interfaceC1206070hNiV = V();
        if (interfaceC1206070hNiV != null) {
            return interfaceC1206070hNiV.LIZ();
        }
        return null;
    }

    public final InterfaceC1206070hNi V() {
        QueryBindingStateViewModel queryBindingStateViewModelW = W();
        if (queryBindingStateViewModelW != null) {
            return queryBindingStateViewModelW.a;
        }
        return null;
    }

    public final QueryBindingStateViewModel W() {
        return (QueryBindingStateViewModel) this.d.getValue();
    }

    public final Context getContext() {
        return getQContext().context();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public void onUnBind() {
        C1184770gpM<QueryBindingStateViewModel.BindStat> c1184770gpM;
        C1184770gpM<C1205740hNB> c1184770gpM2;
        super.onUnBind();
        QueryBindingStateViewModel queryBindingStateViewModelW = W();
        if (queryBindingStateViewModelW != null && (c1184770gpM2 = queryBindingStateViewModelW.c) != null) {
            c1184770gpM2.removeObserver(this.e);
        }
        QueryBindingStateViewModel queryBindingStateViewModelW2 = W();
        if (queryBindingStateViewModelW2 != null && (c1184770gpM = queryBindingStateViewModelW2.e) != null) {
            c1184770gpM.removeObserver(this.f);
        }
    }

    @Override // X.C882050YcC
    public final void T(C1207240hPb<SearchAiQueryData> c1207240hPb) {
        InterfaceC1206070hNi interfaceC1206070hNi;
        C1184770gpM<QueryBindingStateViewModel.BindStat> c1184770gpM;
        C1184770gpM<C1205740hNB> c1184770gpM2;
        C1207240hPb<SearchAiQueryData> model = c1207240hPb;
        Intrinsics.checkNotNullParameter(model, "model");
        if (model.c != null) {
            Fragment fragment = model.b;
            if (fragment != null) {
                QueryBindingStateViewModel queryBindingStateViewModelW = W();
                if (queryBindingStateViewModelW != null && (c1184770gpM2 = queryBindingStateViewModelW.c) != null) {
                    c1184770gpM2.observe(fragment, this.e);
                }
                QueryBindingStateViewModel queryBindingStateViewModelW2 = W();
                if (queryBindingStateViewModelW2 != null && (c1184770gpM = queryBindingStateViewModelW2.e) != null) {
                    c1184770gpM.observe(fragment, this.f);
                }
            }
            QueryBindingStateViewModel queryBindingStateViewModelW3 = W();
            if (queryBindingStateViewModelW3 != null) {
                queryBindingStateViewModelW3.d.setValue(model.c);
            }
            C1181130gjU.LIZJ("SearchAiQueryCard", "preDealAppendQueryInfo: appendQueryInfo != null");
            Y(QueryBindingStateViewModel.BindStat.PRE_DEAL_QUERY);
            Y(QueryBindingStateViewModel.BindStat.BEFORE_BIND);
            Y(QueryBindingStateViewModel.BindStat.ON_BIND);
            QueryBindingStateViewModel queryBindingStateViewModelW4 = W();
            if (queryBindingStateViewModelW4 != null) {
                QueryBindingStateViewModel queryBindingStateViewModelW5 = W();
                boolean z = false;
                if (queryBindingStateViewModelW5 != null && (interfaceC1206070hNi = queryBindingStateViewModelW5.a) != null && interfaceC1206070hNi.LJIJJ(false)) {
                    z = true;
                }
                AiQueryCardState aiQueryCardStateLIZ = C1205910hNS.LIZ(z, model.c);
                Intrinsics.checkNotNullParameter(aiQueryCardStateLIZ, "<set-?>");
                queryBindingStateViewModelW4.b = aiQueryCardStateLIZ;
            }
            Y(QueryBindingStateViewModel.BindStat.REFRESH_STATE);
        }
    }
}
