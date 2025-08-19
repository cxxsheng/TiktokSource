package com.ss.android.ugc.aweme.search.common;

import X.C014F;
import X.C06UG;
import X.C08PC;
import X.C0OBK;
import X.C0OLW;
import X.C0OLX;
import X.C0YJD;
import X.C0YNH;
import X.C0YVE;
import X.C0Z5C;
import X.C0Z8G;
import X.C0Z8L;
import X.C0ZBA;
import X.C1044620dBJ;
import X.C1164520gIh;
import X.C1166260gLV;
import X.C1166290gLY;
import X.C1166310gLa;
import X.C1166810gMO;
import X.C1166950gMc;
import X.C1168230gOg;
import X.C1168430gP0;
import X.C1168450gP2;
import X.C1168470gP4;
import X.C1168720gPT;
import X.C1170240gRv;
import X.C1170250gRw;
import X.C1170630gSY;
import X.C1170640gSZ;
import X.C1170930gT2;
import X.C1171080gTH;
import X.C1171090gTI;
import X.C1171260gTZ;
import X.C1172860gW9;
import X.C1173530gXE;
import X.C1173730gXY;
import X.C1174160gYF;
import X.C1174170gYG;
import X.C1174180gYH;
import X.C1174220gYL;
import X.C1174230gYM;
import X.C1174240gYN;
import X.C1174260gYP;
import X.C1174280gYR;
import X.C1174300gYT;
import X.C1174310gYU;
import X.C1174360gYZ;
import X.C1174380gYb;
import X.C1174410gYe;
import X.C1174430gYg;
import X.C1174450gYi;
import X.C1174460gYj;
import X.C1174520gYp;
import X.C1174530gYq;
import X.C1174620gYz;
import X.C1174670gZ4;
import X.C1174680gZ5;
import X.C1174770gZE;
import X.C1174890gZQ;
import X.C1175010gZc;
import X.C1175030gZe;
import X.C1175040gZf;
import X.C1178640gfT;
import X.C1179110ggE;
import X.C1179250ggS;
import X.C1181930gkm;
import X.C1181970gkq;
import X.C1182480glf;
import X.C1182520glj;
import X.C1182570glo;
import X.C1193210h2y;
import X.C1195900h7J;
import X.C1209850hTo;
import X.C1211300hW9;
import X.C1214260hav;
import X.C1220130hkO;
import X.C1322104zg;
import X.C1440650nU4;
import X.C1BTA;
import X.C1IUN;
import X.C2038507rw;
import X.C2045007sz;
import X.C447601hv;
import X.C671202ct;
import X.C876030YIc;
import X.C877770YOu;
import X.C894550YwM;
import X.C895320Yxb;
import X.C964810b6a;
import X.InterfaceC1095650eVc;
import X.InterfaceC1164140gI5;
import X.InterfaceC1164530gIi;
import X.InterfaceC1174320gYV;
import X.InterfaceC1174400gYd;
import X.InterfaceC1174560gYt;
import X.InterfaceC1180430giM;
import X.RunnableC1173870gXm;
import X.ViewTreeObserverOnGlobalLayoutListenerC1186150gra;
import Y.ACallableS413S0100000_26;
import Y.AObjectS164S0100000_26;
import android.content.Context;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.result.ActivityResultCaller;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.indicator.IndicatorExternalsKt;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.ai.fragment.ECAiSearchResultFragment;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.absettings.ECSearchEnableFixDefaultLandingTabSettings;
import com.ss.android.ugc.aweme.discover.commodity.absettings.ECSearchTabFilterExperimrnt;
import com.ss.android.ugc.aweme.discover.commodity.absettings.EcSearchResultCostOptV2;
import com.ss.android.ugc.aweme.discover.commodity.absettings.SearchHintIconControlSettings;
import com.ss.android.ugc.aweme.discover.commodity.api.AddressComponent;
import com.ss.android.ugc.aweme.discover.commodity.api.EcomSearchPathHintCard;
import com.ss.android.ugc.aweme.discover.commodity.api.PromptData;
import com.ss.android.ugc.aweme.discover.commodity.api.SuspensionItemsSection;
import com.ss.android.ugc.aweme.discover.commodity.helper.CapsuleTextAmbientHelper;
import com.ss.android.ugc.aweme.discover.commodity.helper.CommodityHasMoreTabHelper;
import com.ss.android.ugc.aweme.discover.commodity.hint.SearchHintIconStrategy;
import com.ss.android.ugc.aweme.discover.commodity.optimize.ECSearchTaskOptStrategy;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchHeaderBackgroundConfig;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.legou.biz.api.goldbooster.ILegouGoldBoosterBizService;
import com.ss.android.ugc.aweme.legou.biz.api.search.ILegouSearchBizService;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService;
import com.ss.android.ugc.aweme.search.common.ECSearchFragment;
import com.ss.android.ugc.aweme.search.common.ECSearchViewModel;
import com.ss.android.ugc.aweme.search.common.aisearch.AISearchKeva;
import com.ss.android.ugc.aweme.search.common.aisearch.ECAISearchEditViewPresenter;
import com.ss.android.ugc.aweme.search.common.ambient.helper.ECBgScrollHelper;
import com.ss.android.ugc.aweme.search.common.ambient.property.ECPropertyManager;
import com.ss.android.ugc.aweme.search.common.ambient.viewmodel.ECBgScrollViewModel;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.common.event.ECSearchSafeEventBusWrapper;
import com.ss.android.ugc.aweme.search.common.helper.ECSearchCapsuleHelper;
import com.ss.android.ugc.aweme.search.common.paycard.SearchRecommendCardStrategy;
import com.ss.android.ugc.aweme.search.common.provider.ECSearchPageHostStateProviderImpl;
import com.ss.android.ugc.aweme.search.common.result.ECSearchResultListPresenter;
import com.ss.android.ugc.aweme.search.common.result.hint.ECSearchHintPresenter;
import com.ss.android.ugc.aweme.search.common.result.recreate.RecreateParam;
import com.ss.android.ugc.aweme.search.common.result.sug.ECSearchSugFragment;
import com.ss.android.ugc.aweme.search.common.result.sug.ECSearchSugViewModel;
import com.ss.android.ugc.aweme.search.common.tab.ECSearchContext;
import com.ss.android.ugc.aweme.search.common.tab.ECSearchTabViewModel;
import com.ss.android.ugc.aweme.search.common.tab.ECTabFeedManager;
import com.ss.android.ugc.aweme.search.common.utils.ECSearchContentType;
import com.ss.android.ugc.aweme.search.common.view.DispatchFrameLayout;
import com.ss.android.ugc.aweme.search.common.view.ECAISearchEditView;
import com.ss.android.ugc.aweme.search.common.viewmodel.Status;
import com.ss.android.ugc.aweme.search.components.absettings.SearchFilterCostOptExperiment;
import com.ss.android.ugc.aweme.search.components.absettings.SearchFilterItemPreloadExperiment;
import com.ss.android.ugc.aweme.search.gson.BusinessTypeAdapterFactoryDelegate;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsShowMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.vision.ScanPageParams;
import com.ss.android.ugc.aweme.search.vos.asr.AsrRecorder;
import com.ss.android.ugc.aweme.search.vos.component.VosComponent;
import com.ss.android.ugc.aweme.search.vos.model.VosAsrModule;
import com.ss.android.ugc.aweme.settings.ECPredictPrefetchOptAB;
import com.ss.android.ugc.aweme.settings.ECSearchPredictAB;
import com.ss.android.ugc.aweme.settings.EcSearchResultCostOptV3;
import com.ss.android.ugc.aweme.settings.SearchBcmChainSettings;
import com.ss.android.ugc.aweme.settings.SearchCommodityTabRequestRollBackSettings;
import com.ss.android.ugc.aweme.settings.SearchIntermediateKeyboardSettings;
import com.ss.android.ugc.aweme.settings.SearchTabIndexRollbackSwitchSettings;
import com.ss.android.ugc.aweme.settings.SearchTargetTabLandingSettings;
import com.ss.android.ugc.aweme.settings.newdesgin.SearchNewDesignEraAB;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.common.abtest.experiment.ViewHolderPreBindDoubleCheckExperiment;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS149S1100000_24;
import kotlin.jvm.internal.ALambdaS249S0300000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.EventBusException;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public class ECSearchFragment extends Fragment implements C08PC, C0OBK, InterfaceC1174320gYV, InterfaceC1095650eVc, SceneInterface {
    public static final C1174460gYj Companion = new C1174460gYj();
    public FrameLayout aiContainer;
    public FrameLayout ambientContainer;
    public C06UG backListener;
    public final C1168230gOg capsuleAmbientHelper;
    public FrameLayout contentLayout;
    public Status currentPageState;
    public FrameLayout dragIndicatorBar;
    public ECAISearchEditViewPresenter ecAISearchEditViewPresenter;
    public int ecSearchBarType;
    public ImageView ecSearchClose;
    public C1174620gYz ecSearchEditView;
    public ViewGroup ecSearchRootLayout;
    public TextView ecSearchTitle;
    public ViewGroup ecSearchTitleLayout;
    public boolean enableDragging;
    public final Lazy enableVoiceSearch$delegate;
    public boolean hasSpanClicked;
    public int headerBgContentType;
    public ConstraintLayout headerContentLayout;
    public final C1164520gIh hintListener;
    public ECSearchHintPresenter hintPresenter;
    public boolean isAlreadyAddTag;
    public boolean isCloseEventRegistered;
    public boolean isViewCreated;
    public final C1171260gTZ jsCloseEventSubscriber;
    public final C1174240gYN jsFetchPageTypeEventSubscriber;
    public final C1174160gYF jsGetMoreButtonCenterCoordinates;
    public long mLastKeywordInBarTime;
    public ECSearchParam mSearchParam;
    public DispatchFrameLayout middleContainer;
    public C1171080gTH nonFullConfig;
    public final Observer<ECSearchContentType> pageStateObserver;
    public int pageStyleType;
    public RecreateParam recreateParam;
    public FrameLayout resultContainer;
    public final Lazy searchBusinessService$delegate;
    public final C1174410gYe searchEditViewStyleConfigManager;
    public ECSearchViewModel searchViewModel;
    public InterfaceC1164140gI5 skinHelper;
    public long startTime;
    public FrameLayout statusBarContainer;
    public FrameLayout sugContainer;
    public SuspensionItemsSection suspensionItemsSection;
    public View topGapView;
    public final Lazy useAISearchEditView$delegate;
    public VosComponent vosComponent;

    public static void com_ss_android_ugc_aweme_search_common_view_ECAISearchEditView_fork_by_sceneContext_setId(ECAISearchEditView eCAISearchEditView, int i) {
        eCAISearchEditView.setId(i);
        SceneContextHookUtil.setViewInvokePoint(eCAISearchEditView, "com.ss.android.ugc.aweme.search.common.ECSearchFragment.addSearchEditView()");
    }

    public static void com_ss_android_ugc_aweme_search_common_view_ECSearchEditView_fork_by_sceneContext_setId(C1174620gYz c1174620gYz, int i) {
        c1174620gYz.setId(i);
        SceneContextHookUtil.setViewInvokePoint(c1174620gYz, "com.ss.android.ugc.aweme.search.common.ECSearchFragment.addSearchEditView()");
    }

    private final String getSearchFromWhenHandleSearchViewAction(boolean z) {
        return z ? "default_search_keyword" : "normal_search";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/common/ECSearchFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ECSearchFragment";
    }

    public void onAISugTextClick() {
    }

    @Override // X.C08PC
    public void onAISwitchClick(boolean z) {
    }

    public final int getPageStyleType() {
        return this.pageStyleType;
    }

    public final RecreateParam getRecreateParam() {
        return this.recreateParam;
    }

    public final Fragment getContainerFragment() {
        return getMECSearchContainerFragment();
    }

    public final ViewModelProvider.Factory getFactory() {
        return new ViewModelProvider.NewInstanceFactory();
    }

    @Override // X.C08PC
    public void onScan() {
        handleScanClick$default(this, null, 1, null);
    }

    private final void clearKeyword() {
        ECSearchViewModel eCSearchViewModel = this.searchViewModel;
        if (eCSearchViewModel != null) {
            eCSearchViewModel.cl1("", false);
        }
    }

    private final boolean getEnableVoiceSearch() {
        return ((Boolean) this.enableVoiceSearch$delegate.getValue()).booleanValue();
    }

    private final String getScanPageParams() {
        return GsonUtil.toJson(getInitScanPageParams());
    }

    private final ISearchBusinessService getSearchBusinessService() {
        return (ISearchBusinessService) this.searchBusinessService$delegate.getValue();
    }

    private final void handleTopGapView() {
        View view;
        if (this.pageStyleType == 1 && (view = this.topGapView) != null) {
            view.setVisibility(8);
        }
    }

    public final int[] getExtraLocation() {
        C1174620gYz c1174620gYz = this.ecSearchEditView;
        if (c1174620gYz != null) {
            return c1174620gYz.getExtraLocation();
        }
        return new int[2];
    }

    public final ECSearchParam getMSearchParam() {
        ECSearchParam eCSearchParam = this.mSearchParam;
        if (eCSearchParam != null) {
            return eCSearchParam;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mSearchParam");
        return null;
    }

    public final boolean getUseAISearchEditView() {
        return ((Boolean) this.useAISearchEditView$delegate.getValue()).booleanValue();
    }

    @Override // X.C08PC
    public void onClear() {
        clearKeyword();
        C1174620gYz c1174620gYz = this.ecSearchEditView;
        if (c1174620gYz != null) {
            c1174620gYz.LJI();
        }
        openKeyBoard();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        processNpthTag("onPause");
        C1IUN.LIZJ.LLIIZ(null);
    }

    private final Fragment getMAiSearchResultFragment() {
        try {
            return getChildFragmentManager().findFragmentByTag("ai_fragment");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.ecs5", "getMAiSearchResultFragment", "java/lang/Exception", ProfileManager.VERSION);
            C1179110ggE.LIZ("ECAiSearchFragment", e);
            return null;
        }
    }

    private final void initKeyboardFakePopupWindow() {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ViewGroup viewGroup = this.ecSearchRootLayout;
        Intrinsics.checkNotNull(viewGroup, "null cannot be cast to non-null type android.view.View");
        ViewTreeObserverOnGlobalLayoutListenerC1186150gra viewTreeObserverOnGlobalLayoutListenerC1186150gra = new ViewTreeObserverOnGlobalLayoutListenerC1186150gra(contextRequireContext, viewGroup);
        viewTreeObserverOnGlobalLayoutListenerC1186150gra.h = new InterfaceC1180430giM() { // from class: X.0gXq
            @Override // X.InterfaceC1180430giM
            public final void onClosed() {
                ECSearchContentType value;
                VosComponent vosComponent;
                NextLiveData<ECSearchContentType> nextLiveDataZk1;
                ECSearchViewModel eCSearchViewModel = this.LIZ.searchViewModel;
                if (eCSearchViewModel != null && (nextLiveDataZk1 = eCSearchViewModel.Zk1()) != null) {
                    value = nextLiveDataZk1.getValue();
                } else {
                    value = null;
                }
                if (value == ECSearchContentType.MIDDLE && (vosComponent = this.LIZ.vosComponent) != null) {
                    vosComponent.LJI("keyboard self close");
                }
            }

            @Override // X.InterfaceC1180430giM
            public final void onOpened(int i) {
                ECSearchContentType value;
                VosComponent vosComponent;
                NextLiveData<ECSearchContentType> nextLiveDataZk1;
                C043H c043hLJFF;
                VosComponent vosComponent2 = this.LIZ.vosComponent;
                if (vosComponent2 != null && (c043hLJFF = vosComponent2.LJFF()) != null) {
                    ViewGroup.LayoutParams layoutParams = c043hLJFF.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams.bottomMargin = i;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c043hLJFF, marginLayoutParams);
                }
                ECSearchViewModel eCSearchViewModel = this.LIZ.searchViewModel;
                if (eCSearchViewModel != null && (nextLiveDataZk1 = eCSearchViewModel.Zk1()) != null) {
                    value = nextLiveDataZk1.getValue();
                } else {
                    value = null;
                }
                if (value == ECSearchContentType.MIDDLE && (vosComponent = this.LIZ.vosComponent) != null) {
                    vosComponent.LJIIIIZZ();
                }
            }
        };
        viewTreeObserverOnGlobalLayoutListenerC1186150gra.LIZIZ();
    }

    private final void preInitConfigOpt() {
        if (((C1174300gYT) EcSearchResultCostOptV2.LIZIZ.getValue()).LIZLLL()) {
            ThreadPoolHelper.getDefaultExecutor().execute(new Runnable() { // from class: X.0gkK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    String curUserId;
                    IAccountUserService iAccountUserServiceUserService;
                    C303600zn.LIZ();
                    SettingsManager.getInstance().getValueSafely("device_score", JsonObject.class, null);
                    ABManager.getInstance().getIntValue(true, "ec_search_request_with_poi_info", 31744, 1);
                    ABManager.getInstance().getIntValue(true, "ecom_search_request_enable", 31744, 0);
                    C014H.LIZ(null);
                    int i = C018K.LIZ;
                    ECSearchTabFilterExperimrnt.LIZ();
                    boolean z = C21052086l.LIZ;
                    C1181720gkR.LIZ();
                    C1172160gV1.LIZ(0, -1, -1, false);
                    int i2 = C882180YcP.LIZ;
                    int i3 = C882170YcO.LIZ;
                    C014H.LJ();
                    ILegouSearchBizService.LIZ.getClass();
                    ILegouSearchBizService iLegouSearchBizServiceLIZ = C771002sz.LIZ();
                    if (iLegouSearchBizServiceLIZ != null) {
                        iLegouSearchBizServiceLIZ.LIZ();
                    }
                    SearchBcmChainSettings.LIZ();
                    AnonymousClass0120.LIZ("", "");
                    SettingsManager.getInstance().getIntValue("ec_search_feel_good_opt", 1);
                    StringBuilder sb = StringBuilderCache.get();
                    IAccountService iAccountServiceLIZLLL = AccountService.LIZLLL();
                    if (iAccountServiceLIZLLL != null && (iAccountUserServiceUserService = iAccountServiceLIZLLL.userService()) != null && iAccountUserServiceUserService.isLogin()) {
                        curUserId = iAccountUserServiceUserService.getCurUserId();
                    } else {
                        curUserId = "FAKE_USER";
                    }
                    sb.append(curUserId);
                    sb.append("_BEGINNER_GUIDE");
                    Boolean bool = (Boolean) C2201991Azy.LJ().LJFF(Boolean.TYPE, StringBuilderCache.release(sb));
                    if (bool != null && bool.booleanValue()) {
                        ECSearchResultListPresenter.T2 = true;
                    }
                    SearchFilterCostOptExperiment.LIZ.getValue();
                    SearchFilterItemPreloadExperiment.LIZ.getValue();
                    ((Boolean) ViewHolderPreBindDoubleCheckExperiment.LIZ.getValue()).booleanValue();
                    ECSearchTaskOptStrategy.LIZ.getClass();
                    ECSearchTaskOptStrategy.LIZ();
                    SearchCommodityTabRequestRollBackSettings.INSTANCE.getSaasChangeConfig();
                    C555301zI.LIZ();
                }
            });
        }
    }

    public final void dismissKeyBoard() {
        DmtEditText editView;
        C1174620gYz c1174620gYz = this.ecSearchEditView;
        if (c1174620gYz != null) {
            editView = c1174620gYz.getEditView();
        } else {
            editView = null;
        }
        KeyboardUtils.dismissKeyboard(editView);
        VosComponent vosComponent = this.vosComponent;
        if (vosComponent != null) {
            vosComponent.LJI("dismissKeyboard");
        }
    }

    public final boolean interceptBack() {
        ECSearchViewModel eCSearchViewModel;
        if (ABManager.getInstance().getIntValue(true, "ecom_search_intercept_back", 31744, 0) != 1 || (eCSearchViewModel = this.searchViewModel) == null || !eCSearchViewModel.n) {
            return false;
        }
        eCSearchViewModel.n = false;
        return true;
    }

    public final boolean needShowKeyboard() {
        if (TextUtils.isEmpty(getMSearchParam().getKeyword()) && getMSearchParam().getShowKeyboard() == 1) {
            return true;
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        C1174620gYz c1174620gYz = this.ecSearchEditView;
        if (c1174620gYz != null) {
            c1174620gYz.LIZ();
        }
        releaseBgScrollManager();
        C1166950gMc.LIZIZ();
        this.isViewCreated = false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        C1168470gP4 c1168470gP4 = C1168450gP2.LIZ;
        C1168430gP0 c1168430gP0 = C1168450gP2.LIZIZ;
        if (c1168430gP0 != null) {
            c1168430gP0.LJIILJJIL = System.currentTimeMillis();
        }
        super.onStart();
        C1168430gP0 c1168430gP02 = C1168450gP2.LIZIZ;
        if (c1168430gP02 != null) {
            c1168430gP02.LJIILL = System.currentTimeMillis() - c1168430gP02.LJIILJJIL;
        }
    }

    private final ScanPageParams getInitScanPageParams() {
        ECSearchContentType value;
        String str;
        NextLiveData<ECSearchContentType> nextLiveDataZk1;
        if (this.mSearchParam != null) {
            ScanPageParams scanPageParams = new ScanPageParams();
            scanPageParams.setEnterFromSecond(getMSearchParam().getEnterFromSecond());
            ECSearchViewModel eCSearchViewModel = this.searchViewModel;
            if (eCSearchViewModel != null && (nextLiveDataZk1 = eCSearchViewModel.Zk1()) != null) {
                value = nextLiveDataZk1.getValue();
            } else {
                value = null;
            }
            if (value == ECSearchContentType.RESULT) {
                str = "search_result_page";
            } else {
                str = "search_middle_page";
            }
            scanPageParams.setPhotoSearchPreviousPage(str);
            return scanPageParams;
        }
        return new ScanPageParams();
    }

    private final Fragment getMECSearchContainerFragment() {
        try {
            Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag("result_fragment");
            if (fragmentFindFragmentByTag == null || fragmentFindFragmentByTag.isDetached()) {
                return null;
            }
            return fragmentFindFragmentByTag;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.ecs5", "gmecseacon4fr", "java/lang/Exception", ProfileManager.VERSION);
            C1179110ggE.LIZ("ECSearchContainerFragment", e);
            return null;
        }
    }

    private final Fragment getMSearchMiddleFragment() {
        try {
            Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag("middle_fragment");
            if (fragmentFindFragmentByTag == null || fragmentFindFragmentByTag.isDetached()) {
                return null;
            }
            return fragmentFindFragmentByTag;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.ecs5", "gmseamidfr", "java/lang/Exception", ProfileManager.VERSION);
            C1179110ggE.LIZ("ECSearchMiddleFragment", e);
            return null;
        }
    }

    private final Fragment getMSearchSugFragment() {
        try {
            Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag("sug_fragment");
            if (fragmentFindFragmentByTag == null || fragmentFindFragmentByTag.isDetached()) {
                return null;
            }
            return fragmentFindFragmentByTag;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.ecs5", "gmseasugfr", "java/lang/Exception", ProfileManager.VERSION);
            C1179110ggE.LIZ("ECSearchSugFragment", e);
            return null;
        }
    }

    private final String getWordsSource() {
        String searchFrom;
        SearchEnterParam searchEnterParam = getMSearchParam().getSearchEnterParam();
        boolean z = false;
        if (searchEnterParam != null && (searchFrom = searchEnterParam.getSearchFrom()) != null && StringExtKt.isNotNullOrEmpty(searchFrom)) {
            z = true;
        }
        if (z) {
            SearchEnterParam searchEnterParam2 = getMSearchParam().getSearchEnterParam();
            if (searchEnterParam2 == null) {
                return null;
            }
            return searchEnterParam2.getSearchFrom();
        }
        SearchEnterParam searchEnterParam3 = getMSearchParam().getSearchEnterParam();
        if (searchEnterParam3 == null) {
            return null;
        }
        return searchEnterParam3.getEnterMethod();
    }

    private final void handleSugCapsule() {
        DmtEditText editView;
        String keyword;
        C1174620gYz c1174620gYz = this.ecSearchEditView;
        if (c1174620gYz != null && (editView = c1174620gYz.getEditView()) != null && C1209850hTo.LIZIZ(editView, C1195900h7J.class)) {
            Editable text = editView.getText();
            if (text != null) {
                text.clearSpans();
            }
            ECSearchViewModel eCSearchViewModel = this.searchViewModel;
            if (eCSearchViewModel != null) {
                SearchResultParam searchResultParam = getMSearchParam().getSearchResultParam();
                if (searchResultParam == null || (keyword = searchResultParam.getKeyword()) == null) {
                    keyword = "";
                }
                eCSearchViewModel.cl1(keyword, false);
            }
        }
    }

    private final void initSearchEcomTool() {
        C1181930gkm c1181930gkm;
        if (ABManager.getInstance().getIntValue(true, "search_ecom_tool_enable", 31744, 1) == 1 && !isDetached() && getActivity() != null && (c1181930gkm = (C1181930gkm) ViewModelProviders.of(this).get(C1181930gkm.class)) != null) {
            getLifecycle().addObserver(c1181930gkm);
            c1181930gkm.Yk1(getMSearchParam(), new ALambdaS910S0100000_26(this, 390));
        }
    }

    private final void initStatusBar() {
        if (this.mSearchParam != null && (getMSearchParam().getPageType() == 1 || getMSearchParam().getPageType() == 2)) {
            if (getActivity() != null) {
                int iLIZIZ = C1220130hkO.LIZIZ(getActivity());
                FrameLayout frameLayout = this.statusBarContainer;
                if (frameLayout != null) {
                    C1044620dBJ.LJJJLL(frameLayout, iLIZIZ);
                    return;
                }
                return;
            }
            return;
        }
        initIndicatorBar();
    }

    public final void onAiPageBackClick() {
        ECSearchContentType value;
        NextLiveData<ECSearchContentType> nextLiveDataZk1;
        ECSearchViewModel eCSearchViewModel = this.searchViewModel;
        ECSearchContentType eCSearchContentType = null;
        if (eCSearchViewModel != null && (nextLiveDataZk1 = eCSearchViewModel.Zk1()) != null) {
            value = nextLiveDataZk1.getValue();
        } else {
            value = null;
        }
        ECSearchViewModel eCSearchViewModel2 = this.searchViewModel;
        if (eCSearchViewModel2 != null) {
            eCSearchContentType = eCSearchViewModel2.h;
        }
        if (value == ECSearchContentType.MIDDLE) {
            removePageAi();
            return;
        }
        ECSearchContentType eCSearchContentType2 = ECSearchContentType.RESULT;
        if (value == eCSearchContentType2) {
            detachPageAi();
        } else {
            if (value != ECSearchContentType.SUG) {
                return;
            }
            if (eCSearchContentType == eCSearchContentType2) {
                detachPageAi();
            } else {
                removePageAi();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        C1168470gP4 c1168470gP4 = C1168450gP2.LIZ;
        C1168430gP0 c1168430gP0 = C1168450gP2.LIZIZ;
        if (c1168430gP0 != null) {
            c1168430gP0.LJIILLIIL = System.currentTimeMillis();
        }
        processNpthTag("onResume");
        super.onResume();
        C1IUN.LIZJ.LLIIZ(new WeakReference<>(getActivity()));
        C876030YIc.LJ = hashCode();
        C1168430gP0 c1168430gP02 = C1168450gP2.LIZIZ;
        if (c1168430gP02 != null) {
            c1168430gP02.LJIIZILJ = System.currentTimeMillis() - c1168430gP02.LJIILLIIL;
        }
    }

    public final void openKeyBoard() {
        DmtEditText editView;
        VosComponent vosComponent;
        NextLiveData<ECSearchContentType> nextLiveDataZk1;
        DmtEditText editView2;
        C1174620gYz c1174620gYz = this.ecSearchEditView;
        if (c1174620gYz != null && (editView2 = c1174620gYz.getEditView()) != null) {
            editView2.requestFocus();
        }
        C1174620gYz c1174620gYz2 = this.ecSearchEditView;
        ECSearchContentType value = null;
        if (c1174620gYz2 != null) {
            editView = c1174620gYz2.getEditView();
        } else {
            editView = null;
        }
        KeyboardUtils.openKeyboardImplicit(editView);
        ECSearchViewModel eCSearchViewModel = this.searchViewModel;
        if (eCSearchViewModel != null && (nextLiveDataZk1 = eCSearchViewModel.Zk1()) != null) {
            value = nextLiveDataZk1.getValue();
        }
        if (value == ECSearchContentType.MIDDLE && (vosComponent = this.vosComponent) != null) {
            vosComponent.LJIIIIZZ();
        }
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [X.0gOg] */
    /* JADX WARN: Type inference failed for: r0v19, types: [X.0gTZ] */
    /* JADX WARN: Type inference failed for: r0v20, types: [X.0gYN] */
    /* JADX WARN: Type inference failed for: r0v21, types: [X.0gYF] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0gYe] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0gIh] */
    public ECSearchFragment() {
        BusinessTypeAdapterFactoryDelegate.INSTANCE.addFactory("CachalotBusiness", AFLambdaS324S0000000_26.get$arr$(644));
        this.useAISearchEditView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 781));
        this.searchEditViewStyleConfigManager = new Object() { // from class: X.0gYe
        };
        this.pageStyleType = -1;
        this.hintListener = new InterfaceC1164530gIi() { // from class: X.0gIh
            @Override // X.InterfaceC1164530gIi
            public final void LIZ(C1166810gMO c1166810gMO) {
                DmtEditText editView;
                CharSequence hint;
                Word word;
                String id;
                String strLIZ;
                if (c1166810gMO == null) {
                    return;
                }
                C1174620gYz c1174620gYz = this.LIZ.ecSearchEditView;
                String imprId = null;
                if (c1174620gYz != null) {
                    editView = c1174620gYz.getEditView();
                } else {
                    editView = null;
                }
                String str = c1166810gMO.LIZ;
                if (editView != null) {
                    hint = editView.getHint();
                } else {
                    hint = null;
                }
                boolean zEquals = TextUtils.equals(str, hint);
                if (!TextUtils.isEmpty(c1166810gMO.LJIIJJI)) {
                    if (editView != null) {
                        editView.setHint(c1166810gMO.LJIIJJI);
                    }
                } else if (editView != null) {
                    editView.setHint(str);
                }
                if (!zEquals) {
                    ECSearchHintPresenter eCSearchHintPresenter = this.LIZ.hintPresenter;
                    if (eCSearchHintPresenter != null && TextUtils.equals(str, eCSearchHintPresenter.LIZ())) {
                        return;
                    }
                    if (SearchHintIconControlSettings.LIZ() && !this.LIZ.getUseAISearchEditView()) {
                        List<String> list = SearchHintIconStrategy.LIZ;
                        SearchHintIconStrategy.LJFF(editView, c1166810gMO, Boolean.TRUE);
                    }
                    ECSearchHintPresenter eCSearchHintPresenter2 = this.LIZ.hintPresenter;
                    if (eCSearchHintPresenter2 != null) {
                        eCSearchHintPresenter2.c = new Word(c1166810gMO.LIZIZ, str, c1166810gMO.LIZJ);
                    }
                    Lazy lazy = ECSearchContext.LIZ;
                    ECSearchParam mSearchParam = this.LIZ.getMSearchParam();
                    ECSearchHintPresenter eCSearchHintPresenter3 = this.LIZ.hintPresenter;
                    if (mSearchParam == null) {
                        return;
                    }
                    TrendingWordsShowMobEvent trendingWordsShowMobEvent = new TrendingWordsShowMobEvent();
                    trendingWordsShowMobEvent.LLIIJLIL(0);
                    trendingWordsShowMobEvent.LLIIL("search_bar_inner");
                    trendingWordsShowMobEvent.LLIIIZ(str);
                    trendingWordsShowMobEvent.LJJJLL(mSearchParam.getEnterFromSecond());
                    trendingWordsShowMobEvent.LJJLIIIIJ(mSearchParam.getSearchEntranceStyle());
                    trendingWordsShowMobEvent.LJJLI(String.valueOf(mSearchParam.isSearchButton()));
                    trendingWordsShowMobEvent.LJJIJIIJI(mSearchParam.getEnterFrom());
                    trendingWordsShowMobEvent.LJJI("virtual_words_content", c1166810gMO.LJIIJJI);
                    Intrinsics.checkNotNull(trendingWordsShowMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
                    trendingWordsShowMobEvent.LJJI("virtual_group_id", c1166810gMO.LJIIL);
                    Intrinsics.checkNotNull(trendingWordsShowMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
                    if (eCSearchHintPresenter3 != null) {
                        word = eCSearchHintPresenter3.c;
                    } else {
                        word = null;
                    }
                    String str2 = "";
                    if (word == null) {
                        id = "";
                    } else {
                        Word word2 = eCSearchHintPresenter3.c;
                        if (word2 != null) {
                            id = word2.getId();
                        } else {
                            id = null;
                        }
                    }
                    trendingWordsShowMobEvent.LJJIJIL(id);
                    if (eCSearchHintPresenter3 == null || eCSearchHintPresenter3.c == null) {
                        imprId = "";
                    } else {
                        Word word3 = eCSearchHintPresenter3.c;
                        if (word3 != null) {
                            imprId = word3.getImprId();
                        }
                    }
                    trendingWordsShowMobEvent.LJJLIIIJ(imprId);
                    trendingWordsShowMobEvent.LJJLIIJ(-1);
                    trendingWordsShowMobEvent.LJZ(str);
                    String trendingWordsFrom = mSearchParam.getTrendingWordsFrom();
                    if (trendingWordsFrom != null && trendingWordsFrom.length() != 0) {
                        strLIZ = mSearchParam.getTrendingWordsFrom();
                    } else {
                        strLIZ = C1164430gIY.LIZ(mSearchParam.getVideoPhWord());
                    }
                    trendingWordsShowMobEvent.LJLJJL(strLIZ);
                    trendingWordsShowMobEvent.LJLJI(mSearchParam.getGroupId());
                    trendingWordsShowMobEvent.LJLJJI(mSearchParam.getLastScene());
                    trendingWordsShowMobEvent.LJJIJIIJIL(mSearchParam.getEnterGroupId());
                    String previousPage = mSearchParam.getPreviousPage();
                    if (previousPage == null) {
                        previousPage = "";
                    }
                    trendingWordsShowMobEvent.LJJJ(previousPage);
                    trendingWordsShowMobEvent.LJLL(c1166810gMO.LJ);
                    String authorId = mSearchParam.getAuthorId();
                    if (authorId != null) {
                        str2 = authorId;
                    }
                    trendingWordsShowMobEvent.LJJIFFI(str2);
                    trendingWordsShowMobEvent.LJJLJLI(SearchHintIconStrategy.LIZ(c1166810gMO));
                    trendingWordsShowMobEvent.LJJLIL(SearchHintIconStrategy.LIZIZ(c1166810gMO));
                    trendingWordsShowMobEvent.LJJLJ(SearchHintIconStrategy.LIZJ(c1166810gMO));
                    trendingWordsShowMobEvent.LJLJL(ECSearchContext.LIZ(mSearchParam));
                    C1IUN c1iun = C1IUN.LIZJ;
                    trendingWordsShowMobEvent.LJLLI(c1iun.LLLLZI().getGoldTypeMobParam("search"));
                    trendingWordsShowMobEvent.LLIIII(c1iun.LLLLZI().getGoldTaskTypeParam());
                    trendingWordsShowMobEvent.LJLJLJ();
                    trendingWordsShowMobEvent.LJJI("is_search_button", String.valueOf(mSearchParam.isSearchButton()));
                    Intrinsics.checkNotNull(trendingWordsShowMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
                    trendingWordsShowMobEvent.LLII(SearchHintIconStrategy.LIZLLL(c1166810gMO));
                    trendingWordsShowMobEvent.LJJI("refresh_type", c1166810gMO.LJIILIIL);
                    Intrinsics.checkNotNull(trendingWordsShowMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
                    trendingWordsShowMobEvent.LJJI("box_impr_id", c1166810gMO.LJIJJLI);
                    Intrinsics.checkNotNull(trendingWordsShowMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
                    trendingWordsShowMobEvent.LLIIIILZ(c1166810gMO.LJIILJJIL);
                    trendingWordsShowMobEvent.LJJI("sar_from", c1166810gMO.LJIILL);
                    Intrinsics.checkNotNull(trendingWordsShowMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
                    trendingWordsShowMobEvent.post();
                }
            }
        };
        this.searchBusinessService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(646));
        this.enableVoiceSearch$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(645));
        this.headerBgContentType = 2;
        this.capsuleAmbientHelper = new CapsuleTextAmbientHelper() { // from class: X.0gOg
            @Override // com.ss.android.ugc.aweme.discover.commodity.helper.CapsuleTextAmbientHelper
            public final void LIZ() {
                ECSearchFragment eCSearchFragment = this.LIZ;
                eCSearchFragment.ecSearchBarType = 0;
                eCSearchFragment.headerBgContentType = 2;
            }

            @Override // com.ss.android.ugc.aweme.discover.commodity.helper.CapsuleTextAmbientHelper
            public final void inAmbient(int i, int i2) {
                ECSearchFragment eCSearchFragment = this.LIZ;
                eCSearchFragment.ecSearchBarType = i2;
                eCSearchFragment.headerBgContentType = i;
                Context context = eCSearchFragment.getContext();
                ECSearchFragment eCSearchFragment2 = this.LIZ;
                C1174620gYz c1174620gYz = eCSearchFragment2.ecSearchEditView;
                SearchResultParam searchResultParam = eCSearchFragment2.getMSearchParam().getSearchResultParam();
                ECSearchFragment eCSearchFragment3 = this.LIZ;
                ECSearchViewModel eCSearchViewModel = eCSearchFragment3.searchViewModel;
                C06UG c06ug = eCSearchFragment3.backListener;
                ECSearchParam mSearchParam = eCSearchFragment3.getMSearchParam();
                ECSearchFragment eCSearchFragment4 = this.LIZ;
                ECSearchCapsuleHelper.LIZ(context, c1174620gYz, searchResultParam, eCSearchViewModel, c06ug, mSearchParam, eCSearchFragment4.ecSearchBarType, eCSearchFragment4.headerBgContentType);
            }
        };
        this.pageStateObserver = new AObjectS164S0100000_26(this, 146);
        this.jsCloseEventSubscriber = new JsEventSubscriber() { // from class: X.0gTZ
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                if (this.a.getMSearchParam().getPageType() == 0) {
                    C06UG c06ug = this.a.backListener;
                    if (c06ug != null) {
                        c06ug.back(true);
                        return;
                    }
                    return;
                }
                this.a.onBackClick();
            }
        };
        this.jsFetchPageTypeEventSubscriber = new JsEventSubscriber() { // from class: X.0gYN
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) throws JSONException {
                int i;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                ECSearchFragment eCSearchFragment = this.a;
                if (eCSearchFragment.currentPageState == Status.EXPANDED) {
                    i = 1;
                } else {
                    i = 0;
                }
                eCSearchFragment.sendPageTypeLynxEvent("ec_search_response_page_type_event", i);
            }
        };
        this.jsGetMoreButtonCenterCoordinates = new JsEventSubscriber() { // from class: X.0gYF
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) throws JSONException {
                int[] extraLocation;
                String str;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                C1174620gYz c1174620gYz = this.a.ecSearchEditView;
                if (c1174620gYz != null && (extraLocation = c1174620gYz.getExtraLocation()) != null) {
                    if (this.a.headerBgContentType == 2) {
                        str = "light";
                    } else {
                        str = "dark";
                    }
                    double dLIZ = DuxUnitExtensionKt.LIZ(Integer.valueOf(extraLocation[0]));
                    double dLIZ2 = DuxUnitExtensionKt.LIZ(Integer.valueOf(extraLocation[1]));
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("theme", str);
                    jSONObject.put("coordX", dLIZ);
                    jSONObject.put("coordY", dLIZ2);
                    EventCenter.enqueueEvent(new Event("ecomSearchPostMoreButtonCenterCoordinates", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
                }
            }
        };
    }

    private final void bindHeaderBgImageView() {
        SmartImageView smartImageView;
        C1170640gSZ c1170640gSZLIZIZ;
        MutableLiveData<C1170640gSZ> mutableLiveDataLIZ;
        ECSearchParam searchParam = getMSearchParam();
        Intrinsics.checkNotNullParameter(searchParam, "searchParam");
        SearchNewDesignEraAB searchNewDesignEraAB = SearchNewDesignEraAB.INSTANCE;
        if (searchNewDesignEraAB.enable() && searchNewDesignEraAB.LIZ(searchParam.getEnterFrom())) {
            this.skinHelper = C1170630gSY.LIZ;
            C1170640gSZ value = null;
            C1170630gSY.LIZ = null;
            View view = getView();
            if (view != null && (smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bxs)) != null) {
                smartImageView.setVisibility(0);
                InterfaceC1164140gI5 interfaceC1164140gI5 = this.skinHelper;
                if (interfaceC1164140gI5 == null || (c1170640gSZLIZIZ = interfaceC1164140gI5.LIZJ()) == null) {
                    c1170640gSZLIZIZ = C1170630gSY.LIZIZ();
                }
                InterfaceC1164140gI5 interfaceC1164140gI52 = this.skinHelper;
                if (interfaceC1164140gI52 != null && (mutableLiveDataLIZ = interfaceC1164140gI52.LIZ()) != null) {
                    value = mutableLiveDataLIZ.getValue();
                }
                updateSkin(smartImageView, c1170640gSZLIZIZ, value);
                if (value == null) {
                    observerOnlineSkin(smartImageView, c1170640gSZLIZIZ);
                }
            }
        }
    }

    private final void checkAndSaveHistory() {
        SearchResultParam searchResultParam;
        String keyword;
        Map map;
        String enterFrom = getMSearchParam().getEnterFrom();
        if ((enterFrom == null || (map = (Map) ABManager.getInstance().getValueSafely(true, "ec_search_history_block_list", 31744, Map.class, C014F.LIZ)) == null || !map.containsKey(enterFrom)) && (searchResultParam = getMSearchParam().getSearchResultParam()) != null) {
            Intrinsics.checkNotNullExpressionValue(searchResultParam.getKeywordList(), "getKeywordList(...)");
            if ((!r1.isEmpty()) && StringExtKt.isNotNullOrEmpty(searchResultParam.getBaseKeyword())) {
                keyword = searchResultParam.getBaseKeyword();
            } else {
                keyword = searchResultParam.getKeyword();
            }
            SearchEnterParam searchEnterParam = getMSearchParam().getSearchEnterParam();
            if (searchEnterParam != null) {
                ICommodityBusinessService.LIZ.getClass();
                ICommodityBusinessService iCommodityBusinessServiceLIZ = C877770YOu.LIZ();
                if (iCommodityBusinessServiceLIZ != null) {
                    Intrinsics.checkNotNull(keyword);
                    iCommodityBusinessServiceLIZ.LJI(searchEnterParam, searchResultParam, keyword);
                }
            }
        }
    }

    private final void createMiddleFragment() {
        Fragment eCSearchMiddleFragmentV2;
        ECSearchHelper eCSearchHelper = ECSearchHelper.LIZ;
        ECSearchParam searchParam = getMSearchParam();
        eCSearchHelper.getClass();
        Intrinsics.checkNotNullParameter(searchParam, "searchParam");
        if (C447601hv.LIZ(searchParam.getEnterFrom())) {
            eCSearchMiddleFragmentV2 = new ECSearchMiddleFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("middle_param", searchParam);
            eCSearchMiddleFragmentV2.setArguments(bundle);
        } else {
            eCSearchMiddleFragmentV2 = new ECSearchMiddleFragmentV2();
            Bundle bundle2 = new Bundle();
            bundle2.putSerializable("middle_param", searchParam);
            eCSearchMiddleFragmentV2.setArguments(bundle2);
        }
        if (eCSearchMiddleFragmentV2 instanceof ECSearchMiddleFragment) {
            ((ECSearchMiddleFragment) eCSearchMiddleFragmentV2).l = this;
        }
        C1179110ggE.LIZIZ("openSearch: createMiddleFragment");
        try {
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.replace(R.id.gx6, eCSearchMiddleFragmentV2, "middle_fragment");
            Result.m1866constructorimpl(Integer.valueOf(fragmentTransactionBeginTransaction.commitAllowingStateLoss()));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com.ecs5", "cmidfr", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    private final void detachPageAi() {
        Object objCreateFailure;
        if (getMAiSearchResultFragment() != null) {
            try {
                FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
                Fragment mAiSearchResultFragment = getMAiSearchResultFragment();
                Intrinsics.checkNotNull(mAiSearchResultFragment);
                fragmentTransactionBeginTransaction.detach(mAiSearchResultFragment);
                objCreateFailure = Integer.valueOf(fragmentTransactionBeginTransaction.commitAllowingStateLoss());
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com.ecs5", "detachPageAi", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
        FrameLayout frameLayout = this.aiContainer;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
    }

    private final void initObservers() {
        LiveData liveData;
        LiveData liveData2;
        LiveData liveData3;
        NextLiveData<ECSearchContentType> nextLiveDataZk1;
        ECSearchViewModel eCSearchViewModel = this.searchViewModel;
        if (eCSearchViewModel != null && (nextLiveDataZk1 = eCSearchViewModel.Zk1()) != null) {
            nextLiveDataZk1.observe(this, this.pageStateObserver);
        }
        ECSearchViewModel eCSearchViewModel2 = this.searchViewModel;
        if (eCSearchViewModel2 != null && (liveData3 = (LiveData) eCSearchViewModel2.c.getValue()) != null) {
            liveData3.observe(this, new C1322104zg(new ALambdaS910S0100000_26(this, 387)));
        }
        ECSearchViewModel eCSearchViewModel3 = this.searchViewModel;
        if (eCSearchViewModel3 != null && (liveData2 = (LiveData) eCSearchViewModel3.d.getValue()) != null) {
            liveData2.observe(this, new C1322104zg(new ALambdaS910S0100000_26(this, 388)));
        }
        ECSearchViewModel eCSearchViewModel4 = this.searchViewModel;
        if (eCSearchViewModel4 != null && (liveData = (LiveData) eCSearchViewModel4.g.getValue()) != null) {
            liveData.observe(this, new C1322104zg(new ALambdaS910S0100000_26(this, 389)));
        }
        this.hintPresenter = new ECSearchHintPresenter(this, this.hintListener);
    }

    private final void releaseBgScrollManager() {
        if (getActivity() == null) {
            return;
        }
        SearchHeaderBackgroundConfig searchHeaderBackgroundConfig = C1174530gYq.e;
        C1174530gYq c1174530gYqLIZ = C1174220gYL.LIZ(this);
        if (c1174530gYqLIZ != null) {
            ECPropertyManager eCPropertyManager = c1174530gYqLIZ.a;
            if (eCPropertyManager != null) {
                eCPropertyManager.release();
            }
            ECBgScrollHelper eCBgScrollHelper = c1174530gYqLIZ.b;
            if (eCBgScrollHelper != null) {
                eCBgScrollHelper.e.clear();
                ECPropertyManager eCPropertyManager2 = eCBgScrollHelper.a;
                if (eCPropertyManager2 != null) {
                    eCPropertyManager2.release();
                }
                eCBgScrollHelper.a = null;
                InterfaceC1174560gYt interfaceC1174560gYt = eCBgScrollHelper.d;
                if (interfaceC1174560gYt != null) {
                    interfaceC1174560gYt.release();
                }
                eCBgScrollHelper.d = null;
                eCBgScrollHelper.n.clear();
                ((LinkedHashMap) eCBgScrollHelper.r).clear();
                ((LinkedHashMap) eCBgScrollHelper.g).clear();
                ((LinkedHashMap) eCBgScrollHelper.j).clear();
                ((LinkedHashMap) eCBgScrollHelper.h).clear();
                ((LinkedHashMap) eCBgScrollHelper.cl1().LJIIJ).clear();
                ((LinkedHashMap) eCBgScrollHelper.cl1().LIZJ).clear();
                ((LinkedHashMap) eCBgScrollHelper.r).clear();
            }
        }
    }

    private final void removePageAi() {
        Object objCreateFailure;
        if (getMAiSearchResultFragment() != null) {
            try {
                FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
                Fragment mAiSearchResultFragment = getMAiSearchResultFragment();
                Intrinsics.checkNotNull(mAiSearchResultFragment);
                fragmentTransactionBeginTransaction.remove(mAiSearchResultFragment);
                objCreateFailure = Integer.valueOf(fragmentTransactionBeginTransaction.commitAllowingStateLoss());
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com.ecs5", "removePageAi", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
        FrameLayout frameLayout = this.aiContainer;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
    }

    @Override // X.C08PC
    public void onAISrpEntranceClick() {
        C1175010gZc c1175010gZc;
        String keyword = getMSearchParam().getKeyword();
        if (keyword != null && keyword.length() != 0) {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            Fragment containerFragment = getContainerFragment();
            Fragment fragmentUV = null;
            if ((containerFragment instanceof C1175010gZc) && (c1175010gZc = (C1175010gZc) containerFragment) != null) {
                fragmentUV = c1175010gZc.uV();
            }
            PageFinder pageFinderVia = PageFinder.via(fragmentUV);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            String strCreateJumpSourceBtmToken = btmSDK.createJumpSourceBtmToken("c012249.d81104", pageFinderVia, null);
            String keyword2 = getMSearchParam().getKeyword();
            if (keyword2 != null) {
                openPageAi(keyword2, "srp_edit_view_entrance_click", strCreateJumpSourceBtmToken, false);
            } else {
                "Required value was null.".toString();
                throw new IllegalArgumentException("Required value was null.");
            }
        }
    }

    public final void openPageMiddle() {
        ECSearchContentType value;
        ECSearchContentType eCSearchContentType;
        C894550YwM c894550YwMLJJIJIL;
        CachalotContext cachalotContext;
        NextLiveData<ECSearchContentType> nextLiveDataZk1;
        if (getMSearchMiddleFragment() == null) {
            createMiddleFragment();
        }
        C1174620gYz c1174620gYz = this.ecSearchEditView;
        if (c1174620gYz != null) {
            c1174620gYz.LIZIZ();
        }
        setSoftInputMode(5);
        DmtEditText editView = null;
        if (getMSearchMiddleFragment() instanceof ECSearchMiddleFragmentV2) {
            if (SearchIntermediateKeyboardSettings.INSTANCE.isAlways()) {
                openKeyBoard();
            }
            ECSearchViewModel eCSearchViewModel = this.searchViewModel;
            if (eCSearchViewModel != null && (nextLiveDataZk1 = eCSearchViewModel.Zk1()) != null) {
                value = nextLiveDataZk1.getValue();
            } else {
                value = null;
            }
            ECSearchViewModel eCSearchViewModel2 = this.searchViewModel;
            if (eCSearchViewModel2 != null) {
                eCSearchContentType = eCSearchViewModel2.h;
            } else {
                eCSearchContentType = null;
            }
            if (value != eCSearchContentType) {
                Fragment mSearchMiddleFragment = getMSearchMiddleFragment();
                Intrinsics.checkNotNull(mSearchMiddleFragment, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.common.ECSearchMiddleFragmentV2");
                ECSearchMiddleFragmentV2 eCSearchMiddleFragmentV2 = (ECSearchMiddleFragmentV2) mSearchMiddleFragment;
                if (eCSearchMiddleFragmentV2.isViewValid()) {
                    ICommodityBusinessService.LIZ.getClass();
                    ICommodityBusinessService iCommodityBusinessServiceLIZ = C877770YOu.LIZ();
                    if (iCommodityBusinessServiceLIZ != null && (c894550YwMLJJIJIL = iCommodityBusinessServiceLIZ.LJJIJIL(new JSONObject(), "searchTransferRefresh")) != null && (cachalotContext = eCSearchMiddleFragmentV2.h) != null) {
                        cachalotContext.LJI(c894550YwMLJJIJIL);
                    }
                }
            }
        }
        List<String> list = SearchHintIconStrategy.LIZ;
        C1174620gYz c1174620gYz2 = this.ecSearchEditView;
        if (c1174620gYz2 != null) {
            editView = c1174620gYz2.getEditView();
        }
        SearchHintIconStrategy.LJI(editView);
    }

    public JSONObject provideLynxData() throws JSONException {
        if (this.mSearchParam != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("enter_from", getMSearchParam().getEnterFrom());
            linkedHashMap.put("is_aladdin", 0);
            linkedHashMap.put("token_type", "cart_supermarket");
            linkedHashMap.put("page_name", getMSearchParam().getPreviousPage());
            linkedHashMap.put("enter_from_second", getMSearchParam().getEnterFromSecond());
            linkedHashMap.put("search_keyword", getMSearchParam().getKeyword());
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("log_data", linkedHashMap);
            return jSONObject;
        }
        return new JSONObject();
    }

    @Override // X.InterfaceC1095650eVc
    public Map<String, Object> provideMapLynxData() {
        if (this.mSearchParam != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("enter_from", getMSearchParam().getEnterFrom());
            linkedHashMap.put("is_aladdin", 0);
            linkedHashMap.put("token_type", "cart_supermarket");
            linkedHashMap.put("page_name", getMSearchParam().getPreviousPage());
            linkedHashMap.put("enter_from_second", getMSearchParam().getEnterFromSecond());
            linkedHashMap.put("search_keyword", getMSearchParam().getKeyword());
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("log_data", linkedHashMap);
            return linkedHashMap2;
        }
        return new LinkedHashMap();
    }

    public final void tryShowPhotoSearchGuide() {
        Boolean boolValueOf;
        C1174620gYz c1174620gYz;
        ImageView scanIconView;
        ICommodityBusinessService iCommodityBusinessServiceLIZ;
        NextLiveData<ECSearchContentType> nextLiveDataZk1;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            ICommodityBusinessService.LIZ.getClass();
            ICommodityBusinessService iCommodityBusinessServiceLIZ2 = C877770YOu.LIZ();
            ECSearchContentType value = null;
            if (iCommodityBusinessServiceLIZ2 != null) {
                boolValueOf = Boolean.valueOf(iCommodityBusinessServiceLIZ2.LJII(activity, getMSearchParam().getSearchEnterParam()));
            } else {
                boolValueOf = null;
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE) && (c1174620gYz = this.ecSearchEditView) != null && (scanIconView = c1174620gYz.getScanIconView()) != null && scanIconView.getVisibility() == 0) {
                ECSearchViewModel eCSearchViewModel = this.searchViewModel;
                if (eCSearchViewModel != null && (nextLiveDataZk1 = eCSearchViewModel.Zk1()) != null) {
                    value = nextLiveDataZk1.getValue();
                }
                if (value == ECSearchContentType.MIDDLE && (iCommodityBusinessServiceLIZ = C877770YOu.LIZ()) != null) {
                    iCommodityBusinessServiceLIZ.LIZJ(activity, getScanPageParams(), scanIconView);
                }
            }
        }
    }

    private final void addSearchEditView() {
        C1174620gYz c1174620gYz;
        ECAISearchEditView.ViewVersion viewVersion;
        if (getContext() != null && this.headerContentLayout != null) {
            int iGenerateViewId = View.generateViewId();
            if (getUseAISearchEditView()) {
                if (AISearchKeva.LIZ()) {
                    viewVersion = ECAISearchEditView.ViewVersion.OLD_VERSION;
                } else {
                    viewVersion = ECAISearchEditView.ViewVersion.M_AI_VERSION;
                }
                Context context = getContext();
                if (context != null) {
                    ECAISearchEditView eCAISearchEditView = new ECAISearchEditView(viewVersion, context);
                    com_ss_android_ugc_aweme_search_common_view_ECAISearchEditView_fork_by_sceneContext_setId(eCAISearchEditView, iGenerateViewId);
                    final ECAISearchEditViewPresenter eCAISearchEditViewPresenter = new ECAISearchEditViewPresenter(this, eCAISearchEditView, this.searchViewModel, getMSearchParam());
                    this.ecAISearchEditViewPresenter = eCAISearchEditViewPresenter;
                    final boolean zLIZ = AISearchKeva.LIZ();
                    final SmartImageView aISugTextBackGroundView = eCAISearchEditViewPresenter.LIZIZ.getAISugTextBackGroundView();
                    if (aISugTextBackGroundView != null) {
                        ImageRequest imageRequestBuild = ImageRequestBuilder.newBuilderWithSource(Uri.parse("https://lf3-static.bytednsdoc.com/obj/eden-cn/uldvbognuhps/ec_search_ai_sug_background2.webp")).build();
                        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
                        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuild);
                        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0h3r
                            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                            public final void onRelease(String str) {
                                super.onRelease(str);
                            }

                            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                            public final void onFailure(String str, Throwable th) {
                                super.onFailure(str, th);
                                aISugTextBackGroundView.setImageResource(R.drawable.__res_0x7f081a5e);
                                if (!zLIZ) {
                                    eCAISearchEditViewPresenter.LJFF(0L);
                                }
                            }

                            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                            public final void onIntermediateImageFailed(String str, Throwable th) {
                                super.onIntermediateImageFailed(str, th);
                                aISugTextBackGroundView.setImageResource(R.drawable.__res_0x7f081a5e);
                                if (!zLIZ) {
                                    eCAISearchEditViewPresenter.LJFF(0L);
                                }
                            }

                            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                            public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                                int width;
                                int height;
                                ImageInfo imageInfo = (ImageInfo) obj;
                                super.onFinalImageSet(str, imageInfo, animatable);
                                int height2 = aISugTextBackGroundView.getHeight();
                                if (imageInfo != null) {
                                    width = imageInfo.getWidth();
                                } else {
                                    width = 0;
                                }
                                int i = height2 * width;
                                if (imageInfo != null) {
                                    height = imageInfo.getHeight();
                                } else {
                                    height = 0;
                                }
                                IndicatorExternalsKt.LIZ(aISugTextBackGroundView, 0);
                                eCAISearchEditViewPresenter.LIZIZ.setAISwitchBackgroundRealWidth(i / height);
                                if (imageInfo != null) {
                                    eCAISearchEditViewPresenter.LIZIZ.setAISwitchBackgroundImageInfo(imageInfo);
                                }
                                aISugTextBackGroundView.setVisibility(0);
                                if (!zLIZ) {
                                    eCAISearchEditViewPresenter.LJFF(0L);
                                }
                                if (animatable instanceof AnimatedDrawable2) {
                                    ((AnimatedDrawable2) animatable).setAnimationListener(new BaseAnimationListener() { // from class: X.0ZsF
                                        @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                                        public final void onAnimationRepeat(AnimatedDrawable2 animatedDrawable2) {
                                            super.onAnimationRepeat(animatedDrawable2);
                                        }

                                        @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                                        public final void onAnimationStart(AnimatedDrawable2 animatedDrawable2) {
                                            super.onAnimationStart(animatedDrawable2);
                                        }

                                        @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                                        public final void onAnimationStop(AnimatedDrawable2 animatedDrawable2) {
                                            super.onAnimationStop(animatedDrawable2);
                                        }
                                    });
                                }
                            }
                        });
                        aISugTextBackGroundView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
                    }
                    String keyword = eCAISearchEditViewPresenter.LIZLLL.getKeyword();
                    if (keyword == null || keyword.length() == 0) {
                        if (AISearchKeva.LIZ()) {
                            TimonTransmit.android_view_View_postDelayed(eCAISearchEditViewPresenter.LIZIZ, new Runnable() { // from class: com.ss.android.ugc.aweme.search.common.aisearch.ECAISearchEditViewPresenter$initView$2
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    ECAISearchEditViewPresenter eCAISearchEditViewPresenter2 = eCAISearchEditViewPresenter;
                                    eCAISearchEditViewPresenter2.LIZIZ.LJIILLIIL(new ALambdaS857S0100000_26(eCAISearchEditViewPresenter2, 792));
                                    Boolean bool = AISearchKeva.LIZ;
                                    AISearchKeva.LIZ = Boolean.FALSE;
                                    ((Keva) AISearchKeva.LIZIZ.getValue()).storeBoolean("is_first_open", false);
                                }
                            }, 200L);
                        } else {
                            eCAISearchEditViewPresenter.LJFF(1000L);
                        }
                    }
                    c1174620gYz = eCAISearchEditView;
                    if (ABManager.getInstance().getIntValue(true, "ec_search_ai_edit_view_srp_entrance", 31744, 0) == 1) {
                        eCAISearchEditViewPresenter.LIZIZ.setSrpScanRightMargin(46);
                        c1174620gYz = eCAISearchEditView;
                    }
                } else {
                    "Required value was null.".toString();
                    throw new IllegalArgumentException("Required value was null.");
                }
            } else {
                Context context2 = getContext();
                if (context2 != null) {
                    C1174620gYz c1174620gYz2 = new C1174620gYz(context2, null);
                    com_ss_android_ugc_aweme_search_common_view_ECSearchEditView_fork_by_sceneContext_setId(c1174620gYz2, iGenerateViewId);
                    c1174620gYz = c1174620gYz2;
                } else {
                    "Required value was null.".toString();
                    throw new IllegalArgumentException("Required value was null.");
                }
            }
            this.ecSearchEditView = c1174620gYz;
            ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-1, -2);
            ConstraintLayout constraintLayout = this.headerContentLayout;
            if (constraintLayout != null) {
                constraintLayout.addView(this.ecSearchEditView, layoutParams);
            }
            ConstraintSet constraintSet = new ConstraintSet();
            constraintSet.clone(this.headerContentLayout);
            constraintSet.connect(iGenerateViewId, 3, 0, 3);
            constraintSet.connect(iGenerateViewId, 4, 0, 4);
            constraintSet.applyTo(this.headerContentLayout);
        }
    }

    private final void initFloatingViews() {
        VosComponent vosComponent;
        int iRoundToInt;
        C1173730gXY c1173730gXY;
        NextLiveData<Boolean> nextLiveData;
        if (getEnableVoiceSearch() && this.vosComponent == null) {
            C1172860gW9.LIZJ("init_vos", "ECSearchFragment");
            FragmentActivity activity = getActivity();
            ViewGroup viewGroup = this.ecSearchRootLayout;
            if (activity != null && viewGroup != null) {
                vosComponent = new VosComponent(activity, this);
                ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-1, -1);
                layoutParams.bottomToBottom = 0;
                layoutParams.startToStart = 0;
                layoutParams.endToEnd = 0;
                ViewGroup viewGroupLJ = vosComponent.LJ();
                if (viewGroupLJ != null) {
                    viewGroup.addView(viewGroupLJ, layoutParams);
                }
            } else {
                vosComponent = null;
            }
            this.vosComponent = vosComponent;
            if (vosComponent != null) {
                C1173530gXE c1173530gXE = new C1173530gXE(vosComponent, UGFileUtilsKt.getContext());
                ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(-2, -2);
                layoutParams2.bottomToTop = R.id.jpz;
                layoutParams2.startToStart = 0;
                layoutParams2.endToEnd = 0;
                if (C1211300hW9.LIZJ()) {
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                } else {
                    iRoundToInt = 0;
                }
                ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = iRoundToInt;
                vosComponent.LJ = c1173530gXE;
                ViewGroup viewGroupLJ2 = vosComponent.LJ();
                if (viewGroupLJ2 != null) {
                    viewGroupLJ2.addView(c1173530gXE, layoutParams2);
                }
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(c1173530gXE, c1173530gXE.k);
                c1173530gXE.setVisibility(0);
                initKeyboardFakePopupWindow();
                VosComponent vosComponent2 = this.vosComponent;
                if (vosComponent2 != null && (c1173730gXY = vosComponent2.LJII) != null && (nextLiveData = c1173730gXY.f) != null) {
                    nextLiveData.observe(this, new C1322104zg(new ALambdaS910S0100000_26(this, 386)));
                }
            }
        }
    }

    private final void initIndicatorBar() {
        String nonFullConfig;
        View view;
        ImageView backIconView;
        FrameLayout frameLayout;
        ViewGroup.LayoutParams layoutParams;
        if (this.mSearchParam != null && getMSearchParam().getPageType() == 0 && (nonFullConfig = getMSearchParam().getNonFullConfig()) != null) {
            if (this.nonFullConfig == null) {
                try {
                    this.nonFullConfig = (C1171080gTH) new Gson().fromJson(nonFullConfig, C1171080gTH.class);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com.ecs5", "inind1bar", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            C1171080gTH c1171080gTH = this.nonFullConfig;
            if (c1171080gTH != null) {
                C1171090gTI c1171090gTILIZLLL = c1171080gTH.LIZLLL();
                if (c1171090gTILIZLLL != null && (c1171090gTILIZLLL.LIZ() || c1171090gTILIZLLL.LIZIZ())) {
                    FrameLayout frameLayout2 = this.statusBarContainer;
                    if (frameLayout2 != null && (layoutParams = frameLayout2.getLayoutParams()) != null) {
                        layoutParams.height = DuxUnitExtensionKt.dp2px(13);
                    }
                    if (!c1171090gTILIZLLL.LJ() && (frameLayout = this.dragIndicatorBar) != null) {
                        frameLayout.setVisibility(0);
                    }
                    C1174620gYz c1174620gYz = this.ecSearchEditView;
                    if (c1174620gYz != null && (backIconView = c1174620gYz.getBackIconView()) != null) {
                        backIconView.setVisibility(8);
                    }
                }
                if (c1171080gTH.LIZJ() && (view = this.topGapView) != null) {
                    view.setVisibility(8);
                }
            }
        }
    }

    private final boolean needShowSuspensionItems() {
        PromptData promptData;
        String schema;
        String schema2;
        LogPbBean logPb;
        LogPbBean logPb2;
        EcomSearchPathHintCard ecomSearchPathHintCard;
        if (getMSearchParam().getPageType() == 1 || (getMSearchParam().getPageType() == 0 && this.currentPageState == Status.EXPANDED)) {
            SuspensionItemsSection suspensionItemsSection = this.suspensionItemsSection;
            if (suspensionItemsSection != null && (ecomSearchPathHintCard = suspensionItemsSection.getEcomSearchPathHintCard()) != null) {
                promptData = ecomSearchPathHintCard.getPromptData();
            } else {
                promptData = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onBackClick schema = ");
            if (promptData != null) {
                schema = promptData.getSchema();
            } else {
                schema = null;
            }
            sb.append(schema);
            Logger.d("EcSearchTraining", StringBuilderCache.release(sb));
            if (promptData != null && (schema2 = promptData.getSchema()) != null && schema2.length() != 0) {
                C1BTA c1bta = C1BTA.LIZIZ;
                if (c1bta.LJIIJ("homepage_mall", "homepage_home") || c1bta.LJIIJ("homepage_mall", "homepage_bottom")) {
                    if (!this.isCloseEventRegistered) {
                        this.isCloseEventRegistered = true;
                        EventCenter.registerJsEventSubscriber("ecom_search_float_close_event", this.jsCloseEventSubscriber);
                    }
                    String schema3 = promptData.getSchema();
                    if (schema3 == null) {
                        schema3 = "";
                    }
                    C1440650nU4 c1440650nU4 = new C1440650nU4(schema3);
                    c1440650nU4.LIZLLL("enter_from", getMSearchParam().getEnterFrom());
                    c1440650nU4.LIZLLL("enter_from_second", getMSearchParam().getEnterFromSecond());
                    c1440650nU4.LIZLLL("search_keyword", getMSearchParam().getKeyword());
                    SuspensionItemsSection suspensionItemsSection2 = this.suspensionItemsSection;
                    if (suspensionItemsSection2 != null && (logPb = suspensionItemsSection2.getLogPb()) != null) {
                        Gson gson = new Gson();
                        SuspensionItemsSection suspensionItemsSection3 = this.suspensionItemsSection;
                        if (suspensionItemsSection3 != null) {
                            logPb2 = suspensionItemsSection3.getLogPb();
                        } else {
                            logPb2 = null;
                        }
                        c1440650nU4.LIZLLL("log_pb", GsonProtectorUtils.toJson(gson, logPb2));
                        c1440650nU4.LIZLLL("impr_id", logPb.getImprId());
                        c1440650nU4.LIZLLL("search_id", logPb.getImprId());
                    }
                    SmartRouter.buildRoute(getContext(), c1440650nU4.LJ()).open();
                    this.suspensionItemsSection = null;
                    return true;
                }
            }
        }
        return false;
    }

    public void onEditTextClick() {
        String enterFrom;
        String text;
        String searchFrom;
        DmtEditText editView;
        String text2;
        String text3;
        String keyword;
        String keyword2;
        ECSearchParam mSearchParam = getMSearchParam();
        String str = "";
        if (mSearchParam == null || (enterFrom = mSearchParam.getEnterFrom()) == null) {
            enterFrom = "";
        }
        String searchFrom2 = null;
        if (C447601hv.LIZ(enterFrom)) {
            ECSearchViewModel eCSearchViewModel = this.searchViewModel;
            if (eCSearchViewModel != null) {
                eCSearchViewModel.Yk1(ECSearchContentType.MIDDLE, false);
            }
        } else {
            C1174620gYz c1174620gYz = this.ecSearchEditView;
            if (c1174620gYz != null && (text = c1174620gYz.getText()) != null && text.length() != 0) {
                C1174620gYz c1174620gYz2 = this.ecSearchEditView;
                if (c1174620gYz2 != null && (editView = c1174620gYz2.getEditView()) != null) {
                    if (C1209850hTo.LIZIZ(editView, C1195900h7J.class)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("current edit text has span, use searchResultParam keyword =");
                        SearchResultParam searchResultParam = getMSearchParam().getSearchResultParam();
                        if (searchResultParam != null) {
                            keyword = searchResultParam.getKeyword();
                        } else {
                            keyword = null;
                        }
                        sb.append(keyword);
                        Logger.d("SUG_DEBUG", StringBuilderCache.release(sb));
                        ECSearchViewModel eCSearchViewModel2 = this.searchViewModel;
                        if (eCSearchViewModel2 != null) {
                            SearchResultParam searchResultParam2 = getMSearchParam().getSearchResultParam();
                            if (searchResultParam2 != null && (keyword2 = searchResultParam2.getKeyword()) != null) {
                                str = keyword2;
                            }
                            eCSearchViewModel2.b = str;
                        }
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("current edit text has no span, use edit text =");
                        C1174620gYz c1174620gYz3 = this.ecSearchEditView;
                        if (c1174620gYz3 != null) {
                            text2 = c1174620gYz3.getText();
                        } else {
                            text2 = null;
                        }
                        sb2.append(text2);
                        Logger.d("SUG_DEBUG", StringBuilderCache.release(sb2));
                        ECSearchViewModel eCSearchViewModel3 = this.searchViewModel;
                        if (eCSearchViewModel3 != null) {
                            C1174620gYz c1174620gYz4 = this.ecSearchEditView;
                            if (c1174620gYz4 != null) {
                                text3 = c1174620gYz4.getText();
                            } else {
                                text3 = null;
                            }
                            eCSearchViewModel3.b = text3;
                        }
                    }
                }
                SearchResultParam searchResultParam3 = getMSearchParam().getSearchResultParam();
                if (searchResultParam3 != null) {
                    searchFrom = searchResultParam3.getSearchFrom();
                } else {
                    searchFrom = null;
                }
                if (!Intrinsics.areEqual(searchFrom, "search_words_delete")) {
                    getActivity();
                    ECSearchSugViewModel eCSearchSugViewModelLIZ = C2045007sz.LIZ(this);
                    if (eCSearchSugViewModelLIZ != null) {
                        eCSearchSugViewModelLIZ.b = 1;
                    }
                    ECSearchViewModel eCSearchViewModel4 = this.searchViewModel;
                    if (eCSearchViewModel4 != null) {
                        eCSearchViewModel4.Yk1(ECSearchContentType.SUG, false);
                    }
                }
            }
        }
        C1174620gYz c1174620gYz5 = this.ecSearchEditView;
        if (c1174620gYz5 != null) {
            c1174620gYz5.LJI();
        }
        SearchResultParam searchResultParam4 = getMSearchParam().getSearchResultParam();
        if (searchResultParam4 != null) {
            searchFrom2 = searchResultParam4.getSearchFrom();
        }
        if (!Intrinsics.areEqual(searchFrom2, "search_words_delete")) {
            openKeyBoard();
        }
    }

    public final void openPageResult() {
        boolean z;
        SearchResultParam searchResultParam;
        int iZ80;
        C1175010gZc c1175010gZc;
        ECTabFeedManager eCTabFeedManagerLIZ;
        ECTabFeedManager eCTabFeedManagerLIZ2;
        ECSearchViewModel eCSearchViewModel = this.searchViewModel;
        if (eCSearchViewModel != null && eCSearchViewModel.l) {
            z = true;
        } else {
            z = false;
        }
        DmtEditText editView = null;
        if (z) {
            handleResultCapsule$default(this, false, null, 2, null);
            C1174620gYz c1174620gYz = this.ecSearchEditView;
            if (c1174620gYz != null) {
                c1174620gYz.LIZJ();
            }
            setSoftInputMode(3);
            return;
        }
        dismissKeyBoard();
        ECSearchViewModel eCSearchViewModel2 = this.searchViewModel;
        if (eCSearchViewModel2 != null) {
            searchResultParam = eCSearchViewModel2.i;
        } else {
            searchResultParam = null;
        }
        updateECSearchParam(searchResultParam);
        sendFirstSearchMobEvent(searchResultParam);
        if (searchResultParam != null) {
            String str = searchResultParam.targetTab;
            String keyword = searchResultParam.getKeyword();
            if (keyword != null) {
                System.currentTimeMillis();
                checkAndSaveHistory();
                handleResultCapsule(true, keyword);
                C1174770gZE c1174770gZELIZ = C1174180gYH.LIZ(this);
                if (c1174770gZELIZ != null) {
                    c1174770gZELIZ.LIZIZ = false;
                }
                if (getMECSearchContainerFragment() == null) {
                    if (this.recreateParam == null && !C1179250ggS.LIZJ) {
                        C1179250ggS.LIZJ(getMSearchParam(), getMSearchParam().getTargetTabName(), false);
                    }
                    if (str != null && !TextUtils.isEmpty(str)) {
                        setTargetTab();
                        if (getActivity() != null && (eCTabFeedManagerLIZ2 = C0YNH.LIZ(this)) != null) {
                            eCTabFeedManagerLIZ2.al1().LIZJ();
                        }
                    }
                    createSearchContainerFragment(keyword);
                } else {
                    SearchResultParam searchResultParam2 = getMSearchParam().getSearchResultParam();
                    if (searchResultParam2 == null) {
                        searchResultParam2 = new SearchResultParam();
                    }
                    String targetTabName = getTargetTabName(searchResultParam2);
                    if (getActivity() != null && (eCTabFeedManagerLIZ = C0YNH.LIZ(this)) != null) {
                        iZ80 = eCTabFeedManagerLIZ.z80(targetTabName);
                    } else {
                        iZ80 = -1;
                    }
                    Fragment mECSearchContainerFragment = getMECSearchContainerFragment();
                    if ((mECSearchContainerFragment instanceof C1175010gZc) && (c1175010gZc = (C1175010gZc) mECSearchContainerFragment) != null) {
                        c1175010gZc.xV(iZ80, getMSearchParam());
                        c1175010gZc.AV(iZ80, false);
                    }
                }
            }
        }
        removePageAi();
        C1174620gYz c1174620gYz2 = this.ecSearchEditView;
        if (c1174620gYz2 != null) {
            c1174620gYz2.LIZJ();
        }
        setSoftInputMode(3);
        List<String> list = SearchHintIconStrategy.LIZ;
        C1174620gYz c1174620gYz3 = this.ecSearchEditView;
        if (c1174620gYz3 != null) {
            editView = c1174620gYz3.getEditView();
        }
        SearchHintIconStrategy.LJ(editView);
    }

    public final void openPageSug() {
        ECSearchContentType eCSearchContentType;
        ECSearchContentType eCSearchContentType2;
        DmtEditText editView;
        DmtEditText editView2;
        if (getMSearchSugFragment() == null) {
            try {
                FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction.replace(R.id.gx8, new ECSearchSugFragment(), "sug_fragment");
                Result.m1866constructorimpl(Integer.valueOf(fragmentTransactionBeginTransaction.commitAllowingStateLoss()));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com.ecs5", "oppagsug", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        ECSearchViewModel eCSearchViewModel = this.searchViewModel;
        DmtEditText editView3 = null;
        if (eCSearchViewModel != null) {
            eCSearchContentType = eCSearchViewModel.h;
        } else {
            eCSearchContentType = null;
        }
        if (eCSearchContentType == ECSearchContentType.MIDDLE) {
            SearchEnterParam searchEnterParam = getMSearchParam().getSearchEnterParam();
            if (searchEnterParam != null) {
                C1166260gLV.LIZIZ(searchEnterParam, false);
            }
            C1174620gYz c1174620gYz = this.ecSearchEditView;
            if (c1174620gYz != null && (editView2 = c1174620gYz.getEditView()) != null) {
                int selectionStart = editView2.getSelectionStart();
                C1166290gLY c1166290gLY = C1166260gLV.LIZ;
                if (c1166290gLY != null) {
                    c1166290gLY.LIZLLL(selectionStart);
                }
            }
        }
        ECSearchViewModel eCSearchViewModel2 = this.searchViewModel;
        if (eCSearchViewModel2 != null) {
            eCSearchContentType2 = eCSearchViewModel2.h;
        } else {
            eCSearchContentType2 = null;
        }
        if (eCSearchContentType2 == ECSearchContentType.RESULT) {
            SearchEnterParam searchEnterParam2 = getMSearchParam().getSearchEnterParam();
            if (searchEnterParam2 != null) {
                C1166260gLV.LIZIZ(searchEnterParam2, true);
            }
            C1174620gYz c1174620gYz2 = this.ecSearchEditView;
            if (c1174620gYz2 != null && (editView = c1174620gYz2.getEditView()) != null) {
                int selectionStart2 = editView.getSelectionStart();
                C1166290gLY c1166290gLY2 = C1166260gLV.LIZ;
                if (c1166290gLY2 != null) {
                    c1166290gLY2.LIZLLL(selectionStart2);
                }
            }
            C1166290gLY c1166290gLY3 = C1166260gLV.LIZ;
            if (c1166290gLY3 != null) {
                c1166290gLY3.LJ();
            }
        }
        handleSugCapsule();
        C1174620gYz c1174620gYz3 = this.ecSearchEditView;
        if (c1174620gYz3 != null) {
            c1174620gYz3.LIZLLL();
        }
        setSoftInputMode(5);
        List<String> list = SearchHintIconStrategy.LIZ;
        C1174620gYz c1174620gYz4 = this.ecSearchEditView;
        if (c1174620gYz4 != null) {
            editView3 = c1174620gYz4.getEditView();
        }
        SearchHintIconStrategy.LJ(editView3);
    }

    public final void resetVpWhenDialogCanDrag() {
        C1175010gZc c1175010gZc;
        C1175030gZe c1175030gZe;
        ECSearchParam eCSearchParam;
        int measuredHeight;
        boolean z;
        Integer numValueOf;
        Fragment mECSearchContainerFragment = getMECSearchContainerFragment();
        Integer numValueOf2 = null;
        if ((mECSearchContainerFragment instanceof C1175010gZc) && (c1175010gZc = (C1175010gZc) mECSearchContainerFragment) != null && SearchTabIndexRollbackSwitchSettings.LIZIZ(c1175010gZc.c) && (c1175030gZe = c1175010gZc.f2977m) != null && (eCSearchParam = c1175030gZe.LIZLLL) != null && eCSearchParam.getNonFullConfig() != null) {
            View view = c1175030gZe.LJFF;
            int measuredHeight2 = 0;
            if (view != null && view.getMeasuredHeight() != 0) {
                View view2 = c1175030gZe.LJFF;
                if (view2 != null) {
                    measuredHeight = view2.getMeasuredHeight();
                } else {
                    measuredHeight = 0;
                }
                int iHeight = measuredHeight + c1175030gZe.LJII;
                ViewGroup viewGroup = c1175030gZe.LIZ;
                if (viewGroup != null && viewGroup.getVisibility() == 8) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("resetVpWhenDialogCanDrag tab不可见 rootView ");
                    View view3 = c1175030gZe.LIZIZ;
                    if (view3 != null) {
                        numValueOf2 = Integer.valueOf(view3.getMeasuredHeight());
                    }
                    sb.append(numValueOf2);
                    sb.append(" totalSlideUp ");
                    sb.append(c1175030gZe.LJII);
                    StringBuilderCache.release(sb);
                } else {
                    ViewGroup viewGroup2 = c1175030gZe.LIZ;
                    if (viewGroup2 != null) {
                        measuredHeight2 = viewGroup2.getMeasuredHeight();
                    }
                    iHeight -= measuredHeight2;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("resetVpWhenDialogCanDrag tab可见 rootView ");
                    View view4 = c1175030gZe.LIZIZ;
                    if (view4 != null) {
                        numValueOf = Integer.valueOf(view4.getMeasuredHeight());
                    } else {
                        numValueOf = null;
                    }
                    sb2.append(numValueOf);
                    sb2.append(" tabLayoutContainer ");
                    ViewGroup viewGroup3 = c1175030gZe.LIZ;
                    if (viewGroup3 != null) {
                        numValueOf2 = Integer.valueOf(viewGroup3.getMeasuredHeight());
                    }
                    sb2.append(numValueOf2);
                    sb2.append(" totalSlideUp ");
                    sb2.append(c1175030gZe.LJII);
                    StringBuilderCache.release(sb2);
                }
                View view5 = c1175030gZe.LJ;
                if (view5 != null) {
                    Rect rect = new Rect();
                    if (view5.getVisibility() != 8 && view5.getLocalVisibleRect(rect)) {
                        iHeight -= rect.height();
                    }
                }
                c1175030gZe.LJIIIZ(iHeight);
            }
        }
    }

    private final void initBgScrollManager() {
        ECPropertyManager eCPropertyManager;
        C1174520gYp c1174520gYpCl1;
        ECBgScrollHelper eCBgScrollHelper;
        FragmentActivity fragmentActivity;
        Fragment fragment;
        FragmentActivity fragmentActivity2;
        Fragment fragment2;
        NextLiveData<ECSearchContentType> nextLiveDataZk1;
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        SearchHeaderBackgroundConfig searchHeaderBackgroundConfig = C1174530gYq.e;
        C1174530gYq c1174530gYqLIZ = C1174220gYL.LIZ(this);
        if (c1174530gYqLIZ != null) {
            boolean z = this.enableDragging;
            String enterFrom = getMSearchParam().getEnterFrom();
            String enterFromSecond = getMSearchParam().getEnterFromSecond();
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
            c1174530gYqLIZ.d = z;
            ECBgScrollHelper eCBgScrollHelper2 = null;
            ECPropertyManager eCPropertyManager2 = null;
            eCBgScrollHelper2 = null;
            eCBgScrollHelper2 = null;
            if (!isDetached() && getActivity() != null && (eCPropertyManager = (ECPropertyManager) ViewModelProviders.of(this).get(ECPropertyManager.class)) != null) {
                eCPropertyManager.a = new WeakReference<>(activity);
                eCPropertyManager.c = new WeakReference<>(this);
                WeakReference<FragmentActivity> weakReference = eCPropertyManager.a;
                if (weakReference != null && (fragmentActivity2 = weakReference.get()) != null) {
                    WeakReference<Fragment> weakReference2 = eCPropertyManager.c;
                    if (weakReference2 != null) {
                        fragment2 = weakReference2.get();
                    } else {
                        fragment2 = null;
                    }
                    ECSearchViewModel eCSearchViewModelLIZ = C0YJD.LIZ(fragment2);
                    if (eCSearchViewModelLIZ != null && (nextLiveDataZk1 = eCSearchViewModelLIZ.Zk1()) != null) {
                        nextLiveDataZk1.observe(fragmentActivity2, (androidx.lifecycle.Observer) eCPropertyManager.e.getValue());
                    }
                }
                WeakReference<FragmentActivity> weakReference3 = eCPropertyManager.a;
                if (weakReference3 != null && (fragmentActivity = weakReference3.get()) != null) {
                    WeakReference<Fragment> weakReference4 = eCPropertyManager.c;
                    if (weakReference4 != null) {
                        fragment = weakReference4.get();
                    } else {
                        fragment = null;
                    }
                    ECSearchTabViewModel eCSearchTabViewModelLIZ = C2038507rw.LIZ(fragment);
                    if (eCSearchTabViewModelLIZ != null) {
                        LiveData liveData = (LiveData) eCSearchTabViewModelLIZ.g.getValue();
                        if (liveData != null) {
                            liveData.observe(fragmentActivity, (androidx.lifecycle.Observer) eCPropertyManager.h.getValue());
                        }
                        LiveData liveData2 = (LiveData) eCSearchTabViewModelLIZ.e.getValue();
                        if (liveData2 != null) {
                            liveData2.observe(fragmentActivity, (androidx.lifecycle.Observer) eCPropertyManager.i.getValue());
                        }
                    }
                }
            } else {
                eCPropertyManager = null;
            }
            c1174530gYqLIZ.a = eCPropertyManager;
            if (!isDetached() && getActivity() != null && (eCBgScrollHelper = (ECBgScrollHelper) ViewModelProviders.of(this).get(ECBgScrollHelper.class)) != null) {
                C1174530gYq c1174530gYqLIZ2 = C1174220gYL.LIZ(this);
                if (c1174530gYqLIZ2 != null) {
                    eCPropertyManager2 = c1174530gYqLIZ2.a;
                }
                eCBgScrollHelper.a = eCPropertyManager2;
                if (!isDetached() && getActivity() != null) {
                    ViewModelProviders.of(this).get(ECBgScrollViewModel.class);
                }
                eCBgScrollHelper.b = enterFrom;
                eCBgScrollHelper.c = enterFromSecond;
                eCBgScrollHelper2 = eCBgScrollHelper;
            }
            c1174530gYqLIZ.b = eCBgScrollHelper2;
            if (eCBgScrollHelper2 != null && (c1174520gYpCl1 = eCBgScrollHelper2.cl1()) != null) {
                c1174520gYpCl1.LJFF = this.statusBarContainer;
                c1174520gYpCl1.LJI = this.topGapView;
                c1174520gYpCl1.LJII = this.ecSearchEditView;
                c1174520gYpCl1.LJIIIIZZ = this.headerContentLayout;
                c1174520gYpCl1.LIZ = this.ambientContainer;
                c1174520gYpCl1.LJIILL = this.capsuleAmbientHelper;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x010c A[PHI: r1
      0x010c: PHI (r1v9 X.0gYf) = (r1v8 X.0gYf), (r1v16 X.0gYf) binds: [B:56:0x00fe, B:60:0x010a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void initViewData() {
        /*
            Method dump skipped, instructions count: 411
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.common.ECSearchFragment.initViewData():void");
    }

    private final void setTargetTab() {
        String str;
        String targetTabName;
        SearchEnterParam searchEnterParam;
        String targetTabName2;
        SearchEnterParam searchEnterParam2;
        String targetTabName3;
        String targetTabName4;
        SearchEnterParam searchEnterParam3;
        String targetTabName5;
        String targetTabName6;
        HashSet hashSet = new HashSet();
        String targetTabName7 = null;
        if (CommodityHasMoreTabHelper.saasHasMoreTabs(getMSearchParam().getSearchEnterParam())) {
            SearchEnterParam searchEnterParam4 = getMSearchParam().getSearchEnterParam();
            if (searchEnterParam4 != null) {
                targetTabName5 = searchEnterParam4.getTargetTabName();
            } else {
                targetTabName5 = null;
            }
            C1170250gRw.LIZ = Intrinsics.areEqual(targetTabName5, "ecom_content");
            SearchEnterParam searchEnterParam5 = getMSearchParam().getSearchEnterParam();
            if (searchEnterParam5 != null) {
                targetTabName6 = searchEnterParam5.getTargetTabName();
            } else {
                targetTabName6 = null;
            }
            C1170250gRw.LIZIZ = Intrinsics.areEqual(targetTabName6, "ecom_instant");
            int i = 0;
            str = null;
            for (TabFeedModel tabFeedModel : new C1170250gRw().LIZ()) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                TabFeedModel tabFeedModel2 = tabFeedModel;
                if (i == 0) {
                    str = tabFeedModel2.tabType;
                }
                hashSet.add(tabFeedModel2.tabType);
                i = i2;
            }
        } else {
            str = "goods";
            if (ECSearchEnableFixDefaultLandingTabSettings.LIZ()) {
                ECSearchParam mSearchParam = getMSearchParam();
                if (mSearchParam != null && (searchEnterParam2 = mSearchParam.getSearchEnterParam()) != null) {
                    targetTabName = searchEnterParam2.getTargetTabName();
                } else {
                    targetTabName = null;
                }
                C1170240gRv.LIZIZ = targetTabName;
                ECSearchParam mSearchParam2 = getMSearchParam();
                if (mSearchParam2 != null && (searchEnterParam = mSearchParam2.getSearchEnterParam()) != null && (targetTabName2 = searchEnterParam.getTargetTabName()) != null) {
                    hashSet.add(targetTabName2);
                }
            } else {
                hashSet.add("goods");
            }
        }
        SearchEnterParam searchEnterParam6 = getMSearchParam().getSearchEnterParam();
        if (searchEnterParam6 != null) {
            targetTabName3 = searchEnterParam6.getTargetTabName();
        } else {
            targetTabName3 = null;
        }
        if (!CollectionsKt___CollectionsKt.contains(hashSet, targetTabName3) && (searchEnterParam3 = getMSearchParam().getSearchEnterParam()) != null) {
            if (str == null) {
                str = "";
            }
            searchEnterParam3.setTargetTabName(str);
        }
        String targetTabName8 = getMSearchParam().getTargetTabName();
        SearchEnterParam searchEnterParam7 = getMSearchParam().getSearchEnterParam();
        if (searchEnterParam7 != null) {
            targetTabName4 = searchEnterParam7.getTargetTabName();
        } else {
            targetTabName4 = null;
        }
        if (!Intrinsics.areEqual(targetTabName8, targetTabName4)) {
            ECSearchParam mSearchParam3 = getMSearchParam();
            SearchEnterParam searchEnterParam8 = getMSearchParam().getSearchEnterParam();
            if (searchEnterParam8 != null) {
                targetTabName7 = searchEnterParam8.getTargetTabName();
            }
            mSearchParam3.setTargetTabName(targetTabName7);
        }
    }

    @Override // X.C08PC
    public boolean onBackClick() {
        ECSearchContentType value;
        ECSearchContentType value2;
        ECSearchContentType eCSearchContentType;
        NextLiveData<ECSearchContentType> nextLiveDataZk1;
        String searchFrom;
        ECSearchContentType eCSearchContentType2;
        List<C1166310gLa> listLIZJ;
        List<C1166310gLa> listLIZIZ;
        ECSearchContentType eCSearchContentType3;
        LiveData liveData;
        LiveData liveData2;
        NextLiveData<ECSearchContentType> nextLiveDataZk12;
        Fragment mAiSearchResultFragment;
        if (getMAiSearchResultFragment() != null && (mAiSearchResultFragment = getMAiSearchResultFragment()) != null && !mAiSearchResultFragment.isDetached()) {
            onAiPageBackClick();
            return true;
        }
        if (needShowSuspensionItems()) {
            return true;
        }
        ECSearchViewModel eCSearchViewModel = this.searchViewModel;
        ECSearchContentType eCSearchContentType4 = null;
        ECSearchContentType eCSearchContentType5 = null;
        String keyword = null;
        if (eCSearchViewModel != null && (nextLiveDataZk12 = eCSearchViewModel.Zk1()) != null) {
            value = nextLiveDataZk12.getValue();
        } else {
            value = null;
        }
        ECSearchContentType eCSearchContentType6 = ECSearchContentType.RESULT;
        if (value == eCSearchContentType6) {
            if (interceptBack()) {
                ECSearchViewModel eCSearchViewModel2 = this.searchViewModel;
                if (eCSearchViewModel2 != null && (liveData2 = (LiveData) eCSearchViewModel2.f.getValue()) != null) {
                    liveData2.setValue("intercept-back");
                }
                return true;
            }
            ECSearchViewModel eCSearchViewModel3 = this.searchViewModel;
            if (eCSearchViewModel3 != null && (liveData = (LiveData) eCSearchViewModel3.f.getValue()) != null) {
                liveData.setValue("back");
            }
            if (getMSearchParam().getNeedBack2Origin()) {
                C06UG c06ug = this.backListener;
                if (c06ug != null) {
                    c06ug.back(true);
                }
                return true;
            }
            ECSearchViewModel eCSearchViewModel4 = this.searchViewModel;
            if (eCSearchViewModel4 != null && eCSearchViewModel4.l) {
                clearKeyword();
                removePageAi();
                ECSearchViewModel eCSearchViewModel5 = this.searchViewModel;
                if (eCSearchViewModel5 != null) {
                    eCSearchViewModel5.Yk1(ECSearchContentType.MIDDLE, false);
                }
                return true;
            }
            SearchResultParam searchResultParam = getMSearchParam().getSearchResultParam();
            if (searchResultParam != null) {
                searchFrom = searchResultParam.getSearchFrom();
            } else {
                searchFrom = null;
            }
            ECSearchViewModel eCSearchViewModel6 = this.searchViewModel;
            if (eCSearchViewModel6 != null) {
                eCSearchContentType2 = eCSearchViewModel6.h;
            } else {
                eCSearchContentType2 = null;
            }
            ECSearchContentType eCSearchContentType7 = ECSearchContentType.SUG;
            if (eCSearchContentType2 != eCSearchContentType7 && !Intrinsics.areEqual(searchFrom, "normal_search")) {
                ECSearchViewModel eCSearchViewModel7 = this.searchViewModel;
                if (eCSearchViewModel7 != null) {
                    eCSearchContentType3 = eCSearchViewModel7.h;
                } else {
                    eCSearchContentType3 = null;
                }
                ECSearchContentType eCSearchContentType8 = ECSearchContentType.MIDDLE;
                if (eCSearchContentType3 != eCSearchContentType8) {
                    if (eCSearchViewModel7 != null) {
                        eCSearchContentType5 = eCSearchViewModel7.h;
                    }
                    if (eCSearchContentType5 != eCSearchContentType6) {
                        C06UG c06ug2 = this.backListener;
                        if (c06ug2 != null) {
                            c06ug2.back(true);
                        }
                        return false;
                    }
                }
                clearKeyword();
                removePageAi();
                ECSearchViewModel eCSearchViewModel8 = this.searchViewModel;
                if (eCSearchViewModel8 != null) {
                    eCSearchViewModel8.Yk1(eCSearchContentType8, false);
                }
                return true;
            }
            C1166290gLY c1166290gLY = C1166260gLV.LIZ;
            if (c1166290gLY != null && (listLIZIZ = c1166290gLY.LIZIZ()) != null) {
                listLIZIZ.clear();
            }
            C1166290gLY c1166290gLY2 = C1166260gLV.LIZ;
            if (c1166290gLY2 != null && (listLIZJ = c1166290gLY2.LIZJ()) != null) {
                listLIZJ.clear();
            }
            SearchEnterParam searchEnterParam = getMSearchParam().getSearchEnterParam();
            if (searchEnterParam != null) {
                C1166260gLV.LIZIZ(searchEnterParam, true);
            }
            C1166290gLY c1166290gLY3 = C1166260gLV.LIZ;
            if (c1166290gLY3 != null) {
                c1166290gLY3.LJ();
            }
            getActivity();
            ECSearchSugViewModel eCSearchSugViewModelLIZ = C2045007sz.LIZ(this);
            if (eCSearchSugViewModelLIZ != null) {
                eCSearchSugViewModelLIZ.b = 2;
            }
            ECSearchViewModel eCSearchViewModel9 = this.searchViewModel;
            if (eCSearchViewModel9 != null) {
                SearchResultParam searchResultParam2 = getMSearchParam().getSearchResultParam();
                if (searchResultParam2 != null) {
                    keyword = searchResultParam2.getKeyword();
                }
                eCSearchViewModel9.b = keyword;
            }
            removePageAi();
            ECSearchViewModel eCSearchViewModel10 = this.searchViewModel;
            if (eCSearchViewModel10 != null) {
                eCSearchViewModel10.Yk1(eCSearchContentType7, true);
            }
            C1174620gYz c1174620gYz = this.ecSearchEditView;
            if (c1174620gYz != null) {
                c1174620gYz.requestFocus();
            }
            openKeyBoard();
            return true;
        }
        ECSearchViewModel eCSearchViewModel11 = this.searchViewModel;
        if (eCSearchViewModel11 != null && (nextLiveDataZk1 = eCSearchViewModel11.Zk1()) != null) {
            value2 = nextLiveDataZk1.getValue();
        } else {
            value2 = null;
        }
        if (value2 == ECSearchContentType.SUG) {
            ECSearchViewModel eCSearchViewModel12 = this.searchViewModel;
            if (eCSearchViewModel12 != null) {
                if (eCSearchViewModel12.k) {
                    dismissKeyBoard();
                    clearKeyword();
                    C1174620gYz c1174620gYz2 = this.ecSearchEditView;
                    if (c1174620gYz2 != null) {
                        c1174620gYz2.LJI();
                    }
                    ECSearchViewModel eCSearchViewModel13 = this.searchViewModel;
                    if (eCSearchViewModel13 != null) {
                        eCSearchViewModel13.Yk1(ECSearchContentType.MIDDLE, false);
                    }
                    return true;
                }
                eCSearchContentType = eCSearchViewModel12.h;
            } else {
                eCSearchContentType = null;
            }
            if (eCSearchContentType == eCSearchContentType6) {
                if (eCSearchViewModel12 != null) {
                    eCSearchViewModel12.Yk1(eCSearchContentType6, true);
                }
                dismissKeyBoard();
                return true;
            }
            if (eCSearchViewModel12 != null) {
                eCSearchContentType4 = eCSearchViewModel12.h;
            }
            ECSearchContentType eCSearchContentType9 = ECSearchContentType.MIDDLE;
            if (eCSearchContentType4 == eCSearchContentType9) {
                dismissKeyBoard();
                clearKeyword();
                C1174620gYz c1174620gYz3 = this.ecSearchEditView;
                if (c1174620gYz3 != null) {
                    c1174620gYz3.LJI();
                }
                ECSearchViewModel eCSearchViewModel14 = this.searchViewModel;
                if (eCSearchViewModel14 != null) {
                    eCSearchViewModel14.Yk1(eCSearchContentType9, false);
                }
                return true;
            }
        }
        dismissKeyBoard();
        clearKeyword();
        C06UG c06ug3 = this.backListener;
        if (c06ug3 != null) {
            c06ug3.back(true);
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iHashCode;
        int iHashCode2;
        Fragment fragment;
        Integer numValueOf;
        Object objPollLast;
        Fragment fragment2;
        super.onDestroy();
        ECTabFeedManager eCTabFeedManagerLIZ = C0YNH.LIZ(this);
        String enterSearchFrom = null;
        if (eCTabFeedManagerLIZ != null) {
            eCTabFeedManagerLIZ.al1().LIZIZ = null;
            C1174230gYM c1174230gYM = (C1174230gYM) eCTabFeedManagerLIZ.b.getValue();
            ((ConcurrentHashMap) c1174230gYM.LIZ.LIZ).clear();
            ((ConcurrentHashMap) c1174230gYM.LIZIZ).clear();
        }
        C1174180gYH.LIZ.remove(Integer.valueOf(hashCode()));
        try {
            LinkedList<WeakReference<Fragment>> linkedList = C1174180gYH.LIZIZ;
            WeakReference<Fragment> weakReferencePeekLast = linkedList.peekLast();
            if (weakReferencePeekLast != null) {
                fragment = weakReferencePeekLast.get();
            } else {
                fragment = null;
            }
            if (Intrinsics.areEqual(fragment, this)) {
                objPollLast = linkedList.pollLast();
            } else {
                StringBuilder sb = new StringBuilder("Error: stack error: stack last value (");
                WeakReference<Fragment> weakReferencePeekLast2 = linkedList.peekLast();
                if (weakReferencePeekLast2 != null && (fragment2 = weakReferencePeekLast2.get()) != null) {
                    numValueOf = Integer.valueOf(fragment2.hashCode());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(" != fragment.hashcode (");
                sb.append(hashCode());
                Logger.e("ECSearchFragmentManager", sb.toString());
                int size = linkedList.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        break;
                    }
                    LinkedList<WeakReference<Fragment>> linkedList2 = C1174180gYH.LIZIZ;
                    if (Intrinsics.areEqual(this, linkedList2.get(i).get())) {
                        linkedList2.remove(i);
                        break;
                    }
                    i++;
                }
                objPollLast = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(objPollLast);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com.ut.ecs99", "remins1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        C0YVE.LIZ(this);
        C876030YIc.LIZ.LIZ(hashCode());
        EventBusWrapper.unregister(this);
        CollectionsKt__MutableCollectionsKt.removeLastOrNull(C1174310gYU.LIZ);
        C1179250ggS.LIZJ = false;
        ECSearchContext.LIZIZ = 0;
        ((HashMap) C1179250ggS.LIZ).clear();
        C0OLX.LIZIZ = false;
        C0Z5C.LIZ.clear();
        ISearchBusinessService searchBusinessService = getSearchBusinessService();
        if (searchBusinessService != null) {
            searchBusinessService.LJIJJLI(getActivity());
        }
        ISearchBusinessService searchBusinessService2 = getSearchBusinessService();
        if (searchBusinessService2 != null) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                iHashCode2 = activity.hashCode();
            } else {
                iHashCode2 = 0;
            }
            searchBusinessService2.clearSearchResultActivityInfo(iHashCode2);
        }
        if (this.isCloseEventRegistered) {
            EventCenter.unregisterJsEventSubscriber("ecom_search_float_close_event", this.jsCloseEventSubscriber);
            this.isCloseEventRegistered = false;
        }
        EventCenter.unregisterJsEventSubscriber("ec_search_fetch_page_type_event", this.jsFetchPageTypeEventSubscriber);
        EventCenter.unregisterJsEventSubscriber("ecomSearchGetMoreButtonCenterCoordinates", this.jsGetMoreButtonCenterCoordinates);
        this.pageStyleType = -1;
        if (SearchRecommendCardStrategy.LIZ() != 0) {
            EventCenter.unregisterJsEventSubscriber("ecom_trade_pay_success_page_event", C1170930gT2.LIZJ);
        }
        C1182520glj c1182520glj = C1182520glj.LIZ;
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            iHashCode = activity2.hashCode();
        } else {
            iHashCode = 0;
        }
        C1182570glo c1182570glo = C1182520glj.LIZJ;
        c1182570glo.LIZ = null;
        Iterator it = ((LinkedHashMap) c1182570glo.LIZIZ).entrySet().iterator();
        while (it.hasNext()) {
            String str = (String) ((Map.Entry) it.next()).getKey();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(iHashCode);
            sb2.append('#');
            if (StringsKt__StringsJVMKt.startsWith$default(str, StringBuilderCache.release(sb2), false, 2, null)) {
                it.remove();
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.startTime;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParamIfNotNull("EVENT_ORIGIN_FEATURE", "TEMAI");
        SearchEnterParam searchEnterParam = getMSearchParam().getSearchEnterParam();
        if (searchEnterParam != null) {
            enterSearchFrom = searchEnterParam.getEnterSearchFrom();
        }
        eventMapBuilderNewBuilder.appendParamIfNotNull("enter_from", enterSearchFrom);
        eventMapBuilderNewBuilder.appendParamIfNotNull("page_type", String.valueOf(getMSearchParam().getPageType()));
        eventMapBuilderNewBuilder.appendParamIfNotNull("duration", String.valueOf(jCurrentTimeMillis));
        eventMapBuilderNewBuilder.appendParamIfNotNull("gd_label", getMSearchParam().getGdLabel());
        eventMapBuilderNewBuilder.appendParamIfNotNull("is_saas", ProfileManager.VERSION);
        eventMapBuilderNewBuilder.appendParamIfNotNull("words_source", getWordsSource());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("exit_search", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.search.common.ECSearchFragment", "com.ss.android.ugc.aweme.search.common.ECSearchFragment", "onDestroy", "()V", "0");
        VosComponent vosComponent = this.vosComponent;
        if (vosComponent != null) {
            VosAsrModule vosAsrModule = vosComponent.LJFF;
            if (vosAsrModule != null) {
                if (vosAsrModule.LIZIZ) {
                    vosAsrModule.LIZIZ().LIZJ.quitSafely();
                }
                if (vosAsrModule.LIZJ) {
                    AsrRecorder asrRecorderLIZJ = vosAsrModule.LIZJ();
                    asrRecorderLIZJ.LJIIZILJ = true;
                    TransmitHandler transmitHandler = asrRecorderLIZJ.LJIILIIL;
                    if (transmitHandler != null) {
                        transmitHandler.post(new RunnableC1173870gXm(asrRecorderLIZJ));
                    }
                }
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("asrModule");
            }
            QmiHandler.removeCallbacks2(vosComponent.LJI, vosComponent.LJIIL);
            QmiHandler.removeCallbacks2(vosComponent.LJI, vosComponent.LJIILIIL);
        }
    }

    public final void setPageStyleType(int i) {
        this.pageStyleType = i;
    }

    public final void setRecreateParam(RecreateParam recreateParam) {
        this.recreateParam = recreateParam;
    }

    public final void setSearchBackListener(C06UG c06ug) {
        this.backListener = c06ug;
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
    }

    @Override // X.C08PC
    public void onPageUpdate(String pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
    }

    public final void setMSearchParam(ECSearchParam eCSearchParam) {
        Intrinsics.checkNotNullParameter(eCSearchParam, "<set-?>");
        this.mSearchParam = eCSearchParam;
    }

    private final void setSoftInputMode(int i) {
        Window window;
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            window.setSoftInputMode(i);
        }
    }

    @Subscribe
    public final void onECSuspensionItemsEvent(C1174360gYZ suspensionItemsEvent) {
        Intrinsics.checkNotNullParameter(suspensionItemsEvent, "suspensionItemsEvent");
        if (!this.isViewCreated) {
            return;
        }
        this.suspensionItemsSection = suspensionItemsEvent.LIZ;
    }

    public final void openVoiceSearch(SearchResultParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        C1172860gW9.LIZJ("open_voice_search", "ECSearchFragment");
        ECSearchViewModel eCSearchViewModel = this.searchViewModel;
        if (eCSearchViewModel != null) {
            eCSearchViewModel.al1(param);
        }
    }

    @Subscribe
    public final void onSearchCorrectEvent(C0ZBA searchCorrectEvent) {
        Intrinsics.checkNotNullParameter(searchCorrectEvent, "searchCorrectEvent");
        if (!this.isViewCreated) {
            return;
        }
        SearchResultParam searchResultParam = new SearchResultParam();
        searchResultParam.setKeyword(searchCorrectEvent.LIZ);
        searchResultParam.setNeedCorrect(0);
        searchResultParam.setSearchFrom("correct_word");
        ECSearchViewModel eCSearchViewModel = this.searchViewModel;
        if (eCSearchViewModel != null) {
            Intrinsics.checkNotNull(searchResultParam);
            eCSearchViewModel.al1(searchResultParam);
        }
    }

    public final void sendEcomToolShowMob(ECSearchContentType eCSearchContentType) {
        if (eCSearchContentType == ECSearchContentType.RESULT) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParamIfNotNull("btm", "c85765.d817327");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("ecom_module_view", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.search.common.ECSearchFragment", "com.ss.android.ugc.aweme.search.common.ECSearchFragment", "sendEcomToolShowMob", "(Lcom/ss/android/ugc/aweme/search/common/utils/ECSearchContentType;)V", "0");
        }
    }

    public final void updateECSearchParam(SearchResultParam searchResultParam) {
        String str;
        getMSearchParam().setSearchResultParam(searchResultParam);
        ECSearchParam mSearchParam = getMSearchParam();
        String keyword = null;
        if (searchResultParam != null) {
            keyword = searchResultParam.getKeyword();
        }
        mSearchParam.setKeyword(keyword);
        SearchResultParam searchResultParam2 = getMSearchParam().getSearchResultParam();
        if (searchResultParam2 != null && (str = searchResultParam2.targetTab) != null && !TextUtils.isEmpty(str)) {
            SearchEnterParam searchEnterParam = getMSearchParam().getSearchEnterParam();
            if (searchEnterParam != null) {
                searchEnterParam.setTargetTabName(str);
            }
            getMSearchParam().setTargetTabName(str);
        }
    }

    private final void createSearchContainerFragment(String str) {
        ECSearchParam mSearchParam = getMSearchParam();
        mSearchParam.setKeyword(str);
        Bundle bundle = new Bundle();
        bundle.putSerializable("result_param", mSearchParam);
        C1175010gZc c1175010gZc = new C1175010gZc();
        c1175010gZc.setArguments(bundle);
        C1179110ggE.LIZIZ("openSearch: createSearchContainerFragment");
        try {
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.replace(R.id.gx7, c1175010gZc, "result_fragment");
            Result.m1866constructorimpl(Integer.valueOf(fragmentTransactionBeginTransaction.commitAllowingStateLoss()));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com.ecs5", "cseacon4fr", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    private final void processNpthTag(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != -1340212393) {
            if (iHashCode != 1046116283) {
                if (iHashCode == 1463983852 && str.equals("onResume") && !this.isAlreadyAddTag) {
                    C1214260hav.LIZ(getContext(), "saas_search", true);
                    return;
                }
                return;
            }
            if (!str.equals("onCreate")) {
                return;
            }
            C1214260hav.LIZ(getContext(), "saas_search", true);
            this.isAlreadyAddTag = true;
            return;
        }
        if (!str.equals("onPause")) {
            return;
        }
        this.isAlreadyAddTag = false;
        C1214260hav.LIZ(getContext(), "saas_search", false);
    }

    private final void sendFirstSearchMobEvent(SearchResultParam searchResultParam) {
        String searchFrom;
        if (searchResultParam != null) {
            searchFrom = searchResultParam.getSearchFrom();
        } else {
            searchFrom = null;
        }
        if (Intrinsics.areEqual(searchFrom, "normal_search") && getMECSearchContainerFragment() == null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParamIfNotNull("search_keyword", getMSearchParam().getKeyword());
            eventMapBuilderNewBuilder.appendParamIfNotNull("duration", String.valueOf(System.currentTimeMillis() - this.mLastKeywordInBarTime));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("first_normal_search_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.search.common.ECSearchFragment", "com.ss.android.ugc.aweme.search.common.ECSearchFragment", "sendFirstSearchMobEvent", "(Lcom/ss/android/ugc/aweme/search/model/SearchResultParam;)V", "0");
        }
    }

    public final boolean handleTouchEvent(MotionEvent motionEvent) {
        DmtEditText editView;
        ECSearchContentType value;
        NextLiveData<ECSearchContentType> nextLiveDataZk1;
        C1175010gZc c1175010gZc;
        C1175040gZf c1175040gZf;
        C1174620gYz c1174620gYz = this.ecSearchEditView;
        if (c1174620gYz == null || (editView = c1174620gYz.getEditView()) == null) {
            return false;
        }
        if (C1174280gYR.LIZ() && (c1175010gZc = (C1175010gZc) getContainerFragment()) != null && (c1175040gZf = c1175010gZc.n) != null) {
            c1175040gZf.LIZLLL();
        }
        ECSearchViewModel eCSearchViewModel = this.searchViewModel;
        if (eCSearchViewModel != null && (nextLiveDataZk1 = eCSearchViewModel.Zk1()) != null) {
            value = nextLiveDataZk1.getValue();
        } else {
            value = null;
        }
        if (value != ECSearchContentType.RESULT) {
            return false;
        }
        editView.onTouchEvent(motionEvent);
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 3 && this.hasSpanClicked) {
                    this.hasSpanClicked = false;
                }
                return false;
            }
            if (!this.hasSpanClicked) {
                return false;
            }
            this.hasSpanClicked = false;
            return true;
        }
        CharacterStyle characterStyleLIZ = C1209850hTo.LIZ(motionEvent, editView, ClickableSpan.class);
        CharacterStyle characterStyleLIZ2 = C1209850hTo.LIZ(motionEvent, editView, C1195900h7J.class);
        if (characterStyleLIZ == null && characterStyleLIZ2 == null) {
            return false;
        }
        this.hasSpanClicked = true;
        return true;
    }

    @Override // X.C08PC
    public void onQueryWordChanged(String str) {
        String enterFrom;
        ECSearchParam mSearchParam = getMSearchParam();
        if (mSearchParam == null || (enterFrom = mSearchParam.getEnterFrom()) == null) {
            enterFrom = "";
        }
        if (C447601hv.LIZ(enterFrom)) {
            ECSearchViewModel eCSearchViewModel = this.searchViewModel;
            if (eCSearchViewModel != null) {
                eCSearchViewModel.Yk1(ECSearchContentType.MIDDLE, false);
                return;
            }
            return;
        }
        ECSearchViewModel eCSearchViewModel2 = this.searchViewModel;
        if (eCSearchViewModel2 != null) {
            eCSearchViewModel2.b = str;
        }
        this.mLastKeywordInBarTime = System.currentTimeMillis();
        getActivity();
        ECSearchSugViewModel eCSearchSugViewModelLIZ = C2045007sz.LIZ(this);
        if (eCSearchSugViewModelLIZ != null) {
            eCSearchSugViewModelLIZ.b = 3;
        }
        ECSearchViewModel eCSearchViewModel3 = this.searchViewModel;
        if (eCSearchViewModel3 == null) {
            return;
        }
        eCSearchViewModel3.Yk1(ECSearchContentType.SUG, false);
    }

    @Override // X.C0OBK
    public void searchHistory(String keyword) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        if (!StringsKt__StringsKt.isBlank(keyword)) {
            ECSearchViewModel eCSearchViewModel = this.searchViewModel;
            if (eCSearchViewModel != null) {
                eCSearchViewModel.cl1(keyword, false);
            }
            dismissKeyBoard();
            getMSearchParam().setKeyword(keyword);
            SearchResultParam searchResultParam = getMSearchParam().getSearchResultParam();
            if (searchResultParam != null) {
                searchResultParam.setKeyword(keyword);
            }
            SearchResultParam searchResultParam2 = getMSearchParam().getSearchResultParam();
            if (searchResultParam2 != null) {
                searchResultParam2.setSearchFrom("search_history");
            }
            ECSearchViewModel eCSearchViewModel2 = this.searchViewModel;
            if (eCSearchViewModel2 != null) {
                eCSearchViewModel2.i = getMSearchParam().getSearchResultParam();
            }
            C1182480glf.LJI(C1182480glf.LIZ, 4, null, null, 6);
            ECSearchViewModel eCSearchViewModel3 = this.searchViewModel;
            if (eCSearchViewModel3 != null) {
                eCSearchViewModel3.Yk1(ECSearchContentType.RESULT, false);
            }
            if (getMSearchMiddleFragment() instanceof ECSearchMiddleFragment) {
                Fragment mSearchMiddleFragment = getMSearchMiddleFragment();
                Intrinsics.checkNotNull(mSearchMiddleFragment, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.common.ECSearchMiddleFragment");
                ECSearchMiddleFragment eCSearchMiddleFragment = (ECSearchMiddleFragment) mSearchMiddleFragment;
                eCSearchMiddleFragment.getClass();
                ((ECSearchHistoryViewModel) eCSearchMiddleFragment.k.getValue()).f.setValue(keyword);
            }
        }
    }

    public final void updateEditActionConfigForAddress(AddressComponent addressComponent) {
        C1174620gYz c1174620gYz;
        ECSearchContentType value;
        NextLiveData<ECSearchContentType> nextLiveDataZk1;
        String text = addressComponent.getText();
        String schema = addressComponent.getSchema();
        if (StringExtKt.isNotNullOrEmpty(text) && StringExtKt.isNotNullOrEmpty(schema) && (c1174620gYz = this.ecSearchEditView) != null && !c1174620gYz.LJII(text)) {
            C1174670gZ4 c1174670gZ4 = new C1174670gZ4("text", schema, null, null, new C1174680gZ5(text, "#161823", Integer.valueOf(R.drawable.__res_0x7f081ba5), Integer.valueOf(R.drawable.__res_0x7f081ba6)));
            C1174620gYz c1174620gYz2 = this.ecSearchEditView;
            if (c1174620gYz2 != null) {
                ECSearchViewModel eCSearchViewModel = this.searchViewModel;
                if (eCSearchViewModel != null && (nextLiveDataZk1 = eCSearchViewModel.Zk1()) != null) {
                    value = nextLiveDataZk1.getValue();
                } else {
                    value = null;
                }
                c1174620gYz2.LJIIIZ(c1174670gZ4, value);
            }
        }
    }

    public final void updateEditActionConfigForEcomTool(C1181970gkq c1181970gkq) {
        NextLiveData<ECSearchContentType> nextLiveDataZk1;
        NextLiveData<ECSearchContentType> nextLiveDataZk12;
        NextLiveData<ECSearchContentType> nextLiveDataZk13;
        String strLIZ = c1181970gkq.LIZ();
        if (strLIZ == null) {
            return;
        }
        ECSearchContentType value = null;
        ECSearchContentType value2 = null;
        C964810b6a c964810b6a = new C964810b6a(null, 24, 24);
        c964810b6a.LIZLLL = Integer.valueOf(R.drawable.__res_0x7f0854df);
        c964810b6a.LJ = new ALambdaS149S1100000_24(strLIZ, this, 8);
        C1174670gZ4 c1174670gZ4 = new C1174670gZ4("icon", strLIZ, null, c964810b6a, null);
        ECSearchViewModel eCSearchViewModel = this.searchViewModel;
        if (eCSearchViewModel != null && (nextLiveDataZk13 = eCSearchViewModel.Zk1()) != null) {
            nextLiveDataZk13.observe(this, new C1322104zg(new ALambdaS910S0100000_26(this, 391)));
        }
        ECSearchViewModel eCSearchViewModel2 = this.searchViewModel;
        if (eCSearchViewModel2 != null && (nextLiveDataZk12 = eCSearchViewModel2.Zk1()) != null) {
            value = nextLiveDataZk12.getValue();
        }
        sendEcomToolShowMob(value);
        C1174620gYz c1174620gYz = this.ecSearchEditView;
        if (c1174620gYz != null) {
            ECSearchViewModel eCSearchViewModel3 = this.searchViewModel;
            if (eCSearchViewModel3 != null && (nextLiveDataZk1 = eCSearchViewModel3.Zk1()) != null) {
                value2 = nextLiveDataZk1.getValue();
            }
            c1174620gYz.LJIIIZ(c1174670gZ4, value2);
        }
    }

    private final String getTargetTabName(SearchResultParam searchResultParam) {
        TabFeedModel tabFeedModelYk1;
        String tabType;
        NextLiveData<Integer> nextLiveDataYk1;
        Integer value;
        ECTabFeedManager eCTabFeedManagerLIZ;
        TabFeedModel tabFeedModelYk12;
        String str;
        ECTabFeedManager eCTabFeedManagerLIZ2;
        if (getActivity() != null) {
            if (!TextUtils.isEmpty(searchResultParam.targetTab) && SearchTargetTabLandingSettings.isOpen() && (eCTabFeedManagerLIZ2 = C0YNH.LIZ(this)) != null) {
                String targetTab = searchResultParam.targetTab;
                Intrinsics.checkNotNullExpressionValue(targetTab, "targetTab");
                if (eCTabFeedManagerLIZ2.z80(targetTab) >= 0) {
                    String targetTab2 = searchResultParam.targetTab;
                    Intrinsics.checkNotNullExpressionValue(targetTab2, "targetTab");
                    return targetTab2;
                }
            }
            int iIntValue = 0;
            if (CommodityHasMoreTabHelper.saasHasMoreTabs(getMSearchParam().getSearchEnterParam()) && (((Intrinsics.areEqual(searchResultParam.getSearchFrom(), "recom_search") && !SearchTargetTabLandingSettings.isOpen()) || searchResultParam.isOpenNewSearchContainer() || Intrinsics.areEqual(searchResultParam.getSearchFrom(), "default_search_keyword")) && (eCTabFeedManagerLIZ = C0YNH.LIZ(this)) != null && (tabFeedModelYk12 = eCTabFeedManagerLIZ.Yk1(0)) != null && (str = tabFeedModelYk12.tabType) != null)) {
                return str;
            }
            ECSearchTabViewModel eCSearchTabViewModelLIZ = C2038507rw.LIZ(this);
            if (eCSearchTabViewModelLIZ != null && (nextLiveDataYk1 = eCSearchTabViewModelLIZ.Yk1()) != null && (value = nextLiveDataYk1.getValue()) != null) {
                iIntValue = value.intValue();
            }
            ECTabFeedManager eCTabFeedManagerLIZ3 = C0YNH.LIZ(this);
            if (eCTabFeedManagerLIZ3 != null && (tabFeedModelYk1 = eCTabFeedManagerLIZ3.Yk1(iIntValue)) != null && (tabType = tabFeedModelYk1.getTabType()) != null) {
                return tabType;
            }
        }
        return "";
    }

    private final void initViews(View view) {
        this.statusBarContainer = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y0c);
        this.dragIndicatorBar = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gie);
        this.topGapView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0u__res_0x7f0aaecf);
        this.headerContentLayout = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kk9);
        addSearchEditView();
        this.ambientContainer = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.alb);
        this.ecSearchTitleLayout = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gq7);
        this.ecSearchTitle = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gq6);
        this.ecSearchClose = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gq3);
        this.sugContainer = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gx8);
        this.middleContainer = (DispatchFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gx6);
        this.resultContainer = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gx7);
        this.ecSearchRootLayout = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gq4);
        this.aiContainer = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gq__res_0x7f0a2fb5);
    }

    public final void handleScanClick(String str) {
        ECSearchContentType value;
        NextLiveData<ECSearchContentType> nextLiveDataZk1;
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getContext(), "//aweme/scan");
        smartRouteBuildRoute.withParam("finishAfterScan", false);
        smartRouteBuildRoute.withParam("scan_fragment_tags", "2");
        smartRouteBuildRoute.withParam("enter_from", "discovery");
        smartRouteBuildRoute.withParam("search_from", getMSearchParam().getEnterMethod());
        smartRouteBuildRoute.withParam("enter_from_second", getMSearchParam().getEnterFromSecond());
        smartRouteBuildRoute.withParam("previous_page", getMSearchParam().getPreviousPage());
        smartRouteBuildRoute.withParam("enable_goods_scan", ProfileManager.VERSION);
        smartRouteBuildRoute.withParam("scan_type", "0");
        String ecomSceneId = getMSearchParam().getEcomSceneId();
        if (ecomSceneId == null) {
            ecomSceneId = "";
        }
        smartRouteBuildRoute.withParam("ecom_scene_id", ecomSceneId);
        String scanPageParams = getScanPageParams();
        if (scanPageParams != null) {
            smartRouteBuildRoute.withParam("search_scan_params", scanPageParams);
        }
        if (str != null) {
            smartRouteBuildRoute.withParam("source_btm_token", str);
        }
        ECSearchViewModel eCSearchViewModel = this.searchViewModel;
        if (eCSearchViewModel != null && (nextLiveDataZk1 = eCSearchViewModel.Zk1()) != null) {
            value = nextLiveDataZk1.getValue();
        } else {
            value = null;
        }
        if (value == ECSearchContentType.RESULT) {
            smartRouteBuildRoute.open();
        } else {
            smartRouteBuildRoute.open(10010);
        }
    }

    public final void onPageChanged(ECSearchContentType eCSearchContentType) {
        C1175040gZf c1175040gZf;
        ECSearchResultListPresenter eCSearchResultListPresenter;
        RecyclerView recyclerView;
        C1174450gYi c1174450gYi;
        C1175040gZf c1175040gZf2;
        C1175040gZf c1175040gZf3;
        ECSearchResultListPresenter eCSearchResultListPresenter2;
        RecyclerView recyclerView2;
        C1174450gYi c1174450gYi2;
        C1175040gZf c1175040gZf4;
        if (eCSearchContentType == ECSearchContentType.RESULT) {
            ILegouGoldBoosterBizService iLegouGoldBoosterBizService = ILegouGoldBoosterBizService.Companion.get();
            if (iLegouGoldBoosterBizService != null) {
                iLegouGoldBoosterBizService.setSearchResultPageShowState(getActivity(), true);
            }
            VosComponent vosComponent = this.vosComponent;
            if (vosComponent != null) {
                vosComponent.LJI("enter result");
            }
        }
        if (eCSearchContentType == ECSearchContentType.MIDDLE) {
            if (!C0Z5C.LIZ.isEmpty()) {
                C0Z5C.LIZIZ(false);
            }
            if (C1174280gYR.LIZ()) {
                C1175010gZc c1175010gZc = (C1175010gZc) getContainerFragment();
                if (c1175010gZc != null && (c1175040gZf4 = c1175010gZc.n) != null) {
                    c1175040gZf4.LIZLLL();
                }
                C1175010gZc c1175010gZc2 = (C1175010gZc) getContainerFragment();
                if (c1175010gZc2 != null && (c1174450gYi2 = c1175010gZc2.f) != null) {
                    c1174450gYi2.LIZ();
                }
                C1175010gZc c1175010gZc3 = (C1175010gZc) getContainerFragment();
                if (c1175010gZc3 != null) {
                    Fragment fragmentUV = c1175010gZc3.uV();
                    if ((fragmentUV instanceof ECSearchResultFragment) && (eCSearchResultListPresenter2 = ((ECSearchResultFragment) fragmentUV).z) != null && (recyclerView2 = eCSearchResultListPresenter2.b) != null) {
                        recyclerView2.stopScroll();
                    }
                }
                C1175010gZc c1175010gZc4 = (C1175010gZc) getContainerFragment();
                if (c1175010gZc4 != null && (c1175040gZf3 = c1175010gZc4.n) != null) {
                    c1175040gZf3.LJFF = false;
                }
            }
        }
        if (eCSearchContentType == ECSearchContentType.SUG) {
            VosComponent vosComponent2 = this.vosComponent;
            if (vosComponent2 != null) {
                vosComponent2.LJI("enter sug");
            }
            if (C1174280gYR.LIZ()) {
                C1175010gZc c1175010gZc5 = (C1175010gZc) getContainerFragment();
                if (c1175010gZc5 != null && (c1175040gZf2 = c1175010gZc5.n) != null) {
                    c1175040gZf2.LIZLLL();
                }
                C1175010gZc c1175010gZc6 = (C1175010gZc) getContainerFragment();
                if (c1175010gZc6 != null && (c1174450gYi = c1175010gZc6.f) != null) {
                    c1174450gYi.LIZ();
                }
                C1175010gZc c1175010gZc7 = (C1175010gZc) getContainerFragment();
                if (c1175010gZc7 != null) {
                    Fragment fragmentUV2 = c1175010gZc7.uV();
                    if ((fragmentUV2 instanceof ECSearchResultFragment) && (eCSearchResultListPresenter = ((ECSearchResultFragment) fragmentUV2).z) != null && (recyclerView = eCSearchResultListPresenter.b) != null) {
                        recyclerView.stopScroll();
                    }
                }
                C1175010gZc c1175010gZc8 = (C1175010gZc) getContainerFragment();
                if (c1175010gZc8 != null && (c1175040gZf = c1175010gZc8.n) != null) {
                    c1175040gZf.LJFF = false;
                }
            }
        }
    }

    public final void updateSearchParams(JSONObject jSONObject) throws JSONException {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        if (this.mSearchParam != null) {
            String extra = getMSearchParam().getExtra();
            Object objOpt = null;
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = null;
            if (extra == null) {
                ECSearchParam mSearchParam = getMSearchParam();
                if (jSONObject != null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                } else {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                }
                mSearchParam.setExtra(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                SearchResultParam searchResultParam = getMSearchParam().getSearchResultParam();
                if (searchResultParam != null) {
                    if (jSONObject != null) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    }
                    searchResultParam.setExtra(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
                    return;
                }
                return;
            }
            if (jSONObject != null) {
                objOpt = jSONObject.opt("coupon_industry_pass_through");
            }
            JSONObject jSONObject2 = new JSONObject(extra);
            if (objOpt == null) {
                jSONObject2.remove("coupon_industry_pass_through");
            } else {
                jSONObject2.put("coupon_industry_pass_through", objOpt);
            }
            getMSearchParam().setExtra(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            SearchResultParam searchResultParam2 = getMSearchParam().getSearchResultParam();
            if (searchResultParam2 != null) {
                searchResultParam2.setExtra(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            }
            ECSearchViewModel eCSearchViewModel = this.searchViewModel;
            if (eCSearchViewModel != null) {
                String extra2 = getMSearchParam().getExtra();
                ECSearchParam eCSearchParam = eCSearchViewModel.j;
                if (eCSearchParam != null) {
                    eCSearchParam.setExtra(extra2);
                }
            }
            if (getMSearchMiddleFragment() == null || !(getMSearchMiddleFragment() instanceof ECSearchMiddleFragmentV2)) {
                return;
            }
            Fragment mSearchMiddleFragment = getMSearchMiddleFragment();
            Intrinsics.checkNotNull(mSearchMiddleFragment, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.common.ECSearchMiddleFragmentV2");
            ECSearchMiddleFragmentV2 eCSearchMiddleFragmentV2 = (ECSearchMiddleFragmentV2) mSearchMiddleFragment;
            ECSearchParam searchParam = getMSearchParam();
            eCSearchMiddleFragmentV2.getClass();
            Intrinsics.checkNotNullParameter(searchParam, "searchParam");
            ECSearchParam eCSearchParam2 = eCSearchMiddleFragmentV2.e;
            if (eCSearchParam2 == null) {
                return;
            }
            eCSearchParam2.setExtra(searchParam.getExtra());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iHashCode;
        int iHashCode2;
        String keyword;
        String tabType;
        String tabType2;
        String tabType3;
        String tabType4;
        StringBuilder sb = new StringBuilder("ECSearchFragment onCreate savedInstanceState = ");
        if (bundle != null) {
            iHashCode = bundle.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        Logger.d("ECSearchRequest", sb.toString());
        if (bundle != null && ABManager.getInstance().getIntValue(true, "ecom_search_bundle_clear", 31744, 1) != 0) {
            bundle.remove("android:fragments");
            bundle.remove("android:support:fragments");
            Bundle bundle2 = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
            if (bundle2 != null) {
                bundle2.remove("android:support:fragments");
            }
        }
        C1168430gP0 c1168430gP0 = C1168450gP2.LIZIZ;
        if (c1168430gP0 != null) {
            c1168430gP0.LJIIL = System.currentTimeMillis();
        }
        processNpthTag("onCreate");
        this.startTime = System.currentTimeMillis();
        super.onCreate(bundle);
        if (((C895320Yxb) EcSearchResultCostOptV3.LIZIZ.getValue()).LIZJ()) {
            Task.callInBackground(new ACallableS413S0100000_26(Aweme.class, 10));
        }
        ((C1168720gPT) ViewModelProviders.of(requireActivity()).get(C1168720gPT.class)).a = new ECSearchPageHostStateProviderImpl(this);
        C1174180gYH.LIZ.put(Integer.valueOf(hashCode()), new C1174770gZE(0));
        C1174180gYH.LIZIZ.addLast(new WeakReference<>(this));
        C0YVE.LIZ.addLast(new WeakReference<>(this));
        Object obj = requireArguments().get("search_param");
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.common.bean.ECSearchParam");
        setMSearchParam((ECSearchParam) obj);
        ECSearchViewModel eCSearchViewModel = null;
        SearchResultParam searchResultParam = null;
        if (this.recreateParam != null) {
            StringBuilder sb2 = new StringBuilder("page recreate, reset targetTab to ");
            RecreateParam recreateParam = this.recreateParam;
            if (recreateParam != null) {
                tabType = recreateParam.getTabType();
            } else {
                tabType = null;
            }
            sb2.append(tabType);
            Logger.d("ECSearchRequest", sb2.toString());
            SearchResultParam searchResultParam2 = getMSearchParam().getSearchResultParam();
            String str = "";
            if (searchResultParam2 != null) {
                RecreateParam recreateParam2 = this.recreateParam;
                if (recreateParam2 == null || (tabType4 = recreateParam2.getTabType()) == null) {
                    tabType4 = "";
                }
                searchResultParam2.targetTab = tabType4;
            }
            SearchEnterParam searchEnterParam = getMSearchParam().getSearchEnterParam();
            if (searchEnterParam != null) {
                RecreateParam recreateParam3 = this.recreateParam;
                if (recreateParam3 != null && (tabType3 = recreateParam3.getTabType()) != null) {
                    str = tabType3;
                }
                searchEnterParam.setTargetTabName(str);
            }
            ECSearchParam mSearchParam = getMSearchParam();
            RecreateParam recreateParam4 = this.recreateParam;
            if (recreateParam4 != null) {
                tabType2 = recreateParam4.getTabType();
            } else {
                tabType2 = null;
            }
            mSearchParam.setTargetTabName(tabType2);
        }
        C0OLW.LIZ();
        try {
            C0Z8L c0z8l = C0Z8L.a;
            synchronized (c0z8l) {
                if (!C0Z8L.b) {
                    C0Z8L.b = true;
                    C0Z8G.LJIIIIZZ(c0z8l);
                }
            }
            C1178640gfT.a.LIZ();
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com.ecs5", "oc", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        setTabSource(getContext(), getMSearchParam());
        C1174890gZQ.LIZ.LIZ();
        ECSearchParam param = getMSearchParam();
        Intrinsics.checkNotNullParameter(param, "param");
        C1174310gYU.LIZ.addLast(param);
        ECSearchViewModel eCSearchViewModelLIZ = C0YJD.LIZ(this);
        if (eCSearchViewModelLIZ != null) {
            ECSearchParam mSearchParam2 = getMSearchParam();
            eCSearchViewModelLIZ.j = mSearchParam2;
            if (mSearchParam2 != null) {
                searchResultParam = mSearchParam2.getSearchResultParam();
            }
            eCSearchViewModelLIZ.i = searchResultParam;
            if (mSearchParam2 != null && (keyword = mSearchParam2.getKeyword()) != null && !StringsKt__StringsKt.isBlank(keyword)) {
                ((LiveData) eCSearchViewModelLIZ.c.getValue()).setValue(mSearchParam2.getKeyword());
            }
            getUseAISearchEditView();
            eCSearchViewModel = eCSearchViewModelLIZ;
        }
        this.searchViewModel = eCSearchViewModel;
        C1IUN.LIZJ.LLIIZ(new WeakReference<>(getActivity()));
        ISearchBusinessService searchBusinessService = getSearchBusinessService();
        if (searchBusinessService != null) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                iHashCode2 = activity.hashCode();
            } else {
                iHashCode2 = 0;
            }
            searchBusinessService.LJIILL(iHashCode2, getMSearchParam().getSearchEnterParam());
        }
        ISearchBusinessService searchBusinessService2 = getSearchBusinessService();
        if (searchBusinessService2 != null) {
            searchBusinessService2.LJJIIJZLJL(getActivity(), getMSearchParam().getSearchEnterParam());
        }
        EventBusWrapper.register(this);
        ECSearchSafeEventBusWrapper eCSearchSafeEventBusWrapper = ECSearchSafeEventBusWrapper.LIZ;
        if (!EventBus.getDefault().isRegistered(eCSearchSafeEventBusWrapper)) {
            try {
                EventBus.getDefault().register(eCSearchSafeEventBusWrapper);
            } catch (EventBusException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.ev.ecs63", "reg", "org/greenrobot/eventbus/EventBusException", ProfileManager.VERSION);
                CrashlyticsWrapper.log(6, "EventBus", "register error:" + e);
            }
        }
        ECSearchSafeEventBusWrapper eCSearchSafeEventBusWrapper2 = ECSearchSafeEventBusWrapper.LIZ;
        if (getMSearchParam().getPageType() == 0) {
            this.isCloseEventRegistered = true;
            EventCenter.registerJsEventSubscriber("ecom_search_float_close_event", this.jsCloseEventSubscriber);
        }
        EventCenter.registerJsEventSubscriber("ec_search_fetch_page_type_event", this.jsFetchPageTypeEventSubscriber);
        ECSearchContext.LIZIZ = 0;
        this.pageStyleType = getMSearchParam().getPageType();
        ECSearchParam searchParam = getMSearchParam();
        Intrinsics.checkNotNullParameter(searchParam, "searchParam");
        if (SearchRecommendCardStrategy.LIZ() != 0) {
            C1170930gT2.LIZ = searchParam;
            EventCenter.registerJsEventSubscriber("ecom_trade_pay_success_page_event", C1170930gT2.LIZJ);
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ECSearchFragment_onCreate");
        transmitHandler.post(new Runnable() { // from class: X.0gOs
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1168470gP4 c1168470gP4 = C1168450gP2.LIZ;
                C1168430gP0 c1168430gP02 = C1168450gP2.LIZIZ;
                if (c1168430gP02 != null) {
                    c1168430gP02.LJIIJ = System.currentTimeMillis();
                }
            }
        });
        C1168430gP0 c1168430gP02 = C1168450gP2.LIZIZ;
        if (c1168430gP02 != null) {
            c1168430gP02.LJIILIIL = System.currentTimeMillis() - c1168430gP02.LJIIL;
        }
        C671202ct.LIZIZ("preload_search");
        EventCenter.registerJsEventSubscriber("ecomSearchGetMoreButtonCenterCoordinates", this.jsGetMoreButtonCenterCoordinates);
    }

    public final void prefetchPredictSearch(SearchResultParam searchResultParam) {
        String str;
        if (!ECSearchPredictAB.isOpen()) {
            return;
        }
        ECSearchParam mSearchParam = getMSearchParam();
        ECSearchParam eCSearchParamCopy = mSearchParam.copy(mSearchParam.pageType, mSearchParam.enablePullToFullPage, mSearchParam.keyword, mSearchParam.enterFrom, mSearchParam.enterFromSecond, mSearchParam.enterFromMethod, mSearchParam.searchFrom, mSearchParam.groupId, mSearchParam.showContent, mSearchParam.showContentGid, mSearchParam.displayHint, mSearchParam.searchHint, mSearchParam.searchHintWordId, mSearchParam.searchHintWordLogId, mSearchParam.searchHintIcon, mSearchParam.hintIconText, mSearchParam.hintIconTagType, mSearchParam.hintIconRecommendReason, mSearchParam.trendingWordsFrom, mSearchParam.wordReason, mSearchParam.mobParamsExtra, mSearchParam.passThroughParams, mSearchParam.entranceTab, mSearchParam.ecomMarketAddress, mSearchParam.lastScene, mSearchParam.pendantParams, mSearchParam.enterGroupId, mSearchParam.hideKeyboard, mSearchParam.extra, mSearchParam.searchChannel, mSearchParam.enterMethod, mSearchParam.isHitABPageAnimationCrowd, mSearchParam.clientEngineExtra, mSearchParam.passThroughMarketingInfo, mSearchParam.commonSearchInfo, mSearchParam.roomId, mSearchParam.authorId, mSearchParam.authorName, mSearchParam.searchSource, mSearchParam.secAuthorId, mSearchParam.ecomSceneId, mSearchParam.searchEntranceStyle, mSearchParam.isSearchButton, mSearchParam.searchStyle, mSearchParam.middlePageParams, mSearchParam.videoPhWord, mSearchParam.videoPhWordInfo, mSearchParam.videoInfoExtra, mSearchParam.previousPage, mSearchParam.shouldHideToolbarFunction, mSearchParam.hideSug, mSearchParam.sugHint, mSearchParam.sugExtra, mSearchParam.needBack2Origin, mSearchParam.showKeyboard, mSearchParam.sourceBtmToken, mSearchParam.nonFullConfig, mSearchParam.floatScreen, mSearchParam.needSendCloseMessage, mSearchParam.transEventExtra, mSearchParam.targetTabName, mSearchParam.shouldKeepOneCommodityTab, mSearchParam.needSendCloseExtra, mSearchParam.mallExtra, mSearchParam.gdLabel, mSearchParam.searchConfig, mSearchParam.keywordList, mSearchParam.baseKeyword, mSearchParam.transitionAnimationType, mSearchParam.fromGroupId, mSearchParam.awemeId, mSearchParam.feedPlayDuration, mSearchParam.showSugPage, mSearchParam.promotionExtra, mSearchParam.originAiProductInfo, mSearchParam.extraRequestParams);
        eCSearchParamCopy.setKeyword(searchResultParam.getKeyword());
        eCSearchParamCopy.setSearchResultParam(searchResultParam);
        SearchResultParam searchResultParam2 = eCSearchParamCopy.getSearchResultParam();
        if (searchResultParam2 != null && (str = searchResultParam2.targetTab) != null && !TextUtils.isEmpty(str)) {
            SearchEnterParam searchEnterParam = eCSearchParamCopy.getSearchEnterParam();
            if (searchEnterParam != null) {
                searchEnterParam.setTargetTabName(str);
            }
            eCSearchParamCopy.setTargetTabName(str);
        }
        if (ECPredictPrefetchOptAB.isOpen()) {
            C1179250ggS.LIZJ(eCSearchParamCopy, eCSearchParamCopy.getTargetTabName(), true);
        } else {
            if (getMECSearchContainerFragment() != null) {
                return;
            }
            C1179250ggS.LIZJ(eCSearchParamCopy, eCSearchParamCopy.getTargetTabName(), true);
        }
    }

    private final void observerOnlineSkin(SmartImageView smartImageView, C1170640gSZ c1170640gSZ) {
        MutableLiveData<C1170640gSZ> mutableLiveDataLIZ;
        InterfaceC1164140gI5 interfaceC1164140gI5 = this.skinHelper;
        if (interfaceC1164140gI5 != null && (mutableLiveDataLIZ = interfaceC1164140gI5.LIZ()) != null) {
            mutableLiveDataLIZ.observe(getViewLifecycleOwner(), new C1322104zg(new ALambdaS249S0300000_26(c1170640gSZ, this, smartImageView, 19)));
        }
    }

    public final void sendPageTypeLynxEvent(String str, int i) throws JSONException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("ec_search_page_type", String.valueOf(i));
        EventCenter.enqueueEvent(new Event(str, jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
    }

    private final void handleResultCapsule(boolean z, String str) {
        ECSearchViewModel eCSearchViewModel;
        DmtEditText editView;
        Editable text;
        if (!ECSearchCapsuleHelper.LIZ(getContext(), this.ecSearchEditView, getMSearchParam().getSearchResultParam(), this.searchViewModel, this.backListener, getMSearchParam(), this.ecSearchBarType, this.headerBgContentType)) {
            C1174620gYz c1174620gYz = this.ecSearchEditView;
            if (c1174620gYz != null && (editView = c1174620gYz.getEditView()) != null && C1209850hTo.LIZIZ(editView, C1195900h7J.class) && (text = editView.getText()) != null) {
                text.clearSpans();
            }
            if (z && (eCSearchViewModel = this.searchViewModel) != null) {
                eCSearchViewModel.cl1(str, ((C1174300gYT) EcSearchResultCostOptV2.LIZIZ.getValue()).LIZIZ());
            }
        }
    }

    private final void setTabSource(Context context, ECSearchParam eCSearchParam) {
        SearchEnterParam searchEnterParam = null;
        if (eCSearchParam != null) {
            searchEnterParam = eCSearchParam.getSearchEnterParam();
        }
        boolean zSaasHasMoreTabs = CommodityHasMoreTabHelper.saasHasMoreTabs(searchEnterParam);
        if ((context instanceof FragmentActivity) && context != null) {
            if (zSaasHasMoreTabs) {
                ECTabFeedManager eCTabFeedManagerLIZ = C0YNH.LIZ(this);
                if (eCTabFeedManagerLIZ != null) {
                    C1170250gRw c1170250gRw = new C1170250gRw();
                    C1174170gYG c1174170gYGAl1 = eCTabFeedManagerLIZ.al1();
                    c1174170gYGAl1.getClass();
                    c1174170gYGAl1.LIZJ = c1170250gRw;
                    c1174170gYGAl1.LIZJ();
                    return;
                }
                return;
            }
            ECTabFeedManager eCTabFeedManagerLIZ2 = C0YNH.LIZ(this);
            if (eCTabFeedManagerLIZ2 == null) {
                return;
            }
            C1170240gRv c1170240gRv = new C1170240gRv();
            C1174170gYG c1174170gYGAl12 = eCTabFeedManagerLIZ2.al1();
            c1174170gYGAl12.getClass();
            c1174170gYGAl12.LIZJ = c1170240gRv;
            c1174170gYGAl12.LIZJ();
        }
    }

    @Override // X.InterfaceC1174320gYV
    public void onStateChanged(View bottomSheet, Status newState) {
        C1171090gTI c1171090gTILIZLLL;
        ImageView backIconView;
        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
        Intrinsics.checkNotNullParameter(newState, "newState");
        this.currentPageState = newState;
        int i = C1174430gYg.LIZ[newState.ordinal()];
        if (i != 1) {
            if (i == 2) {
                initIndicatorBar();
                ViewGroup viewGroup = this.ecSearchRootLayout;
                if (viewGroup != null) {
                    viewGroup.setBackgroundResource(R.drawable.__res_0x7f085660);
                }
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "ECSearchFragment_onStateChanged");
                transmitHandler.post(new Runnable() { // from class: X.0gYK
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        ECBgScrollHelper eCBgScrollHelper;
                        this.a.sendPageTypeLynxEvent("ec_search_page_type_event", 0);
                        if (this.a.getActivity() != null) {
                            ECSearchFragment eCSearchFragment = this.a;
                            SearchHeaderBackgroundConfig searchHeaderBackgroundConfig = C1174530gYq.e;
                            C1174530gYq c1174530gYqLIZ = C1174220gYL.LIZ(eCSearchFragment);
                            if (c1174530gYqLIZ != null && (eCBgScrollHelper = c1174530gYqLIZ.b) != null) {
                                eCBgScrollHelper.il1();
                            }
                        }
                        this.a.resetVpWhenDialogCanDrag();
                    }
                });
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        if (getMSearchParam().getPageType() != 0) {
            return;
        }
        String nonFullConfig = getMSearchParam().getNonFullConfig();
        if (nonFullConfig != null) {
            if (this.nonFullConfig == null) {
                try {
                    this.nonFullConfig = (C1171080gTH) new Gson().fromJson(nonFullConfig, C1171080gTH.class);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com.ecs5", "osta1cha1", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            C1171080gTH c1171080gTH = this.nonFullConfig;
            if (c1171080gTH != null && (c1171090gTILIZLLL = c1171080gTH.LIZLLL()) != null && (c1171090gTILIZLLL.LIZ() || c1171090gTILIZLLL.LIZIZ())) {
                if (getActivity() != null) {
                    int iLIZIZ = C1220130hkO.LIZIZ(getActivity());
                    FrameLayout frameLayout = this.statusBarContainer;
                    if (frameLayout != null) {
                        C1044620dBJ.LJJJLL(frameLayout, iLIZIZ);
                    }
                }
                View view = this.topGapView;
                if (view != null) {
                    view.setVisibility(0);
                }
                FrameLayout frameLayout2 = this.dragIndicatorBar;
                if (frameLayout2 != null) {
                    frameLayout2.setVisibility(8);
                }
                C1174620gYz c1174620gYz = this.ecSearchEditView;
                if (c1174620gYz != null && (backIconView = c1174620gYz.getBackIconView()) != null) {
                    backIconView.setVisibility(0);
                }
            }
            ViewGroup viewGroup2 = this.ecSearchRootLayout;
            if (viewGroup2 != null) {
                viewGroup2.setBackgroundResource(R.drawable.__res_0x7f085695);
            }
        }
        TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler2, "ECSearchFragment_onStateChanged");
        transmitHandler2.post(new Runnable() { // from class: X.0gYJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                ECBgScrollHelper eCBgScrollHelper;
                this.a.sendPageTypeLynxEvent("ec_search_page_type_event", 1);
                if (this.a.getActivity() != null) {
                    ECSearchFragment eCSearchFragment = this.a;
                    SearchHeaderBackgroundConfig searchHeaderBackgroundConfig = C1174530gYq.e;
                    C1174530gYq c1174530gYqLIZ = C1174220gYL.LIZ(eCSearchFragment);
                    if (c1174530gYqLIZ != null && (eCBgScrollHelper = c1174530gYqLIZ.b) != null) {
                        eCBgScrollHelper.il1();
                    }
                }
                this.a.resetVpWhenDialogCanDrag();
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        View view2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (this.mSearchParam == null) {
            return;
        }
        this.isViewCreated = true;
        C1174380gYb c1174380gYb = C1174260gYP.LIZ;
        if (c1174380gYb != null && c1174380gYb.LIZLLL()) {
            String simpleName = getClass().getSimpleName();
            List<String> listLIZJ = c1174380gYb.LIZJ();
            if (listLIZJ != null && listLIZJ.contains(simpleName)) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis >= c1174380gYb.LIZIZ() && jCurrentTimeMillis <= c1174380gYb.LIZ() && (view2 = getView()) != null) {
                    Paint paint = new Paint();
                    ColorMatrix colorMatrix = new ColorMatrix();
                    colorMatrix.setSaturation(0.0f);
                    paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                    view2.setLayerType(2, paint);
                }
            }
        }
        initViews(view);
        initStatusBar();
        initViewData();
        initFloatingViews();
        initBgScrollManager();
        handleTopGapView();
        initSearchEcomTool();
        ThreadUtils.LIZJ(500L, new Runnable() { // from class: X.0gYO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ECSearchFragment eCSearchFragment = this.a;
                if (!eCSearchFragment.isViewCreated) {
                    return;
                }
                eCSearchFragment.tryShowPhotoSearchGuide();
            }
        });
        preInitConfigOpt();
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0117  */
    @Override // X.C08PC
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onSearchBtnPredictSearch(java.lang.String r7, java.lang.String r8) {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.common.ECSearchFragment.onSearchBtnPredictSearch(java.lang.String, java.lang.String):void");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2fb8, viewGroup, false);
        Context context = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext();
        if (context != null) {
            C1166950gMc.LIZ(context, null);
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // X.InterfaceC1174320gYV
    public void onSlide(View bottomSheet, float f, int i) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
        initIndicatorBar();
        resetVpWhenDialogCanDrag();
        if (getMSearchParam().getPageType() == 0 && (viewGroup = this.ecSearchRootLayout) != null) {
            viewGroup.setBackgroundResource(R.drawable.__res_0x7f085660);
        }
    }

    private final void bindHintWordsClick(SearchResultParam searchResultParam, String str, C1166810gMO c1166810gMO) {
        String str2;
        String str3;
        String str4 = null;
        if (searchResultParam != null) {
            if (c1166810gMO != null) {
                str2 = c1166810gMO.LJIILJJIL;
            } else {
                str2 = null;
            }
            searchResultParam.setTransEventExtra(str2);
            if (c1166810gMO != null) {
                str3 = c1166810gMO.LJIIIZ;
            } else {
                str3 = null;
            }
            searchResultParam.setClientEngineExtra(str3);
            searchResultParam.setSaleType(SearchHintIconStrategy.LIZ(c1166810gMO));
            searchResultParam.setSaleStyle(SearchHintIconStrategy.LIZIZ(c1166810gMO));
            searchResultParam.setSaleTextContent(SearchHintIconStrategy.LIZJ(c1166810gMO));
            if (c1166810gMO != null) {
                str4 = c1166810gMO.LJIILLIIL;
            }
            searchResultParam.targetTab = str4;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.String] */
    public final void updateSkin(final SmartImageView smartImageView, C1170640gSZ c1170640gSZ, C1170640gSZ c1170640gSZ2) {
        final ViewGroup.LayoutParams layoutParams;
        final FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        if (smartImageView != null) {
            layoutParams = smartImageView.getLayoutParams();
        } else {
            layoutParams = null;
        }
        final int screenWidth = UIUtils.getScreenWidth(activity);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = c1170640gSZ.LIZIZ();
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = c1170640gSZ.LJ();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = c1170640gSZ;
        if (c1170640gSZ2 != 0 && !Intrinsics.areEqual(c1170640gSZ2.LIZLLL(), c1170640gSZ.LIZLLL())) {
            objectRef.element = c1170640gSZ2.LIZIZ();
            intRef.element = c1170640gSZ2.LJ();
            objectRef2.element = c1170640gSZ2;
        }
        C1174620gYz c1174620gYz = this.ecSearchEditView;
        if (c1174620gYz != null) {
            TimonTransmit.android_view_View_post(c1174620gYz, new Runnable() { // from class: X.0gPt
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1174620gYz c1174620gYz2;
                    C1168990gPu c1168990gPu = (C1168990gPu) ViewModelProviders.of(activity).get(C1168990gPu.class);
                    c1168990gPu.a = intRef.element;
                    ECSearchFragment eCSearchFragment = this;
                    c1168990gPu.Yk1(eCSearchFragment.ecSearchEditView, activity, eCSearchFragment.enableDragging);
                    if (c1168990gPu.a == 1 && (c1174620gYz2 = this.ecSearchEditView) != null) {
                        FragmentActivity activity2 = activity;
                        Intrinsics.checkNotNullParameter(activity2, "activity");
                        String str = String.format("#%06X", Arrays.copyOf(new Object[]{Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity2, R.color.__res_0x7f0601ad) & ViewCompat.MEASURED_SIZE_MASK)}, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        c1174620gYz2.LJIIIIZZ(str);
                    }
                    InterfaceC1164140gI5 interfaceC1164140gI5 = this.skinHelper;
                    if (interfaceC1164140gI5 != null) {
                        C1170640gSZ c1170640gSZ3 = objectRef2.element;
                        interfaceC1164140gI5.LIZIZ(c1170640gSZ3.LIZLLL(), c1170640gSZ3.LIZLLL);
                    }
                    final Ref.IntRef intRef2 = new Ref.IntRef();
                    if (this.ecSearchEditView != null) {
                        intRef2.element = (int) (r0.getBottom() + UIUtils.dip2Px(this.getContext(), 20.0f));
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(objectRef.element);
                        lightenImageRequestBuilderLoad.with(this.getContext());
                        lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
                        lightenImageRequestBuilderLoad.into(smartImageView);
                        lightenImageRequestBuilderLoad.LJIIZILJ = new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F3F4F4"));
                        final int i = screenWidth;
                        final ViewGroup.LayoutParams layoutParams2 = layoutParams;
                        final SmartImageView smartImageView2 = smartImageView;
                        lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.08bu
                            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                            public final void onFailed(Uri uri, View view, Throwable th) {
                                ViewGroup.LayoutParams layoutParams3 = layoutParams2;
                                if (layoutParams3 != null) {
                                    layoutParams3.height = intRef2.element;
                                }
                                SmartImageView smartImageView3 = smartImageView2;
                                if (smartImageView3 != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView3, layoutParams3);
                                }
                            }

                            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                            public final void onComplete(Uri uri, View view, com.bytedance.lighten.core.ImageInfo imageInfo, Animatable animatable) {
                                if (imageInfo != null) {
                                    float height = imageInfo.getHeight();
                                    float width = imageInfo.getWidth();
                                    if (height > 0.0f && width > 0.0f) {
                                        intRef2.element = (int) RangesKt___RangesKt.coerceAtLeast((height / width) * i, r1.element);
                                    }
                                }
                                ViewGroup.LayoutParams layoutParams3 = layoutParams2;
                                if (layoutParams3 != null) {
                                    layoutParams3.height = intRef2.element;
                                }
                                SmartImageView smartImageView3 = smartImageView2;
                                if (smartImageView3 != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView3, layoutParams3);
                                }
                            }
                        });
                        return;
                    }
                    "Required value was null.".toString();
                    throw new IllegalArgumentException("Required value was null.");
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x00f9  */
    @Override // X.C08PC
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onSearchBtnSearch(java.lang.String r20, java.lang.String r21, int r22) {
        /*
            Method dump skipped, instructions count: 965
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.common.ECSearchFragment.onSearchBtnSearch(java.lang.String, java.lang.String, int):void");
    }

    public static /* synthetic */ void handleScanClick$default(ECSearchFragment eCSearchFragment, String str, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                str = null;
            }
            eCSearchFragment.handleScanClick(str);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: handleScanClick");
    }

    public final void openPageAi(String searchQuery, String str, String str2, boolean z) {
        InterfaceC1174400gYd interfaceC1174400gYd;
        Intrinsics.checkNotNullParameter(searchQuery, "searchQuery");
        FrameLayout frameLayout = this.aiContainer;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
        if (getMAiSearchResultFragment() == null) {
            ECAiSearchResultFragment eCAiSearchResultFragmentLIZ = C1193210h2y.LIZ();
            eCAiSearchResultFragmentLIZ.w = new C06UG() { // from class: X.0gYS
                @Override // X.C06UG
                public final void back(boolean z2) {
                    this.a.onAiPageBackClick();
                }
            };
            ECSearchParam.Builder builder = new ECSearchParam.Builder();
            builder.setKeyword(searchQuery);
            builder.setEnterFrom(getMSearchParam().getEnterFrom());
            builder.setEnterMethod(str);
            builder.setEnterFromSecond(getMSearchParam().getEnterFromSecond());
            builder.setSourceBtmToken(str2);
            builder.setPreviousPage(getMSearchParam().getPreviousPage());
            builder.setEcomSceneId(getMSearchParam().getEcomSceneId());
            ECSearchParam eCSearchParamBuild = builder.build();
            Bundle bundle = new Bundle();
            bundle.putSerializable("search_key", eCSearchParamBuild);
            eCAiSearchResultFragmentLIZ.setArguments(bundle);
            try {
                FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.__res_0x7f010032, R.anim.__res_0x7f010033);
                fragmentTransactionBeginTransaction.replace(R.id.gq__res_0x7f0a2fb5, eCAiSearchResultFragmentLIZ, "ai_fragment");
                Result.m1866constructorimpl(Integer.valueOf(fragmentTransactionBeginTransaction.commitAllowingStateLoss()));
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com.ecs5", "openPageAi", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return;
            }
        }
        try {
            ActivityResultCaller mAiSearchResultFragment = getMAiSearchResultFragment();
            if ((mAiSearchResultFragment instanceof InterfaceC1174400gYd) && (interfaceC1174400gYd = (InterfaceC1174400gYd) mAiSearchResultFragment) != null) {
                interfaceC1174400gYd.yk(searchQuery, str, z);
            }
            FragmentTransaction fragmentTransactionBeginTransaction2 = getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction2.setCustomAnimations(R.anim.__res_0x7f010032, R.anim.__res_0x7f010033);
            Fragment mAiSearchResultFragment2 = getMAiSearchResultFragment();
            Intrinsics.checkNotNull(mAiSearchResultFragment2);
            fragmentTransactionBeginTransaction2.attach(mAiSearchResultFragment2);
            Result.m1866constructorimpl(Integer.valueOf(fragmentTransactionBeginTransaction2.commitAllowingStateLoss()));
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sea.com.ecs5", "openPageAi", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
        }
    }

    public static /* synthetic */ void handleResultCapsule$default(ECSearchFragment eCSearchFragment, boolean z, String str, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                str = "";
            }
            eCSearchFragment.handleResultCapsule(z, str);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: handleResultCapsule");
    }

    public static /* synthetic */ void openPageAi$default(ECSearchFragment eCSearchFragment, String str, String str2, String str3, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 8) != 0) {
                z = true;
            }
            eCSearchFragment.openPageAi(str, str2, str3, z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openPageAi");
    }
}
