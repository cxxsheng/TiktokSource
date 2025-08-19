package com.ss.android.ugc.aweme.base.module.interaction;

import X.C012P;
import X.C1EIE;
import X.C389501Wo;
import X.C860880Xj9;
import X.C860940XjF;
import X.C864440Xot;
import X.InterfaceC1341470ku6;
import Y.AObjectS159S0100000_21;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.core.app.ComponentActivity;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemeservice.AwemeCollectEventDispatcherServiceImp;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeCollectEventDispatcher;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.favorites.presenter.CollectActionPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.flowfeed.collect.CollectHelper;
import com.ss.android.ugc.aweme.flowfeed.collect.CollectView;
import com.ss.android.ugc.aweme.flowfeed.collect.OpenCollectExp;
import com.ss.android.ugc.aweme.helper.uiupgrade.UiQualityCollectView;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS99S0400000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class InteractionCollectPresenter extends InteractionBasePresenter {
    public CollectHelper j;
    public CollectActionPresenter k;
    public final IAwemeService l;

    /* renamed from: m, reason: collision with root package name */
    public final IAwemeCollectEventDispatcher f8623m;
    public Function0<Unit> n;
    public View o;
    public CollectView p;
    public LottieAnimationView q;
    public TextView r;
    public final AObjectS159S0100000_21 s;

    @Override // com.ss.android.ugc.aweme.base.module.interaction.InteractionBasePresenter, com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void a0() {
        super.a0();
        Function0<Unit> function0 = this.n;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public InteractionCollectPresenter() {
        IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
        Intrinsics.checkNotNullExpressionValue(iAwemeServiceLJIJI, "getService(...)");
        this.l = iAwemeServiceLJIJI;
        this.f8623m = AwemeCollectEventDispatcherServiceImp.LIZJ();
        this.s = new AObjectS159S0100000_21(this, 15);
    }

    @Override // com.ss.android.ugc.aweme.base.module.interaction.InteractionBasePresenter, com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Z() {
        String aid;
        Aweme aweme;
        super.Z();
        IAwemeCollectEventDispatcher iAwemeCollectEventDispatcher = this.f8623m;
        SearchCardParams searchCardParams = this.h;
        if (searchCardParams == null || (aweme = searchCardParams.f8617m) == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        C1EIE c1eie = new C1EIE() { // from class: X.0XpZ
            @Override // X.C1EIE
            public final void K(String awemeId, boolean z) {
                long collectCount;
                AwemeStatistics statistics;
                Intrinsics.checkNotNullParameter(awemeId, "awemeId");
                Aweme awemeById = this.a.l.getAwemeById(awemeId);
                if (awemeById == null) {
                    SearchCardParams searchCardParams2 = this.a.h;
                    if (searchCardParams2 != null) {
                        awemeById = searchCardParams2.f8617m;
                    } else {
                        awemeById = null;
                    }
                }
                CollectView collectView = this.a.p;
                if (collectView != null) {
                    if (awemeById != null && (statistics = awemeById.getStatistics()) != null) {
                        collectCount = statistics.getCollectCount();
                    } else {
                        collectCount = 0;
                    }
                    collectView.LIZ(collectCount, z, true);
                }
            }
        };
        Context context = getView().getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        this.n = iAwemeCollectEventDispatcher.LIZIZ(aid, c1eie, (ComponentActivity) context);
    }

    @Override // com.ss.android.ugc.aweme.base.module.interaction.InteractionBasePresenter
    public final void k0(int i) {
        m0(Integer.valueOf(i));
    }

    public final void initView(View view) {
        this.o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.oab);
        this.q = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d5n);
        this.r = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1yo_res_0x7f0ab5a3);
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Y(SearchCardParams model) {
        C860880Xj9 c860880Xj9LIZ;
        QLiveData<Boolean> qLiveData;
        Intrinsics.checkNotNullParameter(model, "model");
        if (!C389501Wo.LIZ) {
            initView(getView());
            o0(model);
        }
        m0(null);
        n0(model);
        if (C012P.LIZ && (c860880Xj9LIZ = C860940XjF.LIZ(getQContext().getUiManager())) != null && (qLiveData = c860880Xj9LIZ.b) != null) {
            qLiveData.observe(getQContext().lifecycleOwner(), this.s);
        }
    }

    public final void m0(Integer num) {
        SearchCardParams searchCardParams = this.h;
        if (searchCardParams != null && searchCardParams.F) {
            View view = this.o;
            int iF0 = f0(num);
            LottieAnimationView lottieAnimationView = this.q;
            float f = C864440Xot.LIZ;
            c0(view, iF0, lottieAnimationView, C864440Xot.LJIIJJI, this.r, 6.0f);
            return;
        }
        View view2 = this.o;
        int iF02 = f0(num);
        LottieAnimationView lottieAnimationView2 = this.q;
        float f2 = C864440Xot.LIZ;
        c0(view2, iF02, lottieAnimationView2, C864440Xot.LJIILIIL, this.r, 5.0f);
    }

    public final void n0(SearchCardParams searchCardParams) {
        Aweme aweme;
        CollectView collectView;
        long collectCount;
        if (searchCardParams != null && (aweme = searchCardParams.f8617m) != null && (collectView = this.p) != null) {
            CollectActionPresenter collectActionPresenter = this.k;
            if (collectActionPresenter != null) {
                collectActionPresenter.aweme = aweme;
            }
            CollectHelper collectHelper = this.j;
            if (collectHelper != null) {
                collectHelper.LIZJ = aweme;
            }
            boolean zIsCollected = aweme.isCollected();
            AwemeStatistics statistics = aweme.getStatistics();
            if (statistics != null) {
                collectCount = statistics.getCollectCount();
            } else {
                collectCount = 0;
            }
            collectView.LIZ(collectCount, zIsCollected, false);
            collectView.LIZIZ(new ALambdaS99S0400000_21(this, aweme, searchCardParams, collectView, 2));
        }
    }

    public final void o0(final SearchCardParams model) {
        CollectView collectView;
        Intrinsics.checkNotNullParameter(model, "model");
        View view = this.o;
        if (view != null) {
            if (!OpenCollectExp.INSTANCE.isEnable()) {
                view.setVisibility(8);
            }
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            CollectHelper collectHelper = new CollectHelper(context, model.getEventType());
            this.j = collectHelper;
            SearchCardParams searchCardParams = this.h;
            if (searchCardParams != null && searchCardParams.f8615J != null) {
                collectView = new UiQualityCollectView(view, collectHelper, null);
            } else {
                collectView = new CollectView(view, collectHelper, CollectView.LJFF, CollectView.LJI);
            }
            this.p = collectView;
            CollectActionPresenter collectActionPresenter = new CollectActionPresenter();
            collectActionPresenter.setEnterFrom(model.getEventType());
            collectActionPresenter.setShowCollectToast(false);
            collectActionPresenter.setShowUnCollectToast(false);
            collectActionPresenter.LJJ(new InterfaceC1341470ku6() { // from class: X.0Xpa
                @Override // X.InterfaceC1341470ku6
                public final void onCollectSuccess(BaseResponse response) {
                    Intrinsics.checkNotNullParameter(response, "response");
                }

                @Override // X.InterfaceC1341470ku6
                public final void onCollectFailed(Exception e) {
                    IAwemeCollectEventDispatcher.CollectEventReason collectEventReason;
                    Intrinsics.checkNotNullParameter(e, "e");
                    Aweme aweme = model.f8617m;
                    if (aweme != null) {
                        IAwemeService iAwemeService = this.l;
                        int i = !aweme.isCollected() ? 1 : 0;
                        if (aweme.isCollected()) {
                            collectEventReason = IAwemeCollectEventDispatcher.CollectEventReason.UN_COLLECT;
                        } else {
                            collectEventReason = IAwemeCollectEventDispatcher.CollectEventReason.COLLECT;
                        }
                        iAwemeService.LJIILL(aweme, i, collectEventReason);
                    }
                }
            });
            this.k = collectActionPresenter;
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter, X.InterfaceC862420Xld
    public final void LLLFZ(View view, SearchCardParams searchCardParams) {
        Intrinsics.checkNotNullParameter(view, "view");
        initView(view);
        if (searchCardParams != null) {
            o0(searchCardParams);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void b0(Aweme data, Map dirtyFields) {
        Intrinsics.checkNotNullParameter(dirtyFields, "dirtyFields");
        Intrinsics.checkNotNullParameter(data, "data");
        Set set = (Set) dirtyFields.get(data);
        if (set != null && set.contains("collect_stat")) {
            n0(this.h);
        }
    }
}
