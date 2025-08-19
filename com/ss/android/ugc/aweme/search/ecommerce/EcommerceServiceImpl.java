package com.ss.android.ugc.aweme.search.ecommerce;

import O.O;
import X.AbstractC1023460cdB;
import X.AbstractC1198160hAx;
import X.C017R;
import X.C0BNZ;
import X.C0QLV;
import X.C0YLT;
import X.C0YNF;
import X.C0YNH;
import X.C0YNI;
import X.C0Z05;
import X.C0Z39;
import X.C0ZJ5;
import X.C0ZJ7;
import X.C0ZJ9;
import X.C0ZK7;
import X.C1017030cSo;
import X.C1033740ctl;
import X.C1166130gLI;
import X.C1167470gNS;
import X.C1170610gSW;
import X.C1170930gT2;
import X.C1170990gT8;
import X.C1171000gT9;
import X.C1171010gTA;
import X.C1171020gTB;
import X.C1171030gTC;
import X.C1171040gTD;
import X.C1171050gTE;
import X.C1171060gTF;
import X.C1171070gTG;
import X.C1174180gYH;
import X.C1174310gYU;
import X.C1175110gZm;
import X.C1175130gZo;
import X.C1175370gaC;
import X.C1178130gee;
import X.C1178140gef;
import X.C1178790gfi;
import X.C1179530ggu;
import X.C1180010ghg;
import X.C1180040ghj;
import X.C1180050ghk;
import X.C1180110ghq;
import X.C1181530gk8;
import X.C1181550gkA;
import X.C1181560gkB;
import X.C1181570gkC;
import X.C1181590gkE;
import X.C1181600gkF;
import X.C1181620gkH;
import X.C1181640gkJ;
import X.C1182470gle;
import X.C1184230goU;
import X.C1185050gpo;
import X.C1189180gwT;
import X.C1199050hCO;
import X.C1200190hEE;
import X.C1211470hWQ;
import X.C1211500hWT;
import X.C1339440kqp;
import X.C177300fQ;
import X.C2038507rw;
import X.C21052086l;
import X.C399740Ff7;
import X.C410370FwG;
import X.C614260NwL;
import X.C843503Be;
import X.C861680XkR;
import X.C875470YFy;
import X.C882450Ycq;
import X.C882470Ycs;
import X.C886260Yiz;
import X.C896760Yzv;
import X.C901750ZJa;
import X.InterfaceC1175240gZz;
import X.InterfaceC1175980gbB;
import X.InterfaceC1195620h6r;
import X.InterfaceC886250Yiy;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.api.IECInflowService;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.hostapi.IHybridECSdkService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.commerce.base.util.ScreenUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment;
import com.ss.android.ugc.aweme.discover.commodity.absettings.ECSearchTabFilterExperimrnt;
import com.ss.android.ugc.aweme.discover.commodity.holder.selects.SelectStatusViewModel;
import com.ss.android.ugc.aweme.discover.commodity.marketing.MarketingLynxServiceImpl;
import com.ss.android.ugc.aweme.discover.commodity.marketing.service.MarketingLynxService;
import com.ss.android.ugc.aweme.discover.commodity.marketing.service.MarketingRitService;
import com.ss.android.ugc.aweme.discover.commodity.mob.ECSearchSchemaMonitorEvent;
import com.ss.android.ugc.aweme.discover.commodity.optimize.SearchCommodityPrefetch;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel;
import com.ss.android.ugc.aweme.discover.model.RealTimePushTriggerInfo;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.tab.ISearchCommodityTabViewModel;
import com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.search.activity.SearchResultActivity;
import com.ss.android.ugc.aweme.search.common.ECHybridSearchResultFragment;
import com.ss.android.ugc.aweme.search.common.ECSearchResultFragment;
import com.ss.android.ugc.aweme.search.common.ab.ECSearchABFragment;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.common.kiwifruit.bullet.KiwiLynxAutoPlayHelper;
import com.ss.android.ugc.aweme.search.common.middlebff.config.MiddlePageBffAB;
import com.ss.android.ugc.aweme.search.common.middlebff.config.MiddlePageBffBoostAB;
import com.ss.android.ugc.aweme.search.common.paycard.SearchRecommendCardStrategy;
import com.ss.android.ugc.aweme.search.common.tab.ECSearchTabViewModel;
import com.ss.android.ugc.aweme.search.common.tab.ECTabFeedManager;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.search.ecommerce.api.middlepage.IEcMiddlePageBffCenter;
import com.ss.android.ugc.aweme.search.ecommerce.api.middlepage.IEcMiddlePageBffManager;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.model.commodity.CommodityResultParam;
import com.ss.android.ugc.aweme.search.performance.EcomSearchSnapBoost;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel;
import com.ss.android.ugc.aweme.search.vision.result.PhotoBaseBottomSheetDialogFragment;
import com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchBaseFragment;
import com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchResultFragment;
import com.ss.android.ugc.aweme.search.vision.result.lynx.LynxPhotoSearchResult;
import com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchResultV1Fragment;
import com.ss.android.ugc.aweme.search.vision.settings.ECSearchALogExperiment;
import com.ss.android.ugc.aweme.search.vision.settings.PhotoSearchALogSettings;
import com.ss.android.ugc.aweme.search.vision.util.Utils;
import com.ss.android.ugc.aweme.settings.SearchAdParamsSettings;
import com.ss.android.ugc.aweme.settings.SearchBcmChainSettings;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.BtnUnit;
import com.ss.ugc.aweme.CommonBtnBasicInfoStruct;
import com.ss.ugc.aweme.CommonBtnInfoStruct;
import com.ss.ugc.aweme.CommonBtnStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS298S0300000_24;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class EcommerceServiceImpl implements EcommerceService {
    public static volatile EcommerceServiceImpl LIZIZ;

    public static EcommerceServiceImpl LJLJJI() {
        if (LIZIZ == null) {
            synchronized (EcommerceServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new EcommerceServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final C0YLT LIZIZ() {
        return C0YLT.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final void LIZJ() {
        SearchCommodityPrefetch searchCommodityPrefetch = SearchCommodityPrefetch.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final void LJIJI() {
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final void LJJIIJ() {
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final void LJJIJIL() {
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final C0ZK7 LJJIJLIJ() {
        return C0ZK7.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final void LJJJ() {
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final void LJJJJ() {
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final void LJJJLIIL() {
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final void LJJZZI() {
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final void LJJZZIII() {
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final IEcMiddlePageBffCenter getMiddlePageBffCenter() {
        return new IEcMiddlePageBffCenter() { // from class: X.0gPw
            public static C1169000gPv LIZIZ;

            @Override // com.ss.android.ugc.aweme.search.ecommerce.api.middlepage.IEcMiddlePageBffCenter
            public final void release() {
                LIZIZ = null;
            }

            @Override // com.ss.android.ugc.aweme.search.ecommerce.api.middlepage.IEcMiddlePageBffCenter
            public final IEcMiddlePageBffManager get() {
                return LIZIZ;
            }

            @Override // com.ss.android.ugc.aweme.search.ecommerce.api.middlepage.IEcMiddlePageBffCenter
            public final IEcMiddlePageBffManager create() {
                C1169000gPv c1169000gPv = new C1169000gPv();
                LIZIZ = c1169000gPv;
                return c1169000gPv;
            }

            @Override // com.ss.android.ugc.aweme.search.ecommerce.api.middlepage.IEcMiddlePageBffCenter
            public final boolean LIZ() {
                Lazy lazy = MiddlePageBffBoostAB.LIZ;
                if (((Number) MiddlePageBffBoostAB.LIZ.getValue()).intValue() == 1) {
                    return true;
                }
                return false;
            }

            @Override // com.ss.android.ugc.aweme.search.ecommerce.api.middlepage.IEcMiddlePageBffCenter
            public final boolean isMiddlePageBffEnable() {
                if (((Number) MiddlePageBffAB.LIZ.getValue()).intValue() == 1) {
                    return true;
                }
                return false;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final void snapBoostEcomSearchClass() {
        EcomSearchSnapBoost.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final C901750ZJa LJIJ() {
        return new C901750ZJa();
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final MarketingRitService LJIJJ() {
        return C1171070gTG.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final ECHybridSearchResultFragment LJJLJ() {
        return new ECHybridSearchResultFragment();
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final C614260NwL getECMarketingService() {
        return new C614260NwL();
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final MarketingLynxService getMarketingLynxService() {
        return new MarketingLynxServiceImpl();
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final boolean LJJ() {
        return C0Z05.LIZ().LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final boolean LJJIJ() {
        return C0Z05.LIZ().LIZ();
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final boolean LJJJJJ() {
        return C0Z05.LIZ().LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final C1178130gee LJJJJLL() {
        if (SearchTool.LJIIIZ() && C177300fQ.LIZ) {
            return C1178130gee.LIZ;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final void LJJJLZIJ() {
        if (SearchRecommendCardStrategy.LIZ() != 0) {
            EventCenter.unregisterJsEventSubscriber("ecom_trade_pay_success_page_event", C1170930gT2.LIZJ);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final ECSearchParam LJLIL() {
        return (ECSearchParam) CollectionsKt___CollectionsKt.lastOrNull((List) C1174310gYU.LIZ);
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final String getAdId() {
        if (SearchAdParamsSettings.INSTANCE.isSwitch()) {
            return C1181620gkH.LIZ;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final boolean LJIIIIZZ() {
        if (((Number) PhotoSearchALogSettings.LIZ.getValue()).intValue() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final int LJJJI() {
        ECSearchParam eCSearchParam = (ECSearchParam) CollectionsKt___CollectionsKt.lastOrNull((List) C1174310gYU.LIZ);
        if (eCSearchParam != null) {
            return eCSearchParam.getPageType();
        }
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final Pair<Integer, Integer> LJJJJI() {
        if (C1185050gpo.LJIIJ) {
            ScreenUtil screenUtil = ScreenUtil.INSTANCE;
            return new Pair<>(Integer.valueOf((int) (screenUtil.getScreenWidth() * 0.1d)), Integer.valueOf((int) (screenUtil.getScreenHeight() * 0.9d)));
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final void LJJIL(Fragment fragment) {
        Utils.LJIJ(fragment);
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final void LJJJJJL(int i) {
        C1211470hWQ.LIZ = i;
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final void setAdId(String str) {
        C1181620gkH.LIZ = str;
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final SelectStatusViewModel LIZLLL(Context context) {
        float f = SelectStatusViewModel.o;
        return C0ZJ7.LIZ(context);
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final Map<String, Object> LJIIJ(SearchResultParam searchResultParam) {
        return C1033740ctl.LIZ(searchResultParam);
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final boolean LJIILL(SearchAggregateCommodity searchAggregateCommodity) {
        return C0YNF.LJIILLIIL(searchAggregateCommodity);
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final boolean LJJII(SearchResultParam searchResultParam) {
        return C1178790gfi.LIZJ(searchResultParam);
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final String LJJIII(SearchAggregateCommodity searchAggregateCommodity) {
        return C0YNF.LIZ(searchAggregateCommodity);
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final C1181600gkF LJJIIJZLJL(FragmentActivity fragmentActivity) {
        int i = C1181600gkF.p;
        return C843503Be.LIZ(fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final boolean LJJIIZ(Context context) {
        return C1178790gfi.LIZ(context);
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final String LJJJJZ(Context context) {
        return C0YNF.LIZLLL(context);
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final boolean LJJJLL(SearchEnterParam searchEnterParam) {
        return C1178790gfi.LIZIZ(searchEnterParam);
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final boolean LJJLIIIIJ(String str) {
        return C017R.LIZ(str);
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final boolean LJJLIIIJLLLLLLLZ(SearchAggregateCommodity searchAggregateCommodity) {
        return C0YNF.LJIIZILJ(searchAggregateCommodity);
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final boolean LJLI(SearchAggregateCommodity searchAggregateCommodity) {
        return C0YNF.LJIJJ(searchAggregateCommodity);
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final String LJLILLLLZI(SearchAggregateCommodity searchAggregateCommodity) {
        return C0YNF.LIZIZ(searchAggregateCommodity);
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final boolean fromPhotoSearch(Context context) {
        return C1178790gfi.LIZLLL(context);
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final boolean LJFF(Fragment fragment) {
        if (fragment != null && fragment.isDetached()) {
            return false;
        }
        return fragment instanceof ECSearchResultFragment;
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final String LJIIIZ(Aweme aweme) {
        String logExtra;
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ == null || (logExtra = awemeRawAdLIZIZ.getLogExtra()) == null) {
            return "";
        }
        return logExtra;
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final int LJIILLIIL(InterfaceC1195620h6r interfaceC1195620h6r) {
        C1189180gwT c1189180gwT;
        PhotoEnterModel photoEnterModel = null;
        if ((interfaceC1195620h6r instanceof C1189180gwT) && (c1189180gwT = (C1189180gwT) interfaceC1195620h6r) != null) {
            photoEnterModel = c1189180gwT.a;
        }
        return Utils.LIZLLL(photoEnterModel);
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final C1017030cSo LJIIZILJ(SearchGridCommodityFragment searchGridCommodityFragment) {
        if (searchGridCommodityFragment.isDetached()) {
            return null;
        }
        return new C1017030cSo(searchGridCommodityFragment);
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final C1199050hCO LJIJJLI(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        return C1181560gkB.LIZ(fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final void LJJI(final C0QLV inflaterOwner) {
        Intrinsics.checkNotNullParameter(inflaterOwner, "inflaterOwner");
        C1179530ggu.LIZ.post(new Runnable() { // from class: X.0QOk
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC1017790cU2 inflater = inflaterOwner.getInflater();
                if (inflater instanceof AbstractC673860QOn) {
                    C673850QOm c673850QOmLJ = ((AbstractC673860QOn) inflater).LJ();
                    if (ABManager.getInstance().getIntValue(true, "ecom_search_async_inflate_slim", 31744, 0) != 1) {
                        c673850QOmLJ.LIZ(R.layout.__res_0x7f0d3197, 4);
                        c673850QOmLJ.LIZ(R.layout.__res_0x7f0d3199, 4);
                        c673850QOmLJ.LIZ(R.layout.__res_0x7f0d3194, 4);
                    }
                    c673850QOmLJ.LIZIZ.LIZLLL(c673850QOmLJ, 0L);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final MarketingRitService LJJIIZI(Object obj) {
        if (obj instanceof SearchBaseFragment) {
            return C1171070gTG.LIZIZ((Fragment) obj);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final C0Z39 LJJIJIIJIL(AbstractC1023460cdB abstractC1023460cdB) {
        if (abstractC1023460cdB instanceof C882450Ycq) {
            return new C0Z39((C882450Ycq) abstractC1023460cdB);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final C1189180gwT LJJJIL(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        return C0YNI.LIZIZ(fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final boolean LJJJZ(ScrollStateObserver scrollStateObserver) {
        if (C882470Ycs.LIZ(scrollStateObserver) != null) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final void LJJLI(Object obj) {
        if (obj instanceof SearchBaseFragment) {
            C1171070gTG.LIZ((Fragment) obj);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final void LJJLJLI(ScrollStateObserver scrollStateObserver) {
        if (scrollStateObserver != null && C882470Ycs.LIZ(scrollStateObserver) != null) {
            scrollStateObserver.LJIJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final boolean LJL(RecyclerView.ViewHolder viewHolder) {
        if (viewHolder != null && (viewHolder instanceof C1184230goU)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final void LJLIIL(Object obj) {
        if (obj instanceof SearchBaseFragment) {
            C1171070gTG.LIZLLL((Fragment) obj);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final String getSearchResultPageAllTabBtm(String str) {
        C1175110gZm c1175110gZmLIZ;
        if (str == null || (c1175110gZmLIZ = C1166130gLI.LIZ(str)) == null) {
            return null;
        }
        return c1175110gZmLIZ.LIZ();
    }

    /* renamed from: com.ss.android.ugc.aweme.search.ecommerce.EcommerceServiceImpl$createStaggeredGridDoubleColumnDecoration$1, reason: invalid class name */
    public final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<View, Boolean> {
        public AnonymousClass1(Object obj) {
            super(1, obj, C875470YFy.class, "needDecoration", "needDecoration(Landroid/view/View;)Z", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(View p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            this.receiver.getClass();
            return Boolean.valueOf(C875470YFy.LIZ(p0));
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.search.ecommerce.EcommerceServiceImpl$createStaggeredGridDoubleColumnDecoration$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<View, Boolean> {
        public AnonymousClass2(Object obj) {
            super(1, obj, C875470YFy.class, "needDecoration", "needDecoration(Landroid/view/View;)Z", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(View p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            this.receiver.getClass();
            return Boolean.valueOf(C875470YFy.LIZ(p0));
        }
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final void LJI(SearchResultParam searchResultParam) {
        Intrinsics.checkNotNullParameter(searchResultParam, "searchResultParam");
        if (SearchRecommendCardStrategy.LIZ() != 0) {
            C1170930gT2.LIZIZ = searchResultParam;
            EventCenter.registerJsEventSubscriber("ecom_trade_pay_success_page_event", C1170930gT2.LIZJ);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final String LJIILIIL(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        String creativeIdStr;
        if (aweme == null || !aweme.isAd() || !C861680XkR.LIZ() || aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr()) == null) {
            return "";
        }
        return creativeIdStr;
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final void LJJIFFI(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C1180050ghk c1180050ghkLIZ = C1180040ghj.LIZ(fragment);
        if (c1180050ghkLIZ != null) {
            c1180050ghkLIZ.c = false;
            ((ArrayList) c1180050ghkLIZ.b).clear();
        }
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final Boolean LJJIJIIJI(ScrollStateObserver scrollStateObserver) {
        KiwiLynxAutoPlayHelper kiwiLynxAutoPlayHelperLIZ = C882470Ycs.LIZ(scrollStateObserver);
        if (kiwiLynxAutoPlayHelperLIZ != null) {
            return Boolean.valueOf(kiwiLynxAutoPlayHelperLIZ.LLZLLIL());
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final void LJJLIIIJ(View parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.p2u);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final InterfaceC1175980gbB LJJLIIIJILLIZJL(SearchResultActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        return (InterfaceC1175980gbB) ViewModelProviders.of(fragmentActivity).get(C1178140gef.class);
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final boolean LJJLIIIJJI(String businessName) {
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        ECSearchALogExperiment.LIZ.getClass();
        Object[] objArr = (Object[]) ECSearchALogExperiment.LIZIZ.getValue();
        if (objArr != null) {
            return ArraysKt___ArraysKt.contains((String[]) objArr, businessName);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final C1180110ghq LJJLIIIJJIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C1180110ghq(context, false, 1, false, null, 110);
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final C1180010ghg LJJLIIIJLJLI(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C1180010ghg(context, false, 1, false, null, 110);
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final String LJJLIIJ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        String creativeIdStr;
        if (aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr()) == null) {
            return "";
        }
        return creativeIdStr;
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final ISearchCommodityTabViewModel LJJLL(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        return (ISearchCommodityTabViewModel) ViewModelProviders.of(fragmentActivity).get(C0ZJ5.class);
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final PhotoSearchBaseFragment LJLJI(String str) {
        if (str == null) {
            str = "";
        }
        if (C1200190hEE.LIZ(str)) {
            return new PhotoSearchResultV1Fragment();
        }
        return new PhotoSearchResultFragment();
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final RecyclerView.ItemDecoration createStaggeredGridDoubleColumnDecoration(int i) {
        return new C0BNZ(0.0f, 0.0f, 0.0f, Integer.valueOf(i), new AnonymousClass2(C0BNZ.g));
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final List<Behavior> getBehaviors(ContextProviderFactory contextProviderFactory) {
        try {
            return CollectionsKt__CollectionsJVMKt.listOf(new Behavior() { // from class: X.0hE6
                @Override // com.lynx.tasm.behavior.Behavior
                public final LynxUI<?> createUI(LynxContext lynxContext) {
                    if (lynxContext == null) {
                        LynxUI<?> lynxUICreateUI = super.createUI(lynxContext);
                        Intrinsics.checkNotNullExpressionValue(lynxUICreateUI, "createUI(...)");
                        return lynxUICreateUI;
                    }
                    return new LynxPhotoSearchResult(lynxContext);
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.eco1.EcommerceServiceImpl", "gbeh1", "java/lang/Exception", ProfileManager.VERSION);
            return CollectionsKt__CollectionsKt.emptyList();
        }
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final String LIZ(FragmentActivity fragmentActivity) {
        int iIntValue;
        TabFeedModel tabFeedModelYk1;
        NextLiveData<Integer> nextLiveDataYk1;
        Integer value;
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        ECSearchTabViewModel eCSearchTabViewModelLIZ = C2038507rw.LIZ(C1174180gYH.LIZIZ());
        if (eCSearchTabViewModelLIZ != null && (nextLiveDataYk1 = eCSearchTabViewModelLIZ.Yk1()) != null && (value = nextLiveDataYk1.getValue()) != null) {
            iIntValue = value.intValue();
        } else {
            iIntValue = 0;
        }
        ECTabFeedManager eCTabFeedManagerLIZ = C0YNH.LIZ(C1174180gYH.LIZIZ());
        if (eCTabFeedManagerLIZ == null || (tabFeedModelYk1 = eCTabFeedManagerLIZ.Yk1(iIntValue)) == null) {
            return null;
        }
        return tabFeedModelYk1.getTabType();
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final boolean LJJLIIIJL(Aweme aweme) {
        CommonBtnStruct commonBtnStruct;
        List<CommonBtnInfoStruct> list;
        String str;
        CommonBtnBasicInfoStruct commonBtnBasicInfoStruct;
        List<BtnUnit> list2;
        if (aweme != null && C399740Ff7.LIZ(aweme) && (commonBtnStruct = aweme.commonButton) != null && (list = commonBtnStruct.buttonList) != null) {
            Iterator<T> it = list.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                CommonBtnInfoStruct commonBtnInfoStruct = (CommonBtnInfoStruct) next;
                CommonBtnBasicInfoStruct commonBtnBasicInfoStruct2 = commonBtnInfoStruct.basicInfo;
                if (commonBtnBasicInfoStruct2 != null) {
                    str = commonBtnBasicInfoStruct2.btnName;
                } else {
                    str = null;
                }
                if (Intrinsics.areEqual(str, "video_image_search") && (commonBtnBasicInfoStruct = commonBtnInfoStruct.basicInfo) != null && (list2 = commonBtnBasicInfoStruct.buttons) != null && !list2.isEmpty()) {
                    if (i == 0) {
                        return true;
                    }
                } else {
                    i = i2;
                }
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final Fragment getAbFragment(FragmentManager fm) {
        Intrinsics.checkNotNullParameter(fm, "fm");
        if (!C410370FwG.LIZ(fm.getFragments())) {
            List<Fragment> fragments = fm.getFragments();
            Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
            if (!(fragments instanceof Collection) || !fragments.isEmpty()) {
                Iterator<T> it = fragments.iterator();
                if (it.hasNext()) {
                    Fragment fragment = (Fragment) it.next();
                    if ((fragment instanceof ECSearchABFragment) && fragment.isVisible()) {
                        return fragment;
                    }
                    FragmentManager childFragmentManager = fragment.getChildFragmentManager();
                    Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
                    return getAbFragment(childFragmentManager);
                }
                return null;
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0037  */
    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Boolean LJLIIIL(com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver r10) {
        /*
            r9 = this;
            r2 = 0
            if (r10 != 0) goto L4
            return r2
        L4:
            com.ss.android.ugc.aweme.search.common.kiwifruit.bullet.KiwiLynxAutoPlayHelper r6 = X.C882470Ycs.LIZ(r10)
            if (r6 == 0) goto Lb0
            boolean r0 = r6.l0()
            r4 = 0
            if (r0 != 0) goto L9a
            boolean r0 = r10 instanceof X.C0Y9G
            r1 = 1
            if (r0 != 0) goto Lac
            boolean r0 = r10 instanceof X.C0Y9H
            if (r0 != 0) goto Lac
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoScrollObserver
            if (r0 != 0) goto Lac
            r10 = r2
        L1f:
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.search.components.media.SearchAutoPlayScrollStateObserver
            if (r0 == 0) goto L9f
            com.ss.android.ugc.aweme.search.components.media.SearchAutoPlayScrollStateObserver r10 = (com.ss.android.ugc.aweme.search.components.media.SearchAutoPlayScrollStateObserver) r10
            kotlin.jvm.functions.Function0<? extends X.0Y9b> r0 = r10.k
            if (r0 == 0) goto L9a
            java.lang.Object r0 = r0.invoke()
            X.0Y9b r0 = (X.InterfaceC873680Y9b) r0
            if (r0 == 0) goto L9a
            android.view.View r7 = r0.LJJLIIIJLLLLLLLZ()
        L35:
            if (r7 == 0) goto L9a
            android.graphics.Rect r0 = r6.LIZIZ(r7)
            int r5 = r0.height()
            android.graphics.Rect r8 = r6.LIZIZ(r7)
            kotlin.Lazy r0 = r6.d
            java.lang.Object r0 = r0.getValue()
            android.graphics.Rect r0 = (android.graphics.Rect) r0
            r6.LIZ(r7, r0, r1)
            kotlin.Lazy r0 = r6.d
            java.lang.Object r0 = r0.getValue()
            android.graphics.Rect r0 = (android.graphics.Rect) r0
            int r2 = r0.top
            X.0gkG r0 = r6.J1()
            int r1 = r0.LIZIZ()
            int r1 = r1 + r2
            int r0 = r8.top
            int r3 = java.lang.Math.max(r0, r2)
            int r0 = r8.bottom
            int r2 = java.lang.Math.min(r0, r1)
            int r1 = r8.left
            int r0 = r8.top
            r8.set(r1, r0, r3, r2)
            int r1 = r8.height()
            kotlin.Lazy r0 = r6.d
            java.lang.Object r0 = r0.getValue()
            android.graphics.Rect r0 = (android.graphics.Rect) r0
            r6.LIZ(r7, r0, r4)
            int r3 = r0.height()
            float r2 = (float) r1
            float r1 = (float) r5
            r0 = 1056964608(0x3f000000, float:0.5)
            float r1 = r1 * r0
            int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r0 >= 0) goto L99
            float r1 = (float) r3
            r0 = 1058642330(0x3f19999a, float:0.6)
            float r1 = r1 * r0
            int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r0 < 0) goto L9a
        L99:
            r4 = 1
        L9a:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
            return r0
        L9f:
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoScrollObserver
            if (r0 == 0) goto L9a
            com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoScrollObserver r10 = (com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoScrollObserver) r10
            X.0Y9b r0 = r10.k
            android.view.View r7 = r0.LJJLIIIJLLLLLLLZ()
            goto L35
        Lac:
            X.0Y9X r10 = (X.C0Y9X) r10
            goto L1f
        Lb0:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ecommerce.EcommerceServiceImpl.LJLIIIL(com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver):java.lang.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x01e5  */
    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1181640gkJ LJIIJJI(com.ss.android.ugc.aweme.search.model.SearchResultParam r14) {
        /*
            Method dump skipped, instructions count: 566
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ecommerce.EcommerceServiceImpl.LJIIJJI(com.ss.android.ugc.aweme.search.model.SearchResultParam):X.0gkJ");
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final C1182470gle LJJIJL(Context context, SearchGridCommodityFragment searchGridCommodityFragment) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C1182470gle(context, searchGridCommodityFragment);
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final Map LJJJJLI(View itemView, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        return C1211470hWQ.LIZ(itemView, enterFrom);
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final C896760Yzv LJJLIL(Fragment fragment, View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        return new C896760Yzv(itemView, fragment, false);
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final AbstractC1198160hAx LJIIL(FragmentActivity fragmentActivity, String str) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        if (str == null) {
            str = "";
        }
        if (C1200190hEE.LIZ(str)) {
            return C1181570gkC.LIZ(fragmentActivity);
        }
        return C1181550gkA.LIZ(fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final String LJJIZ(Context context, SearchAggregateCommodity searchAggregateCommodity) {
        if ((C0YNF.LJIIZILJ(searchAggregateCommodity) || C0YNF.LJIJJ(searchAggregateCommodity) || C0YNF.LJIILLIIL(searchAggregateCommodity)) && C861680XkR.LIZ()) {
            return C0YNF.LIZLLL(context);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final C0ZJ9 getTabFeedManager(FragmentActivity fragmentActivity, Fragment fragment) {
        ECSearchResultFragment eCSearchResultFragment;
        InterfaceC1175240gZz interfaceC1175240gZzZV;
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        if (!(fragment instanceof ECSearchResultFragment) || (eCSearchResultFragment = (ECSearchResultFragment) fragment) == null || (interfaceC1175240gZzZV = eCSearchResultFragment.zV()) == null) {
            return null;
        }
        return interfaceC1175240gZzZV.Tc();
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final void LJIILJJIL(ArrayList<IBridgeMethod> jsbList, ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(jsbList, "jsbList");
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        jsbList.add(new C1171020gTB(contextProviderFactory));
        jsbList.add(new C1171060gTF(contextProviderFactory));
        jsbList.add(new C1171040gTD(contextProviderFactory));
        jsbList.add(new C1171010gTA(contextProviderFactory));
        jsbList.add(new C1171000gT9(contextProviderFactory));
        jsbList.add(new C1171050gTE(contextProviderFactory));
        jsbList.add(new C1171030gTC(contextProviderFactory));
        jsbList.add(new C1170990gT8(contextProviderFactory));
        jsbList.add(new C1167470gNS(contextProviderFactory));
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final C886260Yiz LJIL(View itemView, SearchRecomWordModel searchRecomWordModel, InterfaceC886250Yiy videoViewHolder) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(searchRecomWordModel, "searchRecomWordModel");
        Intrinsics.checkNotNullParameter(videoViewHolder, "videoViewHolder");
        return new C886260Yiz(itemView, searchRecomWordModel, videoViewHolder);
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final Intent LJJJJIZL(Context context, Uri routeUri, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(routeUri, "routeUri");
        List<String> list = C1175370gaC.LIZ;
        return C1175370gaC.LJII(context, routeUri, z);
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final C0BNZ LJJL(float f, float f2, float f3) {
        return new C0BNZ(f, f2, f3, null, new AnonymousClass1(C0BNZ.g));
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final void LJJZ(List list, JSONObject mobParams, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        C1339440kqp.LJ(new ALambdaS298S0300000_24(list, (List<SearchAggregateCommodity>) mobParams, (JSONObject) context, (Context) 30));
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final View createFallBackStatusView(ViewGroup parent, boolean z, boolean z2) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2fad, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final void LJJJJZI(String errorMsg, String tag, String label) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(label, "label");
        try {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Unit.INSTANCE;
            }
            callScope.getCallResult();
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.eco1.EcommerceServiceImpl", "sendAdMonitorEvent", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final boolean onScreenShotInterceptor(String filePath, FragmentActivity activity, Fragment fragment) {
        ActivityResultCaller activityResultCallerFindFragmentByTag;
        IECInflowService iECInflowService;
        String screenshotSearchSchema;
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(activity, "activity");
        try {
            FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
            if (supportFragmentManager != null && supportFragmentManager.findFragmentByTag("ec_photo_search_dialog_container_fragment") != null) {
                return true;
            }
            FragmentManager supportFragmentManager2 = activity.getSupportFragmentManager();
            if (supportFragmentManager2 != null && supportFragmentManager2.findFragmentByTag("photo_search_share_dialog") != null) {
                return true;
            }
            FragmentManager supportFragmentManager3 = activity.getSupportFragmentManager();
            if (supportFragmentManager3 != null) {
                activityResultCallerFindFragmentByTag = supportFragmentManager3.findFragmentByTag("video_product_flow");
            } else {
                activityResultCallerFindFragmentByTag = null;
            }
            if ((activityResultCallerFindFragmentByTag instanceof IECInflowService) && (iECInflowService = (IECInflowService) activityResultCallerFindFragmentByTag) != null && (screenshotSearchSchema = iECInflowService.getScreenshotSearchSchema()) != null) {
                new StringBuilder();
                SmartRouter.buildRoute(activity, O.C(screenshotSearchSchema, "&file_path=", filePath)).open();
                return true;
            }
            Result.m1866constructorimpl(null);
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.eco1.EcommerceServiceImpl", "onScreenShotInterceptor", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return false;
        }
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final C1170610gSW LJII(String channel, String enterFrom, String enterFromSecond, boolean z) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterFromSecond, "enterFromSecond");
        return new C1170610gSW(channel, enterFrom, enterFromSecond, z);
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final void switchEcomTab(String tabName, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        EventBusWrapper.post(new C1175130gZo(null, tabName, str, str2, str3, null, null));
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final void productDetailShotFilePathNotify(FragmentActivity fragmentActivity, String filePath, String extra, String screenShotWithQr) {
        FragmentManager supportFragmentManager;
        Fragment fragmentFindFragmentByTag;
        PhotoBaseBottomSheetDialogFragment photoBaseBottomSheetDialogFragment;
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(screenShotWithQr, "screenShotWithQr");
        if (fragmentActivity != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null && (fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("ec_photo_search_dialog_container_fragment")) != null && fragmentFindFragmentByTag.isAdded() && !fragmentFindFragmentByTag.isRemoving() && !fragmentFindFragmentByTag.isDetached() && (fragmentFindFragmentByTag instanceof PhotoBaseBottomSheetDialogFragment) && (photoBaseBottomSheetDialogFragment = (PhotoBaseBottomSheetDialogFragment) fragmentFindFragmentByTag) != null) {
            photoBaseBottomSheetDialogFragment.showSharePanel(filePath, extra, screenShotWithQr);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003e  */
    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View LJJJJL(android.view.ViewGroup r5, boolean r6, boolean r7, boolean r8) throws java.lang.Throwable {
        /*
            r4 = this;
            java.lang.String r0 = "parent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r2 = 0
            if (r6 == 0) goto L5c
            boolean r0 = X.C889770Yoe.LIZ(r7)
            r1 = 2131570599(0x7f0d2fa7, float:1.8766857E38)
            if (r0 == 0) goto L4f
            X.0YMq r0 = com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService r0 = X.C877210YMq.LIZIZ()
            if (r0 == 0) goto L42
            android.view.View r0 = r0.LJJJJJ(r1, r5)
            if (r0 == 0) goto L42
        L22:
            r3 = 1
            if (r8 == 0) goto L3a
            int r2 = X.C882180YcP.LIZ
            if (r2 == r3) goto L36
            r1 = 2
            if (r2 == r1) goto L3e
        L2c:
            r1 = 2131252333(0x7f08546d, float:1.8121337E38)
        L2f:
            r0.setBackgroundResource(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            return r0
        L36:
            r1 = 2131252334(0x7f08546e, float:1.812134E38)
            goto L2f
        L3a:
            int r1 = X.C882170YcO.LIZ
            if (r1 != r3) goto L2c
        L3e:
            r1 = 2131252335(0x7f08546f, float:1.8121341E38)
            goto L2f
        L42:
            android.content.Context r0 = r5.getContext()
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r0, r1, r5, r2)
            goto L22
        L4f:
            android.content.Context r0 = r5.getContext()
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r0, r1, r5, r2)
            goto L22
        L5c:
            boolean r0 = X.C889770Yoe.LIZ(r7)
            r1 = 2131571154(0x7f0d31d2, float:1.8767983E38)
            if (r0 == 0) goto L84
            X.0YMq r0 = com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService r0 = X.C877210YMq.LIZIZ()
            if (r0 == 0) goto L77
            android.view.View r0 = r0.LJJJJJ(r1, r5)
            if (r0 == 0) goto L77
            goto L22
        L77:
            android.content.Context r0 = r5.getContext()
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r0, r1, r5, r2)
            goto L22
        L84:
            android.content.Context r0 = r5.getContext()
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r0, r1, r5, r2)
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ecommerce.EcommerceServiceImpl.LJJJJL(android.view.ViewGroup, boolean, boolean, boolean):android.view.View");
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService
    public final C1181640gkJ LJ(final SearchResultParam searchResultParam, int i, int i2, final String keyword, final String searchSource, final String enterFrom, String str, final int i3, final String str2, final String str3, String currentPage, final String clientEngineExtra, String str4, int i4, String str5, int i5, RealTimePushTriggerInfo realTimePushTriggerInfo, String str6, String str7, Integer num, String str8, Integer num2, String str9, Integer num3, boolean z, int i6) {
        String extra;
        String groupId;
        String ecomSceneId;
        String ecomMarketAddress;
        String entranceTab;
        String ecomSearchPassThrough;
        String ecomSearchAllPassThrough;
        String searchForceInsertInfo;
        int i7;
        IHybridECSdkService hybridECSdkService;
        CommodityResultParam commodityResultParam;
        SearchEnterParam searchEnterParam;
        SearchEnterParam searchEnterParam2;
        SearchEnterParam searchEnterParam3;
        SearchEnterParam searchEnterParam4;
        SearchEnterParam searchEnterParam5;
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(searchSource, "searchSource");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(currentPage, "currentPage");
        Intrinsics.checkNotNullParameter(clientEngineExtra, "clientEngineExtra");
        Integer numValueOf = null;
        if (i == 0 && ECSearchSchemaMonitorEvent.LJJIFFI != null) {
            final Uri uri = ECSearchSchemaMonitorEvent.LJJIFFI;
            ECSearchSchemaMonitorEvent.LJJIFFI = null;
            Task.callInBackground(new Callable() { // from class: X.0gaL
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    String scheme;
                    String authority;
                    String ecomSceneId2;
                    String extra2;
                    String entranceTab2;
                    String groupId2;
                    SearchEnterParam searchEnterParam6;
                    SearchEnterParam searchEnterParam7;
                    SearchEnterParam searchEnterParam8;
                    SearchEnterParam searchEnterParam9;
                    SearchEnterParam searchEnterParam10;
                    ECSearchSchemaMonitorEvent eCSearchSchemaMonitorEvent = new ECSearchSchemaMonitorEvent();
                    Uri uri2 = uri;
                    String ecomMarketAddress2 = null;
                    if (uri2 != null) {
                        scheme = uri2.getScheme();
                    } else {
                        scheme = null;
                    }
                    eCSearchSchemaMonitorEvent.LJJI("protocol", scheme);
                    Uri uri3 = uri;
                    if (uri3 != null) {
                        authority = uri3.getAuthority();
                    } else {
                        authority = null;
                    }
                    eCSearchSchemaMonitorEvent.LJJI("host", authority);
                    String uri4 = String.valueOf(uri);
                    Intrinsics.checkNotNullParameter(uri4, "uri");
                    eCSearchSchemaMonitorEvent.LJJI("schema_uri", uri4);
                    eCSearchSchemaMonitorEvent.LJLJL(uri);
                    eCSearchSchemaMonitorEvent.LJJI("keyword", keyword);
                    eCSearchSchemaMonitorEvent.LJJI("query_correct_type", String.valueOf(i3));
                    eCSearchSchemaMonitorEvent.LJJI("enter_from", enterFrom);
                    eCSearchSchemaMonitorEvent.LJJI("enter_from_second", str3);
                    eCSearchSchemaMonitorEvent.LJJI("search_channel", str2);
                    eCSearchSchemaMonitorEvent.LJJI("search_source", searchSource);
                    SearchResultParam searchResultParam2 = searchResultParam;
                    if (searchResultParam2 != null && (searchEnterParam10 = searchResultParam2.getSearchEnterParam()) != null) {
                        ecomSceneId2 = searchEnterParam10.getEcomSceneId();
                    } else {
                        ecomSceneId2 = null;
                    }
                    eCSearchSchemaMonitorEvent.LJJI("ecom_scene_id", ecomSceneId2);
                    SearchResultParam searchResultParam3 = searchResultParam;
                    if (searchResultParam3 != null && (searchEnterParam9 = searchResultParam3.getSearchEnterParam()) != null) {
                        extra2 = searchEnterParam9.getExtra();
                    } else {
                        extra2 = null;
                    }
                    eCSearchSchemaMonitorEvent.LJJI(MiPushMessage.KEY_EXTRA, extra2);
                    eCSearchSchemaMonitorEvent.LJJI("client_engine_extra", clientEngineExtra);
                    SearchResultParam searchResultParam4 = searchResultParam;
                    if (searchResultParam4 != null && (searchEnterParam8 = searchResultParam4.getSearchEnterParam()) != null) {
                        entranceTab2 = searchEnterParam8.getEntranceTab();
                    } else {
                        entranceTab2 = null;
                    }
                    eCSearchSchemaMonitorEvent.LJJI("entrance_tab", entranceTab2);
                    SearchResultParam searchResultParam5 = searchResultParam;
                    if (searchResultParam5 != null && (searchEnterParam7 = searchResultParam5.getSearchEnterParam()) != null) {
                        groupId2 = searchEnterParam7.getGroupId();
                    } else {
                        groupId2 = null;
                    }
                    eCSearchSchemaMonitorEvent.LJJI("from_group_id", groupId2);
                    SearchResultParam searchResultParam6 = searchResultParam;
                    if (searchResultParam6 != null && (searchEnterParam6 = searchResultParam6.getSearchEnterParam()) != null) {
                        ecomMarketAddress2 = searchEnterParam6.getEcomMarketAddress();
                    }
                    eCSearchSchemaMonitorEvent.LJJI("address", ecomMarketAddress2);
                    eCSearchSchemaMonitorEvent.post();
                    return Unit.INSTANCE;
                }
            });
        }
        C1181530gk8 c1181530gk8 = new C1181530gk8();
        C1181640gkJ c1181640gkJ = c1181530gk8.LIZ;
        c1181640gkJ.b = searchResultParam;
        c1181640gkJ.d = i;
        c1181640gkJ.e = i2;
        c1181530gk8.LIZ.c = keyword;
        c1181530gk8.LIZ.h = searchSource;
        C1181640gkJ c1181640gkJ2 = c1181530gk8.LIZ;
        c1181640gkJ2.j = enterFrom;
        c1181640gkJ2.f = str;
        c1181640gkJ2.g = i3;
        c1181640gkJ2.i = str2;
        c1181640gkJ2.k = str3;
        c1181640gkJ2.f3007m = str4;
        c1181640gkJ2.n = i4;
        c1181640gkJ2.l = str5;
        if (searchResultParam != null && (searchEnterParam5 = searchResultParam.getSearchEnterParam()) != null) {
            extra = searchEnterParam5.getExtra();
        } else {
            extra = null;
        }
        c1181530gk8.LIZ.p = extra;
        if (searchResultParam != null && (searchEnterParam4 = searchResultParam.getSearchEnterParam()) != null) {
            groupId = searchEnterParam4.getGroupId();
        } else {
            groupId = null;
        }
        c1181530gk8.LIZ.q = groupId;
        if (searchResultParam != null && (searchEnterParam3 = searchResultParam.getSearchEnterParam()) != null) {
            ecomSceneId = searchEnterParam3.getEcomSceneId();
        } else {
            ecomSceneId = null;
        }
        c1181530gk8.LIZ.r = ecomSceneId;
        if (searchResultParam != null && (searchEnterParam2 = searchResultParam.getSearchEnterParam()) != null) {
            ecomMarketAddress = searchEnterParam2.getEcomMarketAddress();
        } else {
            ecomMarketAddress = null;
        }
        C1181640gkJ c1181640gkJ3 = c1181530gk8.LIZ;
        c1181640gkJ3.s = ecomMarketAddress;
        c1181640gkJ3.f3008t = currentPage;
        if (searchResultParam != null && (searchEnterParam = searchResultParam.getSearchEnterParam()) != null) {
            entranceTab = searchEnterParam.getEntranceTab();
        } else {
            entranceTab = null;
        }
        C1181640gkJ c1181640gkJ4 = c1181530gk8.LIZ;
        c1181640gkJ4.u = entranceTab;
        c1181640gkJ4.v = clientEngineExtra;
        c1181530gk8.LIZ(i, searchResultParam);
        if (searchResultParam != null) {
            ecomSearchPassThrough = searchResultParam.getEcomSearchPassThrough();
        } else {
            ecomSearchPassThrough = null;
        }
        c1181530gk8.LIZ.w = ecomSearchPassThrough;
        if (searchResultParam != null) {
            ecomSearchAllPassThrough = searchResultParam.getEcomSearchAllPassThrough();
        } else {
            ecomSearchAllPassThrough = null;
        }
        c1181530gk8.LIZ.x = ecomSearchAllPassThrough;
        if (searchResultParam != null && (commodityResultParam = searchResultParam.getCommodityResultParam()) != null) {
            searchForceInsertInfo = commodityResultParam.getSearchForceInsertInfo();
        } else {
            searchForceInsertInfo = null;
        }
        if (i == 0) {
            c1181530gk8.LIZ.z = searchForceInsertInfo;
        }
        if (realTimePushTriggerInfo != null) {
            c1181530gk8.LIZ.B = realTimePushTriggerInfo;
        }
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hybridECSdkService = iHybridHostServiceObtainECHostService.getHybridECSdkService()) != null) {
            numValueOf = Integer.valueOf(hybridECSdkService.getHomePageMallSource());
        }
        C1181640gkJ c1181640gkJ5 = c1181530gk8.LIZ;
        c1181640gkJ5.C = numValueOf;
        c1181640gkJ5.A = str6;
        if (i5 > 0) {
            c1181640gkJ5.o = i5;
        }
        c1181640gkJ5.E = str7;
        c1181640gkJ5.F = num;
        c1181640gkJ5.G = num2;
        c1181640gkJ5.H = num3;
        c1181640gkJ5.I = str8;
        c1181640gkJ5.f3005J = str9;
        Integer numValueOf2 = Integer.valueOf(ECSearchTabFilterExperimrnt.LIZ());
        C1181640gkJ c1181640gkJ6 = c1181530gk8.LIZ;
        c1181640gkJ6.K = numValueOf2;
        c1181640gkJ6.L = z;
        c1181640gkJ6.M = i6;
        try {
            JSONObject jSONObject = new JSONObject();
            String str10 = C21052086l.LIZIZ;
            int i8 = 1;
            if (C21052086l.LIZ) {
                i7 = 1;
            } else {
                i7 = 0;
            }
            jSONObject.put(str10, i7);
            if (!C1181590gkE.LIZ) {
                i8 = 0;
            }
            jSONObject.put("sort_and_filter_dynamic_refresh", i8);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            c1181530gk8.LIZ.f3006O = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            Result.m1866constructorimpl(c1181530gk8);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.eco1.EcommerceServiceImpl", "createSearchCommodityRequest", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (SearchBcmChainSettings.LIZ() && i == 0 && C1211500hWT.LIZIZ() != null) {
            c1181530gk8.LIZ.getClass();
        }
        return c1181530gk8.LIZ;
    }
}
