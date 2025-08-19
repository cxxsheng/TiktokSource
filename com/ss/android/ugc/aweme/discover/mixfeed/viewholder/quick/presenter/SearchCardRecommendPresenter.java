package com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter;

import X.AbstractC881080Yad;
import X.C21629519e6;
import X.C862590Xlu;
import X.C866170Xrg;
import X.C867320XtX;
import X.C867490Xto;
import X.C877220YMr;
import X.C886100Yij;
import X.C887790YlS;
import X.InterfaceC867350Xta;
import X.InterfaceC886080Yih;
import X.InterfaceC886170Yiq;
import Y.AObjectS159S0100000_21;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.absettings.SearchStaggerRecomShowMomentFixSettings;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchCardStatusTriggerRefactorFirstExp;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchStaggerRecommendQuickExp;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.model.SearchCardStaggerModel;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.DualColumnCoverStyleUi;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.recommend.StaggerRecommendWordsBlock;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.SearchBaseVideoStaggerViewHolder;
import com.ss.android.ugc.aweme.discover.model.Data;
import com.ss.android.ugc.aweme.discover.model.PopularRecommendConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.popular.ShowPopularRecommendEvent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes15.dex */
public final class SearchCardRecommendPresenter extends SearchCardBasePresenter implements InterfaceC886080Yih {

