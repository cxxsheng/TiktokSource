package com.ss.android.ugc.aweme.search.api.business;

import X.AbstractC1023460cdB;
import X.AbstractC1170380gS9;
import X.C0Z3R;
import X.C0ZB3;
import X.C0ZJR;
import X.C0ZK4;
import X.C1163790gHW;
import X.C1163800gHX;
import X.C1164050gHw;
import X.C1165090gJc;
import X.C1165190gJm;
import X.C1165520gKJ;
import X.C1167950gOE;
import X.C1167980gOH;
import X.C1168690gPQ;
import X.C1168720gPT;
import X.C1168970gPs;
import X.C1170200gRr;
import X.C1170210gRs;
import X.C1170220gRt;
import X.C1170610gSW;
import X.C1170630gSY;
import X.C1170870gSw;
import X.C1181900gkj;
import X.C2320808wN;
import X.C885570Yhs;
import X.C891280Yr5;
import X.C891590Yra;
import X.C892380Ysr;
import X.C892690YtM;
import X.C901500ZIb;
import X.InterfaceC1164140gI5;
import X.InterfaceC1164900gJJ;
import X.InterfaceC1170470gSI;
import X.InterfaceC1175140gZp;
import X.InterfaceC891270Yr4;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.gyf.barlibrary.ImmersionBar;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.behavior.LynxContext;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.adapter.sug.SearchSugGuideRobotIcon;
import com.ss.android.ugc.aweme.discover.commodity.SearchBaseCommodityFragment;
import com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment;
import com.ss.android.ugc.aweme.discover.commodity.helper.ECSearchImageOptHelper;
import com.ss.android.ugc.aweme.discover.commodity.helper.ECSearchIntermediateHelper;
import com.ss.android.ugc.aweme.discover.commodity.helper.EcomSearchLynxTemplateDecodeHelper;
import com.ss.android.ugc.aweme.discover.commodity.holder.lynx.OpenDetailMethod;
import com.ss.android.ugc.aweme.discover.commodity.middle.ECSearchGuessDataRequestPresenter;
import com.ss.android.ugc.aweme.discover.commodity.middle.ECSearchIntermediateBottomRequestPresenter;
import com.ss.android.ugc.aweme.discover.commodity.provider.HybridSearchPageHostStateProviderImpl;
import com.ss.android.ugc.aweme.discover.commodity.settings.ECSearchLynxCardFixMarginSettings;
import com.ss.android.ugc.aweme.discover.commodity.stickyheaders.StickyStaggerGridLayoutManager;
import com.ss.android.ugc.aweme.discover.commodity.viewmodel.SearchActionViewModel;
import com.ss.android.ugc.aweme.discover.lynx.delegate.BulletWrapperView;
import com.ss.android.ugc.aweme.discover.lynx.delegate.CommoditySearchIntermediateBulletDelegate;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchClickLinkConfig;
import com.ss.android.ugc.aweme.discover.model.SearchCommodityDynamicPatch;
import com.ss.android.ugc.aweme.discover.model.SearchSugEntity;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig;
import com.ss.android.ugc.aweme.discover.model.suggest.SugExtraInfo;
import com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment;
import com.ss.android.ugc.aweme.discover.ui.SearchResultFragment;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.helper.CommodityCorrectHeadViewHelper;
import com.ss.android.ugc.aweme.search.activity.SearchResultForCommodityActivity;
import com.ss.android.ugc.aweme.search.dynamic.business.GenericCardLayoutProvider;
import com.ss.android.ugc.aweme.search.dynamic.business.ecommerce.ECGenericDynamicCardFactory;
import com.ss.android.ugc.aweme.search.dynamic.business.ecommerce.ECGenericDynamicDataProvider;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService;
import com.ss.android.ugc.aweme.search.halfscreen.SearchResultCommodityActivityForDialog;
import com.ss.android.ugc.aweme.search.mob.SearchGuideRobotClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchGuideRobotShowMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.aweme.search.vision.OrderSearchMiddleActivity;
import com.ss.android.ugc.aweme.settings.newdesgin.SearchNewDesignEraAB;
import com.ss.android.ugc.aweme.xsearch.commoditygrid.CommodityGrid;
import com.ss.android.ugc.aweme.xsearch.commoditylist.LynxSearchCommodityList;
import com.ss.android.ugc.aweme.xsearch.commoditylist.SearchCommodityListForLynx;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* loaded from: classes20.dex */
public final class ECSearchHybridServiceImpl implements ECSearchHybridService {
    public static volatile ECSearchHybridServiceImpl LIZIZ;

