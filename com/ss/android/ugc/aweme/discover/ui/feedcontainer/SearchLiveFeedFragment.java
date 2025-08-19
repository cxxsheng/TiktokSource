package com.ss.android.ugc.aweme.discover.ui.feedcontainer;

import X.AbstractC1023460cdB;
import X.AbstractC888670Yms;
import X.AbstractC900130ZCu;
import X.C0Y11;
import X.C0YBP;
import X.C0YJ1;
import X.C0YJ3;
import X.C0YSS;
import X.C0Z2L;
import X.C0Z2M;
import X.C0ZET;
import X.C0ZF3;
import X.C1163970gHo;
import X.C1163990gHq;
import X.C1165780gKj;
import X.C1170360gS7;
import X.C1175280ga3;
import X.C1193130h2q;
import X.C1220080hkJ;
import X.C2295541EmT;
import X.C2295561EmV;
import X.C562600LvD;
import X.C876260YIz;
import X.C878160YQh;
import X.C880430YZa;
import X.C881900Ybx;
import X.C884680YgR;
import X.C885570Yhs;
import X.C888660Ymr;
import X.C893280YuJ;
import X.C894520YwJ;
import X.C895770YyK;
import X.C898510Z6o;
import X.C899820ZBp;
import X.C900620ZEr;
import X.InterfaceC872300Y3t;
import X.InterfaceC890040Yp5;
import X.InterfaceC898100Z4z;
import Y.AObjectS159S0100000_21;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmPage;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.discover.absettings.SearchLoadMoreRemainsAB;
import com.ss.android.ugc.aweme.discover.absettings.SearchMuteExperiment;
import com.ss.android.ugc.aweme.discover.lynx.abtest.SearchLiveLynxAsyncRender;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.model.SearchObserver;
import com.ss.android.ugc.aweme.discover.model.SearchStateListener;
import com.ss.android.ugc.aweme.discover.model.SearchStateViewModel;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.flowfeed.utils.t;
import com.ss.android.ugc.aweme.flowfeed.utils.w;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.mute.api.IMuteModeChangeListener;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;
import com.ss.android.ugc.aweme.search.api.business.OnScrollListenerOnce;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.ugc.aweme.search.dynamic.business.config.TabDynamicDocumentFactory;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.utils.FeelGoodEntranceParams;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.common.async.controller.AsyncVhManager;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.async.CachalotAsyncConfig;
import com.ss.ugc.android.cachalot.core.container.ContainerCore;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS482S0000000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

@BtmPage("a1128.b6041")
/* loaded from: classes15.dex */
public final class SearchLiveFeedFragment extends AbstractC900130ZCu implements C0Y11, C0YBP, InterfaceC890040Yp5 {
    public boolean L1 = true;
    public C899820ZBp P1;
    public DynamicDocument T1;
    public SearchIntermediateViewModel V1;
    public C1163970gHo b2;
    public C881900Ybx g2;
    public a0 p2;
    public C884680YgR u2;
    public final C0YJ3 v2;
    public boolean x2;

    @Override // X.C0Y11
    public final void IU(Aweme aweme) {
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchFeedBusinessFragment
    public final void cW() {
    }

    @Override // X.C0Z53
    public final String cx() {
        return "search_live";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchFeedBusinessFragment
    public final String getContainerId() {
        return "live";
    }

    @Override // X.AbstractC900130ZCu, com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchFeedBusinessFragment, com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/discover/ui/feedcontainer/SearchLiveFeedFragment";
    }

    @Override // X.AbstractC900130ZCu, com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchFeedBusinessFragment, com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SearchLiveFeedFragment";
    }

    @Override // X.C0Y11
    public final void jb() {
    }