    /* renamed from: m, reason: collision with root package name */
    public StaggerRecommendWordsBlock f9464m;
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 474));
    public final AObjectS159S0100000_21 n = new AObjectS159S0100000_21(this, 208);
    public final AObjectS159S0100000_21 o = new AObjectS159S0100000_21(this, 214);
    public final AObjectS159S0100000_21 p = new AObjectS159S0100000_21(this, 209);

    @Override // X.InterfaceC886250Yiy
    public final void LLLIIL() {
    }

    @Override // X.InterfaceC886250Yiy
    public final Aweme getAwemeInfo() {
        return null;
    }

    @Override // X.InterfaceC886250Yiy
    public final boolean isAttached() {
        return this.k;
    }

    @Override // X.InterfaceC886250Yiy
    public final int LJIIZILJ() {
        return getLayoutPosition();
    }

    @Override // X.InterfaceC886250Yiy
    public final SearchResultParam LJJ() {
        SearchCardStaggerModel searchCardStaggerModel = this.i;
        if (searchCardStaggerModel != null) {
            return searchCardStaggerModel.f9458X;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter.SearchCardBasePresenter
    public final void a0() {
        if (SearchStaggerRecomShowMomentFixSettings.LIZ()) {
            EventBusWrapper.unregister(this);
        }
    }

    @Override // X.InterfaceC886080Yih
    public final Aweme getAweme() {
        SearchCardStaggerModel searchCardStaggerModel = this.i;
        if (searchCardStaggerModel != null) {
            return searchCardStaggerModel.f8617m;
        }
        return null;
    }

    @Override // X.InterfaceC886080Yih
    public final boolean LJJLIIJ() {
        InterfaceC867350Xta interfaceC867350Xta;
        if (SearchStaggerRecommendQuickExp.LIZ()) {
            SearchCardStaggerModel searchCardStaggerModel = this.i;
            if (searchCardStaggerModel != null && (interfaceC867350Xta = searchCardStaggerModel.x1) != null) {
                return interfaceC867350Xta.LJJLIIJ();
            }
            return W();
        }
        return W();
    }

    @Override // X.InterfaceC886080Yih
    public final int LLLLLL() {
        Function0<Integer> function0;
        SearchCardStaggerModel searchCardStaggerModel = this.i;
        if (searchCardStaggerModel != null && (function0 = searchCardStaggerModel.f9459Y) != null) {
            return function0.invoke().intValue();
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter.SearchCardBasePresenter
    public final void Z() {
        StaggerRecommendWordsBlock staggerRecommendWordsBlock = this.f9464m;
        if (staggerRecommendWordsBlock != null) {
            staggerRecommendWordsBlock.LJII();
        }
        if (SearchStaggerRecomShowMomentFixSettings.LIZ()) {
            EventBusWrapper.register(this);
        }
    }

    @Override // X.InterfaceC886250Yiy
    public final int getLayoutPosition() {
        Function0<Integer> function0;
        SearchCardStaggerModel searchCardStaggerModel = this.i;
        if (searchCardStaggerModel != null && (function0 = searchCardStaggerModel.f9459Y) != null) {
            return function0.invoke().intValue();
        }
        return -1;
    }

    @Override // X.InterfaceC886080Yih
    public final PopularRecommendConfig LJJJJZ() {
        Data data;
        SearchCardStaggerModel searchCardStaggerModel;
        InterfaceC867350Xta interfaceC867350Xta;
        PopularRecommendConfig popularRecommendConfigLJJJJZ;
        if (SearchStaggerRecommendQuickExp.LIZ() && (searchCardStaggerModel = this.i) != null && (interfaceC867350Xta = searchCardStaggerModel.x1) != null && (popularRecommendConfigLJJJJZ = interfaceC867350Xta.LJJJJZ()) != null) {
            return popularRecommendConfigLJJJJZ;
        }
        SearchMixFeed searchMixFeedV = V();
        if (searchMixFeedV == null || (data = searchMixFeedV.getData()) == null) {
            return null;
        }
        return data.getPopularRecommendConfig();
    }

    @Override // X.InterfaceC886080Yih
    public final String getAlaSrc() {
        C887790YlS searchCardInfo;
        SearchCardStaggerModel searchCardStaggerModel;
        InterfaceC867350Xta interfaceC867350Xta;
        String alaSrc;
        if (SearchStaggerRecommendQuickExp.LIZ() && (searchCardStaggerModel = this.i) != null && (interfaceC867350Xta = searchCardStaggerModel.x1) != null && (alaSrc = interfaceC867350Xta.getAlaSrc()) != null) {
            return alaSrc;
        }
        SearchMixFeed searchMixFeedV = V();
        if (searchMixFeedV != null && (searchCardInfo = searchMixFeedV.getSearchCardInfo()) != null) {
            return searchCardInfo.LIZ();
        }
        return null;
    }

    @Override // X.InterfaceC886080Yih
    public final String getCardIdInOut() {
        SearchCardStaggerModel searchCardStaggerModel;
        InterfaceC867350Xta interfaceC867350Xta;
        String cardIdInOut;
        if (SearchStaggerRecommendQuickExp.LIZ() && (searchCardStaggerModel = this.i) != null && (interfaceC867350Xta = searchCardStaggerModel.x1) != null && (cardIdInOut = interfaceC867350Xta.getCardIdInOut()) != null) {
            return cardIdInOut;
        }
        SearchMixFeed searchMixFeedV = V();
        if (searchMixFeedV == null) {
            return null;
        }
        return searchMixFeedV.getCardIdInOut();
    }

    @Override // X.InterfaceC886080Yih
    public final Integer getDocType() {
        SearchCardStaggerModel searchCardStaggerModel;
        InterfaceC867350Xta interfaceC867350Xta;
        Integer docType;
        if (SearchStaggerRecommendQuickExp.LIZ() && (searchCardStaggerModel = this.i) != null && (interfaceC867350Xta = searchCardStaggerModel.x1) != null && (docType = interfaceC867350Xta.getDocType()) != null) {
            return docType;
        }
        SearchMixFeed searchMixFeedV = V();
        if (searchMixFeedV == null) {
            return null;
        }
        return Integer.valueOf(searchMixFeedV.getDocType());
    }

    @Override // X.InterfaceC886080Yih
    public final C877220YMr LJJJLZIJ() {
        SearchCardStaggerModel searchCardStaggerModel;
        InterfaceC867350Xta interfaceC867350Xta;
        C877220YMr c877220YMrLJJJLZIJ;
        if (SearchStaggerRecommendQuickExp.LIZ() && (searchCardStaggerModel = this.i) != null && (interfaceC867350Xta = searchCardStaggerModel.x1) != null && (c877220YMrLJJJLZIJ = interfaceC867350Xta.LJJJLZIJ()) != null) {
            return c877220YMrLJJJLZIJ;
        }
        Aweme aweme = getAweme();
        if (aweme == null) {
            return null;
        }
        Lazy<Double> lazy = SearchBaseVideoStaggerViewHolder.S;
        Triple tripleLIZ = C867490Xto.LIZ(aweme);
        return new C877220YMr(Integer.valueOf(((Number) tripleLIZ.getFirst()).intValue()), Integer.valueOf(((Number) tripleLIZ.getSecond()).intValue()), Float.valueOf(DualColumnCoverStyleUi.LIZLLL(((Number) tripleLIZ.getThird()).floatValue())));
    }

    @Subscribe
    public final void onShowPopularRecommend(ShowPopularRecommendEvent event) {
        Aweme aweme;
        StaggerRecommendWordsBlock staggerRecommendWordsBlock;
        Intrinsics.checkNotNullParameter(event, "event");
        if (SearchStaggerRecomShowMomentFixSettings.LIZ() && (aweme = getAweme()) != null && C21629519e6.LJJJIL(aweme) && Intrinsics.areEqual(event.getAwemeId(), aweme.getAid()) && (staggerRecommendWordsBlock = this.f9464m) != null) {
            staggerRecommendWordsBlock.LJIILJJIL();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter.SearchCardBasePresenter
    public final void Y(SearchCardStaggerModel model) {
        AbstractC881080Yad abstractC881080Yad;
        QLiveData<C886100Yij> qLiveData;
        StaggerRecommendWordsBlock staggerRecommendWordsBlock;
        AObjectS159S0100000_21 aObjectS159S0100000_21;
        AbstractC881080Yad abstractC881080Yad2;
        QLiveData<C886100Yij> qLiveData2;
        AbstractC881080Yad abstractC881080Yad3;
        QLiveData<C886100Yij> qLiveData3;
        Intrinsics.checkNotNullParameter(model, "model");
        C886100Yij value = null;
        if (model.V0) {
            if (SearchCardStatusTriggerRefactorFirstExp.LIZ()) {
                StaggerRecommendWordsBlock staggerRecommendWordsBlock2 = this.f9464m;
                if (staggerRecommendWordsBlock2 != null) {
                    C867320XtX c867320XtX = (C867320XtX) this.l.getValue();
                    if (c867320XtX != null && (abstractC881080Yad3 = c867320XtX.e) != null && (qLiveData3 = abstractC881080Yad3.LIZ) != null) {
                        value = qLiveData3.getValue();
                    }
                    staggerRecommendWordsBlock2.LJI(value);
                    return;
                }
                return;
            }
            StaggerRecommendWordsBlock staggerRecommendWordsBlock3 = this.f9464m;
            if (staggerRecommendWordsBlock3 == null) {
                return;
            }
            staggerRecommendWordsBlock3.LJI(null);
            return;
        }
        SearchRecomWordModel searchRecomWordModel = model.P0;
        if (searchRecomWordModel != null && this.f9464m == null) {
            this.f9464m = new StaggerRecommendWordsBlock(getView(), searchRecomWordModel, this);
        }
        if (SearchCardStatusTriggerRefactorFirstExp.LIZ()) {
            C867320XtX c867320XtX2 = (C867320XtX) this.l.getValue();
            if (c867320XtX2 != null && (staggerRecommendWordsBlock = this.f9464m) != null && (aObjectS159S0100000_21 = staggerRecommendWordsBlock.LJIIJ) != null && (abstractC881080Yad2 = c867320XtX2.e) != null && (qLiveData2 = abstractC881080Yad2.LIZ) != null) {
                qLiveData2.observe(getQContext().lifecycleOwner(), aObjectS159S0100000_21);
            }
            StaggerRecommendWordsBlock staggerRecommendWordsBlock4 = this.f9464m;
            if (staggerRecommendWordsBlock4 != null) {
                C867320XtX c867320XtX3 = (C867320XtX) this.l.getValue();
                if (c867320XtX3 != null && (abstractC881080Yad = c867320XtX3.e) != null && (qLiveData = abstractC881080Yad.LIZ) != null) {
                    value = qLiveData.getValue();
                }
                staggerRecommendWordsBlock4.LJI(value);
            }
        } else {
            StaggerRecommendWordsBlock staggerRecommendWordsBlock5 = this.f9464m;
            if (staggerRecommendWordsBlock5 != null) {
                staggerRecommendWordsBlock5.LJI(null);
            }
        }
        InterfaceC886170Yiq interfaceC886170Yiq = model.v1;
        if (interfaceC886170Yiq != null) {
            StaggerRecommendWordsBlock staggerRecommendWordsBlock6 = this.f9464m;
            if (staggerRecommendWordsBlock6 != null) {
                staggerRecommendWordsBlock6.LJFF = interfaceC886170Yiq;
            }
        } else {
            StaggerRecommendWordsBlock staggerRecommendWordsBlock7 = this.f9464m;
            if (staggerRecommendWordsBlock7 != null) {
                staggerRecommendWordsBlock7.LJFF = new InterfaceC886170Yiq() { // from class: X.0Xtj
                    @Override // X.InterfaceC886170Yiq
                    public final void LIZ(int i, boolean z) {
                        View view = this.LIZ.getView();
                        if (z) {
                            C922803cN.LIZ(8.0f, view);
                            view.setBackgroundResource(R.drawable.__res_0x7f085455);
                        } else {
                            C922803cN.LIZ(0.0f, view);
                        }
                    }
                };
            }
        }
        if (SearchStaggerRecommendQuickExp.LIZ()) {
            C867320XtX c867320XtX4 = (C867320XtX) this.l.getValue();
            if (c867320XtX4 != null) {
                c867320XtX4.a.observe(getQContext().lifecycleOwner(), this.o);
                c867320XtX4.c.observe(getQContext().lifecycleOwner(), this.p);
                c867320XtX4.d.observe(getQContext().lifecycleOwner(), new AObjectS159S0100000_21(this, 210));
                c867320XtX4.b.observe(getQContext().lifecycleOwner(), new AObjectS159S0100000_21(this, 211));
            }
        } else {
            C866170Xrg c866170XrgU = U();
            if (c866170XrgU != null) {
                c866170XrgU.d.observe(getQContext().lifecycleOwner(), this.n);
                c866170XrgU.e.observe(getQContext().lifecycleOwner(), this.p);
                c866170XrgU.f.observe(getQContext().lifecycleOwner(), new AObjectS159S0100000_21(this, 212));
            }
        }
        C862590Xlu c862590Xlu = (C862590Xlu) this.b.getValue();
        if (c862590Xlu != null) {
            c862590Xlu.b.observe(getQContext().lifecycleOwner(), new AObjectS159S0100000_21(this, 213));
        }
        getQContext().lifecycleOwner().getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0Xtb
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                if (SearchStaggerRecomShowMomentFixSettings.LIZ()) {
                    EventBusWrapper.unregister(this.a);
                }
            }
        });
    }
}
