package com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter;

import X.C862600Xlv;
import X.C866170Xrg;
import Y.AObjectS159S0100000_21;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.card.CardLifeCycle;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.model.SearchCardStaggerModel;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIMust;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class SearchCardBasePresenter extends QPresenter implements QIMust {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 467));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 468));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 465));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 466));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 464));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 463));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 469));
    public final AObjectS159S0100000_21 h = new AObjectS159S0100000_21(this, 203);
    public SearchCardStaggerModel i;
    public boolean j;
    public boolean k;

    public void Y(SearchCardStaggerModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
    }

    public void Z() {
    }

    public void a0() {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustUnbind() {
    }

    public final C862600Xlv T() {
        return (C862600Xlv) this.c.getValue();
    }

    public final C866170Xrg U() {
        return (C866170Xrg) this.a.getValue();
    }

    public final SearchMixFeed V() {
        Object obj;
        SearchCardStaggerModel searchCardStaggerModel = this.i;
        if (searchCardStaggerModel != null) {
            obj = searchCardStaggerModel.y1;
        } else {
            obj = null;
        }
        if (!(obj instanceof SearchMixFeed)) {
            return null;
        }
        return (SearchMixFeed) obj;
    }

    public final boolean W() {
        Integer numValueOf;
        SearchMixFeed searchMixFeedV = V();
        if (searchMixFeedV != null && (numValueOf = Integer.valueOf(searchMixFeedV.getDoubleColumnLayoutType())) != null && numValueOf.intValue() == 3) {
            return true;
        }
        return false;
    }

    public final void b0() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.c5f);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams().height = -2;
        }
    }

    public void X(LifecycleOwner lifecycleOwner) {
        QArchLiveData<CardLifeCycle.CARD_LIFE_STATE> qArchLiveData;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        CardLifeCycle cardLifeCycle = (CardLifeCycle) this.f.getValue();
        if (cardLifeCycle != null && (qArchLiveData = cardLifeCycle.a) != null) {
            qArchLiveData.observe(getQContext().lifecycleOwner(), this.h);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        if (qModel instanceof SearchCardStaggerModel) {
            SearchCardStaggerModel searchCardStaggerModel = (SearchCardStaggerModel) qModel;
            if (searchCardStaggerModel.W.isAdded()) {
                this.i = searchCardStaggerModel;
                Y(searchCardStaggerModel);
                if (!this.j) {
                    this.j = true;
                    X(getQContext().lifecycleOwner());
                }
                this.k = true;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustBind(QModel qModel, QUIManager qUIManager) {
        if (qModel instanceof SearchCardStaggerModel) {
            this.i = (SearchCardStaggerModel) qModel;
        }
    }
}
