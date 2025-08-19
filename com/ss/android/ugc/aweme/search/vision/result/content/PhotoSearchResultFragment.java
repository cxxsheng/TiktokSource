package com.ss.android.ugc.aweme.search.vision.result.content;

import X.AbstractC1023460cdB;
import X.C06UG;
import X.C06UH;
import X.C0B60;
import X.C0LMX;
import X.C0Y11;
import X.C0YM8;
import X.C0Z51;
import X.C0Z53;
import X.C0Z7G;
import X.C0Z7H;
import X.C0Z7T;
import X.C0ZA1;
import X.C0ZEA;
import X.C0ZF3;
import X.C0ZFX;
import X.C0ZKI;
import X.C1013190cMc;
import X.C1140180ffR;
import X.C1146530fpg;
import X.C1164630gIs;
import X.C1171070gTG;
import X.C1178790gfi;
import X.C1182980gmT;
import X.C1183050gma;
import X.C1184250goW;
import X.C1185630gqk;
import X.C1187760guB;
import X.C1187770guC;
import X.C1188080guh;
import X.C1188100guj;
import X.C1188180gur;
import X.C1188840gvv;
import X.C1189180gwT;
import X.C1189290gwe;
import X.C1192520h1r;
import X.C1193370h3E;
import X.C1194010h4G;
import X.C1194030h4I;
import X.C1196380h85;
import X.C1196550h8M;
import X.C1197450h9o;
import X.C1197550h9y;
import X.C1197710hAE;
import X.C1197730hAG;
import X.C1197860hAT;
import X.C1198550hBa;
import X.C1198830hC2;
import X.C1199050hCO;
import X.C1199340hCr;
import X.C1355405Cb;
import X.C2134708Hu;
import X.C526720KeR;
import X.C8398039t;
import X.C876030YIc;
import X.C877210YMq;
import X.C877770YOu;
import X.C877780YOv;
import X.C882430Yco;
import X.C882440Ycp;
import X.C888660Ymr;
import X.InterfaceC1182630glu;
import X.InterfaceC1182950gmQ;
import X.InterfaceC1185680gqp;
import X.InterfaceC1198170hAy;
import X.InterfaceC1198860hC5;
import X.InterfaceC1992507kW;
import X.InterfaceC890040Yp5;
import X.InterfaceC970420bFd;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS63S0100000_26;
import Y.AConsumerS113S0100000_26;
import Y.AObjectS164S0100000_26;
import Y.AUListenerS192S0100000_4;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.view.NestedScrollingChild;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.api.search.vision.IPhotoSearchPanelListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.dmt.ui.widget.AutoRTLImageView;
import com.bytedance.ies.dmt.ui.widget.DmtLoadingLayout;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.android.material.appbar.AppBarLayout;
import com.google.gson.JsonObject;
import com.ss.android.common.applog.GlobalContext;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.ResultSectionConfig;
import com.ss.android.ugc.aweme.discover.commodity.holder.selects.SelectStatusViewModel;
import com.ss.android.ugc.aweme.discover.commodity.marketing.MarketingRitServiceImpl;
import com.ss.android.ugc.aweme.discover.commodity.marketing.service.MarketingRitService;
import com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.discover.model.Commodity;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.FeelGoodInfo;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods.ExtensionKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.keyword.SearchKeywordViewModel;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import com.ss.android.ugc.aweme.search.mob.ECSearchPageActionEvent;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.ShowSearchMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.model.commodity.CommodityResultParam;
import com.ss.android.ugc.aweme.search.utils.FeelGoodEntranceParams;
import com.ss.android.ugc.aweme.search.utils.ISearchFeelGoodUtils;
import com.ss.android.ugc.aweme.search.vision.model.PhotoSearchModel;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoSearchBusinessConfig;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoSearchUIConfig;
import com.ss.android.ugc.aweme.search.vision.model.data.ResultPanelStatus;
import com.ss.android.ugc.aweme.search.vision.model.data.SearchPhotoRequest;
import com.ss.android.ugc.aweme.search.vision.result.abtest.PhotoSearchSortV2770AB;
import com.ss.android.ugc.aweme.search.vision.result.abtest.PhotoSearchUIRefactorAB;
import com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchResultFragment;
import com.ss.android.ugc.aweme.search.vision.result.content.card.CropImagesCard;
import com.ss.android.ugc.aweme.search.vision.result.content.card.PicSearchCloseEvent;
import com.ss.android.ugc.aweme.search.vision.result.panel.widget.PhotoSearchAppbarLayout;
import com.ss.android.ugc.aweme.search.vision.result.panel.widget.PhotoSearchCoordinatorLayout;
import com.ss.android.ugc.aweme.search.vision.result.status.DefaultStatusView;
import com.ss.android.ugc.aweme.search.vision.settings.PhotoSearchUIOptExperiment;
import com.ss.android.ugc.aweme.search.vision.settings.PhotoSearchUpdateListExperiment;
import com.ss.android.ugc.aweme.search.vision.util.Utils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelper;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelper$makeNodeEditTransaction$1;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelperKt;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import com.ss.ugc.android.cachalot.core.model.TreeEditApi;
import io.reactivex.Observable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Deprecated;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS499S0200000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public class PhotoSearchResultFragment extends PhotoSearchBaseFragment implements C0Z51, C0Z7H, C0Z7G, C0Z53, C0Y11, InterfaceC890040Yp5 {
    public static final /* synthetic */ int C3 = 0;
    public SelectStatusViewModel A;
    public C1188100guj B;
    public View C;
    public C1013190cMc C1;
    public CoroutineScope D;
    public C877780YOv E;
    public IHittingArea G;
    public a0 H;
    public C1197860hAT H0;
    public C06UH H1;
    public int H2;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f12167J;
    public boolean K;
    public String L;
    public String M;
    public InterfaceC1198170hAy N;

    /* renamed from: O, reason: collision with root package name */
    public C1192520h1r f12168O;
    public C1193370h3E P0;
    public CommodityResultParam P1;
    public long P2;
    public boolean Q;
    public int R;
    public boolean S;
    public FrameLayout T;
    public boolean T2;
    public C0B60 U;
    public FeedStructModel V;
    public ViewGroup V0;
    public FeedStructModel W;

    /* renamed from: X, reason: collision with root package name */
    public boolean f12169X;

    /* renamed from: Y, reason: collision with root package name */
    public IPhotoSearchPanelListener f12170Y;
    public C06UG Z;
    public FrameLayout b1;
    public Integer b2;
    public C1199050hCO e;
    public ViewGroup f;
    public PhotoSearchModel g;
    public C1187760guB g1;
    public C1185630gqk g2;
    public C1189180gwT h;
    public ViewGroup j;
    public C0ZF3 k;
    public DefaultStatusView l;

    /* renamed from: m, reason: collision with root package name */
    public LinearLayout f12171m;
    public LinearLayout n;
    public LinearLayout o;
    public int o3;
    public PhotoSearchAppbarLayout p;
    public boolean p1;
    public C0B60 p2;
    public C1199340hCr q;
    public C0B60 r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public CropImagesCard f12172t;
    public ISearchCommonMobParamProvider u;
    public View u1;
    public InterfaceC1198860hC5 u2;
    public ViewGroup v;
    public C0B60 v1;
    public ViewGroup w;
    public C0YM8 x;
    public DynamicDocument x1;
    public boolean x2;
    public PhotoSearchCoordinatorLayout y;
    public C0Z7T y1;
    public SearchKeywordViewModel z;
    public Map<Integer, View> d = new LinkedHashMap();
    public final String F = UGCMonitor.TYPE_PHOTO;
    public final C0ZKI P = new Runnable() { // from class: X.0ZKI
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            C0ZF3 c0zf3;
            PhotoSearchResultFragment photoSearchResultFragment = this.a;
            if (!photoSearchResultFragment.isDestroyed() && (c0zf3 = photoSearchResultFragment.k) != null) {
                Iterator it = ((ArrayList) c0zf3.U(InterfaceC2422821JmH.class)).iterator();
                while (it.hasNext() && !((InterfaceC2422821JmH) it.next()).LJJJJ(false)) {
                }
            }
        }
    };
    public boolean L0 = true;
    public boolean L1 = true;
    public boolean T1 = true;
    public final int V1 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 340, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public final AObjectS164S0100000_26 v2 = new AObjectS164S0100000_26(this, 181);
    public final C1194010h4G y2 = new InterfaceC1182950gmQ() { // from class: X.0h4G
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
            return this.a.q;
        }

        @Override // X.InterfaceC1182950gmQ
        public final View getItemView() {
            C1199340hCr c1199340hCr = this.a.q;
            if (c1199340hCr == null) {
                return new View(this.a.requireContext());
            }
            return c1199340hCr;
        }
    };
    public final C1188840gvv C2 = new InterfaceC1182630glu() { // from class: X.0gvv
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
            View view;
            C0ZF3 c0zf3 = this.LIZ.k;
            if (c0zf3 != null) {
                view = c0zf3.b;
            } else {
                view = null;
            }
            Intrinsics.checkNotNull(view);
            return view;
        }

        @Override // X.InterfaceC1182630glu
        public final int LIZIZ() {
            PhotoEnterModel photoEnterModel;
            C1189180gwT c1189180gwT;
            PhotoSearchUIConfig photoSearchUIConfig;
            PhotoSearchModel photoSearchModel = this.LIZ.g;
            if (photoSearchModel != null) {
                photoEnterModel = photoSearchModel.d;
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
                    this.LIZ.fW(commodityResultParamCopy);
                    this.LIZ.HV();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.vis.res.con4.PhotoSearchResultFragment$mSelectsHost$1", "search", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }
    };
    public final C1184250goW G2 = new C0ZFX() { // from class: X.0goW
        @Override // X.C0ZFX
        public final int LIZ(int i) {
            WeakReference<InterfaceC1182950gmQ> weakReference;
            InterfaceC1182950gmQ interfaceC1182950gmQ;
            float f = SelectStatusViewModel.o;
            SelectStatusViewModel selectStatusViewModelLIZ = C0ZJ7.LIZ(this.LIZ.getContext());
            if (selectStatusViewModelLIZ == null || (weakReference = selectStatusViewModelLIZ.g) == null || (interfaceC1182950gmQ = weakReference.get()) == null) {
                return 0;
            }
            if (i > 0) {
                return interfaceC1182950gmQ.getItemView().getHeight();
            }
            View viewO = interfaceC1182950gmQ.o();
            if (viewO == null) {
                return 0;
            }
            return interfaceC1182950gmQ.getItemView().getHeight() - viewO.getHeight();
        }
    };
    public final C1189290gwe V2 = new JsEventSubscriber() { // from class: X.0gwe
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
            C06UG c06ug = this.a.Z;
            if (c06ug == null) {
                return;
            }
            c06ug.back(true);
        }
    };

    @Override // X.C0Y11
    public final void IU(Aweme aweme) {
    }

    public void RV() {
    }

    @Override // X.C0Z51
    public final void Vf0(boolean z, FeedModel data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.C0Z53
    public final String cx() {
        return "search_photo";
    }

    @Override // X.C0Z7G
    public final boolean d0() {
        return true;
    }

    @Override // X.C0Z53
    public final LifecycleOwner getLifecycleOwner() {
        return this;
    }

    @Override // com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/vision/result/content/PhotoSearchResultFragment";
    }

    @Override // com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "PhotoSearchResultFragment";
    }

    public void hW() {
    }

    @Override // X.C0Y11
    public final void jb() {
    }

    @Override // X.C0Z51
    public final void showLoadLatestError(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
    }

    @Override // X.C0Z51
    public final void showLoadLatestLoading() {
    }

    public Observer<C1197710hAE<C1197550h9y>> CV() {
        return this.v2;
    }

    /* JADX WARN: Removed duplicated region for block: B:388:0x071e  */
    /* JADX WARN: Type inference failed for: r10v2, types: [X.0Y3t, X.0YOv] */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onViewCreated(final android.view.View r21, android.os.Bundle r22) {
        /*
            Method dump skipped, instructions count: 2349
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchResultFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // X.C0Z51
    public final void showLoadMoreLoading() {
        C0ZF3 c0zf3 = this.k;
        if (c0zf3 != null) {
            c0zf3.showLoadMoreLoading();
        }
    }

    public final boolean UV() {
        return C1178790gfi.LJ(getContext());
    }

    public final void cW() {
        View view = getView();
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0h9p
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1183050gma c1183050gma;
                    int iHashCode;
                    View view2;
                    C0ZF3 c0zf3;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    String enterFrom;
                    PhotoEnterModel photoEnterModel;
                    FrameLayout.LayoutParams layoutParams;
                    PhotoEnterModel photoEnterModel2;
                    NestedScrollingChild recyclerView;
                    C1183010gmW c1183010gmWLJI;
                    C0Z67 c0z67;
                    InterfaceC1198860hC5 interfaceC1198860hC5 = this.a.u2;
                    if (interfaceC1198860hC5 != null) {
                        interfaceC1198860hC5.onRenderComplete();
                    }
                    C1182980gmT c1182980gmT = C1182980gmT.LIZ;
                    PhotoSearchModel photoSearchModel = this.a.g;
                    C1183050gma c1183050gma2 = null;
                    if (photoSearchModel != null) {
                        c1183050gma = photoSearchModel.e;
                    } else {
                        c1183050gma = null;
                    }
                    SearchResultShowEvent searchResultShowEventLJIIIZ = C1182980gmT.LJIIIZ(c1183050gma);
                    if (searchResultShowEventLJIIIZ != null) {
                        PhotoSearchResultFragment photoSearchResultFragment = this.a;
                        C0ZF3 c0zf32 = photoSearchResultFragment.k;
                        if (c0zf32 != null) {
                            recyclerView = c0zf32.getRecyclerView();
                        } else {
                            recyclerView = null;
                        }
                        if ((recyclerView instanceof C0Z67) && (c0z67 = (C0Z67) recyclerView) != null) {
                            c1183010gmWLJI = c0z67.LJI(photoSearchResultFragment.P2);
                        } else {
                            c1183010gmWLJI = null;
                        }
                        searchResultShowEventLJIIIZ.LJLILLLLZI = c1183010gmWLJI;
                    }
                    PhotoSearchModel photoSearchModel2 = this.a.g;
                    if (photoSearchModel2 != null) {
                        c1183050gma2 = photoSearchModel2.e;
                    }
                    C1182980gmT.LIZIZ(c1183050gma2);
                    C1189180gwT c1189180gwT = this.a.h;
                    if (c1189180gwT != null && (photoEnterModel2 = c1189180gwT.a) != null) {
                        iHashCode = photoEnterModel2.hashCode();
                    } else {
                        iHashCode = -1;
                    }
                    ECSearchPageActionEvent eCSearchPageActionEventLIZ = C1198830hC2.LIZ(iHashCode);
                    if (eCSearchPageActionEventLIZ != null) {
                        eCSearchPageActionEventLIZ.LJJIIJZLJL = 6;
                    }
                    final PhotoSearchResultFragment photoSearchResultFragment2 = this.a;
                    if (!photoSearchResultFragment2.p1 && C1198530hBY.LIZ.getEnableBackToTop() == 1 && !photoSearchResultFragment2.UV() && photoSearchResultFragment2.P0 == null && (view2 = photoSearchResultFragment2.getView()) != null && (c0zf3 = photoSearchResultFragment2.k) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.v_s_res_0x7f0a9199)) != null) {
                        Integer num = photoSearchResultFragment2.b2;
                        if (num != null) {
                            int iIntValue = num.intValue();
                            ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                            if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                                layoutParams.bottomMargin = iIntValue;
                            }
                        }
                        C0ZKC c0zkc = new C0ZKC();
                        c0zkc.LIZIZ = new ALambdaS857S0100000_26(photoSearchResultFragment2, 985);
                        c0zkc.LIZ = new ALambdaS857S0100000_26(photoSearchResultFragment2, 986);
                        C1189180gwT c1189180gwT2 = photoSearchResultFragment2.h;
                        if (c1189180gwT2 == null || (photoEnterModel = c1189180gwT2.a) == null || (enterFrom = photoEnterModel.getEnterFrom()) == null) {
                            enterFrom = "";
                        }
                        c0zkc.LIZJ = enterFrom;
                        c0zkc.LIZLLL = "ecommerce_photo";
                        InterfaceC1193390h3G interfaceC1193390h3G = new InterfaceC1193390h3G() { // from class: X.0hAi
                            @Override // X.InterfaceC1193390h3G
                            public final void scrollToTop() {
                                IPhotoSearchPanelListener iPhotoSearchPanelListener;
                                PhotoSearchResultFragment photoSearchResultFragment3 = photoSearchResultFragment2;
                                if (photoSearchResultFragment3.f12169X && (iPhotoSearchPanelListener = photoSearchResultFragment3.f12170Y) != null) {
                                    iPhotoSearchPanelListener.onBackToTopClick();
                                }
                                photoSearchResultFragment2.xV();
                            }
                        };
                        final C0ZIF c0zif = new C0ZIF(c0zf3);
                        c0zf3.J(new C900590ZEo() { // from class: X.0hAu
                            @Override // X.C900590ZEo, X.C0ZFA
                            public final void LIZIZ(int i, int i2) {
                                if (i2 != 0) {
                                    c0zif.Va();
                                }
                            }
                        });
                        c0zf3.Z(new Runnable() { // from class: X.0hAs
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                c0zif.Va();
                            }
                        });
                        photoSearchResultFragment2.P0 = new C1193370h3E(interfaceC1193390h3G, c0zkc, c0zf3.b, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, c0zif, false, 16);
                    }
                }
            });
        }
    }

    public final String getSearchEntrance() {
        PhotoEnterModel photoEnterModel;
        C1189180gwT c1189180gwT = this.h;
        if (c1189180gwT != null && (photoEnterModel = c1189180gwT.a) != null) {
            return photoEnterModel.getSearchEntrance();
        }
        return null;
    }

    public final String EV() {
        PhotoEnterModel photoEnterModel;
        String searchChannel;
        C1189180gwT c1189180gwT = this.h;
        if (c1189180gwT == null || (photoEnterModel = c1189180gwT.a) == null || (searchChannel = photoEnterModel.getSearchChannel()) == null) {
            return "";
        }
        return searchChannel;
    }

    public final void HV() {
        C1196550h8M c1196550h8MLJIJJ;
        FrameLayout frameLayout = this.b1;
        if (frameLayout != null) {
            ISearchBusinessService.LIZ.getClass();
            ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
            if (iSearchBusinessServiceLIZIZ != null && (c1196550h8MLJIJJ = iSearchBusinessServiceLIZIZ.LJIJJ()) != null) {
                ISearchFeelGoodUtils.DefaultImpls.hideFeelGoodTips$default(c1196550h8MLJIJJ, frameLayout, null, 2, null);
            }
        }
    }

    public final boolean VV() {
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

    @Override // X.C0Z53
    public final void lt() {
        C1196550h8M c1196550h8MLJIJJ;
        FrameLayout frameLayout = this.b1;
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
        this.f12167J = false;
        mW();
        HV();
        C1187760guB c1187760guB = this.g1;
        if (c1187760guB != null) {
            EventCenter.unregisterJsEventSubscriber(c1187760guB.LJFF, c1187760guB.LJ);
        }
    }

    @Override // X.InterfaceC890040Yp5
    public final AbstractC1023460cdB<Object, Object> LJIIZILJ() {
        ICommodityBusinessService.LIZ.getClass();
        ICommodityBusinessService iCommodityBusinessServiceLIZ = C877770YOu.LIZ();
        C882430Yco c882430YcoLJJJJ = null;
        FeedModel feedModel = null;
        if (iCommodityBusinessServiceLIZ != null) {
            C0ZF3 c0zf3 = this.k;
            Intrinsics.checkNotNull(c0zf3);
            CachalotContext cachalotContext = c0zf3.k;
            Intrinsics.checkNotNull(cachalotContext);
            C0ZF3 c0zf32 = this.k;
            if (c0zf32 != null) {
                feedModel = c0zf32.s;
            }
            c882430YcoLJJJJ = iCommodityBusinessServiceLIZ.LJJJJ(cachalotContext, feedModel, this.g);
        }
        Intrinsics.checkNotNull(c882430YcoLJJJJ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.ui.feedcontainer.GeneralFeedModel");
        C0ZF3 c0zf33 = this.k;
        Intrinsics.checkNotNull(c0zf33);
        CachalotContext cachalotContext2 = c0zf33.k;
        Intrinsics.checkNotNull(cachalotContext2);
        return new C888660Ymr(c882430YcoLJJJJ, cachalotContext2);
    }

    public final void XV() {
        ICommodityBusinessService.LIZ.getClass();
        ICommodityBusinessService iCommodityBusinessServiceLIZ = C877770YOu.LIZ();
        C882430Yco c882430YcoLJJJJ = null;
        FeedModel feedModel = null;
        if (iCommodityBusinessServiceLIZ != null) {
            C0ZF3 c0zf3 = this.k;
            Intrinsics.checkNotNull(c0zf3);
            CachalotContext cachalotContext = c0zf3.k;
            Intrinsics.checkNotNull(cachalotContext);
            C0ZF3 c0zf32 = this.k;
            if (c0zf32 != null) {
                feedModel = c0zf32.s;
            }
            c882430YcoLJJJJ = iCommodityBusinessServiceLIZ.LJJJJ(cachalotContext, feedModel, this.g);
        }
        if ((c882430YcoLJJJJ instanceof C0LMX) && c882430YcoLJJJJ != null) {
            c882430YcoLJJJJ.getAwemeList();
        }
    }

    public final void ZV() {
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
            int i = this.o3;
            eCSearchPageActionEventLIZ.LJJIIZI += i;
            if (eCSearchPageActionEventLIZ.LJJIIZ <= i) {
                eCSearchPageActionEventLIZ.LJJIIZ = i;
            }
        }
        this.o3 = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String getChannel() {
        /*
            r3 = this;
            com.ss.android.ugc.aweme.search.vision.model.PhotoSearchModel r0 = r3.g
            r2 = 0
            if (r0 == 0) goto L27
            boolean r1 = r0.gl1()
            r0 = 1
            if (r1 != r0) goto L27
        Lc:
            java.lang.String r1 = ""
            if (r0 == 0) goto L2a
            com.ss.android.ugc.aweme.search.vision.model.PhotoSearchModel r0 = r3.g
            if (r0 == 0) goto L29
            java.util.List<com.ss.android.ugc.aweme.discover.commodity.api.v3.ResultSectionConfig> r0 = r0.r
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
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchResultFragment.getChannel():java.lang.String");
    }

    public final void mW() {
        if (this.f12167J && this.I) {
            if (this.K) {
                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0hAd
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        a0 a0Var = this.a.H;
                        if (a0Var != null) {
                            a0Var.LJIILL();
                        }
                    }
                });
            }
        } else {
            if (!this.K) {
                return;
            }
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0hAm
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    a0 a0Var = this.a.H;
                    if (a0Var != null) {
                        a0Var.LJIILJJIL();
                    }
                }
            });
            SearchMediaCenter.LIZ.LIZ();
        }
    }

    public final void oW() {
        PhotoEnterModel photoEnterModel;
        Context context;
        DefaultStatusView defaultStatusView;
        C1189180gwT c1189180gwT = this.h;
        if (c1189180gwT != null) {
            photoEnterModel = c1189180gwT.a;
        } else {
            photoEnterModel = null;
        }
        if (Utils.LJIILJJIL(photoEnterModel) && (context = getContext()) != null && (defaultStatusView = this.l) != null) {
            defaultStatusView.LIZLLL(new DmtLoadingLayout(context));
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        C1183050gma c1183050gma;
        ZV();
        this.u2 = null;
        super.onDestroyView();
        EventBusWrapper.unregister(this);
        CoroutineScope coroutineScope = this.D;
        if (coroutineScope != null) {
            CoroutineScopeKt.cancel$default(coroutineScope, null, 1, null);
        }
        this.D = null;
        this.B = null;
        this.C = null;
        PhotoSearchModel photoSearchModel = this.g;
        if (photoSearchModel != null && (c1183050gma = photoSearchModel.e) != null) {
            C1182980gmT c1182980gmT = C1182980gmT.LIZ;
            C1182980gmT.LIZ(c1183050gma);
        }
        ((LinkedHashMap) this.d).clear();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        this.f12167J = true;
        mW();
        View view = getView();
        if (view != null) {
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0hAp
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.hW();
                }
            }, 500L);
        }
        C1187760guB c1187760guB = this.g1;
        if (c1187760guB != null) {
            EventCenter.registerJsEventSubscriber(c1187760guB.LJFF, c1187760guB.LJ);
        }
    }

    @Override // X.C0Z51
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
        C0ZF3 c0zf3 = this.k;
        if (c0zf3 != null) {
            c0zf3.clearData();
        }
        oW();
        DefaultStatusView defaultStatusView = this.l;
        if (defaultStatusView != null) {
            defaultStatusView.setVisibility(0);
            defaultStatusView.setStatus(1);
        }
        cW();
    }

    public final void xV() {
        if (this.g2 != null) {
            C1193370h3E c1193370h3E = this.P0;
            if (c1193370h3E != null) {
                c1193370h3E.LIZ();
            }
            C1185630gqk c1185630gqk = this.g2;
            if (c1185630gqk != null) {
                c1185630gqk.LIZ(0);
            }
        }
        C0ZF3 c0zf3 = this.k;
        if (c0zf3 != null) {
            c0zf3.scrollToTop();
        }
        PhotoSearchAppbarLayout photoSearchAppbarLayout = this.p;
        if (photoSearchAppbarLayout != null) {
            photoSearchAppbarLayout.setExpanded(true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void GV() {
        /*
            r4 = this;
            com.ss.android.ugc.aweme.search.vision.model.PhotoSearchModel r1 = r4.g
            r3 = 1
            if (r1 == 0) goto L22
            boolean r0 = r1.gl1()
            r2 = 0
            if (r0 == 0) goto L2c
            boolean r0 = r1.isHasMore()
            if (r0 != 0) goto L23
            X.0h9y r0 = r1.s
            if (r0 == 0) goto L23
            java.util.List r0 = r0.getFlatList()
            if (r0 == 0) goto L23
            boolean r0 = r0.isEmpty()
            if (r0 != r3) goto L23
        L22:
            r2 = 1
        L23:
            X.0ZF3 r0 = r4.k
            if (r0 == 0) goto L2b
            r3 = r3 ^ r2
            r0.LJJJJJL(r3)
        L2b:
            return
        L2c:
            boolean r0 = r1.isHasMore()
            if (r0 != 0) goto L23
            X.0h9y r0 = r1.g
            if (r0 == 0) goto L23
            java.util.List r0 = r0.getFlatList()
            if (r0 == 0) goto L23
            java.lang.Object r0 = kotlin.collections.CollectionsKt.lastOrNull(r0)
            com.ss.ugc.android.cachalot.core.model.FeedStructModel r0 = (com.ss.ugc.android.cachalot.core.model.FeedStructModel) r0
            if (r0 == 0) goto L23
            com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity r0 = com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods.ExtensionKt.LIZ(r0)
            if (r0 == 0) goto L23
            java.lang.Integer r0 = r0.getResultType()
            if (r0 == 0) goto L23
            int r1 = r0.intValue()
            r0 = 11
            if (r1 != r0) goto L23
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchResultFragment.GV():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void OV() {
        /*
            r4 = this;
            com.ss.android.ugc.aweme.search.vision.model.PhotoSearchModel r3 = r4.g
            if (r3 == 0) goto L2b
            java.lang.String r1 = r4.EV()
            java.lang.String r0 = r4.getSearchEntrance()
            boolean r0 = X.C1198550hBa.LIZ(r1, r0)
            r2 = 1
            if (r0 == 0) goto L2c
            boolean r0 = r4.UV()
            if (r0 != 0) goto L4a
            boolean r0 = r4.p1
            if (r0 != 0) goto L4a
            boolean r0 = r4.f12169X
            if (r0 != 0) goto L4a
            X.0gwT r0 = r4.h
            boolean r0 = com.ss.android.ugc.aweme.search.vision.util.Utils.LIZ(r0)
            if (r0 == 0) goto L4a
        L29:
            r3.f12164O = r2
        L2b:
            return
        L2c:
            com.ss.android.ugc.aweme.search.vision.model.PhotoSearchModel r0 = r4.g
            r1 = 0
            if (r0 == 0) goto L39
            com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel r0 = r0.d
            if (r0 == 0) goto L39
            java.lang.String r1 = r0.getSearchEntrance()
        L39:
            java.lang.String r0 = "video_to_mall_find_same_loading"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L29
            com.ss.android.ugc.aweme.search.vision.model.PhotoSearchModel r0 = r4.g
            if (r0 == 0) goto L4a
            boolean r0 = r0.N
            if (r0 != r2) goto L4a
            goto L29
        L4a:
            r2 = 0
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchResultFragment.OV():void");
    }

    public final void dW() {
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
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtLoadingLayout, new FrameLayout.LayoutParams(-1, this.V1));
            DefaultStatusView defaultStatusView = this.l;
            if (defaultStatusView != null) {
                defaultStatusView.LIZLLL(dmtLoadingLayout);
            }
        }
        this.x2 = true;
    }

    public final boolean kW() {
        PhotoEnterModel photoEnterModel;
        if (!Utils.LIZ(this.h)) {
            return false;
        }
        PhotoSearchModel photoSearchModel = this.g;
        PhotoEnterModel photoEnterModel2 = null;
        if (photoSearchModel != null) {
            photoEnterModel = photoSearchModel.d;
        } else {
            photoEnterModel = null;
        }
        if (Utils.LJIIJJI(photoEnterModel) || this.p1 || this.f12169X) {
            return false;
        }
        if (C1198550hBa.LIZ(EV(), getSearchEntrance())) {
            PhotoSearchModel photoSearchModel2 = this.g;
            if (photoSearchModel2 == null || !photoSearchModel2.f12164O) {
                return false;
            }
            return true;
        }
        PhotoSearchModel photoSearchModel3 = this.g;
        if (photoSearchModel3 == null || !photoSearchModel3.f12164O) {
            C1189180gwT c1189180gwT = this.h;
            if (c1189180gwT != null) {
                photoEnterModel2 = c1189180gwT.a;
            }
            if (!Utils.LJIILIIL(photoEnterModel2)) {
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
        C0ZF3 c0zf3 = this.k;
        if (c0zf3 != null) {
            c0zf3.detach();
        }
        C876030YIc.LIZ.LIZ(hashCode());
        if (C1178790gfi.LJ(getContext()) || this.p1) {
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
        if (this.T2) {
            EventCenter.unregisterJsEventSubscriber("ecom_search_float_close_event", this.V2);
            this.T2 = false;
        }
    }

    @Override // X.C0Z51
    public final void showLoading() {
        String searchType;
        MarketingRitServiceImpl marketingRitServiceImplLJ;
        FrameLayout frameLayout;
        PhotoSearchAppbarLayout photoSearchAppbarLayout;
        C0ZF3 c0zf3;
        PhotoEnterModel photoEnterModel;
        C1189180gwT c1189180gwT = this.h;
        if (c1189180gwT == null || (photoEnterModel = c1189180gwT.a) == null || (searchType = photoEnterModel.getSearchType()) == null) {
            searchType = "";
        }
        if (!Intrinsics.areEqual(searchType, "search_store") && (c0zf3 = this.k) != null) {
            c0zf3.clearData();
        }
        PhotoSearchModel photoSearchModel = this.g;
        if (photoSearchModel != null && photoSearchModel.x == null) {
            View view = this.u1;
            if (view != null && (photoSearchAppbarLayout = this.p) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(photoSearchAppbarLayout, view);
            }
            MarketingRitService marketingRitServiceLIZIZ = C1171070gTG.LIZIZ(this);
            if (marketingRitServiceLIZIZ != null && (marketingRitServiceImplLJ = marketingRitServiceLIZIZ.LJ(getActivity())) != null) {
                marketingRitServiceImplLJ.LJIJ(this);
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    frameLayout = (FrameLayout) activity.findViewById(android.R.id.content);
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
        DefaultStatusView defaultStatusView = this.l;
        if (defaultStatusView != null) {
            defaultStatusView.setVisibility(0);
            defaultStatusView.setStatus(0);
        }
        C1193370h3E c1193370h3E = this.P0;
        if (c1193370h3E != null) {
            c1193370h3E.LIZIZ();
        }
    }

    public final void KV() {
        C0B60 c0b60;
        C0B60 c0b602 = this.v1;
        if (c0b602 == null) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            this.v1 = new C0B60(contextRequireContext);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c0b602);
        }
        if (this.r == null) {
            View view = new View(requireContext());
            view.setBackgroundResource(R.drawable.__res_0x7f085683);
            this.s = view;
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            C0B60 c0b603 = new C0B60(contextRequireContext2);
            c0b603.setBackgroundResource(R.drawable.__res_0x7f085685);
            View view2 = this.s;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            layoutParams.gravity = 81;
            layoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            c0b603.addView(view2, layoutParams);
            this.r = c0b603;
            Function1<? super View, Unit> function1 = C1188180gur.LIZ(this).b;
            if (function1 != null) {
                function1.invoke(this.s);
            }
        }
        C0B60 c0b604 = this.v1;
        if (c0b604 != null && ((c0b60 = this.r) == null || c0b60.getParent() == null)) {
            c0b604.addView(this.r, 0, new FrameLayout.LayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        }
        C1199340hCr c1199340hCr = this.q;
        if (c1199340hCr != null) {
            C0B60 c0b605 = this.v1;
            if (c0b605 == null || c0b605.getParent() == null) {
                C0B60 c0b606 = this.v1;
                C1194030h4I c1194030h4I = new C1194030h4I(-2);
                c1194030h4I.LIZ = true;
                c1194030h4I.LIZIZ = true;
                c1199340hCr.addView(c0b606, 0, c1194030h4I);
                C1187770guC.LIZIZ(this).A = 1;
            }
        }
    }

    public final void NV() {
        PhotoSearchUIConfig photoSearchUIConfig;
        String resultBgColor;
        PhotoSearchUIConfig photoSearchUIConfig2;
        if (this.q == null) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            this.q = new C1199340hCr(contextRequireContext);
            C1189180gwT c1189180gwT = this.h;
            PhotoEnterModel photoEnterModel = null;
            if (c1189180gwT != null && (photoSearchUIConfig = c1189180gwT.b) != null && photoSearchUIConfig.getResultBgColor() != null) {
                try {
                    C1199340hCr c1199340hCr = this.q;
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.res.con4.pho9", "inappbarpinlay", "java/lang/Exception", ProfileManager.VERSION);
                }
            } else if (this.p1) {
                C1199340hCr c1199340hCr2 = this.q;
                if (c1199340hCr2 != null) {
                    c1199340hCr2.setBackgroundResource(R.drawable.__res_0x7f085686);
                }
                C1199340hCr c1199340hCr3 = this.q;
                if (c1199340hCr3 != null) {
                    c1199340hCr3.b = UIUtils.dip2Px(c1199340hCr3.getContext(), 12.0f);
                }
                C1199340hCr c1199340hCr4 = this.q;
                if (c1199340hCr4 != null) {
                    c1199340hCr4.setEnableRoundHeader(true);
                }
            } else if (UV()) {
                C1199340hCr c1199340hCr5 = this.q;
                if (c1199340hCr5 != null) {
                    c1199340hCr5.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.white));
                }
                C1199340hCr c1199340hCr6 = this.q;
                if (c1199340hCr6 != null) {
                    c1199340hCr6.setEnableRoundHeader(false);
                }
            } else {
                C1199340hCr c1199340hCr7 = this.q;
                if (c1199340hCr7 != null) {
                    c1199340hCr7.setBackgroundResource(R.drawable.__res_0x7f085685);
                }
                C1199340hCr c1199340hCr8 = this.q;
                if (c1199340hCr8 != null) {
                    c1199340hCr8.setEnableRoundHeader(true);
                }
            }
            PhotoSearchAppbarLayout photoSearchAppbarLayout = this.p;
            if (photoSearchAppbarLayout != null) {
                C1199340hCr c1199340hCr9 = this.q;
                AppBarLayout.LayoutParams layoutParams = new AppBarLayout.LayoutParams(-1, -2);
                PhotoSearchModel photoSearchModel = this.g;
                if (photoSearchModel != null) {
                    photoEnterModel = photoSearchModel.d;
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

    @Override // X.C0Z7G
    public final void loadMore() throws JSONException {
        Object data;
        FeedStructModel feedStructModel;
        SearchAggregateCommodity searchAggregateCommodityLIZ;
        FeedModel feedModel;
        List<FeedStructModel> flatList;
        FeedModel feedModel2;
        List<FeedStructModel> flatList2;
        FeedStructModel feedStructModel2;
        BusinessDataItem businessDataItem;
        C0ZA1 c0za1LJJIIJZLJL;
        C0ZF3 c0zf3 = this.k;
        String strLIZ = null;
        if (c0zf3 != null && c0zf3.f != null && (c0za1LJJIIJZLJL = c0zf3.LJJIIJZLJL()) != null) {
            Map<? extends String, ? extends Object> map = Utils.LIZJ(this.h);
            Intrinsics.checkNotNullParameter(map, "map");
            C0ZEA c0zea = c0za1LJJIIJZLJL.LIZIZ;
            c0zea.getClass();
            c0zea.LJIIIIZZ.putAll(map);
        }
        PhotoSearchModel photoSearchModel = this.g;
        if (photoSearchModel != null && !photoSearchModel.isHasMore()) {
            C0ZF3 c0zf32 = this.k;
            if (c0zf32 != null) {
                c0zf32.LJJJJL();
                return;
            }
            return;
        }
        C0ZF3 c0zf33 = this.k;
        if (c0zf33 != null && (feedModel2 = c0zf33.s) != null && (flatList2 = feedModel2.getFlatList()) != null && (feedStructModel2 = (FeedStructModel) CollectionsKt___CollectionsKt.lastOrNull((List) flatList2)) != null && (businessDataItem = feedStructModel2.getBusinessDataItem()) != null) {
            data = businessDataItem.getData();
        } else {
            data = null;
        }
        if (data instanceof SearchAggregateCommodity) {
            C0ZF3 c0zf34 = this.k;
            if (c0zf34 != null && (feedModel = c0zf34.s) != null && (flatList = feedModel.getFlatList()) != null) {
                feedStructModel = (FeedStructModel) CollectionsKt___CollectionsKt.lastOrNull((List) flatList);
            } else {
                feedStructModel = null;
            }
            if ((feedStructModel instanceof FeedStructModel) && feedStructModel != null && (searchAggregateCommodityLIZ = ExtensionKt.LIZ(feedStructModel)) != null) {
                strLIZ = searchAggregateCommodityLIZ.getLevel();
            }
        }
        if (data instanceof DynamicPatch) {
            strLIZ = ((C882440Ycp) GsonUtil.fromJson(((DynamicPatch) data).getRawData(), C882440Ycp.class)).LIZ();
        }
        aW(strLIZ);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ff A[Catch: Exception -> 0x0103, TryCatch #0 {Exception -> 0x0103, blocks: (B:54:0x00f5, B:56:0x00ff), top: B:62:0x00f5 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean handleBackPressed() {
        /*
            Method dump skipped, instructions count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchResultFragment.handleBackPressed():boolean");
    }

    public void JV() {
        PhotoSearchUIConfig photoSearchUIConfig;
        String enterFrom;
        PhotoEnterModel photoEnterModel;
        PhotoEnterModel photoEnterModel2;
        View view;
        CropImagesCard cropImagesCard;
        if (PhotoSearchUIRefactorAB.LIZ()) {
            FrameLayout frameLayout = new FrameLayout(requireContext());
            LinearLayout linearLayout = this.f12171m;
            if (linearLayout != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 52, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                marginLayoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                linearLayout.addView(frameLayout, marginLayoutParams);
            }
            LinearLayout linearLayout2 = this.n;
            if (linearLayout2 != null) {
                linearLayout2.addView(this.v);
            }
            if (!this.S && (cropImagesCard = this.f12172t) != null) {
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(C2134708Hu.LIZ(getContext()), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 52, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                layoutParams.gravity = 16;
                layoutParams.rightMargin = C2134708Hu.LIZIZ();
                frameLayout.addView(cropImagesCard, layoutParams);
            }
            ImageView imageView = new ImageView(requireContext());
            imageView.setImageResource(R.drawable.__res_0x7f0829eb);
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 3706));
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(C2134708Hu.LIZJ(), C2134708Hu.LIZJ());
            layoutParams2.leftMargin = C2134708Hu.LIZIZ();
            layoutParams2.rightMargin = C2134708Hu.LIZIZ();
            layoutParams2.gravity = 21;
            frameLayout.addView(imageView, layoutParams2);
            return;
        }
        FrameLayout frameLayout2 = new FrameLayout(requireContext());
        frameLayout2.setMinimumHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        LinearLayout linearLayout3 = this.f12171m;
        if (linearLayout3 != null) {
            linearLayout3.addView(frameLayout2, new ViewGroup.LayoutParams(-1, -2));
        }
        LinearLayout linearLayout4 = this.n;
        if (linearLayout4 != null) {
            linearLayout4.addView(this.v);
        }
        if (!this.S && (view = this.f12172t) != null) {
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 192, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), -2);
            layoutParams3.gravity = 1;
            layoutParams3.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            frameLayout2.addView(view, layoutParams3);
        }
        ImageView imageView2 = new ImageView(requireContext());
        float f = 6;
        imageView2.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.getPaint().setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.white));
        imageView2.setBackground(shapeDrawable);
        imageView2.setImageResource(R.drawable.__res_0x7f085606);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS40S0100000_2(this, 3707));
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
        autoRTLImageView.setImageResource(R.drawable.__res_0x7f0855fb);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(autoRTLImageView, new ACListenerS63S0100000_26(this, 62));
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        layoutParams5.gravity = 21;
        layoutParams5.setMarginStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 19, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        layoutParams5.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        frameLayout2.addView(autoRTLImageView, layoutParams5);
        ShowSearchMobEvent showSearchMobEvent = new ShowSearchMobEvent();
        PhotoSearchModel photoSearchModel = this.g;
        if (photoSearchModel != null && (photoEnterModel2 = photoSearchModel.d) != null) {
            enterFrom = photoEnterModel2.getEnterFrom();
        } else {
            enterFrom = null;
        }
        showSearchMobEvent.LJJIJIIJI(enterFrom);
        PhotoSearchModel photoSearchModel2 = this.g;
        if (photoSearchModel2 != null && (photoEnterModel = photoSearchModel2.d) != null) {
            enterFromSecond = photoEnterModel.getEnterFromSecond();
        }
        showSearchMobEvent.LJJJLL(enterFromSecond);
        showSearchMobEvent.post();
    }

    public void aW(String str) throws JSONException {
        PhotoSearchModel photoSearchModel = this.g;
        if (photoSearchModel != null) {
            photoSearchModel.cj(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C1171070gTG.LIZ(this);
    }

    public final void TV(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        C0ZF3 c0zf3 = this.k;
        if (c0zf3 != null) {
            c0zf3.showLoadMoreError(e);
        }
    }

    @Override // X.C0Z51
    public final void showLoadMoreError(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        TV(e);
    }

    @Override // com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchBaseFragment
    public final void vV(boolean z) {
        MarketingRitService marketingRitServiceLIZIZ = C1171070gTG.LIZIZ(this);
        if (marketingRitServiceLIZIZ != null) {
            marketingRitServiceLIZIZ.LIZLLL(z);
        }
    }

    public final String BV(CommodityResultParam commodityResultParam) {
        if (commodityResultParam != null) {
            if (commodityResultParam.isSearchFromSort()) {
                return "by_sort";
            }
            return "tab_search";
        }
        return "switch_entity";
    }

    @Override // X.C0Z53
    public final void K5(FeelGoodEntranceParams params) {
        FrameLayout frameLayout;
        C1196550h8M c1196550h8MLJIJJ;
        Intrinsics.checkNotNullParameter(params, "params");
        if (getActivity() != null && (frameLayout = this.b1) != null) {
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

    public final void WV(View view) {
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
                C06UG c06ug = this.Z;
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
        eW("click_button_return");
    }

    public final View _$_findCachedViewById(int i) {
        if (this.d == null) {
            this.d = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.d).get(Integer.valueOf(R.id.taj));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.taj)) != null) {
                this.d.put(Integer.valueOf(R.id.taj), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void nW(FeedModel data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (((Number) PhotoSearchUpdateListExperiment.LIZ.getValue()).intValue() == 1) {
            LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this);
            if (lifecycleScope == null) {
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(lifecycleScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new PhotoSearchResultFragment$updateList$1(this, data, null), 2, null);
            return;
        }
        XV();
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (z != this.I) {
            this.I = z;
            mW();
        }
        if (z && this.z != null) {
            SelectStatusViewModel selectStatusViewModel = this.A;
            if (selectStatusViewModel != null) {
                SearchKeywordViewModel searchKeywordViewModel = this.z;
                Intrinsics.checkNotNull(searchKeywordViewModel);
                selectStatusViewModel.al1(searchKeywordViewModel, this.C2);
            }
            SelectStatusViewModel selectStatusViewModel2 = this.A;
            if (selectStatusViewModel2 != null) {
                selectStatusViewModel2.g = new WeakReference<>(this.y2);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchBaseFragment
    public final void uV(int i) {
        C1183050gma c1183050gma;
        C1182980gmT c1182980gmT = C1182980gmT.LIZ;
        PhotoSearchModel photoSearchModel = this.g;
        C1183050gma c1183050gma2 = null;
        if (photoSearchModel != null) {
            c1183050gma = photoSearchModel.e;
        } else {
            c1183050gma = null;
        }
        c1182980gmT.getClass();
        C1182980gmT.LJIIJJI(i, c1183050gma, null, 0L);
        PhotoSearchModel photoSearchModel2 = this.g;
        if (photoSearchModel2 != null) {
            c1183050gma2 = photoSearchModel2.e;
        }
        C1182980gmT.LJIIIZ(c1183050gma2).LJJIFFI(Utils.LIZJ(this.h));
    }

    public void MV(View view) {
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
            NV();
            if (!this.S) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xdy);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                ViewExtensionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            }
            if (PhotoSearchUIRefactorAB.LIZ()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xdy).setBackgroundResource(R.drawable.__res_0x7f084b9e);
            }
        }
        PhotoSearchAppbarLayout photoSearchAppbarLayout = this.p;
        if (photoSearchAppbarLayout != null) {
            photoSearchAppbarLayout.setBackgroundColor(0);
        }
        ViewGroup viewGroup = this.j;
        if (viewGroup != null) {
            viewGroup.setBackgroundResource(R.drawable.__res_0x7f085685);
        }
    }

    @Override // X.C0Z51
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
        C0ZF3 c0zf3 = this.k;
        if (c0zf3 != null) {
            c0zf3.clearData();
        }
        oW();
        Context context = GlobalContext.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (NetworkUtils.isNetworkAvailable(context)) {
            DefaultStatusView defaultStatusView = this.l;
            if (defaultStatusView != null) {
                defaultStatusView.setVisibility(0);
                defaultStatusView.setStatus(2);
            }
        } else {
            DefaultStatusView defaultStatusView2 = this.l;
            if (defaultStatusView2 != null) {
                defaultStatusView2.setVisibility(0);
                defaultStatusView2.setStatus(3);
            }
        }
        cW();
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
            C1188100guj c1188100guj = this.B;
            if (c1188100guj != null && (c1188080guh2 = c1188100guj.LIZ) != null && (linearLayout2 = c1188080guh2.LJI) != null) {
                ViewExtensionsKt.LJIIIIZZ(linearLayout2);
            }
            View view = this.C;
            if (view != null) {
                ViewExtensionsKt.LJIIIIZZ(view);
            }
        } else {
            C1188100guj c1188100guj2 = this.B;
            if (c1188100guj2 != null && (c1188080guh = c1188100guj2.LIZ) != null && (linearLayout = c1188080guh.LJI) != null) {
                ViewExtensionsKt.makeGone(linearLayout);
            }
            View view2 = this.C;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.res.con4.pho9", "sefelicon4bg", "java/lang/Exception", ProfileManager.VERSION);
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
                        viewGroup2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.white));
                        return;
                    }
                    return;
                }
                ViewGroup viewGroup3 = this.j;
                if (viewGroup3 == null) {
                    return;
                }
                viewGroup3.setBackgroundResource(R.drawable.__res_0x7f085687);
                return;
            }
            ViewGroup viewGroup4 = this.j;
            if (viewGroup4 == null) {
                return;
            }
            viewGroup4.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.white));
            return;
        }
        ViewGroup viewGroup5 = this.j;
        if (viewGroup5 == null) {
            return;
        }
        viewGroup5.setBackgroundResource(R.drawable.__res_0x7f085685);
    }

    public final void SV(int i) {
        PhotoSearchModel photoSearchModel;
        int size;
        CopyOnWriteArrayList<FeedStructModel> children;
        C0ZF3 c0zf3;
        TreeEditApi treeEditApiLLZZ;
        Queue<FeedStructModel> queue;
        Queue<FeedStructModel> queue2;
        FeedStructModel feedStructModel;
        Integer numValueOf;
        FeedModel feedModel;
        FlatFeedModelToListHelper flatFeedModelToListHelperLJIIIIZZ;
        FeedStructModel feedStructModel2 = this.V;
        if (feedStructModel2 != null && (c0zf3 = this.k) != null && (treeEditApiLLZZ = c0zf3.LLZZ()) != null) {
            C0ZF3 c0zf32 = this.k;
            if (c0zf32 != null && (feedModel = c0zf32.s) != null && (flatFeedModelToListHelperLJIIIIZZ = FlatFeedModelToListHelperKt.LJIIIIZZ(feedModel)) != null) {
                flatFeedModelToListHelperLJIIIIZZ.f14126m = true;
            }
            FlatFeedModelToListHelper$makeNodeEditTransaction$1 flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ = ((FlatFeedModelToListHelper) treeEditApiLLZZ).LIZ(feedStructModel2);
            flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ.LIZIZ = false;
            int i2 = 0;
            while (true) {
                PhotoSearchModel photoSearchModel2 = this.g;
                if (photoSearchModel2 == null || (queue = photoSearchModel2.u) == null || !(!queue.isEmpty()) || i2 >= i) {
                    break;
                }
                PhotoSearchModel photoSearchModel3 = this.g;
                if (photoSearchModel3 != null && (queue2 = photoSearchModel3.u) != null && (feedStructModel = (FeedStructModel) ((LinkedList) queue2).poll()) != null) {
                    feedStructModel.setParent(feedStructModel2);
                    CopyOnWriteArrayList<FeedStructModel> children2 = feedStructModel2.getChildren();
                    if (children2 != null) {
                        numValueOf = Integer.valueOf(children2.size());
                    } else {
                        numValueOf = null;
                    }
                    feedStructModel.setIndexInFlatList(numValueOf);
                    flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ.LJ(feedStructModel);
                }
                i2++;
            }
            flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ.commit();
        }
        PhotoSearchModel photoSearchModel4 = this.g;
        if (photoSearchModel4 != null) {
            FeedStructModel feedStructModel3 = this.V;
            if (feedStructModel3 != null && (children = feedStructModel3.getChildren()) != null) {
                size = children.size();
            } else {
                size = 0;
            }
            photoSearchModel4.f12166t = size;
        }
        PhotoSearchModel photoSearchModel5 = this.g;
        if (photoSearchModel5 != null && photoSearchModel5.hl1() && (photoSearchModel = this.g) != null) {
            photoSearchModel.il1();
        }
    }

    public final void eW(String returnType) {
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
        PhotoSearchModel photoSearchModel = this.g;
        if (photoSearchModel != null) {
            str = photoSearchModel.j;
        }
        picSearchCloseEvent.LJ("raw_pic", str, c8398039t);
        CropImagesCard cropImagesCard = this.f12172t;
        if (cropImagesCard != null) {
            itemCount = cropImagesCard.getItemCount();
        } else {
            itemCount = 0;
        }
        picSearchCloseEvent.LJ("words_num", String.valueOf(itemCount), c8398039t);
        picSearchCloseEvent.post();
    }

    public final void jW(boolean z) {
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
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.taj);
        if (view_$_findCachedViewById != null) {
            layoutParams = view_$_findCachedViewById.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof AppBarLayout.LayoutParams) {
            layoutParams2 = (AppBarLayout.LayoutParams) layoutParams;
        }
        if (z) {
            if (C1198550hBa.LIZ(EV(), getSearchEntrance())) {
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
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.taj);
        if (view_$_findCachedViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view_$_findCachedViewById2, layoutParams2);
        }
    }

    public final void zV(C1197860hAT c1197860hAT) {
        String enterFrom;
        MarketingRitServiceImpl marketingRitServiceImplLJ;
        PhotoEnterModel photoEnterModel;
        if (c1197860hAT == null) {
            return;
        }
        if ((C1146530fpg.LIZIZ(c1197860hAT.LIZ()) && C1146530fpg.LIZIZ(c1197860hAT.LIZIZ())) || C1146530fpg.LIZIZ(c1197860hAT.LIZLLL()) || c1197860hAT.equals(this.H0)) {
            return;
        }
        this.H0 = c1197860hAT;
        JSONObject jSONObject = new JSONObject();
        PhotoSearchModel photoSearchModel = this.g;
        FrameLayout frameLayout = null;
        if (photoSearchModel != null && (photoEnterModel = photoSearchModel.d) != null) {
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
                frameLayout = (FrameLayout) activity.findViewById(android.R.id.content);
            }
            marketingRitServiceImplLJ.LJIIZILJ(frameLayout);
            String strLIZ = c1197860hAT.LIZ();
            if (strLIZ != null) {
                marketingRitServiceImplLJ.LJII = strLIZ;
            }
            marketingRitServiceImplLJ.LJIIIIZZ = c1197860hAT.LIZIZ();
            String strLIZLLL = c1197860hAT.LIZLLL();
            if (strLIZLLL != null) {
                marketingRitServiceImplLJ.LJI = strLIZLLL;
            }
            marketingRitServiceImplLJ.LJIIJ(c1197860hAT.LIZJ());
            marketingRitServiceImplLJ.LIZ = "float_pendant";
            marketingRitServiceImplLJ.LJIILJJIL(jSONObject, "search_params");
            marketingRitServiceImplLJ.LJFF();
        }
    }

    public final void FV(boolean z) {
        TreeEditApi treeEditApiLLZZ;
        String searchEnterFrom;
        String searchEntrance;
        String channel;
        String sectionName;
        String str;
        String str2;
        SearchPhotoRequest searchPhotoRequest;
        LogPbBean logPb;
        String str3;
        String str4;
        FlatFeedModelToListHelper$makeNodeEditTransaction$1 flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ;
        PhotoEnterModel photoEnterModel;
        String enterMethod;
        ItemMobParam itemMobParam;
        ItemMobParam itemMobParam2;
        C1197550h9y c1197550h9y;
        String str5;
        C1197730hAG c1197730hAG;
        List<ResultSectionConfig> list;
        ResultSectionConfig resultSectionConfig;
        List<ResultSectionConfig> list2;
        ResultSectionConfig resultSectionConfig2;
        PhotoEnterModel photoEnterModel2;
        PhotoEnterModel photoEnterModel3;
        if (this.V != null) {
            C0ZF3 c0zf3 = this.k;
            FeedStructModel feedStructModelM1036getParent = null;
            if (c0zf3 != null) {
                treeEditApiLLZZ = c0zf3.LLZZ();
            } else {
                treeEditApiLLZZ = null;
            }
            FeedStructModel feedStructModel = this.W;
            if (feedStructModel != null && treeEditApiLLZZ != null) {
                Intrinsics.checkNotNull(feedStructModel);
                ((FlatFeedModelToListHelper) treeEditApiLLZZ).LJIILL(feedStructModel);
            }
            BusinessDataItem businessDataItem = new BusinessDataItem();
            businessDataItem.setDataId("load_more_button");
            businessDataItem.setType(130);
            SearchAggregateCommodity searchAggregateCommodity = new SearchAggregateCommodity();
            Commodity commodity = new Commodity();
            C1189180gwT c1189180gwT = this.h;
            String str6 = "";
            if (c1189180gwT == null || (photoEnterModel3 = c1189180gwT.a) == null || (searchEnterFrom = photoEnterModel3.getSearchEnterFrom()) == null) {
                searchEnterFrom = "";
            }
            C1189180gwT c1189180gwT2 = this.h;
            if (c1189180gwT2 == null || (photoEnterModel2 = c1189180gwT2.a) == null || (searchEntrance = photoEnterModel2.getSearchEntrance()) == null) {
                searchEntrance = "";
            }
            PhotoSearchModel photoSearchModel = this.g;
            if (photoSearchModel == null || (list2 = photoSearchModel.r) == null || (resultSectionConfig2 = (ResultSectionConfig) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) == null || (channel = resultSectionConfig2.getChannel()) == null) {
                channel = "";
            }
            PhotoSearchModel photoSearchModel2 = this.g;
            if (photoSearchModel2 == null || (list = photoSearchModel2.r) == null || (resultSectionConfig = (ResultSectionConfig) CollectionsKt___CollectionsKt.firstOrNull((List) list)) == null || (sectionName = resultSectionConfig.getSectionName()) == null) {
                sectionName = "";
            }
            commodity.setExtraInfoMap(MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", searchEnterFrom), TuplesKt.to("show_load_more_btn", Boolean.valueOf(z)), TuplesKt.to("search_entrance", searchEntrance), TuplesKt.to("search_channel", channel), TuplesKt.to("section_title", sectionName)));
            searchAggregateCommodity.setCommodity(commodity);
            PhotoSearchModel photoSearchModel3 = this.g;
            if (photoSearchModel3 != null) {
                str = photoSearchModel3.j;
            } else {
                str = null;
            }
            searchAggregateCommodity.setRawPic(str);
            if (this instanceof C1197450h9o) {
                PhotoSearchModel photoSearchModel4 = this.g;
                if (photoSearchModel4 != null && (c1197730hAG = photoSearchModel4.i) != null) {
                    str5 = c1197730hAG.LJ;
                } else {
                    str5 = null;
                }
                searchAggregateCommodity.setSearchCoord(str5);
            } else {
                PhotoSearchModel photoSearchModel5 = this.g;
                if (photoSearchModel5 != null && (searchPhotoRequest = photoSearchModel5.h) != null) {
                    str2 = searchPhotoRequest.LIZLLL;
                } else {
                    str2 = null;
                }
                searchAggregateCommodity.setSearchCoord(str2);
            }
            PhotoSearchModel photoSearchModel6 = this.g;
            if (photoSearchModel6 != null && (c1197550h9y = photoSearchModel6.g) != null) {
                logPb = c1197550h9y.getLogPb();
            } else {
                logPb = null;
            }
            searchAggregateCommodity.setLogPbBean(logPb);
            PhotoSearchModel photoSearchModel7 = this.g;
            if (photoSearchModel7 != null && (itemMobParam2 = photoSearchModel7.M) != null) {
                str3 = itemMobParam2.LJFF;
            } else {
                str3 = null;
            }
            searchAggregateCommodity.setSearchKeyword(str3);
            PhotoSearchModel photoSearchModel8 = this.g;
            if (photoSearchModel8 != null && (itemMobParam = photoSearchModel8.M) != null) {
                str4 = itemMobParam.LJIIL;
            } else {
                str4 = null;
            }
            searchAggregateCommodity.setCurrentSearchId(str4);
            C1189180gwT c1189180gwT3 = this.h;
            if (c1189180gwT3 != null && (photoEnterModel = c1189180gwT3.a) != null && (enterMethod = photoEnterModel.getEnterMethod()) != null) {
                str6 = enterMethod;
            }
            searchAggregateCommodity.setEnterMethod(str6);
            businessDataItem.setData(searchAggregateCommodity);
            RenderInfoItem renderInfoItem = new RenderInfoItem();
            renderInfoItem.LJFF("load_more_button");
            renderInfoItem.LJI("0");
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("type", "4567");
            renderInfoItem.LJ(jsonObject);
            FeedStructModel feedStructModel2 = new FeedStructModel();
            feedStructModel2.setLayoutType(1);
            feedStructModel2.setRenderId("4567");
            feedStructModel2.setRenderInfoItem(renderInfoItem);
            feedStructModel2.setDataId(businessDataItem.getDataId());
            feedStructModel2.setBusinessDataItem(businessDataItem);
            FeedStructModel feedStructModel3 = this.V;
            if (feedStructModel3 != null) {
                feedStructModelM1036getParent = feedStructModel3.m1036getParent();
            }
            feedStructModel2.setParent(feedStructModelM1036getParent);
            this.W = feedStructModel2;
            FeedStructModel feedStructModel4 = this.V;
            if (feedStructModel4 != null && treeEditApiLLZZ != null && (flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ = ((FlatFeedModelToListHelper) treeEditApiLLZZ).LIZ(feedStructModel4)) != null) {
                FeedStructModel feedStructModel5 = this.W;
                Intrinsics.checkNotNull(feedStructModel5);
                flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ.LIZIZ(feedStructModel5);
            }
        }
    }

    public void fW(CommodityResultParam commodityResultParam) {
        String str;
        CropImagesCard.CropImageView selectedEntityModel;
        PhotoEnterModel photoEnterModel;
        PhotoEnterModel photoEnterModel2;
        PhotoSearchModel photoSearchModel;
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
        CropImagesCard.CropImageView selectedEntityModel2;
        PhotoEnterModel photoEnterModel4;
        String searchImageUrl2;
        PhotoEnterModel photoEnterModel5;
        PhotoEnterModel photoEnterModel6;
        SearchPhotoRequest searchPhotoRequest5 = this.c;
        if (searchPhotoRequest5 != null) {
            PhotoSearchModel photoSearchModel2 = this.g;
            if (photoSearchModel2 != null) {
                photoSearchModel2.ol1(searchPhotoRequest5, commodityResultParam);
                return;
            }
            return;
        }
        PhotoSearchModel photoSearchModel3 = this.g;
        String enterFromSecond = null;
        localFilePath = null;
        String localFilePath = null;
        PhotoEnterModel photoEnterModel7 = null;
        enterFromSecond = null;
        if (photoSearchModel3 != null) {
            str = photoSearchModel3.j;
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
                PhotoSearchModel photoSearchModel4 = this.g;
                if (photoSearchModel4 != null) {
                    Observable observableFl1 = photoSearchModel4.fl1(getContext(), Uri.parse(strLIZ));
                    if (observableFl1 != null) {
                        observableFl1.subscribe(new AConsumerS113S0100000_26(new ALambdaS499S0200000_26(this, commodityResultParam, 93), 42), new AConsumerS113S0100000_26(new ALambdaS910S0100000_26(this, 577), 42));
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        CropImagesCard cropImagesCard = this.f12172t;
        if (cropImagesCard != null) {
            selectedEntityModel = cropImagesCard.getSelectedEntityModel();
        } else {
            selectedEntityModel = null;
        }
        if (selectedEntityModel != null) {
            CropImagesCard cropImagesCard2 = this.f12172t;
            if (cropImagesCard2 == null || (selectedEntityModel2 = cropImagesCard2.getSelectedEntityModel()) == null) {
                return;
            }
            selectedEntityModel2.LJFF = false;
            C1189180gwT c1189180gwT4 = this.h;
            if (c1189180gwT4 != null) {
                photoEnterModel7 = c1189180gwT4.a;
            }
            if (Utils.LJI(photoEnterModel7)) {
                CropImagesCard cropImagesCard3 = this.f12172t;
                if (cropImagesCard3 == null) {
                    return;
                }
                cropImagesCard3.LIZJ(selectedEntityModel2.LJIIL, Integer.valueOf(selectedEntityModel2.LJI), BV(commodityResultParam), commodityResultParam);
                return;
            }
            CropImagesCard cropImagesCard4 = this.f12172t;
            if (cropImagesCard4 == null) {
                return;
            }
            cropImagesCard4.LIZIZ(selectedEntityModel2.LJIIIIZZ, Integer.valueOf(selectedEntityModel2.LJI), BV(commodityResultParam), commodityResultParam);
            return;
        }
        C1189180gwT c1189180gwT5 = this.h;
        if (c1189180gwT5 == null || (photoEnterModel = c1189180gwT5.a) == null || photoEnterModel.getSearchImageUrl() == null) {
            return;
        }
        PhotoSearchModel photoSearchModel5 = this.g;
        if (photoSearchModel5 != null) {
            photoEnterModel2 = photoSearchModel5.d;
        } else {
            photoEnterModel2 = null;
        }
        if (!Utils.LJIIIIZZ(photoEnterModel2) || (photoSearchModel = this.g) == null) {
            return;
        }
        SearchPhotoRequest searchPhotoRequest6 = new SearchPhotoRequest();
        C1189180gwT c1189180gwT6 = this.h;
        if (c1189180gwT6 != null && (photoEnterModel3 = c1189180gwT6.a) != null && (searchImageUrl = photoEnterModel3.getSearchImageUrl()) != null) {
            strLIZ = searchImageUrl;
        }
        searchPhotoRequest6.LIZJ = strLIZ;
        PhotoSearchModel photoSearchModel6 = this.g;
        if (photoSearchModel6 != null && (searchPhotoRequest4 = photoSearchModel6.h) != null) {
            str2 = searchPhotoRequest4.LIZIZ;
        } else {
            str2 = null;
        }
        searchPhotoRequest6.LIZIZ = str2;
        if (photoSearchModel6 != null && (searchPhotoRequest3 = photoSearchModel6.h) != null) {
            str3 = searchPhotoRequest3.LIZLLL;
        } else {
            str3 = null;
        }
        searchPhotoRequest6.LIZLLL = str3;
        searchPhotoRequest6.LJ = 0;
        PhotoSearchModel photoSearchModel7 = this.g;
        if (photoSearchModel7 != null && (searchPhotoRequest2 = photoSearchModel7.h) != null) {
            str4 = searchPhotoRequest2.LJI;
        } else {
            str4 = null;
        }
        searchPhotoRequest6.LJI = str4;
        if (photoSearchModel7 != null && (searchPhotoRequest = photoSearchModel7.h) != null) {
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
        photoSearchModel.ol1(searchPhotoRequest6, commodityResultParam);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0136  */
    @org.greenrobot.eventbus.Subscribe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onEvent(X.C21629419e5 r10) {
        /*
            Method dump skipped, instructions count: 313
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchResultFragment.onEvent(X.19e5):void");
    }

    @Override // X.C0Z51
    public final void ED(boolean z, FeedModel data) {
        Intrinsics.checkNotNullParameter(data, "data");
        C0ZF3 c0zf3 = this.k;
        if (c0zf3 != null) {
            c0zf3.K(data);
        }
        GV();
        if (!z) {
            C0ZF3 c0zf32 = this.k;
            if (c0zf32 != null) {
                c0zf32.LJJJJL();
            }
        } else {
            C0ZF3 c0zf33 = this.k;
            if (c0zf33 != null) {
                c0zf33.LJJJJLI();
            }
        }
        nW(data);
    }

    public final void YV(final PhotoSearchBusinessConfig photoSearchBusinessConfig, C0Z53 c0z53) {
        final FeelGoodInfo feelgoodInfo;
        C1196550h8M c1196550h8MLJIJJ;
        if (photoSearchBusinessConfig != null) {
            feelgoodInfo = photoSearchBusinessConfig.getFeelgoodInfo();
        } else {
            feelgoodInfo = null;
        }
        if (c0z53 == null || feelgoodInfo == null || !feelgoodInfo.getShowEntrance()) {
            return;
        }
        ISearchBusinessService.LIZ.getClass();
        ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
        if (iSearchBusinessServiceLIZIZ != null && (c1196550h8MLJIJJ = iSearchBusinessServiceLIZIZ.LJIJJ()) != null) {
            final PhotoSearchResultFragment photoSearchResultFragment = (PhotoSearchResultFragment) c0z53;
            c1196550h8MLJIJJ.LIZJ(0, photoSearchResultFragment, new InterfaceC970420bFd() { // from class: X.0h7R
                @Override // X.InterfaceC970420bFd
                public final void LIZ(boolean z, String str, int i, C970430bFe c970430bFe) {
                    String enterFrom;
                    String enterFromSecond;
                    String searchEntrance;
                    PhotoEnterModel photoEnterModel;
                    String searchEntrance2;
                    PhotoEnterModel photoEnterModel2;
                    SearchEnterParam searchEnterParamLJJJZ;
                    PhotoEnterModel photoEnterModel3;
                    C1189180gwT c1189180gwT = this.LIZ.h;
                    String str2 = "";
                    if (c1189180gwT == null || (photoEnterModel3 = c1189180gwT.a) == null || (enterFrom = photoEnterModel3.getEnterFrom()) == null) {
                        enterFrom = "";
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    PhotoSearchResultFragment photoSearchResultFragment2 = this.LIZ;
                    PhotoSearchBusinessConfig photoSearchBusinessConfig2 = photoSearchBusinessConfig;
                    FeelGoodInfo feelGoodInfo = feelgoodInfo;
                    linkedHashMap.put("enter_from", enterFrom);
                    ISearchBusinessService.LIZ.getClass();
                    ISearchBusinessService iSearchBusinessServiceLIZIZ2 = C877210YMq.LIZIZ();
                    if (iSearchBusinessServiceLIZIZ2 == null || (searchEnterParamLJJJZ = iSearchBusinessServiceLIZIZ2.LJJJZ(photoSearchResultFragment2.getActivity())) == null || (enterFromSecond = searchEnterParamLJJJZ.getEnterFromSecond()) == null) {
                        enterFromSecond = "";
                    }
                    linkedHashMap.put("enter_from_second", enterFromSecond);
                    String imageQueryUri = photoSearchBusinessConfig2.getImageQueryUri();
                    if (imageQueryUri == null) {
                        imageQueryUri = "";
                    }
                    linkedHashMap.put("query_tos", imageQueryUri);
                    linkedHashMap.put("device_id", TeaAgent.getServerDeviceId());
                    linkedHashMap.put("show_tips_type", String.valueOf(feelGoodInfo.getShowTipsType()));
                    linkedHashMap.put("search_channel", photoSearchResultFragment2.getChannel());
                    C1189180gwT c1189180gwT2 = photoSearchResultFragment2.h;
                    if (c1189180gwT2 == null || (photoEnterModel2 = c1189180gwT2.a) == null || (searchEntrance = photoEnterModel2.getSearchEntrance()) == null) {
                        searchEntrance = "";
                    }
                    linkedHashMap.put("search_entrance", searchEntrance);
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    C1189180gwT c1189180gwT3 = this.LIZ.h;
                    if (c1189180gwT3 != null && (photoEnterModel = c1189180gwT3.a) != null && (searchEntrance2 = photoEnterModel.getSearchEntrance()) != null) {
                        str2 = searchEntrance2;
                    }
                    linkedHashMap2.put("search_entrance", str2);
                    if (z && str != null) {
                        C0Z53 c0z532 = photoSearchResultFragment;
                        c0z532.K5(new FeelGoodEntranceParams(0, str, c0z532.cx(), i, feelgoodInfo.getTitle(), feelgoodInfo.getSubtitle(), feelgoodInfo.getParams(), feelgoodInfo.getShowTipsType(), feelgoodInfo.getShowTipsStartDelay(), feelgoodInfo.getShowTipsDuration(), feelgoodInfo.getIcon(), linkedHashMap, linkedHashMap2, enterFrom, 16, null, null, null, 491520));
                    }
                }
            }, new C1196380h85(getChannel(), 2), "search_photo", null, null);
        }
    }

    public final void lW(int i, int i2) {
        ValueAnimator duration = ValueAnimator.ofInt(i, i2).setDuration(300L);
        duration.setInterpolator(new C1140180ffR());
        duration.addUpdateListener(new AUListenerS192S0100000_4(this, 158));
        duration.start();
    }

    public final void PV(List<ResultSectionConfig> list, CommodityResultParam commodityResultParam) {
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
            NV();
            C0B60 c0b603 = this.p2;
            if (c0b603 == null) {
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                this.p2 = new C0B60(contextRequireContext);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c0b603);
            }
            String enterFrom = null;
            if (this.g2 == null) {
                Context contextRequireContext2 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                C1189180gwT c1189180gwT = this.h;
                if (c1189180gwT != null && (photoEnterModel = c1189180gwT.a) != null) {
                    enterFrom = photoEnterModel.getEnterFrom();
                }
                C1185630gqk c1185630gqk2 = new C1185630gqk(contextRequireContext2, enterFrom);
                this.g2 = c1185630gqk2;
                c1185630gqk2.setTag("tab");
                C1185630gqk c1185630gqk3 = this.g2;
                if (c1185630gqk3 != null) {
                    c1185630gqk3.setOnTabClickListener(new InterfaceC1185680gqp() { // from class: X.0h3C
                        @Override // X.InterfaceC1185680gqp
                        public final void LIZ(DmtTabLayout.Tab tab) {
                            C0Z73 c0z73LJJII;
                            Collection collection;
                            C0ZF3 c0zf3;
                            FeedStructModel feedStructModelLLZLL;
                            PhotoSearchResultFragment photoSearchResultFragment = this.LIZ;
                            photoSearchResultFragment.getClass();
                            Object obj = null;
                            if (tab != null) {
                                obj = tab.LIZ;
                            }
                            if (Intrinsics.areEqual(obj, GeckoXAdapter.INVALID_BUCKET_ID)) {
                                C1193370h3E c1193370h3E = photoSearchResultFragment.P0;
                                if (c1193370h3E != null) {
                                    c1193370h3E.LIZ();
                                }
                                photoSearchResultFragment.xV();
                                return;
                            }
                            C0ZF3 c0zf32 = photoSearchResultFragment.k;
                            if (c0zf32 == null || (c0z73LJJII = c0zf32.LJJII()) == null || (collection = c0z73LJJII.mItems) == null) {
                                return;
                            }
                            int i2 = 0;
                            for (Object obj2 : collection) {
                                int i3 = i2 + 1;
                                if (i2 < 0) {
                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                }
                                if (Intrinsics.areEqual(((FeedStructModel) obj2).getDataId(), obj) && (c0zf3 = photoSearchResultFragment.k) != null && (feedStructModelLLZLL = c0zf3.LLZLL(i3)) != null) {
                                    C1193370h3E c1193370h3E2 = photoSearchResultFragment.P0;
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
                                    C1188100guj c1188100guj = photoSearchResultFragment.B;
                                    if (c1188100guj != null) {
                                        c1188100guj.LIZIZ();
                                    }
                                    PhotoSearchAppbarLayout photoSearchAppbarLayout = photoSearchResultFragment.p;
                                    if (photoSearchAppbarLayout != null) {
                                        photoSearchAppbarLayout.setExpanded(false, false);
                                    }
                                    C0ZF3 c0zf33 = photoSearchResultFragment.k;
                                    if (c0zf33 != null) {
                                        c0zf33.h(feedStructModelLLZLL);
                                    }
                                }
                                i2 = i3;
                            }
                        }
                    });
                }
            }
            C1185630gqk c1185630gqk4 = this.g2;
            if ((c1185630gqk4 == null || c1185630gqk4.getParent() == null) && (c1185630gqk = this.g2) != null && (c0b60 = this.p2) != null) {
                c0b60.addView(c1185630gqk);
            }
            C1185630gqk c1185630gqk5 = this.g2;
            if (c1185630gqk5 != null) {
                c1185630gqk5.setData(list);
            }
            C0B60 c0b604 = this.p2;
            if ((c0b604 == null || c0b604.getParent() == null) && (c0b602 = this.p2) != null && (c1199340hCr = this.q) != null) {
                C0B60 c0b605 = this.v1;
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

    /* JADX WARN: Removed duplicated region for block: B:137:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0136  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void IV(com.ss.android.ugc.aweme.search.vision.model.data.CardItemList r23, com.ss.android.ugc.aweme.search.model.commodity.CommodityResultParam r24) {
        /*
            Method dump skipped, instructions count: 900
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchResultFragment.IV(com.ss.android.ugc.aweme.search.vision.model.data.CardItemList, com.ss.android.ugc.aweme.search.model.commodity.CommodityResultParam):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002e  */
    /* JADX WARN: Type inference failed for: r7v2, types: [com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider] */
    /* JADX WARN: Type inference failed for: r9v0, types: [androidx.fragment.app.Fragment, com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchResultFragment] */
    @Override // X.C0Z51
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void NV0(boolean r10, com.ss.ugc.android.cachalot.core.model.FeedModel r11) {
        /*
            Method dump skipped, instructions count: 817
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchResultFragment.NV0(boolean, com.ss.ugc.android.cachalot.core.model.FeedModel):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void gW(boolean r39, com.ss.android.ugc.aweme.search.model.commodity.CommodityResultParam r40) {
        /*
            Method dump skipped, instructions count: 1233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchResultFragment.gW(boolean, com.ss.android.ugc.aweme.search.model.commodity.CommodityResultParam):void");
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.D = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().getImmediate().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2fff, viewGroup, false);
    }
}
