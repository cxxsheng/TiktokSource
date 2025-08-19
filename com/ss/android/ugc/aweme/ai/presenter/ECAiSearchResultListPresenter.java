package com.ss.android.ugc.aweme.ai.presenter;

import X.C0OBJ;
import X.C0YWK;
import X.C0Z6C;
import X.C1183240gmt;
import X.C1183260gmv;
import X.C881690Ybc;
import X.C890440Ypj;
import X.ViewTreeObserverOnGlobalLayoutListenerC1018400cV1;
import Y.ASListenerS14S0100000_23;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtTextLoadingLayout;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ai.fragment.ECAiSearchResultFragment;
import com.ss.android.ugc.aweme.ai.viewmodel.ECAiSearchRequestViewModel;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.AiSearchBackgroundConfig;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.BizData;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.ECSearchCommodityResponse;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.EmptyConfig;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.PageData;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.Style;
import com.ss.android.ugc.aweme.discover.model.SearchClickLinkConfig;
import com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.common.list.ESCommonList;
import com.ss.android.ugc.aweme.search.common.result.ECSearchEmptyView;
import com.ss.android.ugc.aweme.search.common.result.ECSearchNetErrorView;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.Job;

/* loaded from: classes15.dex */
public final class ECAiSearchResultListPresenter extends C0OBJ {
    public final ECAiSearchResultFragment a;
    public C1183260gmv b;
    public ESCommonList c;
    public RecyclerView d;
    public C881690Ybc e;
    public C890440Ypj f;
    public IHittingArea g;
    public C0Z6C h;
    public DmtTextLoadingLayout i;
    public ViewStub j;
    public ViewStub k;
    public ViewStub l;

    /* renamed from: m, reason: collision with root package name */
    public ViewStub f8545m;
    public DmtDefaultView n;
    public View o;
    public boolean p;
    public ViewTreeObserverOnGlobalLayoutListenerC1018400cV1 q;
    public final int r;
    public final C1183240gmt s;

