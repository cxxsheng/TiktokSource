package com.ss.android.ugc.aweme.search.vision.result.v1;

import X.AbstractC1023460cdB;
import X.C04D0;
import X.C06UG;
import X.C06UH;
import X.C0B60;
import X.C0CX3;
import X.C0WS8;
import X.C0YDX;
import X.C0YM8;
import X.C0YNI;
import X.C0YWK;
import X.C0Z53;
import X.C0Z7H;
import X.C0Z7Y;
import X.C0ZJ7;
import X.C1013190cMc;
import X.C1056803xz;
import X.C1065203zL;
import X.C1140180ffR;
import X.C1146530fpg;
import X.C1164630gIs;
import X.C1171070gTG;
import X.C1178790gfi;
import X.C1181560gkB;
import X.C1181570gkC;
import X.C1182980gmT;
import X.C1183050gma;
import X.C1184050goC;
import X.C1185630gqk;
import X.C1187760guB;
import X.C1187770guC;
import X.C1188080guh;
import X.C1188100guj;
import X.C1188180gur;
import X.C1188850gvw;
import X.C1189180gwT;
import X.C1189300gwf;
import X.C1192520h1r;
import X.C1192530h1s;
import X.C1193370h3E;
import X.C1193820h3x;
import X.C1194020h4H;
import X.C1194030h4I;
import X.C1196380h85;
import X.C1196550h8M;
import X.C1197710hAE;
import X.C1197900hAX;
import X.C1197930hAa;
import X.C1198550hBa;
import X.C1198640hBj;
import X.C1198830hC2;
import X.C1199050hCO;
import X.C1199340hCr;
import X.C1199750hDW;
import X.C1214150hak;
import X.C1322604zl;
import X.C1355405Cb;
import X.C1382205Mj;
import X.C2134708Hu;
import X.C526720KeR;
import X.C8398039t;
import X.C876030YIc;
import X.C877210YMq;
import X.C877770YOu;
import X.C882450Ycq;
import X.C890840YqN;
import X.C891160Yqt;
import X.C899580ZAr;
import X.InterfaceC1182630glu;
import X.InterfaceC1182950gmQ;
import X.InterfaceC1185680gqp;
import X.InterfaceC1193250h32;
import X.InterfaceC1198170hAy;
import X.InterfaceC1198860hC5;
import X.InterfaceC1198920hCB;
import X.InterfaceC1992507kW;
import X.InterfaceC882460Ycr;
import X.InterfaceC891190Yqw;
import X.InterfaceC970420bFd;
import X.RunnableC1197890hAW;
import X.RunnableC2014507o4;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS63S0100000_26;
import Y.ACallableS413S0100000_26;
import Y.AConsumerS113S0100000_26;
import Y.AObjectS164S0100000_26;
import Y.AUListenerS192S0100000_4;
import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.AutoRTLImageView;
import com.bytedance.ies.dmt.ui.widget.DmtLoadingLayout;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.common.applog.GlobalContext;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.discover.commodity.api.MarketingComponent;
import com.ss.android.ugc.aweme.discover.commodity.api.SuspensionItemsSection;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.ECSearchCommodityResponse;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.PageData;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.ResultSectionConfig;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.SuspensionLayer;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.VideoQueryData;
import com.ss.android.ugc.aweme.discover.commodity.helper.ECSearchImageOptHelper;
import com.ss.android.ugc.aweme.discover.commodity.holder.selects.SelectStatusViewModel;
import com.ss.android.ugc.aweme.discover.commodity.marketing.MarketingRitServiceImpl;
import com.ss.android.ugc.aweme.discover.commodity.marketing.service.MarketingRitService;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.FeelGoodInfo;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.ToastInfo;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.keyword.SearchKeywordViewModel;
import com.ss.android.ugc.aweme.marketing.api.DeliveryEventApi;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService;
import com.ss.android.ugc.aweme.search.common.list.inner.ECSearchRecyclerView;
import com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService;
import com.ss.android.ugc.aweme.search.mob.ECSearchPageActionEvent;
import com.ss.android.ugc.aweme.search.mob.ECSearchPageLifeCycleMobEvent;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.ShowSearchMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.model.commodity.CommodityResultParam;
import com.ss.android.ugc.aweme.search.monitor.SearchFluencyMonitor;
import com.ss.android.ugc.aweme.search.utils.FeelGoodEntranceParams;
import com.ss.android.ugc.aweme.search.utils.ISearchFeelGoodUtils;
import com.ss.android.ugc.aweme.search.vision.CommoditySearchActivity;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoSearchUIConfig;
import com.ss.android.ugc.aweme.search.vision.model.data.ResultPanelStatus;
import com.ss.android.ugc.aweme.search.vision.model.data.SearchPhotoRequest;
import com.ss.android.ugc.aweme.search.vision.result.abtest.PhotoSearchSortV2770AB;
import com.ss.android.ugc.aweme.search.vision.result.abtest.PhotoSearchUIRefactorAB;
import com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchBaseFragment;
import com.ss.android.ugc.aweme.search.vision.result.content.card.PicSearchCloseEvent;
import com.ss.android.ugc.aweme.search.vision.result.panel.widget.PhotoSearchAppBarStateChangeListener;
import com.ss.android.ugc.aweme.search.vision.result.panel.widget.PhotoSearchAppbarLayout;
import com.ss.android.ugc.aweme.search.vision.result.panel.widget.PhotoSearchCoordinatorLayout;
import com.ss.android.ugc.aweme.search.vision.result.status.DefaultStatusView;
import com.ss.android.ugc.aweme.search.vision.result.v1.CropImagesCardV1;
import com.ss.android.ugc.aweme.search.vision.result.v1.ECSearchListHelper;
import com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchModelV1;
import com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchResultV1Fragment;
import com.ss.android.ugc.aweme.search.vision.settings.PhotoSearchUIOptExperiment;
import com.ss.android.ugc.aweme.search.vision.util.Utils;
import com.ss.android.ugc.aweme.search.vision.widget.header.AppBarHeaderLevelViewContainer;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchResultViewModel;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS139S0110000_26;
import kotlin.jvm.internal.ALambdaS1S0130000_26;
import kotlin.jvm.internal.ALambdaS499S0200000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.ALambdaS941S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public class PhotoSearchResultV1Fragment extends PhotoSearchBaseFragment implements C0Z7H, C0YWK, C0Z53, InterfaceC891190Yqw, InterfaceC882460Ycr {
    public static final /* synthetic */ int y2 = 0;
    public C1188100guj A;
    public View B;
    public CoroutineScope C;
    public boolean D;
    public String E;
    public InterfaceC1198170hAy F;
    public C1192520h1r G;
    public boolean H;
    public PhotoScrollViewController H0;
    public FrameLayout I;

    /* renamed from: J, reason: collision with root package name */
    public C0B60 f12185J;
    public C06UG K;
    public MarketingComponent L;
    public boolean L0;
    public boolean L1;
    public C1193370h3E N;

    /* renamed from: O, reason: collision with root package name */
    public ViewGroup f12186O;
    public FrameLayout P;
    public C882450Ycq P0;
    public C1187760guB Q;
    public boolean R;
    public View S;
    public C0B60 T;
    public C0Z7Y U;
    public C1013190cMc V;
    public C1185630gqk V0;
    public String V1;
    public C06UH W;
    public ECSearchListHelper Z;
    public C0B60 b1;
    public int b2;
    public C1199050hCO e;
    public ViewGroup f;
    public PhotoSearchModelV1 g;
    public C1183050gma g1;
    public int g2;
    public C1189180gwT h;
    public ViewGroup j;
    public DefaultStatusView k;
    public LinearLayout l;

    /* renamed from: m, reason: collision with root package name */
    public LinearLayout f12189m;
    public LinearLayout n;
    public PhotoSearchAppbarLayout o;
    public C1199340hCr p;
    public InterfaceC1198860hC5 p1;
    public long p2;
    public C0B60 q;
    public View r;
    public CropImagesCardV1 s;

    /* renamed from: t, reason: collision with root package name */
    public ISearchCommonMobParamProvider f12190t;
    public ViewGroup u;
    public ViewGroup v;
    public boolean v2;
    public C0YM8 w;
    public PhotoSearchCoordinatorLayout x;
    public SearchKeywordViewModel y;
    public SelectStatusViewModel z;
    public Map<Integer, View> d = new LinkedHashMap();
    public boolean M = true;

    /* renamed from: X, reason: collision with root package name */
    public final boolean f12187X = true;

    /* renamed from: Y, reason: collision with root package name */
    public final int f12188Y = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 340, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public final RunnableC1197890hAW u1 = new Runnable() { // from class: X.0hAW
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            ECSearchRecyclerView eCSearchRecyclerView;
            a0 a0Var;
            ECSearchListHelper eCSearchListHelper = this.a.Z;
            if (eCSearchListHelper != null && (eCSearchRecyclerView = eCSearchListHelper.LIZ) != null) {
                eCSearchListHelper.LJIIL();
                C0YSS c0yssLIZ = C1220080hkJ.LIZ(eCSearchRecyclerView);
                if (c0yssLIZ != null && (a0Var = c0yssLIZ.LIZ) != null) {
                    a0Var.LJIILL();
                }
            }
        }
    };
    public final Lazy v1 = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(612));
    public boolean x1 = true;
    public boolean y1 = true;
    public boolean C1 = true;
    public final AObjectS164S0100000_26 H1 = new AObjectS164S0100000_26(this, 184);
    public final C1194020h4H P1 = new InterfaceC1182950gmQ() { // from class: X.0h4H
        @Override // X.InterfaceC1182950gmQ
        public final boolean k() {
            return false;
        }

        @Override // X.InterfaceC1182950gmQ
        public final void l() {
        }

        @Override // X.InterfaceC1182950gmQ
        public final View m() {
            return null;
        }

        @Override // X.InterfaceC1182950gmQ
        public final void n(ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
        }

        @Override // X.InterfaceC1182950gmQ
        public final View o() {
            return null;
        }

        @Override // X.InterfaceC1182950gmQ
        public final void p() {
        }

        @Override // X.InterfaceC1182950gmQ
        public final View q() {
            return this.a.p;
        }

        @Override // X.InterfaceC1182950gmQ
        public final View getItemView() {
            C1199340hCr c1199340hCr = this.a.p;
            if (c1199340hCr == null) {
                return new View(this.a.requireContext());
            }
            return c1199340hCr;
        }
    };
    public final C1188850gvw T1 = new InterfaceC1182630glu() { // from class: X.0gvw
        @Override // X.InterfaceC1182630glu
        public final void LIZ(int i, boolean z) {
        }

        @Override // X.InterfaceC1182630glu
        public final void LJ(C1182750gm6 param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        @Override // X.InterfaceC1182630glu
        public final void LJFF(boolean z) {
        }

        @Override // X.InterfaceC1182630glu
        @Deprecated(message = "不要直接获取RV，容器化不支持了")
        public final RecyclerView getRecyclerView() {
            return null;
        }

        @Override // X.InterfaceC1182630glu
        public final Fragment getFragment() {
            return this.LIZ;
        }

        @Override // X.InterfaceC1182630glu
        public final View LIZLLL() {
            return this.LIZ.getView();
        }

        @Override // X.InterfaceC1182630glu
        public final View LJI() {
            ViewGroup viewGroup = this.LIZ.j;
            Intrinsics.checkNotNull(viewGroup);
            return viewGroup;
        }

        @Override // X.InterfaceC1182630glu
        public final int LIZIZ() {
            PhotoEnterModel photoEnterModel;
            C1189180gwT c1189180gwT;
            PhotoSearchUIConfig photoSearchUIConfig;
            PhotoSearchModelV1 photoSearchModelV1 = this.LIZ.g;
            if (photoSearchModelV1 != null) {
                photoEnterModel = photoSearchModelV1.e;
            } else {
                photoEnterModel = null;
            }
            if (!Utils.LJIIJJI(photoEnterModel) || (c1189180gwT = this.LIZ.h) == null || (photoSearchUIConfig = c1189180gwT.b) == null || photoSearchUIConfig.getEnablePullUpExpand()) {
                return 0;
            }
            return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 52, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }

        @Override // X.InterfaceC1182630glu
        public final Integer getFilterOffsetPanY(View feedView) {
            Intrinsics.checkNotNullParameter(feedView, "feedView");
            return null;
        }

        @Override // X.InterfaceC1182630glu
        public final void LIZJ(SearchResultParam searchResultParam) {
            String sortParams;
            Intrinsics.checkNotNullParameter(searchResultParam, "searchResultParam");
            CommodityResultParam commodityResultParam = searchResultParam.getCommodityResultParam();
            List<JSONObject> filterOptionTotalList = null;
            if (commodityResultParam != null && (sortParams = commodityResultParam.getSortParams()) != null && !StringsKt__StringsKt.isBlank(sortParams)) {
                try {
                    CommodityResultParam commodityResultParamCopy = searchResultParam.getCommodityResultParam().copy();
                    JSONObject jSONObject = new JSONObject(sortParams);
                    jSONObject.put("is_hidden", false);
                    commodityResultParamCopy.setSortParams(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    CommodityResultParam commodityResultParam2 = searchResultParam.getCommodityResultParam();
                    if (commodityResultParam2 != null) {
                        filterOptionTotalList = commodityResultParam2.getFilterOptionTotalList();
                    }
                    commodityResultParamCopy.setFilterOptionTotalList(filterOptionTotalList);
                    commodityResultParamCopy.setIsHidden(searchResultParam.getCommodityResultParam().getIsHidden());
                    this.LIZ.aW(commodityResultParamCopy);
                    this.LIZ.FV();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.vis.res.v1.PhotoSearchResultV1Fragment$mSelectsHost$1", "search", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }
    };
    public final Function0<Unit> u2 = new ALambdaS857S0100000_26(this, 1010);
    public final C1189300gwf x2 = new JsEventSubscriber() { // from class: X.0gwf
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
            ResultPanelStatus resultPanelPattern;
            FragmentActivity activity;
            PhotoSearchUIConfig photoSearchUIConfig;
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            C1189180gwT c1189180gwT = this.a.h;
            if (c1189180gwT != null && (photoSearchUIConfig = c1189180gwT.b) != null) {
                resultPanelPattern = photoSearchUIConfig.getResultPanelPattern();
            } else {
                resultPanelPattern = null;
            }
            if (resultPanelPattern != ResultPanelStatus.HALFSCREEN) {
                FragmentActivity activity2 = this.a.getActivity();
                if (activity2 != null && !activity2.isDestroyed() && (activity = this.a.getActivity()) != null) {
                    activity.finish();
                    return;
                }
                return;
            }
            C06UG c06ug = this.a.K;
            if (c06ug == null) {
                return;
            }
            c06ug.back(true);
        }
    };

    @Override // X.C0Z53
    public final String cx() {
        return "search_photo";
    }

    @Override // X.C0Z53
    public final LifecycleOwner getLifecycleOwner() {
        return this;
    }

    @Override // com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/vision/result/v1/PhotoSearchResultV1Fragment";
    }

    @Override // com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "PhotoSearchResultV1Fragment";
    }

    public final boolean PV() {
        return C1178790gfi.LJ(getContext());
    }

    @Override // X.InterfaceC882460Ycr
    public final List<SearchAggregateCommodity> getItems() {
        List<SearchAggregateCommodity> listLIZJ;
        ECSearchListHelper eCSearchListHelper = this.Z;
        if (eCSearchListHelper == null || (listLIZJ = eCSearchListHelper.LIZJ()) == null) {
            return new ArrayList();
        }
        return listLIZJ;
    }

    public final String getSearchEntrance() {
        PhotoEnterModel photoEnterModel;
        C1189180gwT c1189180gwT = this.h;
        if (c1189180gwT != null && (photoEnterModel = c1189180gwT.a) != null) {
            return photoEnterModel.getSearchEntrance();
        }
        return null;
    }

    public final String BV() {
        PhotoEnterModel photoEnterModel;
        String searchChannel;
        C1189180gwT c1189180gwT = this.h;
        if (c1189180gwT == null || (photoEnterModel = c1189180gwT.a) == null || (searchChannel = photoEnterModel.getSearchChannel()) == null) {
            return "";
        }
        return searchChannel;
    }

    public final void FV() {
        C1196550h8M c1196550h8MLJIJJ;
        FrameLayout frameLayout = this.P;
        if (frameLayout != null) {
            ISearchBusinessService.LIZ.getClass();
            ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
            if (iSearchBusinessServiceLIZIZ != null && (c1196550h8MLJIJJ = iSearchBusinessServiceLIZIZ.LJIJJ()) != null) {
                ISearchFeelGoodUtils.DefaultImpls.hideFeelGoodTips$default(c1196550h8MLJIJJ, frameLayout, null, 2, null);
            }
        }
    }

    @Override // X.InterfaceC891190Yqw
    public final AbstractC1023460cdB<Object, Object> LJIIZILJ() {
        if (this.P0 == null) {
            C882450Ycq c882450Ycq = new C882450Ycq();
            this.P0 = c882450Ycq;
            c882450Ycq.a = this.g;
            c882450Ycq.b = this;
        }
        C882450Ycq c882450Ycq2 = this.P0;
        Intrinsics.checkNotNull(c882450Ycq2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.common.presenter.BaseListModel<kotlin.Any, kotlin.Any>");
        return c882450Ycq2;
    }

    public final boolean RV() {
        ResultPanelStatus resultPanelPattern;
        PhotoSearchUIConfig photoSearchUIConfig;
        C1189180gwT c1189180gwT = this.h;
        if (c1189180gwT != null && (photoSearchUIConfig = c1189180gwT.b) != null) {
            resultPanelPattern = photoSearchUIConfig.getResultPanelPattern();
        } else {
            resultPanelPattern = null;
        }
        if (resultPanelPattern != ResultPanelStatus.FULLSCREEN) {
            return true;
        }
        return false;
    }

    public final void XV() {
        C1184050goC.LIZIZ("PhotoSearchResultV1Fragment: recordViewDrawEnd Start");
        View view = getView();
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0h9n
                public CallbackRunnable _d_p;

                /* JADX WARN: Removed duplicated region for block: B:106:0x017e  */
                /* JADX WARN: Removed duplicated region for block: B:98:0x0160  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        Method dump skipped, instructions count: 392
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1197440h9n.run():void");
                }
            });
        }
        C1184050goC.LIZIZ("PhotoSearchResultV1Fragment: recordViewDrawEnd End");
    }

    @Override // X.C0Z53
    public final void lt() {
        C1196550h8M c1196550h8MLJIJJ;
        FrameLayout frameLayout = this.P;
        if (frameLayout != null) {
            ISearchBusinessService.LIZ.getClass();
            ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
            if (iSearchBusinessServiceLIZIZ != null && (c1196550h8MLJIJJ = iSearchBusinessServiceLIZIZ.LJIJJ()) != null) {
                ISearchFeelGoodUtils.DefaultImpls.removeFeelGoodEntrance$default(c1196550h8MLJIJJ, frameLayout, null, 2, null);
            }
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        FV();
        C1187760guB c1187760guB = this.Q;
        if (c1187760guB != null) {
            EventCenter.unregisterJsEventSubscriber(c1187760guB.LJFF, c1187760guB.LJ);
        }
    }

    public final void VV() {
        int iHashCode;
        PhotoEnterModel photoEnterModel;
        C1189180gwT c1189180gwT = this.h;
        if (c1189180gwT != null && (photoEnterModel = c1189180gwT.a) != null) {
            iHashCode = photoEnterModel.hashCode();
        } else {
            iHashCode = -1;
        }
        ECSearchPageActionEvent eCSearchPageActionEventLIZ = C1198830hC2.LIZ(iHashCode);
        if (eCSearchPageActionEventLIZ != null) {
            int i = this.g2;
            eCSearchPageActionEventLIZ.LJJIIZI += i;
            if (eCSearchPageActionEventLIZ.LJJIIZ <= i) {
                eCSearchPageActionEventLIZ.LJJIIZ = i;
            }
        }
        this.g2 = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String getChannel() {
        /*
            r3 = this;
            com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchModelV1 r0 = r3.g
            r2 = 0
            if (r0 == 0) goto L27
            boolean r1 = r0.hl1()
            r0 = 1
            if (r1 != r0) goto L27
        Lc:
            java.lang.String r1 = ""
            if (r0 == 0) goto L2a
            com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchModelV1 r0 = r3.g
            if (r0 == 0) goto L29
            java.util.List<com.ss.android.ugc.aweme.discover.commodity.api.v3.ResultSectionConfig> r0 = r0.L
            if (r0 == 0) goto L29
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r0, r2)
            com.ss.android.ugc.aweme.discover.commodity.api.v3.ResultSectionConfig r0 = (com.ss.android.ugc.aweme.discover.commodity.api.v3.ResultSectionConfig) r0
            if (r0 == 0) goto L29
            java.lang.String r0 = r0.getChannel()
            if (r0 == 0) goto L29
            return r0
        L27:
            r0 = 0
            goto Lc
        L29:
            return r1
        L2a:
            X.0gwT r0 = r3.h
            if (r0 == 0) goto L39
            com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel r0 = r0.a
            if (r0 == 0) goto L39
            java.lang.String r0 = r0.getSearchChannel()
            if (r0 == 0) goto L39
            return r0
        L39:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchResultV1Fragment.getChannel():java.lang.String");
    }

    public final void hW() {
        PhotoEnterModel photoEnterModel;
        Context context;
        DefaultStatusView defaultStatusView;
        C1189180gwT c1189180gwT = this.h;
        if (c1189180gwT != null) {
            photoEnterModel = c1189180gwT.a;
        } else {
            photoEnterModel = null;
        }
        if (Utils.LJIILJJIL(photoEnterModel) && (context = getContext()) != null && (defaultStatusView = this.k) != null) {
            defaultStatusView.LIZLLL(new DmtLoadingLayout(context));
        }
    }

    @Override // X.C0YWK
    public final void loadMore() throws JSONException {
        List<SearchAggregateCommodity> listLIZJ;
        SearchAggregateCommodity searchAggregateCommodity;
        C891160Yqt c891160Yqt;
        PhotoSearchModelV1 photoSearchModelV1 = this.g;
        if (photoSearchModelV1 != null && !photoSearchModelV1.isHasMore()) {
            ECSearchListHelper eCSearchListHelper = this.Z;
            if (eCSearchListHelper != null && (c891160Yqt = eCSearchListHelper.LIZIZ) != null) {
                c891160Yqt.LLLLLLLLLL();
                return;
            }
            return;
        }
        ECSearchListHelper eCSearchListHelper2 = this.Z;
        String level = null;
        if (eCSearchListHelper2 != null && (listLIZJ = eCSearchListHelper2.LIZJ()) != null && (searchAggregateCommodity = (SearchAggregateCommodity) CollectionsKt___CollectionsKt.lastOrNull((List) listLIZJ)) != null) {
            level = searchAggregateCommodity.getLevel();
        }
        PhotoSearchModelV1 photoSearchModelV12 = this.g;
        if (photoSearchModelV12 != null) {
            photoSearchModelV12.cj(level);
        }
    }

    public final void showLoadEmpty() {
        int iHashCode;
        PhotoEnterModel photoEnterModel;
        C1189180gwT c1189180gwT = this.h;
        if (c1189180gwT != null && (photoEnterModel = c1189180gwT.a) != null) {
            iHashCode = photoEnterModel.hashCode();
        } else {
            iHashCode = -1;
        }
        ECSearchPageActionEvent eCSearchPageActionEventLIZ = C1198830hC2.LIZ(iHashCode);
        if (eCSearchPageActionEventLIZ != null) {
            eCSearchPageActionEventLIZ.LJJIIJZLJL = 8;
        }
        if (!isViewValid()) {
            return;
        }
        ECSearchListHelper eCSearchListHelper = this.Z;
        if (eCSearchListHelper != null) {
            eCSearchListHelper.LIZ();
        }
        hW();
        DefaultStatusView defaultStatusView = this.k;
        if (defaultStatusView != null) {
            defaultStatusView.setVisibility(0);
            defaultStatusView.setStatus(1);
        }
        XV();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void CV() {
        /*
            r4 = this;
            com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchModelV1 r1 = r4.g
            r3 = 1
            if (r1 == 0) goto L47
            boolean r0 = r1.hl1()
            r2 = 0
            if (r0 == 0) goto L21
            X.0hAV r0 = r1.gl1()
            if (r0 == 0) goto L16
            boolean r2 = r0.LIZ()
        L16:
            r2 = r2 ^ 1
        L18:
            com.ss.android.ugc.aweme.search.vision.result.v1.ECSearchListHelper r0 = r4.Z
            if (r0 == 0) goto L20
            r3 = r3 ^ r2
            r0.LJIIIIZZ(r3)
        L20:
            return
        L21:
            boolean r0 = r1.isHasMore()
            if (r0 != 0) goto L18
            com.ss.android.ugc.aweme.discover.commodity.api.v3.ECSearchCommodityResponse r0 = r1.h
            if (r0 == 0) goto L18
            java.util.List r0 = X.C1185620gqj.LIZIZ(r0)
            if (r0 == 0) goto L18
            java.lang.Object r0 = kotlin.collections.CollectionsKt.lastOrNull(r0)
            com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity r0 = (com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity) r0
            if (r0 == 0) goto L18
            java.lang.Integer r0 = r0.getResultType()
            if (r0 == 0) goto L18
            int r1 = r0.intValue()
            r0 = 11
            if (r1 != r0) goto L18
        L47:
            r2 = 1
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchResultV1Fragment.CV():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void MV() {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchModelV1 r3 = r5.g
            if (r3 == 0) goto L36
            java.lang.String r1 = r5.BV()
            java.lang.String r0 = r5.getSearchEntrance()
            boolean r0 = X.C1198550hBa.LIZ(r1, r0)
            r4 = 0
            r2 = 0
            r1 = 1
            if (r0 == 0) goto L37
            boolean r0 = r5.PV()
            if (r0 != 0) goto L27
            boolean r0 = r5.R
            if (r0 != 0) goto L27
            X.0gwT r0 = r5.h
            boolean r0 = com.ss.android.ugc.aweme.search.vision.util.Utils.LIZ(r0)
            if (r0 != 0) goto L33
        L27:
            X.0gwT r0 = r5.h
            if (r0 == 0) goto L2d
            com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel r4 = r0.a
        L2d:
            boolean r0 = com.ss.android.ugc.aweme.search.vision.util.Utils.LJIIL(r4)
            if (r0 == 0) goto L34
        L33:
            r2 = 1
        L34:
            r3.G = r2
        L36:
            return
        L37:
            com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchModelV1 r0 = r5.g
            if (r0 == 0) goto L43
            com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel r0 = r0.e
            if (r0 == 0) goto L43
            java.lang.String r4 = r0.getSearchEntrance()
        L43:
            java.lang.String r0 = "video_to_mall_find_same_loading"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 != 0) goto L33
            com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchModelV1 r0 = r5.g
            if (r0 == 0) goto L34
            boolean r0 = r0.F
            if (r0 != r1) goto L34
            goto L33
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchResultV1Fragment.MV():void");
    }

    public final void YV() {
        PhotoEnterModel photoEnterModel;
        Context context;
        View dmtLoadingLayout;
        C1189180gwT c1189180gwT = this.h;
        PhotoEnterModel photoEnterModel2 = null;
        if (c1189180gwT != null) {
            photoEnterModel = c1189180gwT.a;
        } else {
            photoEnterModel = null;
        }
        if (Utils.LJIILL(photoEnterModel) && (context = getContext()) != null) {
            C1189180gwT c1189180gwT2 = this.h;
            if (c1189180gwT2 != null) {
                photoEnterModel2 = c1189180gwT2.a;
            }
            if (Utils.LJIILJJIL(photoEnterModel2)) {
                dmtLoadingLayout = new C1355405Cb(context);
            } else {
                dmtLoadingLayout = new DmtLoadingLayout(context);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtLoadingLayout, new FrameLayout.LayoutParams(-1, this.f12188Y));
            DefaultStatusView defaultStatusView = this.k;
            if (defaultStatusView != null) {
                defaultStatusView.LIZLLL(dmtLoadingLayout);
            }
        }
        this.L1 = true;
    }

    public final boolean eW() {
        PhotoEnterModel photoEnterModel;
        PhotoEnterModel photoEnterModel2;
        C1189180gwT c1189180gwT = this.h;
        PhotoEnterModel photoEnterModel3 = null;
        if (c1189180gwT != null) {
            photoEnterModel = c1189180gwT.a;
        } else {
            photoEnterModel = null;
        }
        if (Utils.LJIIL(photoEnterModel)) {
            return true;
        }
        if (!Utils.LIZ(this.h)) {
            return false;
        }
        PhotoSearchModelV1 photoSearchModelV1 = this.g;
        if (photoSearchModelV1 != null) {
            photoEnterModel2 = photoSearchModelV1.e;
        } else {
            photoEnterModel2 = null;
        }
        if (Utils.LJIIJJI(photoEnterModel2) || this.R) {
            return false;
        }
        if (C1198550hBa.LIZ(BV(), getSearchEntrance())) {
            PhotoSearchModelV1 photoSearchModelV12 = this.g;
            if (photoSearchModelV12 != null && photoSearchModelV12.G) {
                return true;
            }
            return false;
        }
        PhotoSearchModelV1 photoSearchModelV13 = this.g;
        if (photoSearchModelV13 == null || !photoSearchModelV13.G) {
            C1189180gwT c1189180gwT2 = this.h;
            if (c1189180gwT2 != null) {
                photoEnterModel3 = c1189180gwT2.a;
            }
            if (!Utils.LJIILIIL(photoEnterModel3)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        int iHashCode;
        PhotoEnterModel photoEnterModel;
        super.onDestroy();
        C1171070gTG.LIZLLL(this);
        C876030YIc.LIZ.LIZ(hashCode());
        PhotoSearchModelV1 photoSearchModelV1 = this.g;
        if (photoSearchModelV1 != null && photoSearchModelV1.hl1()) {
            photoSearchModelV1.gl1().destroy();
        }
        C882450Ycq c882450Ycq = this.P0;
        if (c882450Ycq != null) {
            c882450Ycq.b = null;
            c882450Ycq.a = null;
        }
        this.P0 = null;
        ECSearchListHelper eCSearchListHelper = this.Z;
        if (eCSearchListHelper != null) {
            eCSearchListHelper.LIZIZ();
        }
        this.Z = null;
        if (C1178790gfi.LJ(getContext()) || this.R) {
            C1189180gwT c1189180gwT = this.h;
            if (c1189180gwT != null && (photoEnterModel = c1189180gwT.a) != null) {
                iHashCode = photoEnterModel.hashCode();
            } else {
                iHashCode = -1;
            }
            ECSearchPageActionEvent eCSearchPageActionEventLIZ = C1198830hC2.LIZ(iHashCode);
            if (eCSearchPageActionEventLIZ != null) {
                eCSearchPageActionEventLIZ.LJLJLJ();
            }
        }
        if (this.v2) {
            EventCenter.unregisterJsEventSubscriber("ecom_search_float_close_event", this.x2);
            this.v2 = false;
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        String searchEnterFrom;
        String searchEntrance;
        SearchPhotoRequest searchPhotoRequest;
        PhotoEnterModel photoEnterModel;
        PhotoEnterModel photoEnterModel2;
        String deliverySessionId;
        PhotoEnterModel photoEnterModel3;
        super.onResume();
        C1187760guB c1187760guB = this.Q;
        if (c1187760guB != null) {
            EventCenter.registerJsEventSubscriber(c1187760guB.LJFF, c1187760guB.LJ);
        }
        if (this.x1) {
            DeliveryEventApi deliveryEventApi = (DeliveryEventApi) this.v1.getValue();
            if (deliveryEventApi != null) {
                C1189180gwT c1189180gwT = this.h;
                if (c1189180gwT == null || (photoEnterModel3 = c1189180gwT.a) == null || (deliverySessionId = photoEnterModel3.getDeliverySessionId()) == null) {
                    deliverySessionId = "";
                }
                deliveryEventApi.onShow(deliverySessionId);
            }
            ECSearchPageLifeCycleMobEvent eCSearchPageLifeCycleMobEvent = new ECSearchPageLifeCycleMobEvent();
            C1189180gwT c1189180gwT2 = this.h;
            String str = null;
            if (c1189180gwT2 != null && (photoEnterModel2 = c1189180gwT2.a) != null) {
                searchEnterFrom = photoEnterModel2.getSearchEnterFrom();
            } else {
                searchEnterFrom = null;
            }
            eCSearchPageLifeCycleMobEvent.LJJIJIIJI(searchEnterFrom);
            C1189180gwT c1189180gwT3 = this.h;
            if (c1189180gwT3 != null && (photoEnterModel = c1189180gwT3.a) != null) {
                searchEntrance = photoEnterModel.getSearchEntrance();
            } else {
                searchEntrance = null;
            }
            eCSearchPageLifeCycleMobEvent.LJJI("search_entrance", searchEntrance);
            PhotoSearchModelV1 photoSearchModelV1 = this.g;
            if (photoSearchModelV1 != null && (searchPhotoRequest = photoSearchModelV1.i) != null) {
                str = searchPhotoRequest.LJI;
            }
            eCSearchPageLifeCycleMobEvent.LJJJLZIJ(str);
            eCSearchPageLifeCycleMobEvent.LJJI("state", "first_resume");
            eCSearchPageLifeCycleMobEvent.post();
        }
        this.x1 = false;
    }

    public final void showLoading() {
        String searchType;
        MarketingRitServiceImpl marketingRitServiceImplLJ;
        FrameLayout frameLayout;
        PhotoSearchAppbarLayout photoSearchAppbarLayout;
        ECSearchListHelper eCSearchListHelper;
        PhotoEnterModel photoEnterModel;
        C1189180gwT c1189180gwT = this.h;
        if (c1189180gwT == null || (photoEnterModel = c1189180gwT.a) == null || (searchType = photoEnterModel.getSearchType()) == null) {
            searchType = "";
        }
        if (!Intrinsics.areEqual(searchType, "search_store") && (eCSearchListHelper = this.Z) != null) {
            eCSearchListHelper.LIZ();
        }
        PhotoSearchModelV1 photoSearchModelV1 = this.g;
        if (photoSearchModelV1 != null && photoSearchModelV1.r == null) {
            View view = this.S;
            if (view != null && (photoSearchAppbarLayout = this.o) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(photoSearchAppbarLayout, view);
            }
            MarketingRitService marketingRitServiceLIZIZ = C1171070gTG.LIZIZ(this);
            if (marketingRitServiceLIZIZ != null && (marketingRitServiceImplLJ = marketingRitServiceLIZIZ.LJ(getActivity())) != null) {
                marketingRitServiceImplLJ.LJIJ(this);
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    frameLayout = (FrameLayout) activity.findViewById(R.id.content);
                } else {
                    frameLayout = null;
                }
                marketingRitServiceImplLJ.LJIIZILJ(frameLayout);
                marketingRitServiceImplLJ.LJIIIIZZ = null;
                marketingRitServiceImplLJ.LJIIJ(Boolean.TRUE);
                marketingRitServiceImplLJ.LIZ = "float_pendant";
                marketingRitServiceImplLJ.LJFF();
            }
        }
        DefaultStatusView defaultStatusView = this.k;
        if (defaultStatusView != null) {
            defaultStatusView.setVisibility(0);
            defaultStatusView.setStatus(0);
        }
        C1193370h3E c1193370h3E = this.N;
        if (c1193370h3E != null) {
            c1193370h3E.LIZIZ();
        }
    }

    public final void KV() {
        PhotoSearchUIConfig photoSearchUIConfig;
        String resultBgColor;
        PhotoSearchUIConfig photoSearchUIConfig2;
        if (this.p == null) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            this.p = new C1199340hCr(contextRequireContext);
            C1189180gwT c1189180gwT = this.h;
            PhotoEnterModel photoEnterModel = null;
            if (c1189180gwT != null && (photoSearchUIConfig = c1189180gwT.b) != null && photoSearchUIConfig.getResultBgColor() != null) {
                try {
                    C1199340hCr c1199340hCr = this.p;
                    if (c1199340hCr != null) {
                        C1189180gwT c1189180gwT2 = this.h;
                        if (c1189180gwT2 != null && (photoSearchUIConfig2 = c1189180gwT2.b) != null) {
                            resultBgColor = photoSearchUIConfig2.getResultBgColor();
                        } else {
                            resultBgColor = null;
                        }
                        c1199340hCr.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(resultBgColor));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.res.v1.pho8", "inappbarpinlay", "java/lang/Exception", ProfileManager.VERSION);
                }
            } else if (this.R) {
                C1199340hCr c1199340hCr2 = this.p;
                if (c1199340hCr2 != null) {
                    c1199340hCr2.setBackgroundResource(com.ss.android.ugc.aweme.R.drawable.__res_0x7f085686);
                }
                C1199340hCr c1199340hCr3 = this.p;
                if (c1199340hCr3 != null) {
                    c1199340hCr3.b = UIUtils.dip2Px(c1199340hCr3.getContext(), 12.0f);
                }
                C1199340hCr c1199340hCr4 = this.p;
                if (c1199340hCr4 != null) {
                    c1199340hCr4.setEnableRoundHeader(true);
                }
            } else if (PV()) {
                C1199340hCr c1199340hCr5 = this.p;
                if (c1199340hCr5 != null) {
                    c1199340hCr5.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), com.ss.android.ugc.aweme.R.color.white));
                }
                C1199340hCr c1199340hCr6 = this.p;
                if (c1199340hCr6 != null) {
                    c1199340hCr6.setEnableRoundHeader(false);
                }
            } else {
                C1199340hCr c1199340hCr7 = this.p;
                if (c1199340hCr7 != null) {
                    c1199340hCr7.setBackgroundResource(com.ss.android.ugc.aweme.R.drawable.__res_0x7f085685);
                }
                C1199340hCr c1199340hCr8 = this.p;
                if (c1199340hCr8 != null) {
                    c1199340hCr8.setEnableRoundHeader(true);
                }
            }
            PhotoSearchAppbarLayout photoSearchAppbarLayout = this.o;
            if (photoSearchAppbarLayout != null) {
                C1199340hCr c1199340hCr9 = this.p;
                AppBarLayout.LayoutParams layoutParams = new AppBarLayout.LayoutParams(-1, -2);
                PhotoSearchModelV1 photoSearchModelV1 = this.g;
                if (photoSearchModelV1 != null) {
                    photoEnterModel = photoSearchModelV1.e;
                }
                if (Utils.LJIIJJI(photoEnterModel)) {
                    layoutParams.setScrollFlags(19);
                } else {
                    layoutParams.setScrollFlags(23);
                }
                photoSearchAppbarLayout.addView(c1199340hCr9, layoutParams);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        PhotoSearchModelV1 photoSearchModelV1;
        String deliverySessionId;
        PhotoEnterModel photoEnterModel;
        C1184050goC.LIZIZ("PhotoSearchResultV1Fragment: onDestroyView Start");
        DeliveryEventApi deliveryEventApi = (DeliveryEventApi) this.v1.getValue();
        if (deliveryEventApi != null) {
            C1189180gwT c1189180gwT = this.h;
            if (c1189180gwT == null || (photoEnterModel = c1189180gwT.a) == null || (deliverySessionId = photoEnterModel.getDeliverySessionId()) == null) {
                deliverySessionId = "";
            }
            deliveryEventApi.onDismiss(deliverySessionId);
        }
        View view = getView();
        if (view != null) {
            TimonTransmit.android_view_View_removeCallbacks(view, new RunnableC2014507o4(this.u2));
        }
        View view2 = getView();
        if (view2 != null) {
            TimonTransmit.android_view_View_removeCallbacks(view2, this.u1);
        }
        VV();
        this.p1 = null;
        ECSearchHybridService.LIZ.getClass();
        ECSearchHybridService eCSearchHybridServiceLIZ = C0YDX.LIZ();
        if (eCSearchHybridServiceLIZ != null) {
            eCSearchHybridServiceLIZ.LJJI();
            ECSearchImageOptHelper.LIZ.LIZIZ();
        }
        super.onDestroyView();
        CoroutineScope coroutineScope = this.C;
        if (coroutineScope != null) {
            CoroutineScopeKt.cancel$default(coroutineScope, null, 1, null);
        }
        this.C = null;
        this.A = null;
        this.B = null;
        C1183050gma c1183050gma = this.g1;
        if (c1183050gma != null && ((photoSearchModelV1 = this.g) == null || !photoSearchModelV1.N)) {
            C1182980gmT c1182980gmT = C1182980gmT.LIZ;
            C1182980gmT.LIZ(c1183050gma);
        }
        ((LinkedHashMap) this.d).clear();
        C1184050goC.LIZIZ("PhotoSearchResultV1Fragment: onDestroyView End");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void xV() {
        PhotoEnterModel photoEnterModel;
        List<VideoQueryData> list;
        int childCount;
        C1189180gwT c1189180gwT = this.h;
        List list2 = null;
        if (c1189180gwT != null) {
            photoEnterModel = c1189180gwT.a;
        } else {
            photoEnterModel = null;
        }
        if (!Utils.LJI(photoEnterModel) && !this.L0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            boolean z = true;
            this.L0 = true;
            PhotoSearchModelV1 photoSearchModelV1 = this.g;
            if (photoSearchModelV1 != null && (list = photoSearchModelV1.R) != null && !list.isEmpty()) {
                CropImagesCardV1 cropImagesCardV1 = this.s;
                if (cropImagesCardV1 != null) {
                    String str = this.E;
                    PhotoSearchModelV1 photoSearchModelV12 = this.g;
                    if (photoSearchModelV12 != null) {
                        list2 = photoSearchModelV12.R;
                    }
                    cropImagesCardV1.j = str;
                    if (list2 != null && !list2.isEmpty()) {
                        LinearLayout linearLayout = cropImagesCardV1.a;
                        if (linearLayout != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
                        }
                        if (((ArrayList) cropImagesCardV1.g).size() == 0) {
                            cropImagesCardV1.LIZLLL(String.valueOf(list2.size()));
                        }
                        ((ArrayList) cropImagesCardV1.g).clear();
                        int i = 0;
                        for (Object obj : list2) {
                            int i2 = i + 1;
                            if (i < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            VideoQueryData videoQueryData = (VideoQueryData) obj;
                            String detection = videoQueryData.getDetection();
                            if (detection == null) {
                                detection = "";
                            }
                            CropImagesCardV1.LIZ(cropImagesCardV1, i, i, detection, false, true, videoQueryData, null, 64);
                            i = i2;
                        }
                        cropImagesCardV1.setCropImageSelected(0);
                        Function2<? super Integer, ? super Boolean, Unit> function2 = cropImagesCardV1.i;
                        if (function2 != null) {
                            LinearLayout linearLayout2 = cropImagesCardV1.a;
                            if (linearLayout2 != null) {
                                childCount = linearLayout2.getChildCount();
                            } else {
                                childCount = 0;
                            }
                            Integer numValueOf = Integer.valueOf(childCount);
                            if (cropImagesCardV1.h == null) {
                                z = false;
                            }
                            function2.invoke(numValueOf, Boolean.valueOf(z));
                        }
                    }
                }
            } else {
                CropImagesCardV1 cropImagesCardV12 = this.s;
                if (cropImagesCardV12 != 0) {
                    PhotoSearchModelV1 photoSearchModelV13 = this.g;
                    if (photoSearchModelV13 != null) {
                        list2 = photoSearchModelV13.c;
                    }
                    cropImagesCardV12.setData(list2);
                }
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            C1182980gmT c1182980gmT = C1182980gmT.LIZ;
            C1182980gmT.LJIIIZ(this.g1).LJJIFFI(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("crop_card_cost", Long.valueOf(jCurrentTimeMillis2))));
        }
    }

    public final void IV() {
        C0B60 c0b60;
        PhotoEnterModel photoEnterModel;
        C0B60 c0b602 = this.T;
        if (c0b602 == null) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            this.T = new C0B60(contextRequireContext);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c0b602);
        }
        PhotoEnterModel photoEnterModel2 = null;
        if (this.q == null) {
            C1189180gwT c1189180gwT = this.h;
            if (c1189180gwT != null) {
                photoEnterModel = c1189180gwT.a;
            } else {
                photoEnterModel = null;
            }
            if (!Utils.LJIIL(photoEnterModel)) {
                View view = new View(requireContext());
                view.setBackgroundResource(com.ss.android.ugc.aweme.R.drawable.__res_0x7f085683);
                this.r = view;
            }
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            C0B60 c0b603 = new C0B60(contextRequireContext2);
            c0b603.setBackgroundResource(com.ss.android.ugc.aweme.R.drawable.__res_0x7f085685);
            C1189180gwT c1189180gwT2 = this.h;
            if (c1189180gwT2 != null) {
                photoEnterModel2 = c1189180gwT2.a;
            }
            if (!Utils.LJIIL(photoEnterModel2)) {
                View view2 = this.r;
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                layoutParams.gravity = 81;
                layoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                c0b603.addView(view2, layoutParams);
            }
            this.q = c0b603;
            Function1<? super View, Unit> function1 = C1188180gur.LIZ(this).b;
            if (function1 != null) {
                function1.invoke(this.r);
            }
        }
        C0B60 c0b604 = this.T;
        if (c0b604 != null && ((c0b60 = this.q) == null || c0b60.getParent() == null)) {
            c0b604.addView(this.q, 0, new FrameLayout.LayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        }
        C1199340hCr c1199340hCr = this.p;
        if (c1199340hCr != null) {
            C0B60 c0b605 = this.T;
            if (c0b605 == null || c0b605.getParent() == null) {
                C0B60 c0b606 = this.T;
                C1194030h4I c1194030h4I = new C1194030h4I(-2);
                c1194030h4I.LIZ = true;
                c1194030h4I.LIZIZ = true;
                c1199340hCr.addView(c0b606, 0, c1194030h4I);
                C1187770guC.LIZIZ(this).A = 1;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x010f A[Catch: Exception -> 0x0113, TryCatch #0 {Exception -> 0x0113, blocks: (B:62:0x0105, B:64:0x010f), top: B:70:0x0105 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean handleBackPressed() {
        /*
            Method dump skipped, instructions count: 289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchResultV1Fragment.handleBackPressed():boolean");
    }

    public void HV() {
        PhotoSearchUIConfig photoSearchUIConfig;
        String enterFrom;
        PhotoEnterModel photoEnterModel;
        PhotoEnterModel photoEnterModel2;
        View view;
        CropImagesCardV1 cropImagesCardV1;
        if (PhotoSearchUIRefactorAB.LIZ()) {
            FrameLayout frameLayout = new FrameLayout(requireContext());
            LinearLayout linearLayout = this.l;
            if (linearLayout != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 52, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                marginLayoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                linearLayout.addView(frameLayout, marginLayoutParams);
            }
            LinearLayout linearLayout2 = this.f12189m;
            if (linearLayout2 != null) {
                linearLayout2.addView(this.u);
            }
            if (!this.H && (cropImagesCardV1 = this.s) != null) {
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(C2134708Hu.LIZ(getContext()), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 52, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                layoutParams.gravity = 16;
                layoutParams.rightMargin = C2134708Hu.LIZIZ();
                frameLayout.addView(cropImagesCardV1, layoutParams);
            }
            ImageView imageView = new ImageView(requireContext());
            imageView.setImageResource(com.ss.android.ugc.aweme.R.drawable.__res_0x7f0829eb);
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 3712));
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(C2134708Hu.LIZJ(), C2134708Hu.LIZJ());
            layoutParams2.leftMargin = C2134708Hu.LIZIZ();
            layoutParams2.rightMargin = C2134708Hu.LIZIZ();
            layoutParams2.gravity = 21;
            frameLayout.addView(imageView, layoutParams2);
            return;
        }
        FrameLayout frameLayout2 = new FrameLayout(requireContext());
        frameLayout2.setMinimumHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        LinearLayout linearLayout3 = this.l;
        if (linearLayout3 != null) {
            linearLayout3.addView(frameLayout2, new ViewGroup.LayoutParams(-1, -2));
        }
        LinearLayout linearLayout4 = this.f12189m;
        if (linearLayout4 != null) {
            linearLayout4.addView(this.u);
        }
        if (!this.H && (view = this.s) != null) {
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 192, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), -2);
            layoutParams3.gravity = 1;
            layoutParams3.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            frameLayout2.addView(view, layoutParams3);
        }
        ImageView imageView2 = new ImageView(requireContext());
        float f = 6;
        imageView2.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.getPaint().setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), com.ss.android.ugc.aweme.R.color.white));
        imageView2.setBackground(shapeDrawable);
        imageView2.setImageResource(com.ss.android.ugc.aweme.R.drawable.__res_0x7f085606);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS40S0100000_2(this, 3713));
        float f2 = 28;
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        layoutParams4.gravity = 16;
        float f3 = 12;
        layoutParams4.setMarginStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        frameLayout2.addView(imageView2, layoutParams4);
        C1189180gwT c1189180gwT = this.h;
        if (c1189180gwT == null || (photoSearchUIConfig = c1189180gwT.b) == null || !photoSearchUIConfig.getShowSearchButton()) {
            return;
        }
        String enterFromSecond = null;
        AutoRTLImageView autoRTLImageView = new AutoRTLImageView(requireContext(), null);
        autoRTLImageView.setImageResource(com.ss.android.ugc.aweme.R.drawable.__res_0x7f0855fb);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(autoRTLImageView, new ACListenerS63S0100000_26(this, 64));
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        layoutParams5.gravity = 21;
        layoutParams5.setMarginStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 19, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        layoutParams5.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        frameLayout2.addView(autoRTLImageView, layoutParams5);
        ShowSearchMobEvent showSearchMobEvent = new ShowSearchMobEvent();
        PhotoSearchModelV1 photoSearchModelV1 = this.g;
        if (photoSearchModelV1 != null && (photoEnterModel2 = photoSearchModelV1.e) != null) {
            enterFrom = photoEnterModel2.getEnterFrom();
        } else {
            enterFrom = null;
        }
        showSearchMobEvent.LJJIJIIJI(enterFrom);
        PhotoSearchModelV1 photoSearchModelV12 = this.g;
        if (photoSearchModelV12 != null && (photoEnterModel = photoSearchModelV12.e) != null) {
            enterFromSecond = photoEnterModel.getEnterFromSecond();
        }
        showSearchMobEvent.LJJJLL(enterFromSecond);
        showSearchMobEvent.post();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C1171070gTG.LIZ(this);
    }

    @Override // X.InterfaceC882460Ycr
    public final void tx(ECSearchCommodityResponse eCSearchCommodityResponse) {
        if (eCSearchCommodityResponse != null) {
            OV(eCSearchCommodityResponse, eCSearchCommodityResponse.hasMore());
        }
    }

    @Override // com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchBaseFragment
    public final void vV(boolean z) {
        MarketingRitService marketingRitServiceLIZIZ = C1171070gTG.LIZIZ(this);
        if (marketingRitServiceLIZIZ != null) {
            marketingRitServiceLIZIZ.LIZLLL(z);
        }
    }

    public static void EV(ECSearchCommodityResponse eCSearchCommodityResponse) {
        PageData pageDataLJJLIIIJLLLLLLLZ;
        SuspensionLayer suspensionLayer;
        SuspensionItemsSection suspensionItemsSection;
        if (eCSearchCommodityResponse != null && (pageDataLJJLIIIJLLLLLLLZ = eCSearchCommodityResponse.LJJLIIIJLLLLLLLZ()) != null && (suspensionLayer = pageDataLJJLIIIJLLLLLLLZ.getSuspensionLayer()) != null && (suspensionItemsSection = suspensionLayer.getSuspensionItemsSection()) != null) {
            suspensionItemsSection.setLogPb(eCSearchCommodityResponse.getLogPb());
        }
    }

    @Override // com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchBaseFragment
    public final void uV(int i) {
        C1182980gmT c1182980gmT = C1182980gmT.LIZ;
        C1183050gma c1183050gma = this.g1;
        c1182980gmT.getClass();
        C1182980gmT.LJIIJJI(12, c1183050gma, null, 0L);
        C1182980gmT.LJIIIZ(this.g1).LJJIFFI(Utils.LIZJ(this.h));
    }

    @Override // X.C0Z53
    public final void K5(FeelGoodEntranceParams params) {
        FrameLayout frameLayout;
        C1196550h8M c1196550h8MLJIJJ;
        Intrinsics.checkNotNullParameter(params, "params");
        if (getActivity() != null && (frameLayout = this.P) != null) {
            ISearchBusinessService.LIZ.getClass();
            ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
            if (iSearchBusinessServiceLIZIZ != null && (c1196550h8MLJIJJ = iSearchBusinessServiceLIZIZ.LJIJJ()) != null) {
                ISearchFeelGoodUtils.DefaultImpls.showFeelGoodView$default(c1196550h8MLJIJJ, this, frameLayout, params, null, null, 24, null);
            }
            if (frameLayout.getChildCount() > 0) {
                UIUtils.updateLayoutMargin(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(frameLayout, 0), 0, 0, 0, 0);
            }
        }
    }

    public final void SV(View view) {
        ResultPanelStatus resultPanelPattern;
        PhotoSearchUIConfig photoSearchUIConfig;
        if (NoDoubleClickUtils.isDoubleClick(view)) {
            return;
        }
        if (!handleBackPressed()) {
            C1189180gwT c1189180gwT = this.h;
            if (c1189180gwT != null && (photoSearchUIConfig = c1189180gwT.b) != null) {
                resultPanelPattern = photoSearchUIConfig.getResultPanelPattern();
            } else {
                resultPanelPattern = null;
            }
            if (resultPanelPattern != ResultPanelStatus.FULLSCREEN) {
                C06UG c06ug = this.K;
                if (c06ug != null) {
                    c06ug.back(true);
                }
            } else {
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    activity.finish();
                }
            }
        }
        ZV("click_button_return");
    }

    public final View _$_findCachedViewById(int i) {
        if (this.d == null) {
            this.d = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.d).get(Integer.valueOf(com.ss.android.ugc.aweme.R.id.taj));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.taj)) != null) {
                this.d.put(Integer.valueOf(com.ss.android.ugc.aweme.R.id.taj), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void fW(ECSearchCommodityResponse eCSearchCommodityResponse) {
        PageData pageDataLJJLIIIJLLLLLLLZ;
        SuspensionLayer suspensionLayer;
        ToastInfo toastInfo;
        String msg;
        if (eCSearchCommodityResponse != null && (pageDataLJJLIIIJLLLLLLLZ = eCSearchCommodityResponse.LJJLIIIJLLLLLLLZ()) != null && (suspensionLayer = pageDataLJJLIIIJLLLLLLLZ.getSuspensionLayer()) != null && (toastInfo = suspensionLayer.getToastInfo()) != null && (msg = toastInfo.getMsg()) != null && (!StringsKt__StringsKt.isBlank(msg)) && getActivity() != null) {
            DuxToast.showToast(getActivity(), msg, (Drawable) null);
        }
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (z != this.D) {
            this.D = z;
        }
        if (z && this.y != null) {
            SelectStatusViewModel selectStatusViewModel = this.z;
            if (selectStatusViewModel != null) {
                SearchKeywordViewModel searchKeywordViewModel = this.y;
                Intrinsics.checkNotNull(searchKeywordViewModel);
                selectStatusViewModel.al1(searchKeywordViewModel, this.T1);
            }
            SelectStatusViewModel selectStatusViewModel2 = this.z;
            if (selectStatusViewModel2 != null) {
                selectStatusViewModel2.g = new WeakReference<>(this.P1);
            }
        }
    }

    public void JV(View view) {
        ResultPanelStatus resultPanelPattern;
        C1189180gwT c1189180gwT;
        PhotoSearchUIConfig photoSearchUIConfig;
        PhotoSearchUIConfig photoSearchUIConfig2;
        Intrinsics.checkNotNullParameter(view, "view");
        C1189180gwT c1189180gwT2 = this.h;
        if (c1189180gwT2 != null && (photoSearchUIConfig2 = c1189180gwT2.b) != null) {
            resultPanelPattern = photoSearchUIConfig2.getResultPanelPattern();
        } else {
            resultPanelPattern = null;
        }
        if (resultPanelPattern != ResultPanelStatus.FULLSCREEN || ((c1189180gwT = this.h) != null && (photoSearchUIConfig = c1189180gwT.b) != null && photoSearchUIConfig.getHasRecognitionAnim())) {
            KV();
            if (!this.H) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.xdy);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                ViewExtensionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            }
            if (PhotoSearchUIRefactorAB.LIZ()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.xdy).setBackgroundResource(com.ss.android.ugc.aweme.R.drawable.__res_0x7f084b9e);
            }
        }
        PhotoSearchAppbarLayout photoSearchAppbarLayout = this.o;
        if (photoSearchAppbarLayout != null) {
            photoSearchAppbarLayout.setBackgroundColor(0);
        }
        ViewGroup viewGroup = this.j;
        if (viewGroup != null) {
            viewGroup.setBackgroundResource(com.ss.android.ugc.aweme.R.drawable.__res_0x7f085685);
        }
    }

    public final void showLoadError(Exception e) {
        int iHashCode;
        PhotoEnterModel photoEnterModel;
        Intrinsics.checkNotNullParameter(e, "e");
        C1189180gwT c1189180gwT = this.h;
        if (c1189180gwT != null && (photoEnterModel = c1189180gwT.a) != null) {
            iHashCode = photoEnterModel.hashCode();
        } else {
            iHashCode = -1;
        }
        ECSearchPageActionEvent eCSearchPageActionEventLIZ = C1198830hC2.LIZ(iHashCode);
        if (eCSearchPageActionEventLIZ != null) {
            eCSearchPageActionEventLIZ.LJJIIJZLJL = 7;
        }
        ECSearchListHelper eCSearchListHelper = this.Z;
        if (eCSearchListHelper != null) {
            eCSearchListHelper.LIZ();
        }
        hW();
        Context context = GlobalContext.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (NetworkUtils.isNetworkAvailable(context)) {
            DefaultStatusView defaultStatusView = this.k;
            if (defaultStatusView != null) {
                defaultStatusView.setVisibility(0);
                defaultStatusView.setStatus(2);
            }
        } else {
            DefaultStatusView defaultStatusView2 = this.k;
            if (defaultStatusView2 != null) {
                defaultStatusView2.setVisibility(0);
                defaultStatusView2.setStatus(3);
            }
        }
        XV();
    }

    @Override // com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchBaseFragment
    public final void wV(JSONObject jSONObject) throws JSONException {
        PhotoEnterModel photoEnterModel;
        PhotoEnterModel photoEnterModel2;
        String clientExtra;
        PhotoEnterModel photoEnterModel3;
        C1189180gwT c1189180gwT = this.h;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        Object objOpt = null;
        if (c1189180gwT != null && (photoEnterModel2 = c1189180gwT.a) != null && (clientExtra = photoEnterModel2.getClientExtra()) != null) {
            if (jSONObject != null) {
                objOpt = jSONObject.opt("coupon_industry_pass_through");
            }
            JSONObject jSONObject2 = new JSONObject(clientExtra);
            if (objOpt == null) {
                jSONObject2.remove("coupon_industry_pass_through");
            } else {
                jSONObject2.put("coupon_industry_pass_through", objOpt);
            }
            C1189180gwT c1189180gwT2 = this.h;
            if (c1189180gwT2 != null && (photoEnterModel3 = c1189180gwT2.a) != null) {
                photoEnterModel3.setClientExtra(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                return;
            }
            return;
        }
        C1189180gwT c1189180gwT3 = this.h;
        if (c1189180gwT3 == null || (photoEnterModel = c1189180gwT3.a) == null) {
            return;
        }
        if (jSONObject != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        }
        photoEnterModel.setClientExtra(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }

    public final void AV(boolean z) {
        C1188080guh c1188080guh;
        LinearLayout linearLayout;
        PhotoEnterModel photoEnterModel;
        PhotoSearchUIConfig photoSearchUIConfig;
        String resultBgColor;
        C1188080guh c1188080guh2;
        LinearLayout linearLayout2;
        if (z) {
            C1188100guj c1188100guj = this.A;
            if (c1188100guj != null && (c1188080guh2 = c1188100guj.LIZ) != null && (linearLayout2 = c1188080guh2.LJI) != null) {
                ViewExtensionsKt.LJIIIIZZ(linearLayout2);
            }
            View view = this.B;
            if (view != null) {
                ViewExtensionsKt.LJIIIIZZ(view);
            }
        } else {
            C1188100guj c1188100guj2 = this.A;
            if (c1188100guj2 != null && (c1188080guh = c1188100guj2.LIZ) != null && (linearLayout = c1188080guh.LJI) != null) {
                ViewExtensionsKt.makeGone(linearLayout);
            }
            View view2 = this.B;
            if (view2 != null) {
                ViewExtensionsKt.makeGone(view2);
            }
        }
        C1189180gwT c1189180gwT = this.h;
        if (c1189180gwT != null && (photoSearchUIConfig = c1189180gwT.b) != null && (resultBgColor = photoSearchUIConfig.getResultBgColor()) != null) {
            try {
                ViewGroup viewGroup = this.j;
                if (viewGroup != null) {
                    viewGroup.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(resultBgColor));
                    return;
                }
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.res.v1.pho8", "sefelicon4bg", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (z) {
            if (PhotoSearchUIOptExperiment.LIZ()) {
                C1189180gwT c1189180gwT2 = this.h;
                if (c1189180gwT2 != null) {
                    photoEnterModel = c1189180gwT2.a;
                } else {
                    photoEnterModel = null;
                }
                if (Utils.LJIILIIL(photoEnterModel)) {
                    ViewGroup viewGroup2 = this.j;
                    if (viewGroup2 != null) {
                        viewGroup2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), com.ss.android.ugc.aweme.R.color.white));
                        return;
                    }
                    return;
                }
                ViewGroup viewGroup3 = this.j;
                if (viewGroup3 == null) {
                    return;
                }
                viewGroup3.setBackgroundResource(com.ss.android.ugc.aweme.R.drawable.__res_0x7f085687);
                return;
            }
            ViewGroup viewGroup4 = this.j;
            if (viewGroup4 == null) {
                return;
            }
            viewGroup4.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), com.ss.android.ugc.aweme.R.color.white));
            return;
        }
        ViewGroup viewGroup5 = this.j;
        if (viewGroup5 == null) {
            return;
        }
        viewGroup5.setBackgroundResource(com.ss.android.ugc.aweme.R.drawable.__res_0x7f085685);
    }

    public final void ZV(String returnType) {
        String searchEnterFrom;
        String enterFrom;
        String enterMethod;
        int itemCount;
        PhotoEnterModel photoEnterModel;
        String enterFromSecond;
        C1164630gIs c1164630gIsLJJJJZI;
        SearchEnterParam searchEnterParam;
        PhotoEnterModel photoEnterModel2;
        PhotoEnterModel photoEnterModel3;
        Intrinsics.checkNotNullParameter(returnType, "returnType");
        PicSearchCloseEvent picSearchCloseEvent = new PicSearchCloseEvent();
        picSearchCloseEvent.LJJI("return_type", returnType);
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        picSearchCloseEvent.LJ("words_source", "photo_search", c8398039t);
        C1189180gwT c1189180gwT = this.h;
        String str = null;
        if (c1189180gwT != null && (photoEnterModel3 = c1189180gwT.a) != null) {
            searchEnterFrom = photoEnterModel3.getSearchEnterFrom();
        } else {
            searchEnterFrom = null;
        }
        picSearchCloseEvent.LJ("search_position", searchEnterFrom, c8398039t);
        C1189180gwT c1189180gwT2 = this.h;
        if (c1189180gwT2 != null && (photoEnterModel2 = c1189180gwT2.a) != null) {
            enterFrom = photoEnterModel2.getEnterFrom();
        } else {
            enterFrom = null;
        }
        if (Intrinsics.areEqual(enterFrom, "search_order_center")) {
            ISearchBusinessService.LIZ.getClass();
            ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
            if (iSearchBusinessServiceLIZIZ != null && (c1164630gIsLJJJJZI = iSearchBusinessServiceLIZIZ.LJJJJZI(getActivity())) != null && (searchEnterParam = c1164630gIsLJJJJZI.a) != null) {
                enterFromSecond = searchEnterParam.getEnterFromSecond();
            } else {
                enterFromSecond = null;
            }
            picSearchCloseEvent.LIZLLL("enter_from_second", enterFromSecond);
        }
        C1189180gwT c1189180gwT3 = this.h;
        if (c1189180gwT3 != null && (photoEnterModel = c1189180gwT3.a) != null) {
            enterMethod = photoEnterModel.getEnterMethod();
        } else {
            enterMethod = null;
        }
        picSearchCloseEvent.LJ("photo_source", enterMethod, c8398039t);
        PhotoSearchModelV1 photoSearchModelV1 = this.g;
        if (photoSearchModelV1 != null) {
            str = photoSearchModelV1.k;
        }
        picSearchCloseEvent.LJ("raw_pic", str, c8398039t);
        CropImagesCardV1 cropImagesCardV1 = this.s;
        if (cropImagesCardV1 != null) {
            itemCount = cropImagesCardV1.getItemCount();
        } else {
            itemCount = 0;
        }
        picSearchCloseEvent.LJ("words_num", String.valueOf(itemCount), c8398039t);
        picSearchCloseEvent.post();
    }

    public final void dW(boolean z) {
        ResultPanelStatus resultPanelPattern;
        boolean z2;
        ResultPanelStatus resultPanelPattern2;
        ViewGroup.LayoutParams layoutParams;
        int i;
        C1189180gwT c1189180gwT;
        PhotoSearchUIConfig photoSearchUIConfig;
        PhotoSearchUIConfig photoSearchUIConfig2;
        PhotoSearchUIConfig photoSearchUIConfig3;
        C1189180gwT c1189180gwT2 = this.h;
        AppBarLayout.LayoutParams layoutParams2 = null;
        if (c1189180gwT2 != null && (photoSearchUIConfig3 = c1189180gwT2.b) != null) {
            resultPanelPattern = photoSearchUIConfig3.getResultPanelPattern();
        } else {
            resultPanelPattern = null;
        }
        ResultPanelStatus resultPanelStatus = ResultPanelStatus.FULLSCREEN;
        if (resultPanelPattern != resultPanelStatus) {
            z2 = true;
        } else {
            z2 = false;
        }
        C1189180gwT c1189180gwT3 = this.h;
        if (c1189180gwT3 != null && (photoSearchUIConfig2 = c1189180gwT3.b) != null) {
            resultPanelPattern2 = photoSearchUIConfig2.getResultPanelPattern();
        } else {
            resultPanelPattern2 = null;
        }
        if (resultPanelPattern2 != resultPanelStatus && (c1189180gwT = this.h) != null && (photoSearchUIConfig = c1189180gwT.b) != null && photoSearchUIConfig.getNoCropImage()) {
            ArrayList<String> arrayList = PhotoSearchSortV2770AB.LIZ;
            if (!PhotoSearchSortV2770AB.LIZ(getSearchEntrance(), z2)) {
                z = false;
            }
        }
        View view_$_findCachedViewById = _$_findCachedViewById(com.ss.android.ugc.aweme.R.id.taj);
        if (view_$_findCachedViewById != null) {
            layoutParams = view_$_findCachedViewById.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof AppBarLayout.LayoutParams) {
            layoutParams2 = (AppBarLayout.LayoutParams) layoutParams;
        }
        if (z) {
            if (C1198550hBa.LIZ(BV(), getSearchEntrance())) {
                i = 29;
            } else {
                i = 21;
            }
        } else {
            i = 0;
        }
        if (layoutParams2 != null) {
            if (i != layoutParams2.getScrollFlags()) {
                layoutParams2.setScrollFlags(i);
            } else {
                return;
            }
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(com.ss.android.ugc.aweme.R.id.taj);
        if (view_$_findCachedViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view_$_findCachedViewById2, layoutParams2);
        }
    }

    public final void zV(MarketingComponent marketingComponent) {
        String enterFrom;
        MarketingRitServiceImpl marketingRitServiceImplLJ;
        PhotoEnterModel photoEnterModel;
        if (marketingComponent == null) {
            return;
        }
        if ((C1146530fpg.LIZIZ(marketingComponent.getBizParams()) && C1146530fpg.LIZIZ(marketingComponent.getBizParamsV2())) || C1146530fpg.LIZIZ(marketingComponent.getUrl()) || marketingComponent.equals(this.L)) {
            return;
        }
        this.L = marketingComponent;
        JSONObject jSONObject = new JSONObject();
        PhotoSearchModelV1 photoSearchModelV1 = this.g;
        FrameLayout frameLayout = null;
        if (photoSearchModelV1 != null && (photoEnterModel = photoSearchModelV1.e) != null) {
            enterFrom = photoEnterModel.getEnterFrom();
        } else {
            enterFrom = null;
        }
        jSONObject.put("enter_from", enterFrom);
        MarketingRitService marketingRitServiceLIZIZ = C1171070gTG.LIZIZ(this);
        if (marketingRitServiceLIZIZ != null && (marketingRitServiceImplLJ = marketingRitServiceLIZIZ.LJ(getActivity())) != null) {
            marketingRitServiceImplLJ.LJIJ(this);
            FragmentActivity activity = getActivity();
            if (activity != null) {
                frameLayout = (FrameLayout) activity.findViewById(R.id.content);
            }
            marketingRitServiceImplLJ.LJIIZILJ(frameLayout);
            String bizParams = marketingComponent.getBizParams();
            if (bizParams != null) {
                marketingRitServiceImplLJ.LJII = bizParams;
            }
            marketingRitServiceImplLJ.LJIIIIZZ = marketingComponent.getBizParamsV2();
            String url = marketingComponent.getUrl();
            if (url != null) {
                marketingRitServiceImplLJ.LJI = url;
            }
            marketingRitServiceImplLJ.LJIIJ(marketingComponent.getNeedHidePendant());
            marketingRitServiceImplLJ.LIZ = "float_pendant";
            marketingRitServiceImplLJ.LJIILJJIL(jSONObject, "search_params");
            marketingRitServiceImplLJ.LJFF();
        }
    }

    public void aW(CommodityResultParam commodityResultParam) {
        String str;
        PhotoEnterModel photoEnterModel;
        PhotoEnterModel photoEnterModel2;
        PhotoSearchModelV1 photoSearchModelV1;
        String str2;
        String str3;
        String str4;
        String str5;
        SearchEnterParam searchEnterParamLJJJZ;
        SearchPhotoRequest searchPhotoRequest;
        SearchPhotoRequest searchPhotoRequest2;
        SearchPhotoRequest searchPhotoRequest3;
        SearchPhotoRequest searchPhotoRequest4;
        PhotoEnterModel photoEnterModel3;
        String searchImageUrl;
        CropImagesCardV1.CropImageViewV1 selectedEntityModel;
        PhotoEnterModel photoEnterModel4;
        String searchImageUrl2;
        PhotoEnterModel photoEnterModel5;
        PhotoEnterModel photoEnterModel6;
        SearchPhotoRequest searchPhotoRequest5 = this.c;
        if (searchPhotoRequest5 != null) {
            PhotoSearchModelV1 photoSearchModelV12 = this.g;
            if (photoSearchModelV12 != null) {
                PhotoSearchModelV1.nl1(photoSearchModelV12, searchPhotoRequest5, commodityResultParam, 0, 4);
                return;
            }
            return;
        }
        PhotoSearchModelV1 photoSearchModelV13 = this.g;
        String enterFromSecond = null;
        localFilePath = null;
        String localFilePath = null;
        PhotoEnterModel photoEnterModel7 = null;
        enterFromSecond = null;
        if (photoSearchModelV13 != null) {
            str = photoSearchModelV13.k;
        } else {
            str = null;
        }
        String strLIZ = "";
        if (TextUtils.isEmpty(str)) {
            if (getActivity() != null) {
                C1189180gwT c1189180gwT = this.h;
                if (c1189180gwT != null && (photoEnterModel5 = c1189180gwT.a) != null && photoEnterModel5.getLocalFilePath() != null) {
                    C1189180gwT c1189180gwT2 = this.h;
                    if (c1189180gwT2 != null && (photoEnterModel6 = c1189180gwT2.a) != null) {
                        localFilePath = photoEnterModel6.getLocalFilePath();
                    }
                    strLIZ = C526720KeR.LIZ(localFilePath);
                } else {
                    C1189180gwT c1189180gwT3 = this.h;
                    if (c1189180gwT3 != null && (photoEnterModel4 = c1189180gwT3.a) != null && (searchImageUrl2 = photoEnterModel4.getSearchImageUrl()) != null) {
                        strLIZ = searchImageUrl2;
                    }
                }
                PhotoSearchModelV1 photoSearchModelV14 = this.g;
                if (photoSearchModelV14 != null) {
                    Observable observableEl1 = photoSearchModelV14.el1(getContext(), Uri.parse(strLIZ));
                    if (observableEl1 != null) {
                        observableEl1.subscribe(new AConsumerS113S0100000_26(new ALambdaS499S0200000_26(this, commodityResultParam, 96), 48), new AConsumerS113S0100000_26(new ALambdaS910S0100000_26(this, 618), 48));
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        CropImagesCardV1 cropImagesCardV1 = this.s;
        if (cropImagesCardV1 != null && cropImagesCardV1.getSelectedEntityModel() != null) {
            CropImagesCardV1 cropImagesCardV12 = this.s;
            if (cropImagesCardV12 == null || (selectedEntityModel = cropImagesCardV12.getSelectedEntityModel()) == null) {
                return;
            }
            selectedEntityModel.LJFF = false;
            C1189180gwT c1189180gwT4 = this.h;
            if (c1189180gwT4 != null) {
                photoEnterModel7 = c1189180gwT4.a;
            }
            String str6 = "by_sort";
            if (Utils.LJI(photoEnterModel7)) {
                CropImagesCardV1 cropImagesCardV13 = this.s;
                if (cropImagesCardV13 == null) {
                    return;
                }
                C1197930hAa c1197930hAa = selectedEntityModel.LJIIL;
                Integer numValueOf = Integer.valueOf(selectedEntityModel.LJI);
                if (commodityResultParam == null) {
                    str6 = "switch_entity";
                } else if (!commodityResultParam.isSearchFromSort()) {
                    str6 = "tab_search";
                }
                cropImagesCardV13.LIZJ(c1197930hAa, numValueOf, str6, commodityResultParam);
                return;
            }
            CropImagesCardV1 cropImagesCardV14 = this.s;
            if (cropImagesCardV14 == null) {
                return;
            }
            String str7 = selectedEntityModel.LJIIIIZZ;
            Integer numValueOf2 = Integer.valueOf(selectedEntityModel.LJI);
            if (commodityResultParam == null) {
                str6 = "switch_entity";
            } else if (!commodityResultParam.isSearchFromSort()) {
                str6 = "tab_search";
            }
            CropImagesCardV1.LIZIZ(cropImagesCardV14, str7, numValueOf2, str6, commodityResultParam, null, 16);
            return;
        }
        C1189180gwT c1189180gwT5 = this.h;
        if (c1189180gwT5 == null || (photoEnterModel = c1189180gwT5.a) == null || photoEnterModel.getSearchImageUrl() == null) {
            return;
        }
        PhotoSearchModelV1 photoSearchModelV15 = this.g;
        if (photoSearchModelV15 != null) {
            photoEnterModel2 = photoSearchModelV15.e;
        } else {
            photoEnterModel2 = null;
        }
        if (!Utils.LJIIIIZZ(photoEnterModel2) || (photoSearchModelV1 = this.g) == null) {
            return;
        }
        SearchPhotoRequest searchPhotoRequest6 = new SearchPhotoRequest();
        C1189180gwT c1189180gwT6 = this.h;
        if (c1189180gwT6 != null && (photoEnterModel3 = c1189180gwT6.a) != null && (searchImageUrl = photoEnterModel3.getSearchImageUrl()) != null) {
            strLIZ = searchImageUrl;
        }
        searchPhotoRequest6.LIZJ = strLIZ;
        PhotoSearchModelV1 photoSearchModelV16 = this.g;
        if (photoSearchModelV16 != null && (searchPhotoRequest4 = photoSearchModelV16.i) != null) {
            str2 = searchPhotoRequest4.LIZIZ;
        } else {
            str2 = null;
        }
        searchPhotoRequest6.LIZIZ = str2;
        if (photoSearchModelV16 != null && (searchPhotoRequest3 = photoSearchModelV16.i) != null) {
            str3 = searchPhotoRequest3.LIZLLL;
        } else {
            str3 = null;
        }
        searchPhotoRequest6.LIZLLL = str3;
        searchPhotoRequest6.LJ = 0;
        PhotoSearchModelV1 photoSearchModelV17 = this.g;
        if (photoSearchModelV17 != null && (searchPhotoRequest2 = photoSearchModelV17.i) != null) {
            str4 = searchPhotoRequest2.LJI;
        } else {
            str4 = null;
        }
        searchPhotoRequest6.LJI = str4;
        if (photoSearchModelV17 != null && (searchPhotoRequest = photoSearchModelV17.i) != null) {
            str5 = searchPhotoRequest.LJFF;
        } else {
            str5 = null;
        }
        searchPhotoRequest6.LJFF = str5;
        ISearchBusinessService.LIZ.getClass();
        ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
        if (iSearchBusinessServiceLIZIZ != null && (searchEnterParamLJJJZ = iSearchBusinessServiceLIZIZ.LJJJZ(getContext())) != null) {
            enterFromSecond = searchEnterParamLJJJZ.getEnterFromSecond();
        }
        searchPhotoRequest6.LJIIIZ = enterFromSecond;
        PhotoSearchModelV1.nl1(photoSearchModelV1, searchPhotoRequest6, commodityResultParam, 0, 4);
    }

    public final void UV(ECSearchCommodityResponse eCSearchCommodityResponse, PhotoSearchResultV1Fragment photoSearchResultV1Fragment) {
        PageData pageDataLJJLIIIJLLLLLLLZ;
        SuspensionLayer suspensionLayer;
        FeelGoodInfo feelgoodInfo;
        FeelGoodInfo feelGoodInfo = null;
        if (eCSearchCommodityResponse != null && (pageDataLJJLIIIJLLLLLLLZ = eCSearchCommodityResponse.LJJLIIIJLLLLLLLZ()) != null && (suspensionLayer = pageDataLJJLIIIJLLLLLLLZ.getSuspensionLayer()) != null && (feelgoodInfo = suspensionLayer.getFeelgoodInfo()) != null) {
            feelGoodInfo = feelgoodInfo;
        }
        WV(feelGoodInfo, photoSearchResultV1Fragment);
    }

    public final void WV(final FeelGoodInfo feelGoodInfo, final PhotoSearchResultV1Fragment photoSearchResultV1Fragment) {
        C1196550h8M c1196550h8MLJIJJ;
        if (photoSearchResultV1Fragment == null || feelGoodInfo == null || !feelGoodInfo.getShowEntrance()) {
            return;
        }
        ISearchBusinessService.LIZ.getClass();
        ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
        if (iSearchBusinessServiceLIZIZ != null && (c1196550h8MLJIJJ = iSearchBusinessServiceLIZIZ.LJIJJ()) != null) {
            c1196550h8MLJIJJ.LIZJ(0, photoSearchResultV1Fragment, new InterfaceC970420bFd() { // from class: X.0h7Q
                @Override // X.InterfaceC970420bFd
                public final void LIZ(boolean z, String str, int i, C970430bFe c970430bFe) {
                    String enterFrom;
                    String enterFromSecond;
                    String str2;
                    String searchEntrance;
                    String searchEntrance2;
                    SearchPhotoRequest searchPhotoRequest;
                    String str3;
                    PhotoEnterModel photoEnterModel;
                    PhotoEnterModel photoEnterModel2;
                    SearchEnterParam searchEnterParamLJJJZ;
                    PhotoEnterModel photoEnterModel3;
                    C1189180gwT c1189180gwT = this.LIZ.h;
                    String str4 = "";
                    if (c1189180gwT == null || (photoEnterModel3 = c1189180gwT.a) == null || (enterFrom = photoEnterModel3.getEnterFrom()) == null) {
                        enterFrom = "";
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    PhotoSearchResultV1Fragment photoSearchResultV1Fragment2 = this.LIZ;
                    FeelGoodInfo feelGoodInfo2 = feelGoodInfo;
                    linkedHashMap.put("enter_from", enterFrom);
                    ISearchBusinessService.LIZ.getClass();
                    ISearchBusinessService iSearchBusinessServiceLIZIZ2 = C877210YMq.LIZIZ();
                    if (iSearchBusinessServiceLIZIZ2 == null || (searchEnterParamLJJJZ = iSearchBusinessServiceLIZIZ2.LJJJZ(photoSearchResultV1Fragment2.getActivity())) == null || (enterFromSecond = searchEnterParamLJJJZ.getEnterFromSecond()) == null) {
                        enterFromSecond = "";
                    }
                    linkedHashMap.put("enter_from_second", enterFromSecond);
                    PhotoSearchModelV1 photoSearchModelV1 = photoSearchResultV1Fragment2.g;
                    if (photoSearchModelV1 == null || (str2 = photoSearchModelV1.B) == null) {
                        str2 = "";
                    }
                    linkedHashMap.put("query_tos", str2);
                    linkedHashMap.put("device_id", TeaAgent.getServerDeviceId());
                    linkedHashMap.put("show_tips_type", String.valueOf(feelGoodInfo2.getShowTipsType()));
                    linkedHashMap.put("search_channel", photoSearchResultV1Fragment2.getChannel());
                    C1189180gwT c1189180gwT2 = photoSearchResultV1Fragment2.h;
                    if (c1189180gwT2 == null || (photoEnterModel2 = c1189180gwT2.a) == null || (searchEntrance = photoEnterModel2.getSearchEntrance()) == null) {
                        searchEntrance = "";
                    }
                    linkedHashMap.put("search_entrance", searchEntrance);
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    C1189180gwT c1189180gwT3 = this.LIZ.h;
                    if (c1189180gwT3 == null || (photoEnterModel = c1189180gwT3.a) == null || (searchEntrance2 = photoEnterModel.getSearchEntrance()) == null) {
                        searchEntrance2 = "";
                    }
                    linkedHashMap2.put("search_entrance", searchEntrance2);
                    if (z && str != null) {
                        PhotoSearchModelV1 photoSearchModelV12 = this.LIZ.g;
                        if (photoSearchModelV12 != null && (searchPhotoRequest = photoSearchModelV12.i) != null && (str3 = searchPhotoRequest.LJFF) != null) {
                            str4 = str3;
                        }
                        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                        linkedHashMap3.putAll(linkedHashMap);
                        linkedHashMap3.put("search_id", str4);
                        linkedHashMap3.put("search_type", "goods_search");
                        linkedHashMap3.put("log_pb", C1972707hK.LIZ.LIZIZ(str4));
                        linkedHashMap3.put("impr_id", str4);
                        linkedHashMap3.put("report_type", "feel_goods_show");
                        linkedHashMap3.put("data", GsonUtil.toJson(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("feel_goods_show_event", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("task_id", str))))));
                        Task.call(new ACallableS413S0100000_26(linkedHashMap3, 20), Task.BACKGROUND_EXECUTOR);
                        C0Z53 c0z53 = photoSearchResultV1Fragment;
                        c0z53.K5(new FeelGoodEntranceParams(0, str, c0z53.cx(), i, feelGoodInfo.getTitle(), feelGoodInfo.getSubtitle(), feelGoodInfo.getParams(), feelGoodInfo.getShowTipsType(), feelGoodInfo.getShowTipsStartDelay(), feelGoodInfo.getShowTipsDuration(), feelGoodInfo.getIcon(), linkedHashMap, linkedHashMap2, enterFrom, 16, null, null, null, 491520));
                    }
                }
            }, new C1196380h85(getChannel(), 2), "search_photo", null, null);
        }
    }

    public final void gW(int i, int i2) {
        ValueAnimator duration = ValueAnimator.ofInt(i, i2).setDuration(300L);
        duration.setInterpolator(new C1140180ffR());
        duration.addUpdateListener(new AUListenerS192S0100000_4(this, 159));
        duration.start();
    }

    public final void OV(ECSearchCommodityResponse eCSearchCommodityResponse, boolean z) {
        C891160Yqt c891160Yqt;
        C891160Yqt c891160Yqt2;
        List<SearchAggregateCommodity> listFl1;
        ECSearchHybridService.LIZ.getClass();
        ECSearchHybridService eCSearchHybridServiceLIZ = C0YDX.LIZ();
        List<SearchAggregateCommodity> listFl12 = null;
        if (eCSearchHybridServiceLIZ != null) {
            eCSearchHybridServiceLIZ.LJJI();
            ECSearchImageOptHelper eCSearchImageOptHelper = ECSearchImageOptHelper.LIZ;
            PhotoSearchModelV1 photoSearchModelV1 = this.g;
            if (photoSearchModelV1 != null) {
                listFl1 = photoSearchModelV1.fl1(eCSearchCommodityResponse);
            } else {
                listFl1 = null;
            }
            eCSearchImageOptHelper.LIZJ("photo_search", listFl1);
        }
        ECSearchListHelper eCSearchListHelper = this.Z;
        if (eCSearchListHelper != null) {
            PhotoSearchModelV1 photoSearchModelV12 = this.g;
            if (photoSearchModelV12 != null) {
                listFl12 = photoSearchModelV12.fl1(eCSearchCommodityResponse);
            }
            C891160Yqt c891160Yqt3 = eCSearchListHelper.LIZIZ;
            if (c891160Yqt3 != null) {
                c891160Yqt3.LLLLZI(listFl12);
            }
        }
        CV();
        if (!z) {
            ECSearchListHelper eCSearchListHelper2 = this.Z;
            if (eCSearchListHelper2 != null && (c891160Yqt2 = eCSearchListHelper2.LIZIZ) != null) {
                c891160Yqt2.LLLLLLLLLL();
                return;
            }
            return;
        }
        ECSearchListHelper eCSearchListHelper3 = this.Z;
        if (eCSearchListHelper3 == null || (c891160Yqt = eCSearchListHelper3.LIZIZ) == null) {
            return;
        }
        c891160Yqt.resetLoadMoreState();
    }

    public final void NV(List<ResultSectionConfig> list, CommodityResultParam commodityResultParam) {
        C1185630gqk c1185630gqk;
        C0B60 c0b60;
        C0B60 c0b602;
        C1199340hCr c1199340hCr;
        PhotoEnterModel photoEnterModel;
        if (commodityResultParam != null) {
            return;
        }
        int i = 0;
        if (list != null && list.size() > 1) {
            KV();
            C0B60 c0b603 = this.b1;
            if (c0b603 == null) {
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                this.b1 = new C0B60(contextRequireContext);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c0b603);
            }
            String enterFrom = null;
            if (this.V0 == null) {
                Context contextRequireContext2 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                C1189180gwT c1189180gwT = this.h;
                if (c1189180gwT != null && (photoEnterModel = c1189180gwT.a) != null) {
                    enterFrom = photoEnterModel.getEnterFrom();
                }
                C1185630gqk c1185630gqk2 = new C1185630gqk(contextRequireContext2, enterFrom);
                this.V0 = c1185630gqk2;
                c1185630gqk2.setTag("tab");
                C1185630gqk c1185630gqk3 = this.V0;
                if (c1185630gqk3 != null) {
                    c1185630gqk3.setOnTabClickListener(new InterfaceC1185680gqp() { // from class: X.0h3A
                        @Override // X.InterfaceC1185680gqp
                        public final void LIZ(DmtTabLayout.Tab tab) {
                            Object obj;
                            List<SearchAggregateCommodity> listLIZJ;
                            List<ResultSectionConfig> list2;
                            PhotoSearchResultV1Fragment photoSearchResultV1Fragment = this.LIZ;
                            photoSearchResultV1Fragment.getClass();
                            String sectionId = null;
                            if (tab != null) {
                                obj = tab.LIZ;
                            } else {
                                obj = null;
                            }
                            if (!(obj instanceof String)) {
                                obj = null;
                            }
                            PhotoSearchModelV1 photoSearchModelV1 = photoSearchResultV1Fragment.g;
                            if (photoSearchModelV1 != null && (list2 = photoSearchModelV1.L) != null && (!list2.isEmpty())) {
                                ResultSectionConfig resultSectionConfig = (ResultSectionConfig) CollectionsKt___CollectionsKt.getOrNull(list2, 0);
                                if (resultSectionConfig != null) {
                                    sectionId = resultSectionConfig.getSectionId();
                                }
                                if (Intrinsics.areEqual(sectionId, obj)) {
                                    C1193370h3E c1193370h3E = photoSearchResultV1Fragment.N;
                                    if (c1193370h3E != null) {
                                        c1193370h3E.LIZ();
                                    }
                                    ECSearchListHelper eCSearchListHelper = photoSearchResultV1Fragment.Z;
                                    if (eCSearchListHelper != null) {
                                        eCSearchListHelper.LJII();
                                    }
                                    PhotoSearchAppbarLayout photoSearchAppbarLayout = photoSearchResultV1Fragment.o;
                                    if (photoSearchAppbarLayout != null) {
                                        photoSearchAppbarLayout.setExpanded(true);
                                        return;
                                    }
                                    return;
                                }
                            }
                            ECSearchListHelper eCSearchListHelper2 = photoSearchResultV1Fragment.Z;
                            if (eCSearchListHelper2 == null || (listLIZJ = eCSearchListHelper2.LIZJ()) == null) {
                                return;
                            }
                            int i2 = 0;
                            for (Object obj2 : listLIZJ) {
                                int i3 = i2 + 1;
                                if (i2 < 0) {
                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                }
                                if (Intrinsics.areEqual(((SearchAggregateCommodity) obj2).getSectionId(), obj)) {
                                    C1193370h3E c1193370h3E2 = photoSearchResultV1Fragment.N;
                                    if (c1193370h3E2 != null) {
                                        View view = c1193370h3E2.LJI;
                                        if (view != null) {
                                            view.setAlpha(1.0f);
                                        }
                                        View view2 = c1193370h3E2.LJFF;
                                        if (view2 != null) {
                                            view2.setVisibility(0);
                                        }
                                    }
                                    C1188100guj c1188100guj = photoSearchResultV1Fragment.A;
                                    if (c1188100guj != null) {
                                        c1188100guj.LIZIZ();
                                    }
                                    PhotoSearchAppbarLayout photoSearchAppbarLayout2 = photoSearchResultV1Fragment.o;
                                    if (photoSearchAppbarLayout2 != null) {
                                        photoSearchAppbarLayout2.setExpanded(false, false);
                                    }
                                    ECSearchListHelper eCSearchListHelper3 = photoSearchResultV1Fragment.Z;
                                    if (eCSearchListHelper3 == null) {
                                        return;
                                    }
                                    eCSearchListHelper3.LJI(i2, 0);
                                    return;
                                }
                                i2 = i3;
                            }
                        }
                    });
                }
            }
            C1185630gqk c1185630gqk4 = this.V0;
            if ((c1185630gqk4 == null || c1185630gqk4.getParent() == null) && (c1185630gqk = this.V0) != null && (c0b60 = this.b1) != null) {
                c0b60.addView(c1185630gqk);
            }
            C1185630gqk c1185630gqk5 = this.V0;
            if (c1185630gqk5 != null) {
                c1185630gqk5.setData(list);
            }
            C0B60 c0b604 = this.b1;
            if ((c0b604 == null || c0b604.getParent() == null) && (c0b602 = this.b1) != null && (c1199340hCr = this.p) != null) {
                C0B60 c0b605 = this.T;
                if (c0b605 != null && c0b605.getParent() != null) {
                    i = 1;
                }
                C1194030h4I c1194030h4I = new C1194030h4I(-2);
                c1194030h4I.LIZ = true;
                c1194030h4I.LIZIZ = true;
                c1199340hCr.addView(c0b602, i, c1194030h4I);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void GV(java.util.List<com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity> r23, com.ss.android.ugc.aweme.search.model.commodity.CommodityResultParam r24) {
        /*
            Method dump skipped, instructions count: 879
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchResultV1Fragment.GV(java.util.List, com.ss.android.ugc.aweme.search.model.commodity.CommodityResultParam):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ae  */
    /* JADX WARN: Type inference failed for: r6v2, types: [com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void TV(com.ss.android.ugc.aweme.discover.commodity.api.v3.ECSearchCommodityResponse r8, boolean r9) {
        /*
            Method dump skipped, instructions count: 753
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchResultV1Fragment.TV(com.ss.android.ugc.aweme.discover.commodity.api.v3.ECSearchCommodityResponse, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void cW(boolean r37, com.ss.android.ugc.aweme.search.model.commodity.CommodityResultParam r38) {
        /*
            Method dump skipped, instructions count: 1162
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchResultV1Fragment.cW(boolean, com.ss.android.ugc.aweme.search.model.commodity.CommodityResultParam):void");
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(final View view, Bundle bundle) {
        PhotoEnterModel photoEnterModel;
        PhotoEnterModel photoEnterModel2;
        View dmtLoadingLayout;
        PhotoEnterModel photoEnterModel3;
        ResultPanelStatus resultPanelPattern;
        boolean z;
        ViewGroup.LayoutParams layoutParams;
        PhotoSearchUIConfig photoSearchUIConfig;
        ResultPanelStatus resultPanelPattern2;
        boolean z2;
        boolean z3;
        PhotoEnterModel photoEnterModel4;
        MutableLiveData<C0CX3> mutableLiveData;
        LinearLayout linearLayout;
        PhotoEnterModel photoEnterModel5;
        PhotoSearchUIConfig photoSearchUIConfig2;
        PhotoEnterModel photoEnterModel6;
        MutableLiveData<C1197710hAE<ECSearchCommodityResponse>> mutableLiveData2;
        MutableLiveData<C1197710hAE<ECSearchCommodityResponse>> mutableLiveData3;
        MutableLiveData<Pair<List<SearchAggregateCommodity>, Integer>> mutableLiveData4;
        MutableLiveData<Pair<List<SearchAggregateCommodity>, SearchAggregateCommodity>> mutableLiveData5;
        MutableLiveData<SearchAggregateCommodity> mutableLiveData6;
        MutableLiveData mutableLiveData7;
        MutableLiveData mutableLiveData8;
        MutableLiveData mutableLiveData9;
        Context context;
        C1189180gwT c1189180gwT;
        PhotoSearchUIConfig photoSearchUIConfig3;
        PhotoSearchUIConfig photoSearchUIConfig4;
        PhotoSearchAppbarLayout photoSearchAppbarLayout;
        PhotoSearchAppbarLayout photoSearchAppbarLayout2;
        PhotoEnterModel photoEnterModel7;
        String str;
        Window window;
        ECSearchRecyclerView eCSearchRecyclerView;
        ECSearchRecyclerView eCSearchRecyclerView2;
        C0Z7Y c0z7y;
        ECSearchRecyclerView eCSearchRecyclerView3;
        int iHashCode;
        PhotoEnterModel photoEnterModel8;
        boolean noCropImage;
        PhotoSearchUIConfig photoSearchUIConfig5;
        VisualSearchResultViewModel visualSearchResultViewModelLJJIJLIJ;
        C1183050gma c1183050gma;
        C1189180gwT c1189180gwT2;
        PhotoSearchUIConfig photoSearchUIConfig6;
        String stringExtra;
        boolean z4;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C1184050goC.LIZIZ("PhotoSearchResultV1Fragment: onViewCreated Start");
        FragmentActivity activity = getActivity();
        PhotoEnterModel photoEnterModel9 = null;
        View indicatorBar = null;
        if (activity != null) {
            C1184050goC.LIZIZ("PhotoSearchResultV1Fragment: onViewCreated Init ViewModel");
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                Intent intent = activity2.getIntent();
                if (intent != null) {
                    stringExtra = intent.getStringExtra("aweme_id");
                } else {
                    stringExtra = null;
                }
                this.E = stringExtra;
                Intent intent2 = activity2.getIntent();
                if (intent2 != null) {
                    intent2.getStringExtra("strategy");
                }
                Bundle arguments = getArguments();
                if (arguments != null && arguments.getInt("is_from_lynx", 0) == 1) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                this.R = z4;
            }
            if (this.R) {
                this.g = C1181570gkC.LIZ(activity);
                this.h = C0YNI.LIZIZ(activity);
            } else if (C1198640hBj.LIZ()) {
                this.g = (PhotoSearchModelV1) ViewModelProviders.of(requireParentFragment()).get(PhotoSearchModelV1.class);
                this.h = C0YNI.LIZIZ(activity);
            } else if (!(getActivity() instanceof CommoditySearchActivity) && !C1178790gfi.LJ(getContext())) {
                this.g = (PhotoSearchModelV1) ViewModelProviders.of(requireParentFragment().requireParentFragment()).get(PhotoSearchModelV1.class);
                this.h = (C1189180gwT) ViewModelProviders.of(requireParentFragment().requireParentFragment()).get(C1189180gwT.class);
            } else {
                this.g = C1181570gkC.LIZ(activity);
                this.h = C0YNI.LIZIZ(activity);
            }
            if (C1178790gfi.LJ(getContext()) || this.R) {
                C1189180gwT c1189180gwT3 = this.h;
                if (c1189180gwT3 != null && (photoEnterModel8 = c1189180gwT3.a) != null) {
                    iHashCode = photoEnterModel8.hashCode();
                } else {
                    iHashCode = -1;
                }
                C1198830hC2.LIZIZ(iHashCode);
                Utils.LJIJI(this.h);
            }
            if (C1198550hBa.LIZ(BV(), getSearchEntrance())) {
                this.H = false;
            } else {
                C1189180gwT c1189180gwT4 = this.h;
                if (c1189180gwT4 != null && (photoSearchUIConfig5 = c1189180gwT4.b) != null) {
                    noCropImage = photoSearchUIConfig5.getNoCropImage();
                } else {
                    noCropImage = false;
                }
                this.H = noCropImage;
            }
            if (!RV() && (c1189180gwT2 = this.h) != null && (photoSearchUIConfig6 = c1189180gwT2.b) != null) {
                this.H = !photoSearchUIConfig6.getHasCropAreaFs();
            }
            this.e = C1181560gkB.LIZ(activity);
            C1197900hAX.LIZ(activity);
            SearchKeywordViewModel searchKeywordViewModel = (SearchKeywordViewModel) ViewModelProviders.of(activity).get(SearchKeywordViewModel.class);
            searchKeywordViewModel.Yk1().setValue(new C899580ZAr(null, null, null, 7));
            this.y = searchKeywordViewModel;
            float f = SelectStatusViewModel.o;
            SelectStatusViewModel selectStatusViewModelLIZ = C0ZJ7.LIZ(activity);
            if (selectStatusViewModelLIZ != null) {
                SearchKeywordViewModel searchKeywordViewModel2 = this.y;
                Intrinsics.checkNotNull(searchKeywordViewModel2);
                selectStatusViewModelLIZ.al1(searchKeywordViewModel2, this.T1);
                selectStatusViewModelLIZ.g = new WeakReference<>(this.P1);
            } else {
                selectStatusViewModelLIZ = null;
            }
            this.z = selectStatusViewModelLIZ;
            ICommodityBusinessService.LIZ.getClass();
            ICommodityBusinessService iCommodityBusinessServiceLIZ = C877770YOu.LIZ();
            if (iCommodityBusinessServiceLIZ != null) {
                visualSearchResultViewModelLJJIJLIJ = iCommodityBusinessServiceLIZ.LJJIJLIJ(activity);
            } else {
                visualSearchResultViewModelLJJIJLIJ = null;
            }
            this.F = visualSearchResultViewModelLJJIJLIJ;
            this.G = C1192530h1s.LIZ(activity);
            PhotoSearchModelV1 photoSearchModelV1 = this.g;
            if (photoSearchModelV1 != null) {
                c1183050gma = photoSearchModelV1.f;
            } else {
                c1183050gma = null;
            }
            this.g1 = c1183050gma;
        }
        MV();
        this.f = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.lwo);
        this.j = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.ihx);
        this.k = (DefaultStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.uiz);
        this.f12186O = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.v_s_res_0x7f0a9199);
        if (C1178790gfi.LJ(getContext())) {
            ACListenerS40S0100000_2 aCListenerS40S0100000_2 = new ACListenerS40S0100000_2(this, 3716);
            Context context2 = getContext();
            if (context2 != null) {
                C1214150hak.LJIIIIZZ(this.k, 0);
                DefaultStatusView defaultStatusView = this.k;
                if (defaultStatusView != null) {
                    C0WS8 c0ws8 = new C0WS8(getContext());
                    Boolean bool = Boolean.TRUE;
                    c0ws8.LIZ(new C04D0(context2, bool, null), new FrameLayout.LayoutParams(-1, this.f12188Y));
                    c0ws8.LIZIZ(new C04D0(context2, bool, null), new FrameLayout.LayoutParams(-1, this.f12188Y));
                    c0ws8.LIZLLL(new C04D0(context2, Boolean.FALSE, aCListenerS40S0100000_2), new FrameLayout.LayoutParams(-1, this.f12188Y));
                    c0ws8.LIZJ(new DmtLoadingLayout(context2), new FrameLayout.LayoutParams(-1, this.f12188Y));
                    defaultStatusView.LIZIZ(c0ws8);
                }
            }
        } else {
            Context context3 = getContext();
            if (context3 != null) {
                C1189180gwT c1189180gwT5 = this.h;
                if (c1189180gwT5 != null) {
                    photoEnterModel = c1189180gwT5.a;
                } else {
                    photoEnterModel = null;
                }
                if (Utils.LJIILJJIL(photoEnterModel)) {
                    dmtLoadingLayout = new C1355405Cb(context3);
                } else {
                    C1189180gwT c1189180gwT6 = this.h;
                    if (c1189180gwT6 != null) {
                        photoEnterModel2 = c1189180gwT6.a;
                    } else {
                        photoEnterModel2 = null;
                    }
                    if (Utils.LJIILL(photoEnterModel2)) {
                        DefaultStatusView defaultStatusView2 = this.k;
                        if (defaultStatusView2 != null) {
                            ViewGroup.LayoutParams layoutParams2 = defaultStatusView2.getLayoutParams();
                            if ((layoutParams2 instanceof FrameLayout.LayoutParams) && layoutParams2 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(defaultStatusView2, layoutParams2);
                            }
                        }
                        C1189180gwT c1189180gwT7 = this.h;
                        if (c1189180gwT7 != null) {
                            photoEnterModel3 = c1189180gwT7.a;
                        } else {
                            photoEnterModel3 = null;
                        }
                        dmtLoadingLayout = new C1382205Mj(context3, photoEnterModel3);
                    } else {
                        dmtLoadingLayout = new DmtLoadingLayout(context3);
                    }
                }
                C1189180gwT c1189180gwT8 = this.h;
                if (c1189180gwT8 != null && (photoSearchUIConfig = c1189180gwT8.b) != null) {
                    resultPanelPattern = photoSearchUIConfig.getResultPanelPattern();
                } else {
                    resultPanelPattern = null;
                }
                if (resultPanelPattern == ResultPanelStatus.FULLSCREEN) {
                    z = true;
                } else {
                    z = false;
                }
                FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -2);
                if (z) {
                    layoutParams3.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    layoutParams3.gravity = 17;
                } else {
                    layoutParams3.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                DefaultStatusView defaultStatusView3 = this.k;
                if (defaultStatusView3 != null) {
                    C0WS8 c0ws82 = new C0WS8(getContext());
                    c0ws82.LIZ(new C1056803xz(context3), layoutParams3);
                    String string = getString(com.ss.android.ugc.aweme.R.string.__res_0x7f11786b);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String string2 = getString(com.ss.android.ugc.aweme.R.string.__res_0x7f11786a);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    String string3 = getString(com.ss.android.ugc.aweme.R.string.__res_0x7f116718);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    C1065203zL c1065203zL = new C1065203zL(context3, string, string2, string3);
                    c1065203zL.setMOnClickListener(new ACListenerS40S0100000_2(this, 3714));
                    c0ws82.LIZIZ(c1065203zL, layoutParams3);
                    String string4 = getString(com.ss.android.ugc.aweme.R.string.__res_0x7f11786d);
                    Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                    String string5 = getString(com.ss.android.ugc.aweme.R.string.__res_0x7f11786c);
                    Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                    String string6 = getString(com.ss.android.ugc.aweme.R.string.__res_0x7f116718);
                    Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                    C1065203zL c1065203zL2 = new C1065203zL(context3, string4, string5, string6);
                    c1065203zL2.setMOnClickListener(new ACListenerS40S0100000_2(this, 3715));
                    c0ws82.LIZLLL(c1065203zL2, layoutParams3);
                    if (dmtLoadingLayout instanceof C1382205Mj) {
                        layoutParams = null;
                    } else {
                        layoutParams = new FrameLayout.LayoutParams(-1, this.f12188Y);
                    }
                    c0ws82.LIZJ(dmtLoadingLayout, layoutParams);
                    defaultStatusView3.LIZIZ(c0ws82);
                }
            }
        }
        C1184050goC.LIZIZ("PhotoSearchResultV1Fragment: initFeedContainerEngine Start");
        Context context4 = getContext();
        if (context4 != null) {
            if (!PV() && C1193820h3x.LIZ()) {
                C876030YIc.LJ = hashCode();
            }
            C1189180gwT c1189180gwT9 = this.h;
            if (c1189180gwT9 != null) {
                photoEnterModel7 = c1189180gwT9.a;
            } else {
                photoEnterModel7 = null;
            }
            String labelName = Utils.LJ(photoEnterModel7);
            C1184050goC.LIZIZ("PhotoSearchResultV1Fragment: initFeedContainerEngine Init ECSearchListHelper");
            this.Z = new ECSearchListHelper(context4, this, this, labelName);
            Intrinsics.checkNotNullParameter(labelName, "labelName");
            if (!Intrinsics.areEqual(labelName, UGCMonitor.TYPE_PHOTO) && !Intrinsics.areEqual(labelName, "ecom_photo")) {
                str = "single_column";
            } else {
                str = "double";
            }
            this.V1 = str;
            ECSearchListHelper eCSearchListHelper = this.Z;
            if (eCSearchListHelper != null) {
                eCSearchListHelper.LJIIJJI(str);
            }
            ECSearchListHelper eCSearchListHelper2 = this.Z;
            if (eCSearchListHelper2 != null && (eCSearchRecyclerView3 = eCSearchListHelper2.LIZ) != null) {
                C1184050goC.LIZIZ("PhotoSearchResultV1Fragment: initFeedContainerEngine Add RecyclerView");
                ViewGroup viewGroup = this.j;
                if (viewGroup != null) {
                    viewGroup.addView(eCSearchRecyclerView3);
                }
            }
            C1184050goC.LIZIZ("PhotoSearchResultV1Fragment: initFeedContainerEngine Init PhotoSearchOptimizeHost");
            ECSearchListHelper eCSearchListHelper3 = this.Z;
            if (eCSearchListHelper3 != null && (eCSearchRecyclerView2 = eCSearchListHelper3.LIZ) != null) {
                C891160Yqt c891160Yqt = eCSearchListHelper3.LIZIZ;
                if ((c891160Yqt instanceof C891160Yqt) && c891160Yqt != null) {
                    FragmentActivity fragmentActivityRequireActivity = requireActivity();
                    Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                    c0z7y = new C0Z7Y(labelName, fragmentActivityRequireActivity, eCSearchRecyclerView2, c891160Yqt, c891160Yqt.P, this);
                } else {
                    c0z7y = null;
                }
                this.U = c0z7y;
                if (c0z7y != null) {
                    c0z7y.LIZ();
                }
                C0Z7Y c0z7y2 = this.U;
                if (c0z7y2 != null) {
                    c0z7y2.LIZIZ(true, null);
                }
                C1184050goC.LIZIZ("PhotoSearchResultV1Fragment: initFeedContainerEngine Init PhotoSearchOptimizeHost End");
            }
            SearchFluencyMonitor searchFluencyMonitorLIZ = C890840YqN.LIZ(this);
            if (searchFluencyMonitorLIZ != null) {
                searchFluencyMonitorLIZ.j = UGCMonitor.TYPE_PHOTO;
                FragmentActivity activity3 = getActivity();
                if (activity3 != null) {
                    window = activity3.getWindow();
                } else {
                    window = null;
                }
                searchFluencyMonitorLIZ.k = window;
                ECSearchListHelper eCSearchListHelper4 = this.Z;
                if (eCSearchListHelper4 != null && (eCSearchRecyclerView = eCSearchListHelper4.LIZ) != null) {
                    searchFluencyMonitorLIZ.dl1(eCSearchRecyclerView);
                }
            }
            ECSearchListHelper eCSearchListHelper5 = this.Z;
            if (eCSearchListHelper5 != null) {
                eCSearchListHelper5.LIZLLL = new InterfaceC1193250h32() { // from class: X.0h38
                    @Override // X.InterfaceC1193250h32
                    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
                        String str2;
                        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                        PhotoSearchResultV1Fragment photoSearchResultV1Fragment = this.LIZ;
                        photoSearchResultV1Fragment.getClass();
                        if (i != 0) {
                            if (i != 1) {
                                str2 = null;
                            } else {
                                str2 = "dragging";
                            }
                        } else {
                            str2 = "idle";
                        }
                        if (photoSearchResultV1Fragment.b2 != i && photoSearchResultV1Fragment.L != null && str2 != null) {
                            Event event = new Event("ecom.search.onListScrollStateChange", System.currentTimeMillis(), null);
                            event.setMapParams(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("state", str2)));
                            EventCenter.enqueueEvent(event);
                        }
                        photoSearchResultV1Fragment.b2 = i;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:83:0x00f4  */
                    @Override // X.InterfaceC1193250h32
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LIZ(androidx.recyclerview.widget.RecyclerView r12, int r13) {
                        /*
                            Method dump skipped, instructions count: 288
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1193310h38.LIZ(androidx.recyclerview.widget.RecyclerView, int):void");
                    }
                };
            }
            C1184050goC.LIZIZ("PhotoSearchResultV1Fragment: initFeedContainerEngine End");
        }
        this.l = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.tak);
        this.f12189m = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.tal);
        this.n = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.v1t);
        this.u = new FrameLayout(requireContext());
        this.o = (PhotoSearchAppbarLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.tae);
        AppBarHeaderLevelViewContainer appBarHeaderLevelViewContainer = (AppBarHeaderLevelViewContainer) _$_findCachedViewById(com.ss.android.ugc.aweme.R.id.taj);
        if (appBarHeaderLevelViewContainer != null) {
            appBarHeaderLevelViewContainer.setChannel(BV());
        }
        AppBarHeaderLevelViewContainer appBarHeaderLevelViewContainer2 = (AppBarHeaderLevelViewContainer) _$_findCachedViewById(com.ss.android.ugc.aweme.R.id.taj);
        if (appBarHeaderLevelViewContainer2 != null) {
            String searchEntrance = getSearchEntrance();
            if (searchEntrance == null) {
                searchEntrance = "";
            }
            appBarHeaderLevelViewContainer2.setSearchEntrance(searchEntrance);
        }
        if (C1198550hBa.LIZ(BV(), getSearchEntrance()) && (photoSearchAppbarLayout2 = this.o) != null) {
            photoSearchAppbarLayout2.setPinView(_$_findCachedViewById(com.ss.android.ugc.aweme.R.id.taj));
        }
        if (!C1198550hBa.LIZ(BV(), getSearchEntrance()) && (photoSearchAppbarLayout = this.o) != null) {
            photoSearchAppbarLayout.addOnOffsetChangedListener((AppBarLayout.OnOffsetChangedListener) new PhotoSearchAppBarStateChangeListener() { // from class: X.0hBP
                @Override // com.ss.android.ugc.aweme.search.vision.result.panel.widget.PhotoSearchAppBarStateChangeListener
                public final void LIZ(PhotoSearchAppBarStateChangeListener.State state) {
                    PhotoEnterModel photoEnterModel10;
                    PhotoSearchUIConfig photoSearchUIConfig7;
                    PhotoSearchUIConfig photoSearchUIConfig8;
                    String bgColor;
                    PhotoSearchUIConfig photoSearchUIConfig9;
                    C1189180gwT c1189180gwT10 = this.b.h;
                    String bgColor2 = null;
                    if (c1189180gwT10 != null) {
                        photoEnterModel10 = c1189180gwT10.a;
                    } else {
                        photoEnterModel10 = null;
                    }
                    if (!Utils.LJIIIZ(photoEnterModel10)) {
                        return;
                    }
                    if (state != PhotoSearchAppBarStateChangeListener.State.EXPANDED && state != PhotoSearchAppBarStateChangeListener.State.IDLE) {
                        if (state == PhotoSearchAppBarStateChangeListener.State.COLLAPSED) {
                            try {
                                View view2 = view;
                                if (view2 != null) {
                                    view2.setBackgroundColor(-1);
                                }
                                FragmentActivity activity4 = this.b.getActivity();
                                if (activity4 != null) {
                                    StatusBarUtil.setStatusBarColor(activity4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity4, com.ss.android.ugc.aweme.R.color.white));
                                    return;
                                }
                                return;
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.res.v1.PhotoSearchResultV1Fragment$initAppBarLayout$1", "osta1cha1", "java/lang/Exception", ProfileManager.VERSION);
                                return;
                            }
                        }
                        return;
                    }
                    try {
                        C1189180gwT c1189180gwT11 = this.b.h;
                        if (c1189180gwT11 != null && (photoSearchUIConfig7 = c1189180gwT11.b) != null && photoSearchUIConfig7.getBgColor() != null) {
                            View view3 = view;
                            if (view3 != null) {
                                C1189180gwT c1189180gwT12 = this.b.h;
                                if (c1189180gwT12 != null && (photoSearchUIConfig9 = c1189180gwT12.b) != null) {
                                    bgColor = photoSearchUIConfig9.getBgColor();
                                } else {
                                    bgColor = null;
                                }
                                view3.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(bgColor));
                            }
                            FragmentActivity activity5 = this.b.getActivity();
                            if (activity5 != null) {
                                C1189180gwT c1189180gwT13 = this.b.h;
                                if (c1189180gwT13 != null && (photoSearchUIConfig8 = c1189180gwT13.b) != null) {
                                    bgColor2 = photoSearchUIConfig8.getBgColor();
                                }
                                StatusBarUtil.setStatusBarColor(activity5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(bgColor2));
                            }
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.vis.res.v1.PhotoSearchResultV1Fragment$initAppBarLayout$1", "osta1cha1", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        PhotoSearchCoordinatorLayout photoSearchCoordinatorLayout = (PhotoSearchCoordinatorLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.r2__res_0x7f0a7734);
        this.x = photoSearchCoordinatorLayout;
        if (photoSearchCoordinatorLayout != null) {
            photoSearchCoordinatorLayout.setDownListener(new InterfaceC1198920hCB() { // from class: X.0hAL
                @Override // X.InterfaceC1198920hCB
                public final void LJIJ() {
                    int iHashCode2;
                    PhotoEnterModel photoEnterModel10;
                    PhotoSearchResultV1Fragment photoSearchResultV1Fragment = this.LIZ;
                    if (photoSearchResultV1Fragment.R || C1178790gfi.LJ(photoSearchResultV1Fragment.getContext())) {
                        C1189180gwT c1189180gwT10 = this.LIZ.h;
                        if (c1189180gwT10 != null && (photoEnterModel10 = c1189180gwT10.a) != null) {
                            iHashCode2 = photoEnterModel10.hashCode();
                        } else {
                            iHashCode2 = -1;
                        }
                        ECSearchPageActionEvent eCSearchPageActionEventLIZ = C1198830hC2.LIZ(iHashCode2);
                        if (eCSearchPageActionEventLIZ != null) {
                            eCSearchPageActionEventLIZ.LJLJL();
                        }
                    }
                }
            });
        }
        boolean zLJ = C1178790gfi.LJ(getContext());
        C1189180gwT c1189180gwT10 = this.h;
        if (c1189180gwT10 != null && (photoSearchUIConfig4 = c1189180gwT10.b) != null) {
            resultPanelPattern2 = photoSearchUIConfig4.getResultPanelPattern();
        } else {
            resultPanelPattern2 = null;
        }
        if (resultPanelPattern2 != ResultPanelStatus.FULLSCREEN) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean zLIZ = C1198640hBj.LIZ();
        if (zLJ || ((z2 && (c1189180gwT = this.h) != null && (photoSearchUIConfig3 = c1189180gwT.b) != null && photoSearchUIConfig3.getNoCropImage()) || zLIZ)) {
            z3 = false;
        } else {
            z3 = true;
        }
        PhotoSearchAppbarLayout photoSearchAppbarLayout3 = this.o;
        if ((photoSearchAppbarLayout3 instanceof PhotoSearchAppbarLayout) && photoSearchAppbarLayout3 != null) {
            photoSearchAppbarLayout3.setNeedInterceptScroll(new ALambdaS139S0110000_26(this, z2, 8));
        }
        PhotoSearchCoordinatorLayout photoSearchCoordinatorLayout2 = this.x;
        if (photoSearchCoordinatorLayout2 != null) {
            photoSearchCoordinatorLayout2.setIsIntercept(z3);
        }
        PhotoSearchCoordinatorLayout photoSearchCoordinatorLayout3 = this.x;
        if (photoSearchCoordinatorLayout3 != null) {
            photoSearchCoordinatorLayout3.setNeedInterceptScroll(new ALambdaS1S0130000_26(this, zLJ, z2, zLIZ, 1));
        }
        if (!this.H && (context = getContext()) != null) {
            CropImagesCardV1 cropImagesCardV1 = new CropImagesCardV1(context);
            this.s = cropImagesCardV1;
            PhotoSearchModelV1 photoSearchModelV12 = this.g;
            C1189180gwT c1189180gwT11 = this.h;
            cropImagesCardV1.d = photoSearchModelV12;
            cropImagesCardV1.e = c1189180gwT11;
            if (photoSearchModelV12 != null) {
                photoSearchModelV12.o = cropImagesCardV1.b;
            }
            if (!PV() && !C1198640hBj.LIZ() && !this.R) {
                if (PhotoSearchUIRefactorAB.LIZ()) {
                    CropImagesCardV1 cropImagesCardV12 = this.s;
                    if (cropImagesCardV12 != null) {
                        cropImagesCardV12.setCropImageCountChange(new ALambdaS941S0100000_4(this, 90));
                    }
                } else {
                    CropImagesCardV1 cropImagesCardV13 = this.s;
                    if (cropImagesCardV13 != null) {
                        cropImagesCardV13.setCropImageCountChange(new ALambdaS941S0100000_4(this, 91));
                    }
                }
                HV();
                JV(view);
            } else {
                LinearLayout linearLayout2 = this.l;
                if (linearLayout2 != null) {
                    linearLayout2.addView(cropImagesCardV1, new ViewGroup.LayoutParams(-1, -2));
                }
            }
        } else if (!PV() && !C1198640hBj.LIZ() && !this.R) {
            if (!this.H) {
                HV();
            }
            JV(view);
        }
        PhotoSearchModelV1 photoSearchModelV13 = this.g;
        if (photoSearchModelV13 != null && (mutableLiveData9 = photoSearchModelV13.w) != null) {
            mutableLiveData9.observe(getViewLifecycleOwner(), new C1322604zl(new ALambdaS905S0100000_21(this, 212)));
        }
        PhotoSearchModelV1 photoSearchModelV14 = this.g;
        if (photoSearchModelV14 != null && (mutableLiveData8 = photoSearchModelV14.u) != null) {
            mutableLiveData8.observe(getViewLifecycleOwner(), new C1322604zl(new ALambdaS910S0100000_26(this, 615)));
        }
        PhotoSearchModelV1 photoSearchModelV15 = this.g;
        if (photoSearchModelV15 != null && (mutableLiveData7 = photoSearchModelV15.K) != null) {
            mutableLiveData7.observe(getViewLifecycleOwner(), new C1322604zl(new ALambdaS910S0100000_26(this, 616)));
        }
        PhotoSearchModelV1 photoSearchModelV16 = this.g;
        if (photoSearchModelV16 != null && (mutableLiveData6 = photoSearchModelV16.U) != null) {
            mutableLiveData6.observe(getViewLifecycleOwner(), new C1322604zl(new ALambdaS910S0100000_26(this, 612)));
        }
        PhotoSearchModelV1 photoSearchModelV17 = this.g;
        if (photoSearchModelV17 != null && (mutableLiveData5 = photoSearchModelV17.S) != null) {
            mutableLiveData5.observe(getViewLifecycleOwner(), new C1322604zl(new ALambdaS910S0100000_26(this, 613)));
        }
        PhotoSearchModelV1 photoSearchModelV18 = this.g;
        if (photoSearchModelV18 != null && (mutableLiveData4 = photoSearchModelV18.T) != null) {
            mutableLiveData4.observe(getViewLifecycleOwner(), new C1322604zl(new ALambdaS910S0100000_26(this, 614)));
        }
        this.Q = new C1187760guB(C1187770guC.LIZIZ(this));
        PhotoSearchModelV1 photoSearchModelV19 = this.g;
        if (photoSearchModelV19 != null && (mutableLiveData3 = photoSearchModelV19.l) != null) {
            mutableLiveData3.removeObserver(this.H1);
        }
        PhotoSearchModelV1 photoSearchModelV110 = this.g;
        if (photoSearchModelV110 != null && (mutableLiveData2 = photoSearchModelV110.l) != null) {
            mutableLiveData2.observe(getViewLifecycleOwner(), this.H1);
        }
        PhotoSearchModelV1 photoSearchModelV111 = this.g;
        if (photoSearchModelV111 != null) {
            photoEnterModel4 = photoSearchModelV111.e;
        } else {
            photoEnterModel4 = null;
        }
        if (Utils.LJIIJJI(photoEnterModel4) && this.V == null) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            C1013190cMc c1013190cMc = new C1013190cMc(contextRequireContext);
            this.V = c1013190cMc;
            c1013190cMc.setSearchBackListener(this.K);
            PhotoSearchAppbarLayout photoSearchAppbarLayout4 = this.o;
            if (photoSearchAppbarLayout4 != null) {
                photoSearchAppbarLayout4.addView(this.V, new AppBarLayout.LayoutParams(-1, -2));
            }
            C1189180gwT c1189180gwT12 = this.h;
            if (c1189180gwT12 != null && (photoSearchUIConfig2 = c1189180gwT12.b) != null && photoSearchUIConfig2.getEnablePullUpExpand()) {
                C1013190cMc c1013190cMc2 = this.V;
                if (c1013190cMc2 != null) {
                    PhotoSearchModelV1 photoSearchModelV112 = this.g;
                    if (photoSearchModelV112 != null) {
                        photoEnterModel6 = photoSearchModelV112.e;
                    } else {
                        photoEnterModel6 = null;
                    }
                    c1013190cMc2.LIZ(photoEnterModel6, true);
                }
                Function1<? super View, Unit> function1 = C1188180gur.LIZ(this).b;
                if (function1 != null) {
                    C1013190cMc c1013190cMc3 = this.V;
                    if (c1013190cMc3 != null) {
                        indicatorBar = c1013190cMc3.getIndicatorBar();
                    }
                    function1.invoke(indicatorBar);
                }
            } else {
                C1013190cMc c1013190cMc4 = this.V;
                if (c1013190cMc4 != null) {
                    PhotoSearchModelV1 photoSearchModelV113 = this.g;
                    if (photoSearchModelV113 != null) {
                        photoEnterModel5 = photoSearchModelV113.e;
                    } else {
                        photoEnterModel5 = null;
                    }
                    c1013190cMc4.LIZ(photoEnterModel5, false);
                }
                Context contextRequireContext2 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                C06UH c06uh = new C06UH(contextRequireContext2);
                this.W = c06uh;
                PhotoSearchModelV1 photoSearchModelV114 = this.g;
                if (photoSearchModelV114 != null) {
                    photoEnterModel9 = photoSearchModelV114.e;
                }
                c06uh.LIZ(photoEnterModel9);
                C06UH c06uh2 = this.W;
                if (c06uh2 != null && (linearLayout = this.n) != null) {
                    linearLayout.addView(c06uh2);
                }
                C06UH c06uh3 = this.W;
                if (c06uh3 != null) {
                    c06uh3.setSearchBackListener(this.K);
                }
            }
        }
        ICommodityBusinessService.LIZ.getClass();
        ICommodityBusinessService iCommodityBusinessServiceLIZ2 = C877770YOu.LIZ();
        if (iCommodityBusinessServiceLIZ2 != null) {
            iCommodityBusinessServiceLIZ2.LJIILIIL(System.currentTimeMillis());
        }
        C1199050hCO c1199050hCO = this.e;
        if (c1199050hCO != null && (mutableLiveData = c1199050hCO.f) != null) {
            mutableLiveData.observe(getViewLifecycleOwner(), new C1322604zl(new ALambdaS910S0100000_26(this, 617)));
        }
        PhotoSearchModelV1 photoSearchModelV115 = this.g;
        if (photoSearchModelV115 != null) {
            List<String> list = C1199750hDW.LIZ;
            String strLIZIZ = C1199750hDW.LIZIZ(getParentFragment());
            Intrinsics.checkNotNullParameter(strLIZIZ, "<set-?>");
            photoSearchModelV115.H = strLIZIZ;
        }
        Context context5 = getContext();
        if (context5 != null) {
            FrameLayout frameLayout = new FrameLayout(context5);
            this.P = frameLayout;
            ViewGroup viewGroup2 = this.f12186O;
            if (viewGroup2 != null) {
                viewGroup2.addView(frameLayout, 0, new LinearLayout.LayoutParams(-2, -2));
            }
        }
        C1184050goC.LIZIZ("PhotoSearchResultV1Fragment: onViewCreated End");
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        LayoutInflater layoutInflaterCloneInContext;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.C = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().getImmediate().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, com.ss.android.ugc.aweme.R.layout.__res_0x7f0d2fff, viewGroup, false);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.res.v1.pho8", "ocv", "java/lang/Exception", ProfileManager.VERSION);
            try {
                try {
                    layoutInflaterCloneInContext = inflater.cloneInContext(new ContextThemeWrapper(getActivity(), com.ss.android.ugc.aweme.R.style.__res_0x7f1201f5));
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.vis.res.v1.pho8", "ocv", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e2, "PhotoSearchResultV1Fragment superOnCreateView");
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, com.ss.android.ugc.aweme.R.layout.__res_0x7f0d2fff, viewGroup, false);
                }
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.sea.vis.res.v1.pho8", "ocv", "java/lang/Exception", ProfileManager.VERSION);
                layoutInflaterCloneInContext = inflater;
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterCloneInContext, com.ss.android.ugc.aweme.R.layout.__res_0x7f0d2fff, viewGroup, false);
        }
    }
}