    public static ECSearchHybridServiceImpl LJJJJIZL() {
        if (LIZIZ == null) {
            synchronized (ECSearchHybridServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ECSearchHybridServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService
    public final void LJJI() {
        ECSearchImageOptHelper eCSearchImageOptHelper = ECSearchImageOptHelper.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService
    public final C1167980gOH LJJIIZ() {
        return C1167980gOH.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService
    public final ECGenericDynamicDataProvider LJIIJJI() {
        return new ECGenericDynamicDataProvider();
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService
    public final C1170200gRr LJIILL() {
        return new C1170200gRr();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0gRs] */
    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService
    public final C1170210gRs LJIJ() {
        return new AbstractC1170380gS9() { // from class: X.0gRs
            public final List<TabFeedModel> LIZIZ = CollectionsKt__CollectionsKt.mutableListOf(new TabFeedModel("live", "直播", 6));

            @Override // X.AbstractC1170380gS9
            public final List<TabFeedModel> LIZ() {
                return this.LIZIZ;
            }

            @Override // X.AbstractC1170380gS9
            public final List<TabFeedModel> LIZIZ() {
                return this.LIZIZ;
            }

            @Override // X.AbstractC1170380gS9
            public final List<TabFeedModel> LIZJ() {
                C1170340gS5.LIZ.getClass();
                return C1170340gS5.LIZJ;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService
    public final C1170220gRt LJJJIL() {
        return new C1170220gRt();
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService
    public final List<TabFeedModel> LIZ() {
        return new C1170200gRr().LIZ();
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService
    public final void LJI(FragmentActivity fragmentActivity) {
        C891280Yr5.LIZ(fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService
    public final void LJJIJL(long j) {
        ECSearchIntermediateHelper.LIZIZ = j;
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService
    public final boolean LJIIIZ(SearchEnterParam searchEnterParam) {
        return C1163800gHX.LIZ(searchEnterParam);
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService
    public final void LJIIL(String tabType) {
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        C1170220gRt.LIZJ = tabType;
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService
    public final boolean LJJIFFI(SearchEnterParam searchEnterParam) {
        return C1164050gHw.LIZIZ(searchEnterParam);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0ZK4] */
    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService
    public final C0ZK4 LJJIJ(AbstractC1023460cdB abstractC1023460cdB) {
        return new C0Z3R<C0ZJR, C1181900gkj>(abstractC1023460cdB) { // from class: X.0ZK4
            @Override // X.C0Z3R, X.InterfaceC1351250l9s
            public final int getPageType(int i) {
                return 9;
            }

            {
                this.mModel = abstractC1023460cdB instanceof C0ZJR ? abstractC1023460cdB : new C0ZJR();
                this.mPresenter = new C1181900gkj();
            }

            @Override // X.C0Z3R, X.InterfaceC1351250l9s
            public final void request(int i, FeedParam feedParam, int i2, boolean z) {
                Intrinsics.checkNotNullParameter(feedParam, "feedParam");
                this.mPresenter.sendRequest(Integer.valueOf(i), feedParam.getSearchKeyword(), "commodity_search");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService
    public final boolean LJJIJIIJI(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return activity instanceof SearchResultCommodityActivityForDialog;
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService
    public final boolean LJJIJLIJ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return fragment instanceof C1167950gOE;
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService
    public final boolean LJJJI(SearchBaseFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return fragment instanceof SearchGridCommodityFragment;
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService
    public final LynxSearchCommodityList LJ(LynxContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new LynxSearchCommodityList(context);
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService
    public final String LJIIJ(SearchBaseFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (fragment instanceof SearchGridCommodityFragment) {
            return fragment.zV();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService
    public final void LJIILIIL(View view) {
        if (view instanceof SearchCommodityListForLynx) {
            ((SearchCommodityListForLynx) view).LIZIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService
    public final CommodityCorrectHeadViewHelper LJJIJIIJIL(C0ZB3 c0zb3) {
        if (c0zb3 != null) {
            return new CommodityCorrectHeadViewHelper(c0zb3);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService
    public final CommodityGrid LJJIL(LynxContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new CommodityGrid(context);
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService
    public final boolean LJJIZ(Fragment fragment) {
        if (fragment == null) {
            return false;
        }
        if (!(fragment instanceof InterfaceC1175140gZp) && !(fragment instanceof SearchBaseCommodityFragment)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService
    public final ECGenericDynamicCardFactory LIZLLL(Object document) {
        Intrinsics.checkNotNullParameter(document, "document");
        if (document instanceof DynamicDocument) {
            return new ECGenericDynamicCardFactory((DynamicDocument) document);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService
    public final boolean LJFF(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null || ((C1168970gPs) ViewModelProviders.of(fragmentActivity).get(C1168970gPs.class)).a != 1) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService
    public final LogPbBean LJII(SearchBaseFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (fragment instanceof SearchGridCommodityFragment) {
            return ((SearchGridCommodityFragment) fragment).eX();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService
    public final void LJJ(SearchEnterParam searchEnterParam) {
        Intrinsics.checkNotNullParameter(searchEnterParam, "searchEnterParam");
        C1170200gRr.LIZIZ = Intrinsics.areEqual(searchEnterParam.getTargetTabName(), "ecom_content");
        C1170200gRr.LIZJ = Intrinsics.areEqual(searchEnterParam.getTargetTabName(), "ecom_instant");
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService
    public final SearchActionViewModel LJJIIJZLJL(FragmentActivity fragmentActivity) {
        if (fragmentActivity != null) {
            return (SearchActionViewModel) ViewModelProviders.of(fragmentActivity).get(SearchActionViewModel.class);
        }
        return new SearchActionViewModel();
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService
    public final SearchClickLinkConfig LJJJJI(SearchBaseFragment fragment) {
        C0ZJR c0zjrFX;
        GlobalDoodleConfig globalDoodleConfig;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if ((fragment instanceof SearchGridCommodityFragment) && (c0zjrFX = ((SearchGridCommodityFragment) fragment).fX()) != null && (globalDoodleConfig = c0zjrFX.e) != null) {
            return globalDoodleConfig.feedbackConfig;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService
    public final void LJIIZILJ(SearchEnterParam searchEnterParam) {
        Intrinsics.checkNotNullParameter(searchEnterParam, "searchEnterParam");
        String searchChannel = searchEnterParam.getSearchChannel();
        String str = "";
        if (searchChannel == null) {
            searchChannel = "";
        }
        String enterSearchFrom = searchEnterParam.getEnterSearchFrom();
        if (enterSearchFrom == null) {
            enterSearchFrom = "";
        }
        String enterFromSecond = searchEnterParam.getEnterFromSecond();
        if (enterFromSecond != null) {
            str = enterFromSecond;
        }
        InterfaceC1164140gI5 interfaceC1164140gI5LIZ = C1170630gSY.LIZ(searchChannel, enterSearchFrom, str, false);
        if (interfaceC1164140gI5LIZ != null) {
            ((C1170610gSW) interfaceC1164140gI5LIZ).LJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService
    public final void LJJJJ(Fragment fragment) {
        SearchResultFragment searchResultFragment;
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if ((fragment instanceof SearchResultFragment) && (activity = (searchResultFragment = (SearchResultFragment) fragment).getActivity()) != null) {
            ((C1168720gPT) ViewModelProviders.of(activity).get(C1168720gPT.class)).a = new HybridSearchPageHostStateProviderImpl(searchResultFragment);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService
    public final OpenDetailMethod LJJJ(ContextProviderFactory contextProviderFactory, XContextProviderFactory xContextProviderFactory) {
        return new OpenDetailMethod(contextProviderFactory, xContextProviderFactory);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0gKJ] */
    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService
    public final C1165520gKJ LIZJ(Context context, SearchResultParam param) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(param, "param");
        return new InterfaceC1170470gSI(context, param) { // from class: X.0gKJ
            public SearchResultParam LIZ;

            @Override // X.InterfaceC1170470gSI
            public final CharSequence LIZ(int i) {
                return null;
            }

            @Override // X.InterfaceC1170470gSI
            public final int LIZIZ(Object frag) {
                Intrinsics.checkNotNullParameter(frag, "frag");
                return -1;
            }

            @Override // X.InterfaceC1170470gSI
            public final int LIZJ() {
                return 0;
            }

            @Override // X.InterfaceC1170470gSI
            public final void LJ(int i, Fragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
            }

            @Override // X.InterfaceC1170470gSI
            public final void LJFF(int i, ViewGroup container, Fragment fragment) {
                Intrinsics.checkNotNullParameter(container, "container");
                Intrinsics.checkNotNullParameter(fragment, "fragment");
            }

            @Override // X.InterfaceC1170470gSI
            public final long getItemId(int i) {
                return -1L;
            }

            @Override // X.InterfaceC1170470gSI
            public final int getPageSize() {
                return 1;
            }

            @Override // X.InterfaceC1170470gSI
            public final void setSearchResultParam(SearchResultParam searchResultParam) {
                this.LIZ = searchResultParam;
            }

            @Override // X.InterfaceC1170470gSI
            public final Fragment LIZLLL(int i) {
                SearchGridCommodityFragment searchGridCommodityFragment = new SearchGridCommodityFragment();
                Bundle bundle = new Bundle();
                bundle.putSerializable("search_key", this.LIZ);
                searchGridCommodityFragment.setArguments(bundle);
                return searchGridCommodityFragment;
            }

            {
                Intrinsics.checkNotNullParameter(context, "context");
                this.LIZ = param;
                C1165780gKj.LIZIZ = -1;
                C1165780gKj.LIZJ = -1;
                C1165780gKj.LIZLLL = -1;
                C1165780gKj.LJFF = -1;
                C1165780gKj.LJI = -1;
                C1165780gKj.LJ = -1;
                C1165780gKj.LJII = 0;
                C1165780gKj.LJIIIIZZ = -1;
                C1165780gKj.LJIIIZ = -1;
                C1165780gKj.LJIIJ = -1;
                C1165590gKQ.LIZ = -1;
                C1165590gKQ.LIZIZ = -1;
                C1165590gKQ.LIZJ = -1;
                C1165590gKQ.LIZLLL = -1;
                C1165590gKQ.LJ = -1;
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0Ysr] */
    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService
    public final C892380Ysr LJJIIZI(Context context, DynamicDocument document) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(document, "document");
        return new GenericCardLayoutProvider(context, document) { // from class: X.0Ysr
            @Override // com.ss.android.ugc.aweme.search.dynamic.business.GenericCardLayoutProvider, X.C892360Ysp, X.InterfaceC893320YuN
            public final int LIZIZ(DynamicCardContext cardContext) {
                float screenWidth;
                AbstractC892220Ysb abstractC892220YsbLIZ;
                Intrinsics.checkNotNullParameter(cardContext, "cardContext");
                InterfaceC861170Xjc interfaceC861170XjcLIZ = C892310Ysk.LIZ(cardContext);
                if (interfaceC861170XjcLIZ != null && (abstractC892220YsbLIZ = interfaceC861170XjcLIZ.LIZ()) != null) {
                    Context context2 = cardContext.a;
                    screenWidth = abstractC892220YsbLIZ.LIZIZ(C14HI.LIZIZ(context2, null, null), context2, null);
                } else {
                    screenWidth = UIUtils.getScreenWidth(cardContext.a);
                }
                return SearchTools.LJJ(screenWidth);
            }

            @Override // com.ss.android.ugc.aweme.search.dynamic.business.GenericCardLayoutProvider
            public final int LJIIIIZZ(C893960YvP cardData) {
                Object obj;
                String cardTypeName;
                List list;
                SearchCommodityDynamicPatch dynamicPatch;
                Intrinsics.checkNotNullParameter(cardData, "cardData");
                Map<String, ? extends Object> map = cardData.LJ;
                if (map != null) {
                    obj = map.get("commodity");
                } else {
                    obj = null;
                }
                if ((obj instanceof SearchAggregateCommodity) && (dynamicPatch = ((SearchAggregateCommodity) obj).getDynamicPatch()) != null) {
                    cardTypeName = dynamicPatch.getCardTypeName();
                } else {
                    cardTypeName = null;
                }
                List<String> list2 = ECSearchLynxCardFixMarginSettings.LIZ;
                if (cardTypeName != null && cardTypeName.length() != 0 && (list = (List) ECSearchLynxCardFixMarginSettings.LIZIZ.getValue()) != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (StringsKt__StringsKt.contains$default((CharSequence) it.next(), (CharSequence) cardTypeName, false, 2, (Object) null)) {
                            return 0;
                        }
                    }
                }
                return super.LJIIIIZZ(cardData);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, document);
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(document, "document");
            }

            @Override // com.ss.android.ugc.aweme.search.dynamic.business.GenericCardLayoutProvider, X.C892360Ysp, X.InterfaceC893320YuN
            public final Pair<Integer, Integer> LIZJ(DynamicCardContext cardContext, C893960YvP cardData) {
                Intrinsics.checkNotNullParameter(cardContext, "cardContext");
                Intrinsics.checkNotNullParameter(cardData, "cardData");
                return new Pair<>(Integer.valueOf(LJFF(cardContext, cardData)), -2);
            }

            @Override // com.ss.android.ugc.aweme.search.dynamic.business.GenericCardLayoutProvider
            public final int LJFF(DynamicCardContext cardContext, C893960YvP cardData) {
                Object obj;
                boolean zBooleanValue;
                SearchAggregateCommodity searchAggregateCommodity;
                SearchCommodityDynamicPatch dynamicPatch;
                SearchCommodityDynamicPatch dynamicPatch2;
                SearchAggregateCommodity searchAggregateCommodity2;
                SearchCommodityDynamicPatch dynamicPatch3;
                Intrinsics.checkNotNullParameter(cardContext, "cardContext");
                Intrinsics.checkNotNullParameter(cardData, "cardData");
                int iLJIIIIZZ = LJIIIIZZ(cardData);
                Map<String, ? extends Object> map = cardData.LJ;
                if (map != null) {
                    obj = map.get("commodity");
                } else {
                    obj = null;
                }
                boolean z = obj instanceof SearchAggregateCommodity;
                int subBoardWidth = 0;
                if (z && (((dynamicPatch3 = (searchAggregateCommodity2 = (SearchAggregateCommodity) obj).getDynamicPatch()) != null && dynamicPatch3.isTopSectionView()) || Intrinsics.areEqual(searchAggregateCommodity2.getRefId(), "ecom_search_marketing_banner"))) {
                    iLJIIIIZZ = 0;
                }
                Boolean boolLIZIZ = C892310Ysk.LIZIZ(cardContext);
                if (boolLIZIZ != null) {
                    zBooleanValue = boolLIZIZ.booleanValue();
                } else {
                    zBooleanValue = true;
                }
                int iLJI = LJI(cardContext);
                if (zBooleanValue) {
                    if (iLJI > 0) {
                        iLJI -= iLJIIIIZZ * 2;
                    }
                    if (z && (dynamicPatch = (searchAggregateCommodity = (SearchAggregateCommodity) obj).getDynamicPatch()) != null && !dynamicPatch.isTopSectionView() && (dynamicPatch2 = searchAggregateCommodity.getDynamicPatch()) != null && dynamicPatch2.getHasSideBar()) {
                        SearchCommodityDynamicPatch dynamicPatch4 = searchAggregateCommodity.getDynamicPatch();
                        if (dynamicPatch4 != null) {
                            subBoardWidth = dynamicPatch4.getSubBoardWidth();
                        }
                        return iLJI - ((int) UIUtils.dip2Px(cardContext.a, subBoardWidth));
                    }
                    return iLJI;
                }
                return iLJI;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService
    public final void LIZIZ(SearchEnterParam searchEnterParam, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(searchEnterParam, "searchEnterParam");
        ECSearchGuessDataRequestPresenter.LIZJ();
        ECSearchGuessDataRequestPresenter.LIZIZ(searchEnterParam);
        ECSearchIntermediateBottomRequestPresenter.LIZIZ();
        ECSearchIntermediateBottomRequestPresenter.LIZ(searchEnterParam);
        if (!z) {
            MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS857S0100000_26(searchEnterParam, 774));
        }
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService
    public final void LJIIIIZZ(RecyclerView.LayoutManager layoutManager, C901500ZIb listener) {
        StickyStaggerGridLayoutManager stickyStaggerGridLayoutManager;
        Intrinsics.checkNotNullParameter(listener, "listener");
        if ((layoutManager instanceof StickyStaggerGridLayoutManager) && (stickyStaggerGridLayoutManager = (StickyStaggerGridLayoutManager) layoutManager) != null) {
            ((ArrayList) stickyStaggerGridLayoutManager.h).add(listener);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService
    public final int LJIILJJIL(FragmentActivity context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (z) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.white);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary);
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService
    public final Drawable LJIILLIIL(FragmentActivity context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (z) {
            return C1170870gSw.LIZLLL(context, R.drawable.__res_0x7f085615);
        }
        return ContextCompat.getDrawable(context, R.drawable.__res_0x7f085615);
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService
    public final void LJIJJ(FragmentActivity activity, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        ImmersionBar immersionBarWith = ImmersionBar.with(activity);
        immersionBarWith.statusBarDarkFont(!z);
        immersionBarWith.init();
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService
    public final void LJIL(RecyclerView.LayoutManager layoutManager, C901500ZIb listener) {
        StickyStaggerGridLayoutManager stickyStaggerGridLayoutManager;
        Intrinsics.checkNotNullParameter(listener, "listener");
        if ((layoutManager instanceof StickyStaggerGridLayoutManager) && (stickyStaggerGridLayoutManager = (StickyStaggerGridLayoutManager) layoutManager) != null) {
            ((ArrayList) stickyStaggerGridLayoutManager.h).remove(listener);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService
    public final void LJJIIJ(FragmentActivity fragmentActivity, Object listener) {
        C891590Yra c891590YraLIZ;
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (fragmentActivity != null && (listener instanceof InterfaceC891270Yr4) && (c891590YraLIZ = C891280Yr5.LIZ(fragmentActivity)) != null) {
            c891590YraLIZ.Yk1((InterfaceC891270Yr4) listener);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService
    public final TemplateBundle LJIJJLI(String str, String str2) {
        ConcurrentHashMap<Triple<String, String, String>, C892690YtM> concurrentHashMap = EcomSearchLynxTemplateDecodeHelper.LIZ;
        if (str2 != null && str != null && ((Boolean) EcomSearchLynxTemplateDecodeHelper.LIZJ.getValue()).booleanValue()) {
            if (EcomSearchLynxTemplateDecodeHelper.LIZIZ) {
                ConcurrentHashMap<Triple<String, String, String>, C892690YtM> concurrentHashMap2 = EcomSearchLynxTemplateDecodeHelper.LIZ;
                ArrayList arrayList = new ArrayList(concurrentHashMap2.size());
                for (Map.Entry<Triple<String, String, String>, C892690YtM> entry : concurrentHashMap2.entrySet()) {
                    if (Intrinsics.areEqual(entry.getKey().getSecond(), str) && Intrinsics.areEqual(entry.getKey().getThird(), str2)) {
                        return entry.getValue().LIZ;
                    }
                    arrayList.add(Unit.INSTANCE);
                }
            }
            EcomSearchLynxTemplateDecodeHelper.LIZ();
            return null;
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0gJm] */
    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService
    public final C1165190gJm LJIJI(View view, Object obj, C1163790gHW c1163790gHW) {
        if (obj != null && !(obj instanceof InterfaceC1164900gJJ)) {
            return null;
        }
        return new C1165090gJc(view, (InterfaceC1164900gJJ) obj, c1163790gHW) { // from class: X.0gJm
            @Override // X.C1165090gJc
            public final boolean q2() {
                return true;
            }

            @Override // X.C1165090gJc
            public final int l2() {
                if (SearchNewDesignEraAB.INSTANCE.enable()) {
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f061837);
                }
                return super.l2();
            }

            @Override // X.C1165090gJc
            public final C1165230gJq m2(final View itemView, final InterfaceC1164900gJJ interfaceC1164900gJJ) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C1165230gJq(itemView, interfaceC1164900gJJ) { // from class: X.0gJr
                    public final View LJI;
                    public final View LJII;
                    public final ImageView LJIIIIZZ;
                    public final Set<AbstractC1164970gJQ> LJIIIZ;
                    public final SearchSugGuideRobotIcon LJIIJ;

                    @Override // X.C1165230gJq
                    public final Set<AbstractC1164970gJQ> LIZ() {
                        return this.LJIIIZ;
                    }

                    @Override // X.C1165230gJq
                    public final void LIZIZ() {
                        SearchSugGuideRobotIcon icon = this.LJIIJ;
                        Intrinsics.checkNotNullParameter(icon, "icon");
                        icon.LIZ.setVisibility(8);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView, interfaceC1164900gJJ);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                        View completionView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nm3);
                        this.LJI = completionView;
                        View ecomGuideRobotView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.hdw);
                        this.LJII = ecomGuideRobotView;
                        this.LJIIIIZZ = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.kbl);
                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                        linkedHashSet.addAll(this.LJ);
                        this.LJIIIZ = linkedHashSet;
                        Intrinsics.checkNotNullExpressionValue(ecomGuideRobotView, "ecomGuideRobotView");
                        Intrinsics.checkNotNullExpressionValue(completionView, "completionView");
                        this.LJIIJ = new SearchSugGuideRobotIcon(ecomGuideRobotView, completionView);
                    }

                    @Override // X.C1165230gJq
                    public final void LIZJ(int i, SearchSugEntity entity, String str, String str2) {
                        Intrinsics.checkNotNullParameter(entity, "entity");
                        C1165230gJq.LJ(this.LJIIJ, entity, str, i, str2);
                    }

                    @Override // X.C1165230gJq
                    public final void LIZLLL(int i, SearchSugEntity entity, String str, String str2) {
                        Intrinsics.checkNotNullParameter(entity, "entity");
                        super.LIZLLL(i, entity, str, str2);
                        if (SearchNewDesignEraAB.INSTANCE.enable()) {
                            this.LJIIIIZZ.setImageResource(R.drawable.__res_0x7f085655);
                        } else {
                            this.LJIIIIZZ.setImageResource(R.drawable.__res_0x7f0855e3);
                        }
                    }
                };
            }

            @Override // X.C1165090gJc
            public final void o2(int i, SearchSugEntity searchSugEntity) {
                String enterSearchFrom;
                String enterFromSecond;
                String str;
                if (searchSugEntity == null) {
                    return;
                }
                if (C1165260gJt.LJI(searchSugEntity)) {
                    SearchGuideRobotClickMobEvent searchGuideRobotClickMobEvent = new SearchGuideRobotClickMobEvent();
                    searchGuideRobotClickMobEvent.LJJI("words_source", "sug");
                    searchGuideRobotClickMobEvent.LJJI("words_content", searchSugEntity.LIZ());
                    searchGuideRobotClickMobEvent.LJJI("words_position", String.valueOf(Integer.valueOf(i)));
                    SearchEnterParam searchEnterParam = this.k;
                    String str2 = null;
                    if (searchEnterParam != null) {
                        enterSearchFrom = searchEnterParam.getEnterSearchFrom();
                    } else {
                        enterSearchFrom = null;
                    }
                    searchGuideRobotClickMobEvent.LJJIJIIJI(enterSearchFrom);
                    SearchEnterParam searchEnterParam2 = this.k;
                    if (searchEnterParam2 != null) {
                        enterFromSecond = searchEnterParam2.getEnterFromSecond();
                    } else {
                        enterFromSecond = null;
                    }
                    searchGuideRobotClickMobEvent.LJJJLL(enterFromSecond);
                    Map<String, String> mapLIZIZ = searchSugEntity.LIZIZ();
                    if (mapLIZIZ != null) {
                        str = mapLIZIZ.get("log_pb");
                    } else {
                        str = null;
                    }
                    searchGuideRobotClickMobEvent.LJJLIIIJL(str);
                    Map<String, String> mapLIZIZ2 = searchSugEntity.LIZIZ();
                    if (mapLIZIZ2 != null) {
                        str2 = mapLIZIZ2.get("impr_id");
                    }
                    searchGuideRobotClickMobEvent.LJJLIIIJ(str2);
                    searchGuideRobotClickMobEvent.LJJIIJ("a1128.b37436.c627258.d704348");
                    searchGuideRobotClickMobEvent.post();
                    return;
                }
                super.o2(i, searchSugEntity);
            }

            @Override // X.C1165090gJc
            public final void p2(int i, SearchSugEntity searchSugEntity) {
                String enterSearchFrom;
                String enterFromSecond;
                String str;
                if (searchSugEntity == null) {
                    return;
                }
                if (C1165260gJt.LJI(searchSugEntity)) {
                    if (!searchSugEntity.LJIIIIZZ()) {
                        searchSugEntity.LJIIL(true);
                        SearchGuideRobotShowMobEvent searchGuideRobotShowMobEvent = new SearchGuideRobotShowMobEvent();
                        searchGuideRobotShowMobEvent.LJJI("words_source", "sug");
                        searchGuideRobotShowMobEvent.LJJI("words_content", searchSugEntity.LIZ());
                        searchGuideRobotShowMobEvent.LJJI("words_position", String.valueOf(Integer.valueOf(i)));
                        SearchEnterParam searchEnterParam = this.k;
                        String str2 = null;
                        if (searchEnterParam != null) {
                            enterSearchFrom = searchEnterParam.getEnterSearchFrom();
                        } else {
                            enterSearchFrom = null;
                        }
                        searchGuideRobotShowMobEvent.LJJIJIIJI(enterSearchFrom);
                        SearchEnterParam searchEnterParam2 = this.k;
                        if (searchEnterParam2 != null) {
                            enterFromSecond = searchEnterParam2.getEnterFromSecond();
                        } else {
                            enterFromSecond = null;
                        }
                        searchGuideRobotShowMobEvent.LJJJLL(enterFromSecond);
                        Map<String, String> mapLIZIZ = searchSugEntity.LIZIZ();
                        if (mapLIZIZ != null) {
                            str = mapLIZIZ.get("log_pb");
                        } else {
                            str = null;
                        }
                        searchGuideRobotShowMobEvent.LJJLIIIJL(str);
                        Map<String, String> mapLIZIZ2 = searchSugEntity.LIZIZ();
                        if (mapLIZIZ2 != null) {
                            str2 = mapLIZIZ2.get("impr_id");
                        }
                        searchGuideRobotShowMobEvent.LJJLIIIJ(str2);
                        searchGuideRobotShowMobEvent.LJJIIJ("a1128.b37436.c627258.d704348");
                        searchGuideRobotShowMobEvent.post();
                        return;
                    }
                    return;
                }
                super.p2(i, searchSugEntity);
            }

            @Override // X.C1165090gJc, X.InterfaceC1165160gJj
            public final void LLFZ(final int i, final SearchSugEntity searchSugEntity, final String str, String str2) {
                int i2;
                float f;
                ViewGroup.MarginLayoutParams marginLayoutParams;
                super.LLFZ(i, searchSugEntity, str, str2);
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.itemView, new AbstractC2128308Fi() { // from class: X.0gJL
                    public String b;

                    @Override // X.AbstractViewOnTouchListenerC2128208Fh
                    public final void LIZIZ(MotionEvent event, View view2) {
                        Intrinsics.checkNotNullParameter(view2, "view");
                        Intrinsics.checkNotNullParameter(event, "event");
                        if (this.b != null) {
                            this.b = null;
                        }
                    }

                    @Override // X.AbstractViewOnTouchListenerC2128208Fh
                    public final void LIZJ(MotionEvent event, View view2) {
                        Intrinsics.checkNotNullParameter(view2, "view");
                        Intrinsics.checkNotNullParameter(event, "event");
                        System.currentTimeMillis();
                        if (this.c.f != null && searchSugEntity != null) {
                            String strLIZJ = C21579419Qn.LIZJ();
                            this.b = strLIZJ;
                            C1165190gJm c1165190gJm = this.c;
                            InterfaceC1164900gJJ interfaceC1164900gJJ = c1165190gJm.f;
                            if (interfaceC1164900gJJ != null) {
                                SearchSugEntity searchSugEntity2 = searchSugEntity;
                                String str3 = str;
                                if (str3 == null) {
                                    str3 = "";
                                }
                                int i3 = i;
                                if (strLIZJ == null) {
                                    strLIZJ = "";
                                }
                                interfaceC1164900gJJ.xy(searchSugEntity2, str3, i3, strLIZJ, new ALambdaS910S0100000_26(c1165190gJm, 40));
                            }
                        }
                    }

                    @Override // X.AbstractViewOnTouchListenerC2128208Fh
                    public final void LIZ(boolean z, View view2, MotionEvent event) {
                        Intrinsics.checkNotNullParameter(view2, "view");
                        Intrinsics.checkNotNullParameter(event, "event");
                        if (!z) {
                            if (this.b != null) {
                                this.b = null;
                            }
                        } else {
                            System.currentTimeMillis();
                            i2(i, searchSugEntity, str, Long.valueOf(this.a), this.c.itemView);
                        }
                        this.a = 0L;
                    }
                });
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.a7l);
                SearchNewDesignEraAB searchNewDesignEraAB = SearchNewDesignEraAB.INSTANCE;
                int i3 = 8;
                if (searchNewDesignEraAB.enable() && !C208000kN.LIZ()) {
                    i2 = 8;
                } else {
                    i2 = 0;
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i2);
                if (searchNewDesignEraAB.enable() && C208000kN.LIZ()) {
                    ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        marginLayoutParams.leftMargin = (int) UIUtils.dip2Px(this.itemView.getContext(), 20.0f);
                        marginLayoutParams.rightMargin = (int) UIUtils.dip2Px(this.itemView.getContext(), 20.0f);
                    }
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F1F1F2"));
                }
                ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.nm3);
                if (!searchNewDesignEraAB.enable()) {
                    i3 = 0;
                }
                imageView.setVisibility(i3);
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3cg_res_0x7f0abebc);
                if (searchNewDesignEraAB.enable()) {
                    f = 15.0f;
                } else {
                    f = 16.0f;
                }
                textView.setTextSize(f);
                if (searchNewDesignEraAB.enable()) {
                    this.itemView.setBackgroundColor(0);
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
                } else {
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.TextPrimary));
                }
            }

            @Override // X.C1165090gJc
            public final void j2(Context context, int i, SearchSugEntity searchSugEntity, String str, Long l, View view2) {
                String robotLink;
                if (searchSugEntity != null && str != null && context != null && view2 != null) {
                    if (C1165260gJt.LJI(searchSugEntity)) {
                        BtmSDK btmSDK = BtmSDK.INSTANCE;
                        PageFinder pageFinderVia = PageFinder.via(view2);
                        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                        String strCreateJumpSourceBtmToken = btmSDK.createJumpSourceBtmToken("c627258.d704348", pageFinderVia, null);
                        SugExtraInfo sugExtraInfoLJ = searchSugEntity.LJ();
                        if (sugExtraInfoLJ != null) {
                            robotLink = sugExtraInfoLJ.getRobotLink();
                        } else {
                            robotLink = null;
                        }
                        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, robotLink);
                        smartRouteBuildRoute.withParam("source_btm_token", strCreateJumpSourceBtmToken);
                        smartRouteBuildRoute.open();
                        return;
                    }
                    super.j2(context, i, searchSugEntity, str, l, view2);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService
    public final Object LJJIJIL(OrderSearchMiddleActivity orderSearchMiddleActivity, String str, Continuation continuation) {
        Object objLIZ = C2320808wN.LIZ(orderSearchMiddleActivity, str, continuation);
        if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZ;
        }
        return Unit.INSTANCE;
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService
    public final void LJJII(Context context, Intent intent, SearchEnterParam searchEnterParam) {
        Class<?> cls;
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(searchEnterParam, "searchEnterParam");
        if (searchEnterParam.getPageType() == 0) {
            cls = SearchResultCommodityActivityForDialog.class;
        } else {
            cls = SearchResultForCommodityActivity.class;
        }
        intent.setClass(context, cls);
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0gPQ] */
    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService
    public final C1168690gPQ LJJIII(RecyclerView recyclerView, C885570Yhs c885570Yhs, BulletWrapperView itemView, CachalotContext cachalotContext) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        if ((itemView instanceof BulletWrapperView) && (cachalotContext instanceof CachalotContext)) {
            return new CommoditySearchIntermediateBulletDelegate(recyclerView, c885570Yhs, itemView, cachalotContext) { // from class: X.0gPQ
                @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.CommoditySearchIntermediateBulletDelegate, com.ss.android.ugc.aweme.discover.lynx.delegate.SearchIntermediateBulletDelegate, com.ss.android.ugc.aweme.discover.lynx.delegate.SearchBaseBulletDelegate, com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer, androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    super.onStateChanged(lifecycleOwner, event);
                }
            };
        }
        return null;
    }
}