    @Override // X.InterfaceC1176160gbT
    public final String o2() {
        return "live";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchFeedBusinessFragment, X.InterfaceC1176160gbT
    public final void LJJJJI() {
        super.LJJJJI();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchFeedBusinessFragment, X.C0Z77
    public final int vL() {
        return SearchLoadMoreRemainsAB.LIZ("live");
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        this.v2.onStop();
    }

    public SearchLiveFeedFragment() {
        BtmSDK.INSTANCE.registerPageClass(SearchLiveFeedFragment.class, "a1128.b6041", true);
        this.f = C1165780gKj.LJIIIIZZ;
        this.v2 = new C0YJ3();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC890040Yp5
    public final AbstractC1023460cdB<Object, Object> LJIIZILJ() {
        T model = hW().getModel();
        Intrinsics.checkNotNullExpressionValue(model, "getModel(...)");
        CachalotContext cachalotContext = NV().k;
        Intrinsics.checkNotNull(cachalotContext);
        return new C888660Ymr((AbstractC888670Yms) model, cachalotContext);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0YBP
    public final void LLLIIIIL() {
        T model = hW().getModel();
        Intrinsics.checkNotNullExpressionValue(model, "getModel(...)");
        CachalotContext cachalotContext = NV().k;
        Intrinsics.checkNotNull(cachalotContext);
        C562600LvD.LIZ = new C888660Ymr((AbstractC888670Yms) model, cachalotContext);
    }

    public final void mW() {
        if (this.p2 != null) {
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0YgT
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    a0 a0Var = this.a.p2;
                    if (a0Var != null) {
                        Intrinsics.checkNotNull(a0Var);
                        a0Var.LJIILL();
                    }
                }
            });
        }
        this.v2.onResume();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchFeedBusinessFragment
    public final int GV() {
        List<TabFeedModel> listLIZJ;
        FragmentActivity activity = getActivity();
        if ((activity instanceof FragmentActivity) && activity != null) {
            listLIZJ = C1163990gHq.LIZ(activity).m9();
        } else {
            listLIZJ = C1170360gS7.LIZJ();
        }
        int i = 0;
        for (Object obj : listLIZJ) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Integer num = ((TabFeedModel) obj).feedType;
            if (num != null && num.intValue() == 6) {
                return i;
            }
            i = i2;
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchFeedBusinessFragment
    public final C0ZF3 XV() {
        C0ZF3 c0zf3XV;
        if (ABManager.getInstance().getIntValue(true, "search_live_with_cachalot_vlayout", 31744, 1) == 1) {
            c0zf3XV = super.XV();
        } else {
            C0ZET c0zet = C900620ZEr.LIZ;
            CachalotContext cachalotContext = this.s;
            if (cachalotContext == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cachalotContext");
                cachalotContext = null;
            }
            Intrinsics.checkNotNullParameter(c0zet, "<this>");
            Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
            ContainerCore containerCoreLIZ = c0zet.LIZ(cachalotContext, null, "cachalot.container.live");
            Intrinsics.checkNotNull(containerCoreLIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.ui.feedcontainer.TemporaryLiveContainer");
            c0zf3XV = (C0ZF3) containerCoreLIZ;
        }
        c0zf3XV.o = false;
        return c0zf3XV;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchFeedBusinessFragment, X.C0Z77
    public final CachalotAsyncConfig<FeedStructModel> Xg() {
        if (SearchLiveLynxAsyncRender.LIZ()) {
            return new CachalotAsyncConfig<>(new C2295561EmV(AFLambdaS482S0000000_21.get$arr$(4), null, new C2295541EmT("live"), false, false, 54), false, null, false, 0.0f, 0.0f, false, false, false, false, 2045);
        }
        return null;
    }

    @Override // X.AbstractC900130ZCu, com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchFeedBusinessFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        IMuteModeChangeListener muteListener;
        super.onDestroy();
        EventBusWrapper.unregister(this);
        this.v2.onDestroy();
        C1193130h2q.a.getClass();
        C1193130h2q.LJIIJ();
        if (SearchMuteExperiment.LIZ()) {
            MuteModeService muteModeService = MuteModeService.LIZIZ;
            C899820ZBp c899820ZBp = this.P1;
            if (c899820ZBp != null) {
                muteListener = c899820ZBp.getMuteListener();
            } else {
                muteListener = null;
            }
            muteModeService.removeMuteStatusChangeListener(muteListener);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchFeedBusinessFragment
    public final void initPresenter() {
        CachalotContext cachalotContext = this.s;
        CachalotContext cachalotContext2 = null;
        if (cachalotContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cachalotContext");
            cachalotContext = null;
        }
        this.y1 = new C0Z2M(cachalotContext);
        SearchGeneralFeedPresenter<?> searchGeneralFeedPresenterHW = hW();
        Intrinsics.checkNotNull(searchGeneralFeedPresenterHW, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchLiveGenearlFeedPresenter");
        CachalotContext cachalotContext3 = this.s;
        if (cachalotContext3 != null) {
            cachalotContext2 = cachalotContext3;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("cachalotContext");
        }
        searchGeneralFeedPresenterHW.bindModel(new C895770YyK(cachalotContext2));
        hW().LJJ(this);
        hW().d = this;
        SearchGeneralFeedPresenter<?> searchGeneralFeedPresenterHW2 = hW();
        searchGeneralFeedPresenterHW2.c = this;
        T t2 = searchGeneralFeedPresenterHW2.mModel;
        if (t2 != 0) {
            Intrinsics.checkNotNull(t2);
            InterfaceC898100Z4z interfaceC898100Z4z = searchGeneralFeedPresenterHW2.c;
            Intrinsics.checkNotNull(interfaceC898100Z4z);
            ((SearchGeneralFeedModel) t2).g = interfaceC898100Z4z.p();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchFeedBusinessFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        String enterSearchFrom;
        SearchIntermediateViewModel searchIntermediateViewModel;
        SearchIntermediateViewModel searchIntermediateViewModel2;
        NextLiveData<Integer> nextLiveDataYl1;
        Integer value;
        SearchEnterParam searchEnterParam;
        super.onPause();
        C881900Ybx c881900Ybx = this.g2;
        if (c881900Ybx != null) {
            c881900Ybx.j = false;
        }
        this.v2.onPause();
        SearchResultParam searchResultParam = this.c;
        if (searchResultParam != null && (searchEnterParam = searchResultParam.getSearchEnterParam()) != null) {
            enterSearchFrom = searchEnterParam.getEnterSearchFrom();
        } else {
            enterSearchFrom = null;
        }
        if ("search_order_center_ecom_live_channel".equals(enterSearchFrom) && (searchIntermediateViewModel = this.V1) != null && searchIntermediateViewModel.yl1() != null && (searchIntermediateViewModel2 = this.V1) != null && (nextLiveDataYl1 = searchIntermediateViewModel2.yl1()) != null && (value = nextLiveDataYl1.getValue()) != null && value.intValue() == 0) {
            this.v2.onPause();
            SearchMediaCenter.LIZ.LIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchFeedBusinessFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        SearchIntermediateViewModel searchIntermediateViewModel;
        NextLiveData<Integer> nextLiveDataYl1;
        Integer value;
        super.onResume();
        C881900Ybx c881900Ybx = this.g2;
        if (c881900Ybx != null) {
            c881900Ybx.j = true;
        }
        SearchIntermediateViewModel searchIntermediateViewModel2 = this.V1;
        if (searchIntermediateViewModel2 != null && searchIntermediateViewModel2.yl1() != null && (searchIntermediateViewModel = this.V1) != null && (nextLiveDataYl1 = searchIntermediateViewModel.yl1()) != null && (value = nextLiveDataYl1.getValue()) != null && value.intValue() == 0 && getUserVisibleHint()) {
            mW();
        }
        C878160YQh.LIZ.LIZ(null);
        if (getUserVisibleHint()) {
            lW(false);
        }
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [X.0Y3t, X.0YgR] */
    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchFeedBusinessFragment
    public final void PV() {
        Context context;
        super.PV();
        ?? r5 = new InterfaceC872300Y3t() { // from class: X.0YgR
            @Override // X.InterfaceC872300Y3t
            public final Object getAdapter() {
                return null;
            }

            @Override // X.InterfaceC872300Y3t
            public final String getIdentifier() {
                return "key_container_search_live";
            }

            @Override // X.InterfaceC872300Y3t
            public final Fragment getContainerFragment() {
                return this.a;
            }

            @Override // X.InterfaceC872300Y3t
            public final Context getContext() {
                return this.a.getActivity();
            }

            @Override // X.InterfaceC872300Y3t
            public final boolean isActive() {
                return this.a.isViewValid();
            }

            @Override // X.InterfaceC872300Y3t
            public final boolean M() {
                if (this.a.getLifecycle().getCurrentState() == Lifecycle.State.RESUMED && this.a.getUserVisibleHint()) {
                    return true;
                }
                return false;
            }
        };
        this.u2 = r5;
        a0 a0Var = new a0(new RecyclerViewAbstract() { // from class: X.0ZEC
            @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
            public final int LIZIZ() {
                return -1;
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
            public final int LIZLLL() {
                return -1;
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
            public final int LJII() {
                return 0;
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
            public final int LJIIIIZZ(int i) {
                return 0;
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
            public final int LJIILL() {
                return 0;
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
            public final int LJIIZILJ(int i) {
                return 0;
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
            public final boolean LJIJ() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
            public final void LJIJI(Runnable runnable) {
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
            public final boolean canScrollVertically() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
            public final int computeVerticalScrollOffset() {
                return 0;
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
            public final int getFirstVisibleItemPosition() {
                return -1;
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
            public final int getPaddingTop() {
                return 0;
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
            public final RecyclerView getRecyclerView() {
                return null;
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
            public final int LJIIJJI() {
                return RecyclerViewAbstract.DefaultImpls.getLastCompletelyVisibleItemPosition(this);
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
            public final Context getContext() {
                return RecyclerViewAbstract.DefaultImpls.getContext(this);
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
            public final int getOrientation() {
                return this.LIZ.NV().a0() ? 1 : 0;
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
            public final void LJI(OnScrollListenerOnce onScrollListenerOnce) {
                RecyclerViewAbstract.DefaultImpls.addOnScrollListenerOnce(this, onScrollListenerOnce);
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
            public final void LJIIL(w listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
            public final void LJ(Runnable runnable) {
                Intrinsics.checkNotNullParameter(runnable, "runnable");
                runnable.run();
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
            public final void LJIIIZ(a0.b runnable) {
                Intrinsics.checkNotNullParameter(runnable, "runnable");
                this.LIZ.NV().LJIIIZ(runnable);
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
            public final void LJIIJ(View.OnLayoutChangeListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                this.LIZ.NV().LJIIJ(listener);
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
            public final void LJIILIIL(C0ZIV listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                this.LIZ.NV().E(listener);
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
            public final void LJIILLIIL(final w listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                this.LIZ.NV().J(new C900590ZEo() { // from class: X.0ZEl
                    @Override // X.C900590ZEo, X.C0ZFA
                    public final void onScrollStateChanged(int i) {
                        listener.LIZ(i);
                    }

                    @Override // X.C900590ZEo, X.C0ZFA
                    public final void LIZIZ(int i, int i2) {
                        listener.LIZIZ(i, i2);
                    }
                });
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
            public final void LJIILJJIL(HashMap<Integer, Integer> map, Function0<Unit> function0) {
                RecyclerViewAbstract.DefaultImpls.LIZ(map, function0);
            }
        }, (t) null, (a0.c) null);
        this.p2 = a0Var;
        a0Var.LJIIIIZZ = C0Z2L.LIZ;
        Intrinsics.checkNotNull(a0Var);
        C884680YgR c884680YgR = this.u2;
        Intrinsics.checkNotNull(c884680YgR);
        C0YSS c0yss = new C0YSS(a0Var, c884680YgR, this);
        int i = C1220080hkJ.LIZ;
        View view = getView();
        Intrinsics.checkNotNull(view);
        C1220080hkJ.LIZJ((ViewGroup) view, c0yss);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(NV().b, R.id.cj);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = getView();
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        a0 a0Var2 = this.p2;
        Intrinsics.checkNotNull(a0Var2);
        C881900Ybx c881900Ybx = new C881900Ybx(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, a0Var2);
        a0 a0Var3 = this.p2;
        Intrinsics.checkNotNull(a0Var3);
        a0Var3.LJII = c881900Ybx;
        this.g2 = c881900Ybx;
        C876260YIz c876260YIz = new C876260YIz(r5, this, a0Var, this.V1);
        CachalotContext cachalotContext = NV().k;
        Intrinsics.checkNotNull(cachalotContext);
        cachalotContext.LIZIZ(C876260YIz.class, new ALambdaS852S0100000_21(c876260YIz, 567));
        CachalotContext cachalotContext2 = NV().k;
        Intrinsics.checkNotNull(cachalotContext2);
        cachalotContext2.LIZIZ(C0YJ1.class, new ALambdaS852S0100000_21(this, 568));
        if (C894520YwJ.LJ("live") && (context = getContext()) != null) {
            DynamicDocument dynamicDocumentLIZ = TabDynamicDocumentFactory.LIZ.LIZ(new C893280YuJ(null, "live", null, this, context, new C885570Yhs(null), false, false, null, 1989));
            this.T1 = dynamicDocumentLIZ;
            a0 a0Var4 = this.p2;
            Intrinsics.checkNotNullParameter(dynamicDocumentLIZ, "<this>");
            dynamicDocumentLIZ.LIZIZ(a0Var4, "extra_value_auto_play_manager");
            CachalotContext cachalotContext3 = NV().k;
            Intrinsics.checkNotNull(cachalotContext3);
            cachalotContext3.LIZIZ(DynamicDocument.class, new ALambdaS852S0100000_21(this, 569));
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchFeedBusinessFragment, X.C0Z77
    public final void WG(DmtStatusView dmtStatusView) {
        dmtStatusView.setPadding(0, 0, 0, (int) UIUtils.dip2Px(dmtStatusView.getContext(), 40.5f));
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchFeedBusinessFragment, X.C0Z53
    public final void K5(FeelGoodEntranceParams params) {
        com.bytedance.dux.common.live_data.NextLiveData<Boolean> nextLiveData;
        Intrinsics.checkNotNullParameter(params, "params");
        super.K5(params);
        C1163970gHo c1163970gHo = this.b2;
        if (c1163970gHo != null && (nextLiveData = c1163970gHo.a) != null) {
            nextLiveData.setValue(Boolean.TRUE);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchFeedBusinessFragment, X.C0Z77
    public final int eu(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return (int) UIUtils.dip2Px(view.getContext(), 120.0f);
    }

    @Override // X.AbstractC900130ZCu
    public final void jW(int i) {
        super.jW(i);
        Context context = getContext();
        if (context != null) {
            C1193130h2q.a.LIZLLL(C1165780gKj.LJIIIIZZ, context, this.L1);
        }
        this.L1 = false;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchFeedBusinessFragment
    public final void setBackground(View view) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.setBackground(view);
        ViewGroup viewGroup = this.v;
        if (viewGroup != null) {
            viewGroup.setBackgroundResource(R.color.BGPrimary);
        }
    }

    @Override // X.AbstractC900130ZCu, com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchFeedBusinessFragment, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (getUserVisibleHint()) {
            mW();
        } else {
            this.v2.onPause();
            SearchMediaCenter.LIZ.LIZ();
        }
        if (z) {
            lW(true);
        }
    }

    public static boolean kW(FeedModel feedModel) {
        JsonObject businessConfigJson;
        JsonObject asJsonObject;
        JsonElement jsonElement;
        BusinessConfig businessConfig;
        GlobalDoodleConfig globalDoodleConfig;
        boolean z = feedModel instanceof C898510Z6o;
        if (z) {
            C898510Z6o c898510Z6o = (C898510Z6o) feedModel;
            if (c898510Z6o != null && (businessConfig = c898510Z6o.c) != null && (globalDoodleConfig = businessConfig.getGlobalDoodleConfig()) != null) {
                return globalDoodleConfig.needRefreshWhenLoginStateChanged;
            }
            if (z && feedModel != null && (businessConfigJson = feedModel.getBusinessConfigJson()) != null && (asJsonObject = businessConfigJson.getAsJsonObject(MiPushMessage.KEY_EXTRA)) != null && (jsonElement = asJsonObject.get("login_need_refresh")) != null) {
                return jsonElement.getAsBoolean();
            }
            return false;
        }
        return false;
    }

    public final void lW(boolean z) {
        if (AccountProxyService.userService().isLogin() && this.x2) {
            if (!z) {
                this.h = "login_update";
            } else {
                this.h = "switch_tab";
            }
            aW(0, null);
            this.x2 = false;
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchFeedBusinessFragment
    public final void HV(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.HV(view);
        NV().A();
        CachalotContext cachalotContext = NV().k;
        Intrinsics.checkNotNull(cachalotContext);
        Intrinsics.checkNotNullParameter(cachalotContext, "<this>");
        cachalotContext.LIZJ("KEY_LIFECYCLE_OWNER", this);
        CachalotContext cachalotContext2 = NV().k;
        Intrinsics.checkNotNull(cachalotContext2);
        cachalotContext2.LIZIZ(C0YJ3.class, new ALambdaS852S0100000_21(this, 563));
        CachalotContext cachalotContext3 = NV().k;
        Intrinsics.checkNotNull(cachalotContext3);
        cachalotContext3.LIZIZ(C0YBP.class, new ALambdaS852S0100000_21(this, 564));
        CachalotContext cachalotContext4 = NV().k;
        Intrinsics.checkNotNull(cachalotContext4);
        cachalotContext4.LIZIZ(InterfaceC890040Yp5.class, new ALambdaS852S0100000_21(this, 565));
        CachalotContext cachalotContext5 = NV().k;
        Intrinsics.checkNotNull(cachalotContext5);
        cachalotContext5.LIZIZ(a0.class, new ALambdaS852S0100000_21(this, 566));
    }

    @Override // X.AbstractC900130ZCu, com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchFeedBusinessFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        EventBusWrapper.register(this);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            SearchIntermediateViewModel.Companion.getClass();
            this.V1 = SearchIntermediateViewModel.Companion.LIZIZ(activity);
            this.b2 = (C1163970gHo) ViewModelProviders.of(this).get(C1163970gHo.class);
        }
        if (getActivity() != null) {
            FragmentActivity activity2 = getActivity();
            Intrinsics.checkNotNull(activity2);
            ViewModelProvider viewModelProviderOf = ViewModelProviders.of(activity2);
            Intrinsics.checkNotNullExpressionValue(viewModelProviderOf, "of(...)");
            MutableLiveData<C1175280ga3> mutableLiveDataYk1 = ((C880430YZa) viewModelProviderOf.get(C880430YZa.class)).Yk1();
            FragmentActivity activity3 = getActivity();
            Intrinsics.checkNotNull(activity3);
            mutableLiveDataYk1.observe(activity3, new AObjectS159S0100000_21(this, 307));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00c5  */
    @org.greenrobot.eventbus.Subscribe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onVideoEvent(X.C21629419e5 r9) {
        /*
            r8 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.Object r1 = r9.LIZIZ
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.feed.model.Aweme
            r7 = 0
            if (r0 == 0) goto Lc2
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = (com.ss.android.ugc.aweme.feed.model.Aweme) r1
            if (r1 == 0) goto Lc2
            java.lang.String r4 = r1.getAid()
        L14:
            X.0ZF3 r0 = r8.NV()
            com.ss.ugc.android.cachalot.core.model.FeedModel r0 = r0.s
            if (r0 == 0) goto Lc1
            java.util.List r0 = r0.getFlatList()
            if (r0 == 0) goto Lc1
            java.util.Iterator r6 = r0.iterator()
        L26:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto Lc1
            java.lang.Object r2 = r6.next()
            com.ss.ugc.android.cachalot.core.model.FeedStructModel r2 = (com.ss.ugc.android.cachalot.core.model.FeedStructModel) r2
            com.ss.ugc.android.cachalot.core.model.BusinessDataItem r0 = r2.getBusinessDataItem()
            if (r0 == 0) goto L81
            java.lang.Object r5 = r0.getData()
        L3c:
            boolean r0 = r5 instanceof com.ss.android.ugc.aweme.discover.model.SearchLiveStruct
            r3 = 0
            if (r0 == 0) goto L83
            com.ss.android.ugc.aweme.discover.model.SearchLiveStruct r5 = (com.ss.android.ugc.aweme.discover.model.SearchLiveStruct) r5
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.getLiveAweme()
            if (r0 == 0) goto L59
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.getLiveAweme()
            if (r0 == 0) goto L7f
            java.lang.String r0 = r0.getAid()
        L53:
            boolean r0 = android.text.TextUtils.equals(r4, r0)
            if (r0 != 0) goto L6f
        L59:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.getReplayAweme()
            if (r0 == 0) goto L26
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.getReplayAweme()
            if (r0 == 0) goto L7d
            java.lang.String r0 = r0.getAid()
        L69:
            boolean r0 = android.text.TextUtils.equals(r4, r0)
            if (r0 == 0) goto L26
        L6f:
            boolean r0 = X.C00CO.LIZ
            boolean r0 = X.C00CO.LIZ
            if (r0 == 0) goto Lc5
            X.0ZF3 r0 = r8.NV()
            r0.v(r2, r3)
            return
        L7d:
            r0 = r7
            goto L69
        L7f:
            r0 = r7
            goto L53
        L81:
            r5 = r7
            goto L3c
        L83:
            boolean r0 = r5 instanceof com.ss.android.ugc.aweme.search.model.SearchDynamicPatch
            if (r0 == 0) goto L26
            com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch r5 = (com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch) r5
            java.util.List r0 = r5.getAwemeList()
            if (r0 == 0) goto L26
            java.util.List r1 = r5.getAwemeList()
            java.lang.String r0 = "getAwemeList(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            boolean r0 = r1.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L26
            java.util.List r0 = r5.getAwemeList()
            java.lang.Object r0 = r0.get(r3)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            java.lang.String r0 = r0.getAid()
            boolean r0 = android.text.TextUtils.equals(r4, r0)
            if (r0 == 0) goto L26
            boolean r0 = X.C00CO.LIZ
            boolean r0 = X.C00CO.LIZ
            if (r0 == 0) goto Lcd
            X.0ZF3 r0 = r8.NV()
            r0.v(r2, r3)
        Lc1:
            return
        Lc2:
            r4 = r7
            goto L14
        Lc5:
            X.0ZF3 r0 = r8.NV()
            r0.LJJIZ(r2)
            return
        Lcd:
            X.0ZF3 r0 = r8.NV()
            r0.LJJIZ(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchLiveFeedFragment.onVideoEvent(X.19e5):void");
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchFeedBusinessFragment, X.C0Z51
    public final void ED(boolean z, FeedModel data) {
        Intrinsics.checkNotNullParameter(data, "data");
        super.ED(z, data);
        this.x2 = kW(data);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchFeedBusinessFragment, X.C0Z51
    public final void NV0(boolean z, FeedModel data) throws JSONException {
        com.bytedance.dux.common.live_data.NextLiveData<Boolean> nextLiveData;
        Intrinsics.checkNotNullParameter(data, "data");
        C0Z2L.LIZIZ = true;
        super.NV0(z, data);
        this.x2 = kW(data);
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0YgS
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SearchIntermediateViewModel searchIntermediateViewModel = this.a.V1;
                if (searchIntermediateViewModel != null) {
                    Intrinsics.checkNotNull(searchIntermediateViewModel);
                    if (searchIntermediateViewModel.yl1() != null) {
                        SearchIntermediateViewModel searchIntermediateViewModel2 = this.a.V1;
                        Intrinsics.checkNotNull(searchIntermediateViewModel2);
                        Integer value = searchIntermediateViewModel2.yl1().getValue();
                        if (value == null || value.intValue() != 0) {
                            return;
                        }
                    }
                }
                a0 a0Var = this.a.p2;
                if (a0Var != null) {
                    a0Var.LJIJ();
                }
            }
        });
        C1163970gHo c1163970gHo = this.b2;
        if (c1163970gHo != null && (nextLiveData = c1163970gHo.a) != null) {
            nextLiveData.setValue(Boolean.FALSE);
        }
    }

    @Override // X.AbstractC900130ZCu, com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchFeedBusinessFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        AsyncVhManager<FeedStructModel> asyncVhManagerLLZZZIL;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            MutableLiveData<Integer> mutableLiveData = SearchStateViewModel.Yk1(activity).searchState;
            SearchObserver searchObserver = new SearchObserver();
            searchObserver.LIZ(new SearchStateListener() { // from class: X.0Yuz
                @Override // com.ss.android.ugc.aweme.discover.model.SearchStateListener
                public final /* synthetic */ void LIZIZ() {
                    SearchStateListener.CC.$default$onPageHidden(this);
                }

                @Override // com.ss.android.ugc.aweme.discover.model.SearchStateListener
                public final /* synthetic */ void onPageResume() {
                    SearchStateListener.CC.$default$onPageResume(this);
                }

                @Override // com.ss.android.ugc.aweme.discover.model.SearchStateListener
                public final void LIZ(boolean z) {
                    if (z) {
                        this.LIZ.mW();
                    } else {
                        this.LIZ.v2.onPause();
                        SearchMediaCenter.LIZ.LIZ();
                    }
                }
            });
            mutableLiveData.observe(this, searchObserver);
        }
        if (SearchLiveLynxAsyncRender.LIZ() && (asyncVhManagerLLZZZIL = NV().LLZZZIL()) != null) {
            asyncVhManagerLLZZZIL.LJFF();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchFeedBusinessFragment
    public final void RV(View view, Bundle bundle) throws Resources.NotFoundException {
        FrameLayout frameLayout;
        Intrinsics.checkNotNullParameter(view, "view");
        super.RV(view, bundle);
        DmtStatusView dmtStatusView = this.u;
        if (dmtStatusView != null) {
            dmtStatusView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtStatusView.getContext(), R.color.SDQuaternary));
        }
        Context context = getContext();
        if (context != null && (frameLayout = this.q) != null && ((Boolean) SearchMuteExperiment.LJ.getValue()).booleanValue() && this.P1 == null) {
            C899820ZBp c899820ZBp = new C899820ZBp(context, this);
            this.P1 = c899820ZBp;
            frameLayout.addView(c899820ZBp);
            C899820ZBp c899820ZBp2 = this.P1;
            if (c899820ZBp2 != null) {
                c899820ZBp2.LIZ(null, false);
            }
        }
    }
}