    /* renamed from: t, reason: collision with root package name */
    public Job f8546t;
    public final ASListenerS14S0100000_23 u;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        ESCommonList eSCommonList = this.c;
        if (eSCommonList != null) {
            eSCommonList.onDestroy();
        }
    }

    public final void LLJL() {
        ViewTreeObserver viewTreeObserver;
        View view = this.o;
        if (view == null) {
            return;
        }
        if (this.q != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this.q);
        }
        this.q = null;
        this.o = null;
    }

    public final void LLJLIL() {
        RecyclerView recyclerView = this.d;
        if (recyclerView != null) {
            recyclerView.setClipToPadding(false);
        }
        RecyclerView recyclerView2 = this.d;
        if (recyclerView2 != null) {
            recyclerView2.setPadding(0, 0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + ScreenUtils.getNavigationBarHeight());
        }
    }

    public final void LLJLILLLLZIIL() {
        ECSearchNetErrorView eCSearchNetErrorView;
        try {
            ViewStub viewStub = this.j;
            View viewInflate = null;
            if (viewStub != null) {
                viewInflate = viewStub.inflate();
            }
            if ((viewInflate instanceof ECSearchNetErrorView) && (eCSearchNetErrorView = (ECSearchNetErrorView) viewInflate) != null) {
                eCSearchNetErrorView.D1(this.r, this.a.v);
            }
            ESCommonList eSCommonList = this.c;
            if (eSCommonList != null) {
                eSCommonList.setVisibility(8);
            }
            ViewStub viewStub2 = this.j;
            if (viewStub2 != null) {
                viewStub2.setVisibility(0);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ai.pre.ECAiSearchResultListPresenter", "showNetworkError", "java/lang/Exception", ProfileManager.VERSION);
            try {
                ESCommonList eSCommonList2 = this.c;
                if (eSCommonList2 != null) {
                    eSCommonList2.setVisibility(8);
                }
                ViewStub viewStub3 = this.j;
                if (viewStub3 != null) {
                    viewStub3.setVisibility(0);
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ai.pre.ECAiSearchResultListPresenter", "showNetworkError", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    public final void LLJLLL() {
        Object objCreateFailure;
        View viewInflate;
        ECSearchEmptyView eCSearchEmptyView;
        SearchClickLinkConfig feedbackConfig;
        EmptyConfig emptyConfig;
        EmptyConfig emptyConfig2;
        String text;
        String title;
        EmptyConfig emptyConfig3;
        C1183260gmv c1183260gmv = this.b;
        String keyword = null;
        noResultConfig = null;
        SearchClickLinkConfig noResultConfig = null;
        if (c1183260gmv == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c1183260gmv = null;
        }
        ECSearchCommodityResponse eCSearchCommodityResponse = c1183260gmv.p;
        C1183260gmv c1183260gmv2 = this.b;
        if (c1183260gmv2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c1183260gmv2 = null;
        }
        ECSearchParam eCSearchParam = c1183260gmv2.c;
        if (eCSearchCommodityResponse != null) {
            try {
                ViewStub viewStub = this.l;
                if (viewStub != null) {
                    viewInflate = viewStub.inflate();
                } else {
                    viewInflate = null;
                }
                if (viewInflate instanceof ECSearchEmptyView) {
                    eCSearchEmptyView = (ECSearchEmptyView) viewInflate;
                    if (eCSearchEmptyView != null) {
                        eCSearchEmptyView.E1(this.r, this.a.v);
                        eCSearchEmptyView.I1();
                    }
                } else {
                    eCSearchEmptyView = null;
                }
                BizData bizDataLJJLIIIJLJLI = eCSearchCommodityResponse.LJJLIIIJLJLI();
                if (bizDataLJJLIIIJLJLI != null && (emptyConfig2 = bizDataLJJLIIIJLJLI.getEmptyConfig()) != null && emptyConfig2.getNoResultConfig() != null) {
                    if (eCSearchEmptyView != null) {
                        BizData bizDataLJJLIIIJLJLI2 = eCSearchCommodityResponse.LJJLIIIJLJLI();
                        if (bizDataLJJLIIIJLJLI2 != null && (emptyConfig3 = bizDataLJJLIIIJLJLI2.getEmptyConfig()) != null) {
                            noResultConfig = emptyConfig3.getNoResultConfig();
                        }
                        DuxTextView duxTextView = eCSearchEmptyView.e;
                        if (duxTextView != null) {
                            if (noResultConfig == null || (title = noResultConfig.getTitle()) == null) {
                                title = "暂未匹配到符合条件的商品";
                            }
                            duxTextView.setText(title);
                        }
                        DuxTextView duxTextView2 = eCSearchEmptyView.f;
                        if (duxTextView2 != null) {
                            if (noResultConfig == null || (text = noResultConfig.getText()) == null) {
                                text = "换个词搜搜呢";
                            }
                            duxTextView2.setText(text);
                        }
                    }
                } else if (eCSearchEmptyView != null) {
                    BizData bizDataLJJLIIIJLJLI3 = eCSearchCommodityResponse.LJJLIIIJLJLI();
                    if (bizDataLJJLIIIJLJLI3 != null && (emptyConfig = bizDataLJJLIIIJLJLI3.getEmptyConfig()) != null) {
                        feedbackConfig = emptyConfig.getFeedbackConfig();
                    } else {
                        feedbackConfig = null;
                    }
                    if (eCSearchParam != null) {
                        keyword = eCSearchParam.getKeyword();
                    }
                    eCSearchEmptyView.D1(feedbackConfig, keyword, "");
                }
                ESCommonList eSCommonList = this.c;
                if (eSCommonList != null) {
                    eSCommonList.setVisibility(8);
                }
                ViewStub viewStub2 = this.l;
                if (viewStub2 != null) {
                    viewStub2.setVisibility(0);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ai.pre.ECAiSearchResultListPresenter", "snoemp", "java/lang/Exception", ProfileManager.VERSION);
                try {
                    ESCommonList eSCommonList2 = this.c;
                    if (eSCommonList2 != null) {
                        eSCommonList2.setVisibility(8);
                    }
                    ViewStub viewStub3 = this.l;
                    if (viewStub3 != null) {
                        viewStub3.setVisibility(0);
                    }
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ai.pre.ECAiSearchResultListPresenter", "snoemp", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Result.m1865boximpl(objCreateFailure);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0gmt] */
    public ECAiSearchResultListPresenter(ECAiSearchResultFragment baseFragment) {
        super(baseFragment);
        Intrinsics.checkNotNullParameter(baseFragment, "baseFragment");
        this.a = baseFragment;
        this.r = baseFragment.s;
        this.s = new C0YWK() { // from class: X.0gmt
            @Override // X.C0YWK
            public final void loadMore() {
                C1183260gmv c1183260gmv = this.a.b;
                if (c1183260gmv == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    c1183260gmv = null;
                }
                ECAiSearchRequestViewModel eCAiSearchRequestViewModel = c1183260gmv.k;
                if (eCAiSearchRequestViewModel != null) {
                    eCAiSearchRequestViewModel.bl1(2, null);
                }
            }
        };
        this.u = new ASListenerS14S0100000_23(this, 12);
    }

    public final void LLJJL(ECSearchCommodityResponse eCSearchCommodityResponse) {
        EmptyConfig emptyConfig;
        Style style;
        ECAiSearchResultFragment eCAiSearchResultFragment = this.a;
        PageData pageDataLJJLIIIJLLLLLLLZ = eCSearchCommodityResponse.LJJLIIIJLLLLLLLZ();
        AiSearchBackgroundConfig aiSearchBackgroundConfig = null;
        if (pageDataLJJLIIIJLLLLLLLZ != null && (style = pageDataLJJLIIIJLLLLLLLZ.getStyle()) != null) {
            aiSearchBackgroundConfig = style.getAiSearchBackgroundConfig();
        }
        eCAiSearchResultFragment.vV(aiSearchBackgroundConfig);
        BizData bizDataLJJLIIIJLJLI = eCSearchCommodityResponse.LJJLIIIJLJLI();
        if (bizDataLJJLIIIJLJLI != null && (emptyConfig = bizDataLJJLIIIJLJLI.getEmptyConfig()) != null && emptyConfig.getNoResultConfig() != null) {
            LLJLLL();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x0324  */
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBind(com.ss.android.ugc.aweme.kiwi.model.QModel r25) {
        /*
            Method dump skipped, instructions count: 1114
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ai.presenter.ECAiSearchResultListPresenter.onBind(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }
}
