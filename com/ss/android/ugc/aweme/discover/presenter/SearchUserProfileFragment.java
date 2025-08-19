package com.ss.android.ugc.aweme.discover.presenter;

import X.AbstractC1023460cdB;
import X.AbstractC1334170kiK;
import X.AbstractC874350YBq;
import X.C0YSV;
import X.C0YVS;
import X.C0YWN;
import X.C0Z54;
import X.C0Z5K;
import X.C0Z5N;
import X.C0Z5R;
import X.C0ZA5;
import X.C0ZC7;
import X.C1012910cMA;
import X.C1017830cU6;
import X.C1020100cXl;
import X.C1165780gKj;
import X.C1168140gOX;
import X.C1178580gfN;
import X.C1183110gmg;
import X.C1332540kfh;
import X.C1678910tgM;
import X.C16EO;
import X.C1EAQ;
import X.C562600LvD;
import X.C882630Yd8;
import X.C897160Z1j;
import X.C898200Z5j;
import X.InterfaceC1017820cU5;
import X.InterfaceC1017920cUF;
import X.InterfaceC1403770mWa;
import X.InterfaceC1477705jg;
import X.InterfaceC897190Z1m;
import X.InterfaceC898170Z5g;
import android.content.Context;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.app.ActivityOptionsCompat;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.discover.FixSearchListCrashSettings;
import com.ss.android.ugc.aweme.discover.absettings.SearchUserProfileEnterFromFix;
import com.ss.android.ugc.aweme.discover.model.SearchApiResult;
import com.ss.android.ugc.aweme.discover.model.SearchAwemeFeedList;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig;
import com.ss.android.ugc.aweme.discover.ui.SearchFragment;
import com.ss.android.ugc.aweme.experiment.ShowSearchIconIInProfilePageV3;
import com.ss.android.ugc.aweme.feed.bl.VideoPreLoadHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchResultClickMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.performance.JatoSearchTool;
import com.ss.android.ugc.aweme.search.performance.JatoTrigger;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.views.FpsRecyclerView;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public final class SearchUserProfileFragment extends C0ZC7<Aweme> implements InterfaceC1477705jg, InterfaceC1017920cUF, InterfaceC1017820cU5, InterfaceC898170Z5g {
    public C897160Z1j V1;
    public C898200Z5j b2;
    public ViewGroup g2;
    public final Lazy T1 = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 509));
    public final int p2 = 28;

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment
    public final int GV() {
        return -1;
    }

    @Override // X.InterfaceC1017820cU5
    public final void LJJIIZ() {
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment, X.C0Z56
    public final void Zj(GlobalDoodleConfig globalDoodleConfig) {
    }

    @Override // X.C0ZC7, com.ss.android.ugc.aweme.discover.ui.SearchFragment, com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/discover/presenter/SearchUserProfileFragment";
    }

    @Override // X.C0ZC7, com.ss.android.ugc.aweme.discover.ui.SearchFragment, com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SearchUserProfileFragment";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment
    public final void nW() {
    }

    @Override // X.InterfaceC1176160gbT
    public final String o2() {
        return "others_homepage";
    }

    @Override // X.InterfaceC1477705jg
    public final /* synthetic */ void onClickDiggItem(View view, Aweme aweme, int i) {
    }

    @Override // X.InterfaceC1477705jg
    public final /* synthetic */ void onClickWithType(View view, Aweme aweme, String str, int i) {
    }

    @Override // X.InterfaceC1017920cUF
    public final void preload() {
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        yW().onPause();
    }

    public final C1017830cU6 yW() {
        return (C1017830cU6) this.T1.getValue();
    }

    public SearchUserProfileFragment() {
        this.f = C1165780gKj.LIZJ;
    }

    @Override // X.InterfaceC1017920cUF
    public final boolean hasMore() {
        Object model = vW().getModel();
        Intrinsics.checkNotNull(model, "null cannot be cast to non-null type com.ss.android.ugc.aweme.common.presenter.BaseListModel<*, *>");
        return ((AbstractC1023460cdB) model).isHasMore();
    }

    @Override // X.C0ZC7, com.ss.android.ugc.aweme.discover.ui.SearchFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        vW().unBindView();
        yW().onDestroyView();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (getUserVisibleHint() && !C1678910tgM.LIZ()) {
            yW().onResume();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.ss.android.ugc.common.component.ComponentProvidor
    public final SparseArray<InterfaceC1403770mWa> registerComponents() {
        SparseArray<InterfaceC1403770mWa> sparseArrayRegisterComponents = super.registerComponents();
        Intrinsics.checkNotNullExpressionValue(sparseArrayRegisterComponents, "registerComponents(...)");
        sparseArrayRegisterComponents.append(C1012910cMA.LIZIZ, yW());
        return sparseArrayRegisterComponents;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment
    public final void initAdapter() {
        Object objLLI = yW().LLI();
        Intrinsics.checkNotNull(objLLI, "null cannot be cast to non-null type com.ss.android.ugc.aweme.common.adapter.BaseAdapter<com.ss.android.ugc.aweme.feed.model.Aweme>");
        BaseAdapter<D> baseAdapter = (BaseAdapter) objLLI;
        Intrinsics.checkNotNullParameter(baseAdapter, "<set-?>");
        this.T = baseAdapter;
        C1020100cXl c1020100cXl = yW().h;
        Intrinsics.checkNotNullExpressionValue(c1020100cXl, "getCellFeedAdapterWrapper(...)");
        this.U = c1020100cXl;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment, X.InterfaceC1512505pI
    public final void loadMore() {
        InterfaceC897190Z1m interfaceC897190Z1m;
        if (!hasMore()) {
            Object model = vW().getModel();
            if ((model instanceof InterfaceC897190Z1m) && (interfaceC897190Z1m = (InterfaceC897190Z1m) model) != null && interfaceC897190Z1m.LIZ()) {
                Lv();
                return;
            }
            return;
        }
        super.loadMore();
    }

    @Override // X.InterfaceC898170Z5g
    public final void Lv() {
        if (this.b2 == null) {
            this.b2 = new C898200Z5j(this, yW());
        }
        C898200Z5j c898200Z5j = this.b2;
        if (c898200Z5j != null) {
            if (c898200Z5j.c == null) {
                C0Z54 c0z54 = new C0Z54();
                c0z54.LJJ(c898200Z5j);
                c0z54.LJJLIIIJ(c898200Z5j);
                c0z54.LJJJJL(c898200Z5j.b);
                C0Z5R c0z5r = new C0Z5R() { // from class: X.0Z1u
                    @Override // X.AbstractC897200Z1n
                    public final void LJJ(C897230Z1q<SearchAwemeFeedList> request, boolean z) throws JSONException {
                        SearchEnterParam searchEnterParam;
                        Intrinsics.checkNotNullParameter(request, "request");
                        if (((Boolean) SearchUserProfileEnterFromFix.LIZ.getValue()).booleanValue()) {
                            SearchResultParam searchResultParamLJJJJI = LJJJJI();
                            if (searchResultParamLJJJJI != null) {
                                searchEnterParam = searchResultParamLJJJJI.getSearchEnterParam();
                            } else {
                                searchEnterParam = null;
                            }
                            if (C1168140gOX.LJIIIZ(searchEnterParam)) {
                                request.c.LJIJ("personal_homepage");
                            }
                        }
                        super.LJJ(request, z);
                    }
                };
                c898200Z5j.c = c0z5r;
                c0z54.bindModel(c0z5r);
            }
            C0Z5R c0z5r2 = c898200Z5j.c;
            if (c0z5r2 != null && !c0z5r2.isLoading()) {
                c898200Z5j.a.AW(true);
                c0z5r2.LJJLIIIJLLLLLLLZ(c898200Z5j.a.d);
                c0z5r2.LJIJJ();
                C0Z5K c0z5k = new C0Z5K(1);
                String keyword = c898200Z5j.a.zV();
                Intrinsics.checkNotNullParameter(keyword, "keyword");
                c0z5k.LIZ.LIZIZ = keyword;
                Intrinsics.checkNotNull(c0z5k, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.discover.presenter.SearchCommonPassRequestParam.Builder");
                c0z5k.LIZ.LIZJ = 11;
                Intrinsics.checkNotNull(c0z5k, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.discover.presenter.SearchCommonPassRequestParam.Builder");
                C0Z5N c0z5n = c0z5k.LIZ;
                c0z5n.LJIIJ = 1;
                c0z5n.LJIIJJI = c0z5r2.option;
                c0z5n.LJIIIZ = false;
                Intrinsics.checkNotNull(c0z5k, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.discover.presenter.SearchCommonPassRequestParam.Builder");
                c0z5r2.LJJZZI(c0z5k.LIZ, true);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment
    public final void initPresenter() {
        String authorId;
        String searchStyle;
        int index;
        Map<String, String> map;
        String str;
        SearchEnterParam searchEnterParam;
        this.L1 = new C0Z54<C897160Z1j>() { // from class: X.0Z5f
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C0Z54
            public final boolean LJJJLZIJ() {
                T t2;
                GlobalDoodleConfig globalDoodleConfig;
                boolean z;
                InterfaceC898170Z5g interfaceC898170Z5g;
                boolean z2;
                K k = this.mView;
                if (k != 0 && (t2 = this.mModel) != 0) {
                    C0XH9 c0xh9 = (C0XH9) k;
                    C897160Z1j c897160Z1j = (C897160Z1j) t2;
                    int listQueryType = c897160Z1j.getListQueryType();
                    SearchApiResult searchApiResult = (SearchApiResult) c897160Z1j.getData();
                    if (searchApiResult != null && (globalDoodleConfig = searchApiResult.getGlobalDoodleConfig()) != null) {
                        boolean zLIZ = C1020003s3.LIZ(c897160Z1j.b, "aweme_viewed_video");
                        if ((zLIZ && !C2397761Imx.LIZIZ.hasViewHistoryPermission()) || globalDoodleConfig.jumpGeneral == 0) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (listQueryType != 1) {
                            if (listQueryType != 2) {
                                if ((listQueryType == 4 || listQueryType == 6) && (!c897160Z1j.isHasMore() || ((AbstractC1023460cdB) this.mModel).isNewDataEmpty())) {
                                    c897160Z1j.LJJLL();
                                    return false;
                                }
                            } else if (((AbstractC1023460cdB) this.mModel).isNewDataEmpty()) {
                                c897160Z1j.LJJLL();
                                return false;
                            }
                        } else if ((c0xh9 instanceof InterfaceC898170Z5g) && (interfaceC898170Z5g = (InterfaceC898170Z5g) c0xh9) != null) {
                            boolean zIsDataEmpty = c897160Z1j.isDataEmpty();
                            interfaceC898170Z5g.cR(globalDoodleConfig.homeText, c897160Z1j.LJJIJIL(), zIsDataEmpty, z);
                            if (z && (zIsDataEmpty || !c897160Z1j.isHasMore())) {
                                c897160Z1j.LJJLL();
                                if (zIsDataEmpty) {
                                    if ((zLIZ && !C2397761Imx.LIZIZ.hasViewHistoryPermission()) || globalDoodleConfig.showRecommendation != 1 || ShowSearchIconIInProfilePageV3.LIZIZ()) {
                                        z2 = false;
                                    } else {
                                        z2 = true;
                                    }
                                    c0xh9.onRefreshResult(c897160Z1j.getItems(), false);
                                    if (z2) {
                                        c897160Z1j.d = true;
                                        interfaceC898170Z5g.Lv();
                                        return true;
                                    }
                                    return true;
                                }
                            }
                        }
                    }
                }
                return false;
            }
        };
        vW().LJJ(this);
        vW().LJJLIIIJ(this);
        vW().LJJJJL(yW());
        SearchEnterParam searchEnterParamLJIJJLI = C1168140gOX.LJIJJLI(getActivity());
        String str2 = "";
        if (searchEnterParamLJIJJLI == null || (authorId = searchEnterParamLJIJJLI.getAuthorId()) == null) {
            authorId = "";
        }
        SearchEnterParam searchEnterParamLJIJJLI2 = C1168140gOX.LJIJJLI(getActivity());
        String authorId2 = null;
        if (searchEnterParamLJIJJLI2 != null) {
            searchStyle = searchEnterParamLJIJJLI2.getSearchStyle();
        } else {
            searchStyle = null;
        }
        if (Intrinsics.areEqual(searchStyle, "history")) {
            str2 = "aweme_viewed_video";
        } else {
            C0ZA5 c0za5 = C0ZA5.LIZ;
            SearchResultParam searchResultParam = this.c;
            if (searchResultParam != null) {
                index = searchResultParam.getIndex();
            } else {
                index = 0;
            }
            IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
            SearchResultParam searchResultParam2 = this.c;
            if (searchResultParam2 != null && (searchEnterParam = searchResultParam2.getSearchEnterParam()) != null) {
                authorId2 = searchEnterParam.getAuthorId();
            }
            boolean zIsMe = iAccountUserServiceUserService.isMe(authorId2);
            c0za5.getClass();
            List listLIZ = C0ZA5.LIZ(zIsMe);
            if (index >= 0 && index < listLIZ.size() && (map = ((TabFeedModel) listLIZ.get(index)).extra) != null && (str = map.get("search_channel")) != null) {
                str2 = str;
            }
        }
        this.V1 = new C897160Z1j(authorId, str2);
        C0Z54<?> c0z54VW = vW();
        Intrinsics.checkNotNull(c0z54VW, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.presenter.SearchBasePresenter<com.ss.android.ugc.aweme.discover.presenter.SearchUserProfileModel>");
        c0z54VW.bindModel(this.V1);
    }

    public final void zW(List list) {
        if (list == null) {
            return;
        }
        yW().onLoadMoreResult(list, false);
    }

    public final void AW(boolean z) {
        if (z) {
            DmtStatusView mStatusView = getMStatusView();
            if (mStatusView != null) {
                mStatusView.showLoading();
                return;
            }
            return;
        }
        DmtStatusView mStatusView2 = getMStatusView();
        if (mStatusView2 == null) {
            return;
        }
        mStatusView2.reset();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment
    public final void hW(SearchResultParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        super.hW(param);
        C1017830cU6 c1017830cU6YW = yW();
        c1017830cU6YW.q = param;
        C882630Yd8 c882630Yd8 = c1017830cU6YW.r;
        if (c882630Yd8 != null) {
            c882630Yd8.I = param;
        }
    }

    @Override // X.InterfaceC1017920cUF
    public final void handleHasMore(boolean z) {
        C1017830cU6 c1017830cU6YW = yW();
        if (z) {
            c1017830cU6YW.r.resetLoadMoreState();
        } else {
            c1017830cU6YW.r.LLLLLLLLLL();
        }
    }

    @Override // X.C0ZC7
    public final void wW(int i) {
        vW().sendRequest(1, Integer.valueOf(i));
    }

    @Override // X.C0ZC7, com.ss.android.ugc.aweme.discover.ui.SearchFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        SearchResultParam searchResultParamLIZ;
        SearchEnterParam searchEnterParam;
        super.onCreate(bundle);
        Context context = getContext();
        if (context != null) {
            searchResultParamLIZ = C0YWN.LIZ(context);
        } else {
            searchResultParamLIZ = null;
        }
        if (searchResultParamLIZ != null) {
            searchEnterParam = searchResultParamLIZ.getSearchEnterParam();
        } else {
            searchEnterParam = null;
        }
        if (C1168140gOX.LJIIIZ(searchEnterParam)) {
            BtmSDK.INSTANCE.registerBtmPageOnCreate(this, "a1128.b352486.c0.d0", (String) null);
        } else {
            BtmSDK.INSTANCE.registerBtmPageOnCreate(this, "a1128.b503927.c0.d0", (String) null);
        }
    }

    @Override // X.C0ZC7, com.ss.android.ugc.aweme.discover.ui.SearchFragment, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        yW().setUserVisibleHint(z);
        if (!z) {
            C1332540kfh c1332540kfh = yW().c;
            if (c1332540kfh != null) {
                c1332540kfh.LIZIZ();
                return;
            }
            return;
        }
        C1017830cU6 c1017830cU6YW = yW();
        if (c1017830cU6YW.isViewValid()) {
            int childCount = c1017830cU6YW.f.getChildCount();
            for (int i = 0; i < childCount; i++) {
                RecyclerView.ViewHolder childViewHolder = c1017830cU6YW.f.getChildViewHolder(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(c1017830cU6YW.f, i));
                if (childViewHolder.getItemViewType() == 0) {
                    AbstractC874350YBq abstractC874350YBq = (AbstractC874350YBq) childViewHolder;
                    if (!abstractC874350YBq.t2()) {
                        abstractC874350YBq.q2();
                        abstractC874350YBq.u2();
                    }
                }
            }
        }
        c1017830cU6YW.LLIIIL(false);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment, X.C0XH9
    public final void onLoadLatestResult(List<? extends Aweme> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        yW().onLoadMoreResult(list, z);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment, X.C0XH9
    public final void onLoadMoreResult(List<? extends Aweme> list, boolean z) {
        yW().onLoadMoreResult(list, z);
        C1183110gmg.LIZ.LJFF(this.d);
        View view = getView();
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0ZAj
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1183110gmg c1183110gmg = C1183110gmg.LIZ;
                    C1183120gmh c1183120gmhLIZLLL = C1183110gmg.LIZLLL(this.a.d);
                    c1183120gmhLIZLLL.LJIIIIZZ();
                    c1183120gmhLIZLLL.LJ();
                    c1183120gmhLIZLLL.LJFF(0);
                    c1183120gmhLIZLLL.LIZLLL();
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment, X.C0XH9
    public final void onRefreshResult(final List<? extends Aweme> list, final boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (!isViewValid()) {
            return;
        }
        if (!list.isEmpty()) {
            TransmitHandler transmitHandler = JatoSearchTool.LIZ;
            JatoSearchTool.LIZ(new int[]{2, 8, 16, 1}, 1000L, JatoTrigger.ON_REFRESH);
        }
        if (((Boolean) FixSearchListCrashSettings.LIZ.getValue()).booleanValue()) {
            if (getMRecyclerView() != null) {
                yW().onRefreshResult(list, z);
                SearchFragment.jW(this);
                oW(false);
            }
        } else {
            RecyclerView mRecyclerView = getMRecyclerView();
            if (mRecyclerView != null) {
                TimonTransmit.android_view_View_post(mRecyclerView, new Runnable() { // from class: X.0Z5m
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.yW().onRefreshResult(list, z);
                        SearchFragment.jW(this.a);
                        this.a.oW(false);
                    }
                });
            }
        }
        DmtStatusView mStatusView = getMStatusView();
        if (mStatusView != null) {
            mStatusView.reset();
        }
        fW(true);
        scrollToTop();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment
    public final void WV(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        initStatusView();
        yW().onViewCreated(view, bundle);
        initAdapter();
        OV().b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060198);
        yW().p = this.p2;
        C1017830cU6 c1017830cU6YW = yW();
        C0YVS c0yvs = new C0YVS();
        RecyclerView recyclerView = c1017830cU6YW.f;
        if (recyclerView != null) {
            recyclerView.addOnScrollListener(c0yvs);
        }
        Object obj = yW().g;
        if (obj != null) {
            ((AbstractC1334170kiK) obj).o = this;
        }
        yW().l = this;
        C1017830cU6 c1017830cU6YW2 = yW();
        RecyclerView recyclerView2 = c1017830cU6YW2.f;
        if (recyclerView2 != null && (recyclerView2 instanceof FpsRecyclerView)) {
            ((FpsRecyclerView) recyclerView2).setLabel("");
        }
        FpsMonitorFactory.LIZ("").startRecyclerView(c1017830cU6YW2.f);
        C882630Yd8 c882630Yd8 = c1017830cU6YW2.r;
        if (c882630Yd8 != null) {
            c882630Yd8.j = "";
        }
        ((View) this.f9486J.getValue()).setBackground(null);
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xci);
        this.g2 = viewGroup;
        if (viewGroup != null) {
            viewGroup.setBackground(null);
        }
        this.w = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lwo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v37, types: [T, java.lang.String] */
    @Override // X.InterfaceC1477705jg
    public final void onClick(View view, final Aweme aweme, String label) {
        String str;
        String str2;
        SearchResultParam searchResultParamLIZ;
        SearchEnterParam searchEnterParam;
        SearchEnterParam searchEnterParam2;
        int iLJJIJIIJIL;
        SearchCommonMobParam searchCommonMobParamLIZ;
        SearchCommonMobParam searchCommonMobParamLIZ2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(label, "label");
        if (!NoDoubleClickUtils.isDoubleClick(view) && aweme != null && getActivity() != null) {
            Object model = vW().getModel();
            Intrinsics.checkNotNull(model, "null cannot be cast to non-null type com.ss.android.ugc.aweme.common.presenter.BaseListModel<*, *>");
            C562600LvD.LIZ = (AbstractC1023460cdB) model;
            C1178580gfN c1178580gfN = C1178580gfN.LIZ;
            ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = c1178580gfN.LIZ();
            SearchEnterParam searchEnterParam3 = null;
            if (iSearchCommonMobParamProviderLIZ != null && (searchCommonMobParamLIZ2 = iSearchCommonMobParamProviderLIZ.LIZ()) != null) {
                str = searchCommonMobParamLIZ2.LIZ;
            } else {
                str = null;
            }
            ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ2 = c1178580gfN.LIZ();
            if (iSearchCommonMobParamProviderLIZ2 != null && (searchCommonMobParamLIZ = iSearchCommonMobParamProviderLIZ2.LIZ()) != null) {
                str2 = searchCommonMobParamLIZ.LIZIZ;
            } else {
                str2 = null;
            }
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = "";
            final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            objectRef2.element = "";
            Context context = getContext();
            if (context != null) {
                searchResultParamLIZ = C0YWN.LIZ(context);
            } else {
                searchResultParamLIZ = null;
            }
            if (searchResultParamLIZ != null) {
                searchEnterParam = searchResultParamLIZ.getSearchEnterParam();
            } else {
                searchEnterParam = null;
            }
            if (C1168140gOX.LJIIIZ(searchEnterParam)) {
                C0ZA5.LIZ.getClass();
                List listLIZ = C0ZA5.LIZ(true);
                ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ3 = c1178580gfN.LIZ();
                if (iSearchCommonMobParamProviderLIZ3 != null) {
                    iLJJIJIIJIL = iSearchCommonMobParamProviderLIZ3.LJJIJIIJIL();
                } else {
                    iLJJIJIIJIL = 0;
                }
                String tabType = ((TabFeedModel) listLIZ.get(iLJJIJIIJIL)).getTabType();
                Intrinsics.checkNotNull(tabType);
                objectRef.element = C0ZA5.LIZIZ(tabType);
                objectRef2.element = "personal_homepage";
            } else {
                if (searchResultParamLIZ != null) {
                    searchEnterParam2 = searchResultParamLIZ.getSearchEnterParam();
                } else {
                    searchEnterParam2 = null;
                }
                if (C1168140gOX.LJIIL(searchEnterParam2)) {
                    objectRef.element = "others_homepage_work";
                    objectRef2.element = "others_homepage";
                } else {
                    if (searchResultParamLIZ != null) {
                        searchEnterParam3 = searchResultParamLIZ.getSearchEnterParam();
                    }
                    if (C1168140gOX.LJIIZILJ(searchEnterParam3)) {
                        objectRef.element = "personal_homepage_history";
                        objectRef2.element = "personal_homepage";
                    }
                }
            }
            Bundle bundle = new Bundle();
            bundle.putString("id", aweme.getAid());
            bundle.putString("refer", (String) objectRef2.element);
            bundle.putString("previous_page", (String) objectRef2.element);
            bundle.putString("video_from", "from_search");
            bundle.putInt("profile_enterprise_type", aweme.getEnterpriseType());
            bundle.putInt("page_type", this.p2);
            bundle.putString("search_keyword", zV());
            bundle.putString("search_result_id", C16EO.LIZIZ(aweme));
            bundle.putString("search_id", str);
            bundle.putString("search_page", (String) objectRef.element);
            C1EAQ c1eaqLIZ = ActivityOptionsCompat.LIZ(view, view.getWidth(), view.getHeight());
            Intrinsics.checkNotNullExpressionValue(c1eaqLIZ, "makeClipRevealAnimation(...)");
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getActivity(), "//aweme/detail");
            smartRouteBuildRoute.withParam(bundle);
            smartRouteBuildRoute.withBundleAnimation(c1eaqLIZ.toBundle());
            smartRouteBuildRoute.open();
            VideoPreLoadHelper.LIZ(aweme);
            C0YSV.LJFF(aweme.awemePosition, 0L, view, aweme, (String) objectRef2.element, str2, "", "", "", (String) objectRef.element, str, "", "");
            final String str3 = str2;
            final String str4 = str;
            Task.callInBackground(new Callable() { // from class: X.0YEB
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    String str5;
                    SearchResultClickMobEvent searchResultClickMobEvent = new SearchResultClickMobEvent(null);
                    searchResultClickMobEvent.LJJIJIIJI(objectRef2.element);
                    searchResultClickMobEvent.LJJLIIIJL(C1972707hK.LIZ.LIZIZ(aweme.getRequestId()));
                    searchResultClickMobEvent.LJJZ(str3);
                    searchResultClickMobEvent.LJJZZI(objectRef.element);
                    searchResultClickMobEvent.LJLLI("0");
                    searchResultClickMobEvent.LJZ(UGCMonitor.TYPE_VIDEO);
                    searchResultClickMobEvent.LJJLIIJ(Integer.valueOf(aweme.awemePosition));
                    searchResultClickMobEvent.LJJLIIIJ(aweme.getRequestId());
                    searchResultClickMobEvent.LJJI("button_type", "click_info");
                    C897160Z1j c897160Z1j = this.V1;
                    if (c897160Z1j != null && c897160Z1j.LIZ()) {
                        str5 = "recommend";
                    } else {
                        str5 = "";
                    }
                    searchResultClickMobEvent.LJJI("with_feature", str5);
                    Intrinsics.checkNotNull(searchResultClickMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent");
                    searchResultClickMobEvent.LJLI(C16EO.LIZIZ(aweme));
                    searchResultClickMobEvent.LJJLL(str4);
                    searchResultClickMobEvent.post();
                    return null;
                }
            });
        }
    }

    @Override // X.InterfaceC898170Z5g
    public final void cR(String str, String str2, boolean z, boolean z2) {
        C882630Yd8 c882630Yd8;
        Context context;
        int i;
        BaseAdapter<Aweme> baseAdapterOV = OV();
        if ((baseAdapterOV instanceof C882630Yd8) && (c882630Yd8 = (C882630Yd8) baseAdapterOV) != null && (context = getContext()) != null) {
            if (z2) {
                Boolean boolValueOf = Boolean.valueOf(z);
                View frameLayout = c882630Yd8.x;
                if (frameLayout instanceof FrameLayout) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) frameLayout);
                } else {
                    frameLayout = new FrameLayout(context);
                    c882630Yd8.LLLZ(frameLayout);
                }
                LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
                if (boolValueOf.booleanValue()) {
                    i = R.layout.__res_0x7f0d307d;
                } else {
                    i = R.layout.__res_0x7f0d307c;
                }
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, i, c882630Yd8.L.f, false);
                textView.setText(str);
                ((ViewGroup) frameLayout).addView(textView);
                c882630Yd8.I.setKeyword(str2);
                return;
            }
            c882630Yd8.LLLLZLLLI();
        }
    }
}
