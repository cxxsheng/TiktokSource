package com.ss.android.ugc.aweme.discover.commodity.registry;

import X.C900840ZFn;
import X.InterfaceC1170300gS1;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.discover.absettings.SearchAmbientRefactorAB;
import com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment;
import com.ss.android.ugc.aweme.discover.commodity.absettings.SearchDynamicGuaranteeCommodity;
import com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse;
import com.ss.android.ugc.aweme.discover.commodity.helper.SearchCommodityAutoPlayConfig;
import com.ss.android.ugc.aweme.discover.commodity.optimize.ISearchCommodityRequest;
import com.ss.android.ugc.aweme.discover.model.ISearchBusinessModel;
import com.ss.android.ugc.aweme.framework.ITabFeed;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.helper.ambient.ScrollBackgroundManager;
import com.ss.android.ugc.aweme.helper.ambient.ScrollHeadBgHelper;
import com.ss.android.ugc.aweme.helper.ambient.TabInfo;
import com.ss.android.ugc.aweme.helper.ambient.searchbox.SearchBoxHeaderAmbientHelper;
import com.ss.android.ugc.aweme.search.IPageModuleRegistry;
import com.ss.android.ugc.aweme.search.activity.SearchResultForCommodityActivity;
import com.ss.android.ugc.aweme.search.common.ECHybridSearchResultFragment;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.search.mob.ISearchResultSessionFinishMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchResultBackSearchSessionMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchResultSessionFinishMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.op.tasks.SearchBulletResourceLoaderTask;
import com.ss.android.ugc.aweme.search.utils.SearchCommonTools;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes20.dex */
public final class SearchCommodityPageModuleRegistry implements IPageModuleRegistry {
    public static volatile SearchCommodityPageModuleRegistry LIZ;

