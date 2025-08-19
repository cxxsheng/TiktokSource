package com.ss.android.ugc.aweme.base.card;

import X.C09CR;
import X.C1219990hkA;
import X.C2295391EmE;
import X.C389501Wo;
import X.C861150Xja;
import X.InterfaceC862060Xl3;
import X.InterfaceC862420Xld;
import Y.AObjectS159S0100000_21;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.alibaba.android.vlayout.graduallyrender.LinearGraduallyRenderLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.CardLifeCycle;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceHelper;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public abstract class SearchBaseUIModule extends QUIModule implements InterfaceC862060Xl3 {
    public final View a;
    public final SearchCardParams b;
    public final C2295391EmE c;
    public Context d;
    public final Set<InterfaceC862420Xld> e;
    public final AObjectS159S0100000_21 f;
    public final AObjectS159S0100000_21 g;
    public final Lazy h;

    /* JADX WARN: Multi-variable type inference failed */
    public SearchBaseUIModule() {
        this(null, 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 15);
    }

    public void LJIJ() {
    }

    public void LJIJJLI() {
    }

    public void LJIL(Aweme data, Map dirtyFields) {
        Intrinsics.checkNotNullParameter(dirtyFields, "dirtyFields");
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.InterfaceC862060Xl3
    public C2295391EmE getHelper() {
        return this.c;
    }

    public final void LJJ(SearchBasePresenter listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (C389501Wo.LIZ) {
            this.e.add(listener);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void init(Context context) {
        QArchLiveData<CardLifeCycle.CARD_LIFE_STATE> qArchLiveData;
        QLiveData<Pair<Map<Object, Set<String>>, Aweme>> qLiveData;
        QArchLiveData<CardLifeCycle.CARD_LIFE_STATE> qArchLiveData2;
        Intrinsics.checkNotNullParameter(context, "context");
        super.init(context);
        this.d = context;
        Fragment fragment = getUiManager().getFragment();
        if (fragment != null) {
            if (C1219990hkA.LIZ) {
                CardLifeCycle cardLifeCycle = (CardLifeCycle) C09CR.LIZ(getUiManager(), CardLifeCycle.class);
                if (cardLifeCycle != null && (qArchLiveData2 = cardLifeCycle.a) != null) {
                    qArchLiveData2.observe(fragment, this.g, true);
                }
            } else {
                CardLifeCycle cardLifeCycle2 = (CardLifeCycle) C09CR.LIZ(getUiManager(), CardLifeCycle.class);
                if (cardLifeCycle2 != null && (qArchLiveData = cardLifeCycle2.a) != null) {
                    qArchLiveData.observe(fragment, this.g);
                }
            }
            C861150Xja c861150Xja = (C861150Xja) C09CR.LIZ(getUiManager(), C861150Xja.class);
            if (c861150Xja != null && (qLiveData = c861150Xja.a) != null) {
                qLiveData.observe(fragment, this.f);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public void onViewCreated(View view) {
        SearchBaseUIModule searchBaseUIModule;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view);
        if (((Boolean) this.h.getValue()).booleanValue()) {
            view.setTag(R.id.xhu, getClass().getName());
        }
        if (C389501Wo.LIZ) {
            for (InterfaceC862420Xld interfaceC862420Xld : this.e) {
                QUIModule rootModule = getUiManager().getRootModule();
                SearchCardParams searchCardParams = null;
                if ((rootModule instanceof SearchBaseUIModule) && (searchBaseUIModule = (SearchBaseUIModule) rootModule) != null) {
                    searchCardParams = searchBaseUIModule.b;
                }
                interfaceC862420Xld.LLLFZ(view, searchCardParams);
            }
        }
    }

    public final View LJIIZILJ(Context context, ViewGroup viewGroup, int i) throws Throwable {
        View viewLIZJ;
        Intrinsics.checkNotNullParameter(context, "context");
        if (viewGroup == null || (viewLIZJ = SearchPerformanceHelper.LIZJ(i, viewGroup)) == null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), i, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        return viewLIZJ;
    }

    public SearchBaseUIModule(View view, int i, ViewGroup.LayoutParams layoutParams, SearchCardParams searchCardParams) {
        C2295391EmE c2295391EmE;
        super(i, layoutParams);
        this.a = view;
        this.b = searchCardParams;
        if (view instanceof LinearGraduallyRenderLayout) {
            c2295391EmE = new C2295391EmE(this, (LinearGraduallyRenderLayout) view);
        } else {
            c2295391EmE = null;
        }
        this.c = c2295391EmE;
        this.e = new LinkedHashSet();
        this.f = new AObjectS159S0100000_21(this, 4);
        this.g = new AObjectS159S0100000_21(this, 3);
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(7));
    }

    public /* synthetic */ SearchBaseUIModule(View view, int i, ViewGroup.LayoutParams layoutParams, SearchCardParams searchCardParams, int i2) {
        this((i2 & 1) != 0 ? null : view, (i2 & 2) != 0 ? -1 : i, (i2 & 4) != 0 ? null : layoutParams, (i2 & 8) != 0 ? null : searchCardParams);
    }
}
