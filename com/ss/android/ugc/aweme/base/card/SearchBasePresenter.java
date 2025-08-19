package com.ss.android.ugc.aweme.base.card;

import X.C0YYD;
import X.C1219990hkA;
import X.C861150Xja;
import X.C862390Xla;
import X.C865370XqO;
import X.InterfaceC862420Xld;
import Y.AObjectS159S0100000_21;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.CardLifeCycle;
import com.ss.android.ugc.aweme.base.experiment.SearchQuickFixPlay;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIMust;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceHelper;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public abstract class SearchBasePresenter extends QPresenter implements QIMust, InterfaceC862420Xld {
    public final String a = getClass().getSimpleName();
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 5));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 7));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 8));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 6));
    public final AObjectS159S0100000_21 f = new AObjectS159S0100000_21(this, 1);
    public final AObjectS159S0100000_21 g = new AObjectS159S0100000_21(this, 2);
    public SearchCardParams h;

    public void LLLFZ(View view, SearchCardParams searchCardParams) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public abstract void Y(SearchCardParams searchCardParams);

    public void Z() {
    }

    public void a0() {
    }

    public void b0(Aweme data, Map dirtyFields) {
        Intrinsics.checkNotNullParameter(dirtyFields, "dirtyFields");
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustUnbind() {
    }

    public final C865370XqO U() {
        return (C865370XqO) this.c.getValue();
    }

    public final C862390Xla V() {
        return (C862390Xla) this.d.getValue();
    }

    public final Aweme getAweme() {
        SearchCardParams searchCardParams = this.h;
        if (searchCardParams != null) {
            return searchCardParams.f8617m;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public void onUnBind() {
        QLiveData<Pair<Map<Object, Set<String>>, Aweme>> qLiveData;
        QArchLiveData<CardLifeCycle.CARD_LIFE_STATE> qArchLiveData;
        super.onUnBind();
        if (SearchQuickFixPlay.LIZIZ) {
            CardLifeCycle cardLifeCycle = (CardLifeCycle) this.b.getValue();
            if (cardLifeCycle != null && (qArchLiveData = cardLifeCycle.a) != null) {
                qArchLiveData.removeObserver(this.f);
            }
            C861150Xja c861150Xja = (C861150Xja) this.e.getValue();
            if (c861150Xja != null && (qLiveData = c861150Xja.a) != null) {
                qLiveData.removeObserver(this.g);
            }
        }
    }

    public void X() {
        QArchLiveData<CardLifeCycle.CARD_LIFE_STATE> qArchLiveData;
        QLiveData<Pair<Map<Object, Set<String>>, Aweme>> qLiveData;
        QArchLiveData<CardLifeCycle.CARD_LIFE_STATE> qArchLiveData2;
        if (C1219990hkA.LIZ) {
            CardLifeCycle cardLifeCycle = (CardLifeCycle) this.b.getValue();
            if (cardLifeCycle != null && (qArchLiveData2 = cardLifeCycle.a) != null) {
                qArchLiveData2.observe(getQContext().lifecycleOwner(), this.f, true);
            }
        } else {
            CardLifeCycle cardLifeCycle2 = (CardLifeCycle) this.b.getValue();
            if (cardLifeCycle2 != null && (qArchLiveData = cardLifeCycle2.a) != null) {
                qArchLiveData.observe(getQContext().lifecycleOwner(), this.f);
            }
        }
        C861150Xja c861150Xja = (C861150Xja) this.e.getValue();
        if (c861150Xja != null && (qLiveData = c861150Xja.a) != null) {
            qLiveData.observe(getQContext().lifecycleOwner(), this.g);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public void onBind(QModel qModel) {
        if (!(qModel instanceof SearchCardParams)) {
            return;
        }
        SearchCardParams searchCardParams = (SearchCardParams) qModel;
        this.h = searchCardParams;
        Y(searchCardParams);
        X();
    }

    public final String T(Aweme aweme) {
        String strLIZ = C0YYD.LIZ(aweme);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(hashCode());
        sb.append(' ');
        sb.append(strLIZ);
        return StringBuilderCache.release(sb);
    }

    public void mustBind(QModel qModel, QUIManager qUIManager) {
        this.h = (SearchCardParams) qModel;
    }

    public static View W(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewLIZIZ = SearchPerformanceHelper.LIZIZ(context, i);
        if (viewLIZIZ == null) {
            View viewInflate = LayoutInflater.from(context).inflate(i, (ViewGroup) null);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return viewInflate;
        }
        return viewLIZIZ;
    }
}