    public static SearchCommodityPageModuleRegistry LIZIZ() {
        if (LIZ == null) {
            synchronized (SearchCommodityPageModuleRegistry.class) {
                if (LIZ == null) {
                    LIZ = new SearchCommodityPageModuleRegistry();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.IPageModuleRegistry
    public final void LIZ() {
        C900840ZFn tabFeedProviderRegister = C900840ZFn.LIZ;
        Intrinsics.checkNotNullParameter(tabFeedProviderRegister, "tabFeedProviderRegister");
        tabFeedProviderRegister.LIZIZ(new InterfaceC1170300gS1() { // from class: X.0ZKD
            @Override // X.InterfaceC1170300gS1
            public final int getFeedType() {
                return 8;
            }

            @Override // X.InterfaceC1170300gS1
            public final ITabFeed LIZ(TabFeedModel tabFeedModel, FragmentActivity fragmentActivity) {
                ECHybridSearchResultFragment eCHybridSearchResultFragmentLJJLJ;
                Intrinsics.checkNotNullParameter(tabFeedModel, "tabFeedModel");
                if (fragmentActivity instanceof SearchResultForCommodityActivity) {
                    return new SearchGridCommodityFragment();
                }
                if (ABManager.getInstance().getIntValue(true, "ec_search_srp_replace", 31744, 0) == 1) {
                    EcommerceService.LIZ.getClass();
                    EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
                    if (ecommerceServiceLIZIZ != null && (eCHybridSearchResultFragmentLJJLJ = ecommerceServiceLIZIZ.LJJLJ()) != null) {
                        return eCHybridSearchResultFragmentLJJLJ;
                    }
                    return new SearchGridCommodityFragment();
                }
                return new SearchGridCommodityFragment();
            }
        });
        tabFeedProviderRegister.LIZIZ(new InterfaceC1170300gS1() { // from class: X.0glT
            @Override // X.InterfaceC1170300gS1
            public final int getFeedType() {
                return 17;
            }

            @Override // X.InterfaceC1170300gS1
            public final ITabFeed LIZ(TabFeedModel tabFeedModel, FragmentActivity fragmentActivity) {
                Intrinsics.checkNotNullParameter(tabFeedModel, "tabFeedModel");
                return new SearchGridCommodityFragment() { // from class: X.0ZJg
                    @Override // com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment
                    public final int QW() {
                        return R.color.__res_0x7f061866;
                    }

                    @Override // com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment
                    public final int UW() {
                        return R.drawable.__res_0x7f081b83;
                    }

                    @Override // com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment
                    public final String VW() {
                        return "ecommerce_live";
                    }

                    @Override // com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment, com.ss.android.ugc.aweme.discover.commodity.SearchBaseCommodityFragment, com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                    public final String getSceneFullName() {
                        return "com/ss/android/ugc/aweme/discover/commodity/fragment/SearchLiveCommodityFragment";
                    }

                    @Override // com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment, com.ss.android.ugc.aweme.discover.commodity.SearchBaseCommodityFragment, com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                    public final String getSceneSimpleName() {
                        return "SearchLiveCommodityFragment";
                    }

                    @Override // com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment
                    public final String getTabType() {
                        return "ecom_live";
                    }

                    @Override // com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment
                    public final String hX() {
                        return "search_live_commodity";
                    }

                    @Override // com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment, X.InterfaceC1176160gbT
                    public final String o2() {
                        return "ecommerce_live";
                    }

                    @Override // com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment
                    public final Fragment qS() {
                        return this;
                    }

                    @Override // com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment
                    public final void zX() {
                        C1193130h2q.a.getClass();
                        C1193130h2q.LJIIJ();
                    }

                    @Override // com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment, com.ss.android.ugc.aweme.discover.commodity.SearchBaseCommodityFragment
                    public final int JV() {
                        int i = 0;
                        for (Object obj : WV()) {
                            int i2 = i + 1;
                            if (i < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            Integer num = ((TabFeedModel) obj).feedType;
                            if (num != null && num.intValue() == 17) {
                                return i;
                            }
                            i = i2;
                        }
                        return -1;
                    }

                    @Override // com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment
                    public final SearchCommodityAutoPlayConfig TW() {
                        return new SearchCommodityAutoPlayConfig(0.0f, 0.0f, 0.66f, 0.7f, 5000L, 10.0f, 5000L, 5000L, CollectionsKt__CollectionsJVMKt.listOf("toutiao_article"), 0.5f, 1, CollectionsKt__CollectionsKt.emptyList(), null);
                    }

                    @Override // com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment
                    public final void preloadLynxCard() {
                        boolean z;
                        Context context = getContext();
                        if (context != null) {
                            C1193130h2q c1193130h2q = C1193130h2q.a;
                            if (!this.t4 && !this.u4) {
                                z = false;
                            } else {
                                z = true;
                            }
                            c1193130h2q.LIZLLL(167, context, z);
                        }
                        if (C01B0.LIZ()) {
                            if (this.t4) {
                                this.u4 = true;
                                this.t4 = false;
                                return;
                            } else if (this.u4) {
                                this.u4 = false;
                                return;
                            } else {
                                this.t4 = false;
                                return;
                            }
                        }
                        this.t4 = false;
                    }

                    @Override // com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment, com.ss.android.ugc.aweme.discover.commodity.SearchBaseCommodityFragment
                    public final void initPresenter() {
                        FilterViewModel filterViewModelLIZIZ = C1187770guC.LIZIZ(this);
                        this.J4 = filterViewModelLIZIZ;
                        if (filterViewModelLIZIZ != null) {
                            filterViewModelLIZIZ.C = true;
                        }
                        this.u = new C1181900gkj();
                        C0Z55<?> c0z55PV = PV();
                        Intrinsics.checkNotNull(c0z55PV, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityPresenter");
                        C0ZJR c0zjr = new C0ZJR() { // from class: X.0ZJS
                            @Override // X.C0ZJR
                            public final int LJJIJL() {
                                return 17;
                            }

                            @Override // X.C0ZJR, X.AbstractC1023460cdB
                            public final void refreshList(Object... params) throws JSONException {
                                String enterFromSecond;
                                Intrinsics.checkNotNullParameter(params, "params");
                                C1184950gpe.LIZJ(17, this.b, LJIJJ(params), true, false);
                                String strLJIJJ = LJIJJ(params);
                                String str = this.i;
                                String strLJJ = LJJ();
                                int iLJJIJIL = C0ZJR.LJJIJIL(params);
                                String str2 = this.q;
                                SearchEnterParam searchEnterParam = this.l;
                                if (searchEnterParam != null) {
                                    enterFromSecond = searchEnterParam.getEnterFromSecond();
                                } else {
                                    enterFromSecond = null;
                                }
                                LJJJJIZL(strLJIJJ, 0, str, strLJJ, null, iLJJIJIL, str2, enterFromSecond);
                                this.k = 1;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // X.C0ZJR, X.AbstractC1023460cdB
                            public final void loadMoreList(Object... params) throws JSONException {
                                String enterFromSecond;
                                Intrinsics.checkNotNullParameter(params, "params");
                                C1184950gpe.LIZJ(17, this.b, LJIJJ(params), false, false);
                                int cursor = ((SearchCommodityAggregateResponse) this.mData).getCursor();
                                this.k = 1;
                                String strLJIJJ = LJIJJ(params);
                                String str = this.i;
                                String strLJJ = LJJ();
                                String strLJJI = LJJI();
                                int iLJJIJIL = C0ZJR.LJJIJIL(params);
                                String str2 = this.q;
                                SearchEnterParam searchEnterParam = this.l;
                                if (searchEnterParam != null) {
                                    enterFromSecond = searchEnterParam.getEnterFromSecond();
                                } else {
                                    enterFromSecond = null;
                                }
                                LJJJJIZL(strLJIJJ, cursor, str, strLJJ, strLJJI, iLJJIJIL, str2, enterFromSecond);
                            }

                            public final void LJJJJIZL(String str, int i, String str2, String str3, String str4, int i2, String str5, String str6) {
                                ISearchCommodityRequest iSearchCommodityRequestLJJIIZI = C0ZJR.LJJIIZI(this, i, 1, str, str2, str3, str4, i2, str5, str6, null, null, null, null, Integer.valueOf(C0ZJW.LIZ()), null, 24064);
                                Task<BaseResponse> taskLIZ = iSearchCommodityRequestLJJIIZI.LIZ("ecom_live", null);
                                this.c = iSearchCommodityRequestLJJIIZI;
                                if (((Number) SearchDynamicGuaranteeCommodity.LIZ.getValue()).intValue() == 1) {
                                    if (taskLIZ != null) {
                                        taskLIZ = taskLIZ.continueWithTask(new SearchBulletResourceLoaderTask(this.b));
                                    } else {
                                        return;
                                    }
                                }
                                if (taskLIZ != null) {
                                    taskLIZ.continueWith(new C888740Ymz(this.mHandler));
                                }
                            }
                        };
                        c0zjr.q = "ecom_live_tab";
                        c0zjr.f2661m = this.I4;
                        c0zjr.n = this.J4;
                        c0zjr.o = this;
                        FragmentActivity activity = getActivity();
                        if (activity != null) {
                            c0zjr.LJJJIL(activity);
                        }
                        c0z55PV.LJJJJZI(c0zjr);
                        PV().b = this;
                        PV().LJJJLIIL(this);
                        PV().LJJLIIIJILLIZJL(this);
                        IX();
                    }

                    @Override // com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment, com.ss.android.ugc.aweme.discover.commodity.SearchBaseCommodityFragment
                    public final void setBackground(View view) {
                        ViewGroup.LayoutParams layoutParams;
                        Intrinsics.checkNotNullParameter(view, "view");
                        super.setBackground(view);
                        DmtStatusView mStatusView = getMStatusView();
                        ViewGroup.MarginLayoutParams marginLayoutParams = null;
                        if (mStatusView != null) {
                            layoutParams = mStatusView.getLayoutParams();
                        } else {
                            layoutParams = null;
                        }
                        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        }
                        if (marginLayoutParams != null) {
                            marginLayoutParams.topMargin = 0;
                            DmtStatusView mStatusView2 = getMStatusView();
                            if (mStatusView2 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(mStatusView2, marginLayoutParams);
                            }
                        }
                        DmtStatusView mStatusView3 = getMStatusView();
                        if (mStatusView3 != null) {
                            mStatusView3.setPadding(0, (int) UIUtils.dip2Px(view.getContext(), 75.0f), 0, 0);
                        }
                        DmtStatusView mStatusView4 = getMStatusView();
                        if (mStatusView4 != null) {
                            mStatusView4.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.BGPrimary));
                        }
                    }
                };
            }
        });
        tabFeedProviderRegister.LIZIZ(new InterfaceC1170300gS1() { // from class: X.0glS
            @Override // X.InterfaceC1170300gS1
            public final int getFeedType() {
                return 23;
            }

            @Override // X.InterfaceC1170300gS1
            public final ITabFeed LIZ(TabFeedModel tabFeedModel, FragmentActivity fragmentActivity) {
                Intrinsics.checkNotNullParameter(tabFeedModel, "tabFeedModel");
                return new C901820ZJh();
            }
        });
        tabFeedProviderRegister.LIZIZ(new InterfaceC1170300gS1() { // from class: X.0glU
            @Override // X.InterfaceC1170300gS1
            public final int getFeedType() {
                return 19;
            }

            @Override // X.InterfaceC1170300gS1
            public final ITabFeed LIZ(TabFeedModel tabFeedModel, FragmentActivity fragmentActivity) {
                Intrinsics.checkNotNullParameter(tabFeedModel, "tabFeedModel");
                return new SearchGridCommodityFragment() { // from class: X.0ZJd
                    @Override // com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment
                    public final int QW() {
                        return R.color.__res_0x7f061882;
                    }

                    @Override // com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment
                    public final int UW() {
                        return R.drawable.__res_0x7f081b84;
                    }

                    @Override // com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment
                    public final String VW() {
                        return "ecommerce_on_sale";
                    }

                    @Override // com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment, com.ss.android.ugc.aweme.discover.commodity.SearchBaseCommodityFragment, com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                    public final String getSceneFullName() {
                        return "com/ss/android/ugc/aweme/discover/commodity/fragment/SearchOnSaleCommodityFragment";
                    }

                    @Override // com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment, com.ss.android.ugc.aweme.discover.commodity.SearchBaseCommodityFragment, com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                    public final String getSceneSimpleName() {
                        return "SearchOnSaleCommodityFragment";
                    }

                    @Override // com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment
                    public final String getTabType() {
                        return "ecom_on_sale";
                    }

                    @Override // com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment
                    public final String hX() {
                        return "search_on_sale_commodity";
                    }

                    @Override // com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment, X.InterfaceC1176160gbT
                    public final String o2() {
                        return "ecommerce_on_sale";
                    }

                    @Override // com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment
                    public final Fragment qS() {
                        return this;
                    }

                    @Override // com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment
                    public final void zX() {
                        C1193130h2q.a.getClass();
                        C1193130h2q.LJIIJ();
                    }

                    @Override // com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment, com.ss.android.ugc.aweme.discover.commodity.SearchBaseCommodityFragment
                    public final int JV() {
                        int i = 0;
                        for (Object obj : WV()) {
                            int i2 = i + 1;
                            if (i < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            Integer num = ((TabFeedModel) obj).feedType;
                            if (num != null && num.intValue() == 19) {
                                return i;
                            }
                            i = i2;
                        }
                        return -1;
                    }

                    @Override // com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment
                    public final SearchCommodityAutoPlayConfig TW() {
                        return new SearchCommodityAutoPlayConfig(0.0f, 0.0f, 0.66f, 0.7f, 5000L, 10.0f, 5000L, 5000L, CollectionsKt__CollectionsJVMKt.listOf("toutiao_article"), 0.5f, 1, CollectionsKt__CollectionsKt.emptyList(), null);
                    }

                    @Override // com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment, com.ss.android.ugc.aweme.discover.commodity.SearchBaseCommodityFragment
                    public final void initPresenter() {
                        FilterViewModel filterViewModelLIZIZ = C1187770guC.LIZIZ(this);
                        this.J4 = filterViewModelLIZIZ;
                        if (filterViewModelLIZIZ != null) {
                            filterViewModelLIZIZ.C = true;
                        }
                        this.u = new C1181900gkj();
                        C0Z55<?> c0z55PV = PV();
                        Intrinsics.checkNotNull(c0z55PV, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityPresenter");
                        C0ZJR c0zjr = new C0ZJR() { // from class: X.0ZJV
                            @Override // X.C0ZJR
                            public final int LJJIJL() {
                                return 19;
                            }

                            @Override // X.C0ZJR, X.AbstractC1023460cdB
                            public final void refreshList(Object... params) throws JSONException {
                                String enterFromSecond;
                                Intrinsics.checkNotNullParameter(params, "params");
                                C1184950gpe.LIZJ(19, this.b, LJIJJ(params), true, false);
                                String strLJIJJ = LJIJJ(params);
                                String str = this.i;
                                String strLJJ = LJJ();
                                int iLJJIJIL = C0ZJR.LJJIJIL(params);
                                String str2 = this.q;
                                SearchEnterParam searchEnterParam = this.l;
                                if (searchEnterParam != null) {
                                    enterFromSecond = searchEnterParam.getEnterFromSecond();
                                } else {
                                    enterFromSecond = null;
                                }
                                LJJJJIZL(strLJIJJ, 0, str, strLJJ, null, iLJJIJIL, str2, enterFromSecond);
                                this.k = 1;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // X.C0ZJR, X.AbstractC1023460cdB
                            public final void loadMoreList(Object... params) throws JSONException {
                                String enterFromSecond;
                                Intrinsics.checkNotNullParameter(params, "params");
                                C1184950gpe.LIZJ(19, this.b, LJIJJ(params), false, false);
                                int cursor = ((SearchCommodityAggregateResponse) this.mData).getCursor();
                                this.k = 1;
                                String strLJIJJ = LJIJJ(params);
                                String str = this.i;
                                String strLJJ = LJJ();
                                String strLJJI = LJJI();
                                int iLJJIJIL = C0ZJR.LJJIJIL(params);
                                String str2 = this.q;
                                SearchEnterParam searchEnterParam = this.l;
                                if (searchEnterParam != null) {
                                    enterFromSecond = searchEnterParam.getEnterFromSecond();
                                } else {
                                    enterFromSecond = null;
                                }
                                LJJJJIZL(strLJIJJ, cursor, str, strLJJ, strLJJI, iLJJIJIL, str2, enterFromSecond);
                            }

                            public final void LJJJJIZL(String str, int i, String str2, String str3, String str4, int i2, String str5, String str6) {
                                ISearchCommodityRequest iSearchCommodityRequestLJJIIZI = C0ZJR.LJJIIZI(this, i, 1, str, str2, str3, str4, i2, str5, str6, null, null, null, null, Integer.valueOf(C0ZJW.LIZ()), null, 24064);
                                Task<BaseResponse> taskLIZ = iSearchCommodityRequestLJJIIZI.LIZ("ecom_on_sale", null);
                                this.c = iSearchCommodityRequestLJJIIZI;
                                if (taskLIZ != null) {
                                    taskLIZ.continueWith(new C888740Ymz(this.mHandler));
                                }
                            }
                        };
                        c0zjr.q = "ecom_on_sale";
                        c0zjr.f2661m = this.I4;
                        c0zjr.n = this.J4;
                        c0zjr.o = this;
                        FragmentActivity activity = getActivity();
                        if (activity != null) {
                            c0zjr.LJJJIL(activity);
                        }
                        c0z55PV.LJJJJZI(c0zjr);
                        PV().b = this;
                        PV().LJJJLIIL(this);
                        PV().LJJLIIIJILLIZJL(this);
                        IX();
                    }

                    @Override // com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment
                    public final void preloadLynxCard() {
                        boolean z;
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(170);
                        arrayList.add(171);
                        Context context = getContext();
                        if (context != null) {
                            C1193130h2q c1193130h2q = C1193130h2q.a;
                            if (!this.t4 && !this.u4) {
                                z = false;
                            } else {
                                z = true;
                            }
                            c1193130h2q.LIZJ(context, arrayList, z);
                        }
                        if (C01B0.LIZ()) {
                            if (this.t4) {
                                this.u4 = true;
                                this.t4 = false;
                                return;
                            } else if (this.u4) {
                                this.u4 = false;
                                return;
                            } else {
                                this.t4 = false;
                                return;
                            }
                        }
                        this.t4 = false;
                    }

                    @Override // com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment, com.ss.android.ugc.aweme.discover.commodity.SearchBaseCommodityFragment, X.C0Z56
                    public final void El(ISearchBusinessModel iSearchBusinessModel) {
                        FragmentActivity fragmentActivity2;
                        ScrollHeadBgHelper scrollHeadBgHelper;
                        SearchBoxHeaderAmbientHelper searchBoxHeaderAmbientHelperTl1;
                        ScrollHeadBgHelper scrollHeadBgHelper2;
                        SearchBoxHeaderAmbientHelper searchBoxHeaderAmbientHelperTl12;
                        Context context = getContext();
                        FrameLayout frameLayout = null;
                        if ((context instanceof FragmentActivity) && (fragmentActivity2 = (FragmentActivity) context) != null && !SearchAmbientRefactorAB.LIZ() && JV() >= 0) {
                            ScrollHeadBgHelper scrollHeadBgHelper3 = C0ZIJ.LIZIZ(fragmentActivity2).e;
                            if ((scrollHeadBgHelper3 == null || (searchBoxHeaderAmbientHelperTl12 = scrollHeadBgHelper3.tl1()) == null || searchBoxHeaderAmbientHelperTl12.LIZJ == null) && (scrollHeadBgHelper = C0ZIJ.LIZIZ(fragmentActivity2).e) != null && (searchBoxHeaderAmbientHelperTl1 = scrollHeadBgHelper.tl1()) != null) {
                                View view = getView();
                                if (view != null) {
                                    frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xfg);
                                }
                                searchBoxHeaderAmbientHelperTl1.LIZJ = frameLayout;
                            }
                            ScrollBackgroundManager scrollBackgroundManagerLIZIZ = C0ZIJ.LIZIZ(fragmentActivity2);
                            if (scrollBackgroundManagerLIZIZ != null && (scrollHeadBgHelper2 = scrollBackgroundManagerLIZIZ.e) != null) {
                                scrollHeadBgHelper2.wl1(new TabInfo(JV(), true, false, false));
                            }
                        }
                        super.El(iSearchBusinessModel);
                    }

                    @Override // com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment, com.ss.android.ugc.aweme.discover.commodity.SearchBaseCommodityFragment
                    public final void setBackground(View view) {
                        ViewGroup.LayoutParams layoutParams;
                        Intrinsics.checkNotNullParameter(view, "view");
                        super.setBackground(view);
                        DmtStatusView mStatusView = getMStatusView();
                        ViewGroup.MarginLayoutParams marginLayoutParams = null;
                        if (mStatusView != null) {
                            layoutParams = mStatusView.getLayoutParams();
                        } else {
                            layoutParams = null;
                        }
                        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        }
                        if (marginLayoutParams != null) {
                            marginLayoutParams.topMargin = 0;
                            DmtStatusView mStatusView2 = getMStatusView();
                            if (mStatusView2 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(mStatusView2, marginLayoutParams);
                            }
                        }
                        DmtStatusView mStatusView3 = getMStatusView();
                        if (mStatusView3 != null) {
                            mStatusView3.setPadding(0, (int) UIUtils.dip2Px(view.getContext(), 75.0f), 0, 0);
                        }
                        DmtStatusView mStatusView4 = getMStatusView();
                        if (mStatusView4 != null) {
                            mStatusView4.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.BGPrimary));
                        }
                    }
                };
            }
        });
        tabFeedProviderRegister.LIZIZ(new InterfaceC1170300gS1() { // from class: X.0glV
            @Override // X.InterfaceC1170300gS1
            public final int getFeedType() {
                return 21;
            }

            @Override // X.InterfaceC1170300gS1
            public final ITabFeed LIZ(TabFeedModel tabFeedModel, FragmentActivity fragmentActivity) {
                Intrinsics.checkNotNullParameter(tabFeedModel, "tabFeedModel");
                return new SearchGridCommodityFragment() { // from class: X.0ZJf
                    @Override // com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment
                    public final int UW() {
                        return R.drawable.__res_0x7f081b7d;
                    }

                    @Override // com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment
                    public final String VW() {
                        return "ecom_content";
                    }

                    @Override // com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment, com.ss.android.ugc.aweme.discover.commodity.SearchBaseCommodityFragment, com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                    public final String getSceneFullName() {
                        return "com/ss/android/ugc/aweme/discover/commodity/fragment/SearchEcomContentFragment";
                    }

                    @Override // com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment, com.ss.android.ugc.aweme.discover.commodity.SearchBaseCommodityFragment, com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                    public final String getSceneSimpleName() {
                        return "SearchEcomContentFragment";
                    }

                    @Override // com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment
                    public final String getTabType() {
                        return "ecom_content";
                    }

                    @Override // com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment
                    public final String hX() {
                        return "search_search_content";
                    }

                    @Override // com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment, X.InterfaceC1176160gbT
                    public final String o2() {
                        return "ecom_content";
                    }

                    @Override // com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment
                    public final Fragment qS() {
                        return this;
                    }

                    @Override // com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment, com.ss.android.ugc.aweme.discover.commodity.SearchBaseCommodityFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
                    public final void onResume() {
                        super.onResume();
                    }

                    @Override // com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
                    public final void onStop() {
                        super.onStop();
                    }

                    @Override // com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment
                    public final void zX() {
                        C1193130h2q.a.getClass();
                        C1193130h2q.LJIIJ();
                    }

                    @Override // com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment, com.ss.android.ugc.aweme.discover.commodity.SearchBaseCommodityFragment
                    public final int JV() {
                        int i = 0;
                        for (Object obj : WV()) {
                            int i2 = i + 1;
                            if (i < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            Integer num = ((TabFeedModel) obj).feedType;
                            if (num != null && num.intValue() == 21) {
                                return i;
                            }
                            i = i2;
                        }
                        return -1;
                    }

                    @Override // com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment, com.ss.android.ugc.aweme.discover.commodity.SearchBaseCommodityFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
                    public final void onPause() {
                        super.onPause();
                        FragmentActivity activity = getActivity();
                        if (activity != null) {
                            SearchCommonTools.LIZIZ(activity);
                        }
                        JV();
                        ISearchResultSessionFinishMobEvent.DefaultImpls.logSearchSessionFinish$default(SearchResultSessionFinishMobEvent.LJJIFFI, this.c, Integer.valueOf(this.w), null, 4, null);
                        SearchResultBackSearchSessionMobEvent searchResultBackSearchSessionMobEvent = SearchResultBackSearchSessionMobEvent.LJJIFFI;
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        searchResultBackSearchSessionMobEvent.getClass();
                        SearchResultBackSearchSessionMobEvent.LJJII = jCurrentTimeMillis;
                    }

                    @Override // com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment
                    public final void preloadLynxCard() {
                        boolean z;
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(172);
                        Context context = getContext();
                        if (context != null) {
                            C1193130h2q c1193130h2q = C1193130h2q.a;
                            if (!this.t4 && !this.u4) {
                                z = false;
                            } else {
                                z = true;
                            }
                            c1193130h2q.LIZJ(context, arrayList, z);
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment, com.ss.android.ugc.aweme.discover.commodity.SearchBaseCommodityFragment
                    public final void initPresenter() {
                        FilterViewModel filterViewModelLIZIZ = C1187770guC.LIZIZ(this);
                        this.J4 = filterViewModelLIZIZ;
                        if (filterViewModelLIZIZ != null) {
                            filterViewModelLIZIZ.C = true;
                        }
                        this.u = new C1181900gkj();
                        C0Z55<?> c0z55PV = PV();
                        Intrinsics.checkNotNull(c0z55PV, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityPresenter");
                        C0ZJR c0zjr = new C0ZJR() { // from class: X.0ZJT
                            @Override // X.C0ZJR
                            public final int LJJIJL() {
                                return 21;
                            }

                            @Override // X.C0ZJR, X.AbstractC1023460cdB
                            public final void refreshList(Object... params) throws JSONException {
                                String enterFromSecond;
                                Intrinsics.checkNotNullParameter(params, "params");
                                C1184950gpe.LIZJ(21, this.b, LJIJJ(params), true, false);
                                String strLJIJJ = LJIJJ(params);
                                String str = this.i;
                                String strLJJ = LJJ();
                                int iLJJIJIL = C0ZJR.LJJIJIL(params);
                                String str2 = this.q;
                                SearchEnterParam searchEnterParam = this.l;
                                if (searchEnterParam != null) {
                                    enterFromSecond = searchEnterParam.getEnterFromSecond();
                                } else {
                                    enterFromSecond = null;
                                }
                                LJJJJIZL(strLJIJJ, 0, str, strLJJ, null, iLJJIJIL, str2, enterFromSecond);
                                this.k = 1;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // X.C0ZJR, X.AbstractC1023460cdB
                            public final void loadMoreList(Object... params) throws JSONException {
                                String enterFromSecond;
                                Intrinsics.checkNotNullParameter(params, "params");
                                C1184950gpe.LIZJ(21, this.b, LJIJJ(params), false, false);
                                int cursor = ((SearchCommodityAggregateResponse) this.mData).getCursor();
                                this.k = 1;
                                String strLJIJJ = LJIJJ(params);
                                String str = this.i;
                                String strLJJ = LJJ();
                                String strLJJI = LJJI();
                                int iLJJIJIL = C0ZJR.LJJIJIL(params);
                                String str2 = this.q;
                                SearchEnterParam searchEnterParam = this.l;
                                if (searchEnterParam != null) {
                                    enterFromSecond = searchEnterParam.getEnterFromSecond();
                                } else {
                                    enterFromSecond = null;
                                }
                                LJJJJIZL(strLJIJJ, cursor, str, strLJJ, strLJJI, iLJJIJIL, str2, enterFromSecond);
                            }

                            public final void LJJJJIZL(String str, int i, String str2, String str3, String str4, int i2, String str5, String str6) {
                                ISearchCommodityRequest iSearchCommodityRequestLJJIIZI = C0ZJR.LJJIIZI(this, i, 1, str, str2, str3, str4, i2, str5, str6, null, null, null, null, Integer.valueOf(C0ZJW.LIZ()), null, 24064);
                                Task<BaseResponse> taskLIZ = iSearchCommodityRequestLJJIIZI.LIZ("ecom_content", null);
                                this.c = iSearchCommodityRequestLJJIIZI;
                                if (taskLIZ != null) {
                                    taskLIZ.continueWith(new C888740Ymz(this.mHandler));
                                }
                            }
                        };
                        c0zjr.q = "ecom_content_tab";
                        c0zjr.f2661m = this.I4;
                        c0zjr.n = this.J4;
                        c0zjr.o = this;
                        FragmentActivity activity = getActivity();
                        if (activity != null) {
                            c0zjr.LJJJIL(activity);
                        }
                        c0z55PV.LJJJJZI(c0zjr);
                        PV().b = this;
                        PV().LJJJLIIL(this);
                        PV().LJJLIIIJILLIZJL(this);
                        IX();
                    }

                    @Override // com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment, com.ss.android.ugc.aweme.discover.commodity.SearchBaseCommodityFragment
                    public final void setBackground(View view) {
                        ViewGroup.LayoutParams layoutParams;
                        Intrinsics.checkNotNullParameter(view, "view");
                        super.setBackground(view);
                        DmtStatusView mStatusView = getMStatusView();
                        ViewGroup.MarginLayoutParams marginLayoutParams = null;
                        if (mStatusView != null) {
                            layoutParams = mStatusView.getLayoutParams();
                        } else {
                            layoutParams = null;
                        }
                        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        }
                        if (marginLayoutParams != null) {
                            marginLayoutParams.topMargin = 0;
                            DmtStatusView mStatusView2 = getMStatusView();
                            if (mStatusView2 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(mStatusView2, marginLayoutParams);
                            }
                        }
                        DmtStatusView mStatusView3 = getMStatusView();
                        if (mStatusView3 != null) {
                            mStatusView3.setPadding(0, (int) UIUtils.dip2Px(view.getContext(), 75.0f), 0, 0);
                        }
                        DmtStatusView mStatusView4 = getMStatusView();
                        if (mStatusView4 != null) {
                            mStatusView4.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.BGPrimary));
                        }
                    }
                };
            }
        });
    }
}
