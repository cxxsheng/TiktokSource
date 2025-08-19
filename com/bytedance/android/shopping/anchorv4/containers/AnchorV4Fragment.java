package com.bytedance.android.shopping.anchorv4.containers;

import X.C08KV;
import X.C0CTJ;
import X.C0CWZ;
import X.C0CXE;
import X.C0CYK;
import X.C0CZO;
import X.C0D23;
import X.C0D25;
import X.C0D56;
import X.C0DSK;
import X.C0DU9;
import X.C15PE;
import X.C2186791AbS;
import X.C2399551Ipq;
import X.C319600CXz;
import X.C320820Cb7;
import X.C322130CdE;
import X.C322150CdG;
import X.C323820Cfx;
import X.C324600ChD;
import X.C324640ChH;
import X.C325330CiO;
import X.C325890CjI;
import X.C325920CjL;
import X.C326810Ckm;
import X.C326970Cl2;
import X.C327570Cm0;
import X.C328100Cmr;
import X.C328140Cmv;
import X.C328180Cmz;
import X.C328220Cn3;
import X.C328290CnA;
import X.C329020CoL;
import X.C329560CpD;
import X.C329650CpM;
import X.C330100Cq5;
import X.C331300Cs1;
import X.C331800Csp;
import X.C331910Ct0;
import X.C332600Cu7;
import X.C332620Cu9;
import X.C333020Cun;
import X.C333080Cut;
import X.C333640Cvn;
import X.C333680Cvr;
import X.C333700Cvt;
import X.C333840Cw7;
import X.C333880CwB;
import X.C333940CwH;
import X.C334150Cwc;
import X.C334200Cwh;
import X.C334280Cwp;
import X.C334320Cwt;
import X.C334330Cwu;
import X.C334970Cxw;
import X.C335350CyY;
import X.C335370Cya;
import X.C335980CzZ;
import X.C336090Czk;
import X.C337140D3l;
import X.C337620D5h;
import X.C338520D8t;
import X.C340310DFq;
import X.C350570Di0;
import X.C357840Dtj;
import X.C415730GBs;
import X.InterfaceC322340CdZ;
import X.InterfaceC322940CeX;
import X.InterfaceC327280ClX;
import X.InterfaceC327380Clh;
import X.InterfaceC327580Cm1;
import X.InterfaceC327940Cmb;
import X.InterfaceC328310CnC;
import X.InterfaceC328590Cne;
import X.InterfaceC330860CrJ;
import X.InterfaceC333750Cvy;
import X.InterfaceC334240Cwl;
import X.InterfaceC362880E4l;
import X.RunnableC334060CwT;
import Y.AConsumerS95S0100000_7;
import Y.ASListenerS3S0100000_7;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.IFragmentDispatcher;
import com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.common.api.ILiveCommerceService;
import com.bytedance.android.ec.common.api.IPageStateListenerHelper;
import com.bytedance.android.ec.common.api.opt.ECLiveClearScreen;
import com.bytedance.android.ec.common.api.usertracker.IECUserTrackerMarketingService;
import com.bytedance.android.ec.common.api.usertracker.IECUserTrackerService;
import com.bytedance.android.ec.common.api.usertracker.PostActionType;
import com.bytedance.android.ec.common.api.usertracker.UserTrackerContext;
import com.bytedance.android.ec.core.abtest.ECExperiments;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.async.DisposableScope;
import com.bytedance.android.ec.core.async.DisposableScopeKt;
import com.bytedance.android.ec.core.async.IDisposableScope;
import com.bytedance.android.ec.core.monitor.ECProcessMonitor;
import com.bytedance.android.ec.core.monitor.param.ECParamTracker;
import com.bytedance.android.ec.core.monitor.param.ECParamTrackerCenter;
import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.core.utils.SharedUtils;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.host.api.split.IECPadSplitService;
import com.bytedance.android.ec.model.event.AnchorV4OpenedEvent;
import com.bytedance.android.ec.model.event.LivePDPExpandedEvent;
import com.bytedance.android.ec.model.sku.HalfPageFloatContainerManager;
import com.bytedance.android.ec.model.sku.IHalfPageFloatContainerListener;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ecom.arch.slice.action.ActionContext;
import com.bytedance.android.ecom.arch.slice.adapter.ISlcAdapterItem;
import com.bytedance.android.shopping.anchorv3.AnchorV3Starter;
import com.bytedance.android.shopping.anchorv3.commentv2.CommentPreloadHelper;
import com.bytedance.android.shopping.anchorv3.compat.AdNationalTaskInfo;
import com.bytedance.android.shopping.anchorv3.compat.CompatFrameLayout;
import com.bytedance.android.shopping.anchorv3.compat.ToggleBottomSheetDialog;
import com.bytedance.android.shopping.anchorv3.compat.UserInteractFrameLayout;
import com.bytedance.android.shopping.anchorv3.compat.VideoZoomableToggleBottomSheetFragment;
import com.bytedance.android.shopping.anchorv3.dualstream.AnchorV3DualStreamActivity;
import com.bytedance.android.shopping.anchorv3.dualstream.model.DualStreamParams;
import com.bytedance.android.shopping.anchorv3.utils.ShoppingOpenAppBackLogWatcher;
import com.bytedance.android.shopping.anchorv4.bottom.BottomButtonComponent;
import com.bytedance.android.shopping.anchorv4.components.ConfigPageAdapterComponent;
import com.bytedance.android.shopping.anchorv4.components.DebugFunctionComponent;
import com.bytedance.android.shopping.anchorv4.components.TabBindAndScrollReactComponent;
import com.bytedance.android.shopping.anchorv4.components.TopGuideGaussComponent;
import com.bytedance.android.shopping.anchorv4.components.WireframeComponent;
import com.bytedance.android.shopping.anchorv4.data.AnchorV4DataManager;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.android.shopping.anchorv4.helper.GlobalActionHandler;
import com.bytedance.android.shopping.anchorv4.log.AdLogUtils;
import com.bytedance.android.shopping.anchorv4.log.GULShowManager;
import com.bytedance.android.shopping.anchorv4.monitor.PdpOpenMonitor;
import com.bytedance.android.shopping.anchorv4.nav.controls.TopRightControlsVO;
import com.bytedance.android.shopping.anchorv4.params.AnchorV4Param;
import com.bytedance.android.shopping.anchorv4.params.V4NativeParams;
import com.bytedance.android.shopping.anchorv4.productlist.widget.ProductListDragHandle;
import com.bytedance.android.shopping.anchorv4.topnav.TopNavVO;
import com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4State;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.item.HeadVideoAutoPlayController;
import com.bytedance.android.shopping.anchorv4.widgets.AnchorV4SlideContainer;
import com.bytedance.android.shopping.api.PageDestroyTypeEvent;
import com.bytedance.android.shopping.api.anchorv3.IEcTurnaroundService;
import com.bytedance.android.shopping.api.event.ProductDetailHalfPageCloseEvent;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.android.shopping.api.preconnect.IPreConnectAbility;
import com.bytedance.android.shopping.api.preconnect.PreConnectAbilityExt;
import com.bytedance.android.shopping.service.ECAnchorV3Service;
import com.bytedance.android.shopping.slice.PdpSliceRegister;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.jedi.arch.lifecycleAwareLazy;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.gson.internal.LinkedTreeMap;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.AFLambdaS420S0000000_7;
import kotlin.jvm.internal.ALambdaS128S0400000_7;
import kotlin.jvm.internal.ALambdaS21S0600000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.ALambdaS944S0100000_7;
import kotlin.jvm.internal.ALambdaS995S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KClass;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public class AnchorV4Fragment extends VideoZoomableToggleBottomSheetFragment implements IDisposableScope, InterfaceC327280ClX, C0CXE, InterfaceC328590Cne, C15PE, InterfaceC322340CdZ, InterfaceC322940CeX, InterfaceC362880E4l, InterfaceC330860CrJ {
    public static final C333940CwH Companion = new C333940CwH();
    public static final boolean enableFixLiveFloat = ECSettingKeys.getIESEC_PDP_ENABLE_FIX_LIVE_FLOAT();
    public final /* synthetic */ DisposableScope $$delegate_0 = new DisposableScope();
    public final String FULL_NAME;
    public final String TAG;
    public ActionContext actionContext;
    public final Lazy anchorV4Param$delegate;
    public BottomButtonComponent bottomButtonComponent;
    public C325920CjL bottomNavSliceComponent;
    public boolean closeFromProductList;
    public final Lazy configPageAdapterComponent$delegate;
    public String currentCommentMonitor;
    public final Lazy debugComponent$delegate;
    public int enterCommentCount;
    public boolean firstResume;
    public final C333880CwB halfPageFloatContainerListener;
    public final Lazy halfTopBannerComponent$delegate;
    public final Lazy hostService$delegate;
    public final int instanceId;
    public boolean isCommentShowing;
    public boolean isPageActive;
    public boolean isPendantContainerComponentInit;
    public boolean isTabBindAndScrollReactComponentInit;
    public final Lazy jsEventHandler$delegate;
    public final Lazy moreVideoComponent$delegate;
    public InterfaceC333750Cvy multiPdManager;
    public final boolean needInterceptVideo;
    public final Lazy pageOffsetElementsOffsetComponent$delegate;
    public final Lazy pendantContainerComponentProxy$delegate;
    public final Lazy questionnaireEntranceComponent$delegate;
    public final Lazy screenCaptureComponent$delegate;
    public final Lazy sharedUIVariables$delegate;
    public final Lazy skuBindComponent$delegate;
    public final Lazy splitService$delegate;
    public final Lazy strandRelatedComponent$delegate;
    public final Lazy tabBindAndScrollReactComponent$delegate;
    public final Lazy topGuideGaussComponent$delegate;
    public final Lazy videoAndLiveWindowComponent$delegate;
    public final lifecycleAwareLazy viewModel$delegate;
    public final Lazy wireFrameComponent$delegate;
    public Function0<Unit> wrapperActivityCallback;

    @Override // com.bytedance.android.ec.core.async.IDisposableScope, X.InterfaceC325100Ci1
    public Disposable add(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.$$delegate_0.add(disposable);
        return disposable;
    }

    @Override // com.bytedance.android.ec.core.async.IDisposableScope
    public void clearDisposable() {
        this.$$delegate_0.clearDisposable();
    }

    @Override // com.bytedance.android.ec.core.async.IDisposableScope
    public CompositeDisposable compositeDisposable() {
        return this.$$delegate_0.compositeDisposable();
    }

    @Override // com.bytedance.android.shopping.anchorv3.compat.ToggleBottomSheetFragment
    public int getDialogLayoutId() {
        return R.layout.__res_0x7f0d0d59;
    }

    @Override // com.bytedance.android.shopping.anchorv3.compat.ToggleBottomSheetFragment
    public int getLayoutId() {
        return R.layout.__res_0x7f0d0d51;
    }

    @Override // com.bytedance.android.shopping.anchorv3.compat.VideoZoomableToggleBottomSheetFragment, com.bytedance.android.shopping.anchorv3.compat.ToggleBottomSheetFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/shopping/anchorv4/containers/AnchorV4Fragment";
    }

    @Override // com.bytedance.android.shopping.anchorv3.compat.VideoZoomableToggleBottomSheetFragment, com.bytedance.android.shopping.anchorv3.compat.ToggleBottomSheetFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "AnchorV4Fragment";
    }

    @Override // X.InterfaceC322940CeX
    public LifecycleOwner obtainLifecycleOwner() {
        return this;
    }

    @Override // com.bytedance.android.ec.core.async.IDisposableScope
    public void remove(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.$$delegate_0.remove(disposable);
    }

    public boolean getNeedInterceptVideo() {
        return this.needInterceptVideo;
    }

    public final Function0<Unit> getWrapperActivityCallback() {
        return this.wrapperActivityCallback;
    }

    public final boolean isCommentShowing() {
        return this.isCommentShowing;
    }

    @Override // X.InterfaceC362880E4l
    public void closePdItem() {
        this.closeFromProductList = true;
        dismissAllowingStateLoss();
    }

    @Override // X.InterfaceC362880E4l
    public AnchorV4VM getAnchorV4VM() {
        return getViewModel();
    }

    @Override // X.InterfaceC327280ClX
    public RecyclerView getRecyclerView() {
        return getConfigPageAdapterComponent().c;
    }

    @Override // X.InterfaceC362880E4l
    public float getTransitFraction() {
        return getCurOffsetFactor();
    }

    @Override // com.bytedance.android.shopping.anchorv3.compat.VideoZoomableToggleBottomSheetFragment
    public int getVideoZoomPeekHeight() {
        return SharedUtils.Companion.getPREFERRED_DIALOG_HEIGHT();
    }

    private final <R> SubscriptionConfig<R> chooseSubscribeConfig() {
        SubscriptionConfig<R> subscriptionConfig = new SubscriptionConfig<>();
        subscriptionConfig.setSkipInitial(C337140D3l.LJ());
        return subscriptionConfig;
    }

    private final DebugFunctionComponent getDebugComponent() {
        return (DebugFunctionComponent) this.debugComponent$delegate.getValue();
    }

    private final IEShoppingHostService getHostService() {
        return (IEShoppingHostService) this.hostService$delegate.getValue();
    }

    private final C320820Cb7 getJsEventHandler() {
        return (C320820Cb7) this.jsEventHandler$delegate.getValue();
    }

    private final C333700Cvt getPageOffsetElementsOffsetComponent() {
        return (C333700Cvt) this.pageOffsetElementsOffsetComponent$delegate.getValue();
    }

    private final C333080Cut getScreenCaptureComponent() {
        return (C333080Cut) this.screenCaptureComponent$delegate.getValue();
    }

    private final C324640ChH getSkuBindComponent() {
        return (C324640ChH) this.skuBindComponent$delegate.getValue();
    }

    private final IECPadSplitService getSplitService() {
        return (IECPadSplitService) this.splitService$delegate.getValue();
    }

    private final TopGuideGaussComponent getTopGuideGaussComponent() {
        return (TopGuideGaussComponent) this.topGuideGaussComponent$delegate.getValue();
    }

    private final WireframeComponent getWireFrameComponent() {
        return (WireframeComponent) this.wireFrameComponent$delegate.getValue();
    }

    public final AnchorV4Param getAnchorV4Param() {
        return (AnchorV4Param) this.anchorV4Param$delegate.getValue();
    }

    public final ConfigPageAdapterComponent getConfigPageAdapterComponent() {
        return (ConfigPageAdapterComponent) this.configPageAdapterComponent$delegate.getValue();
    }

    public final C328140Cmv getHalfTopBannerComponent() {
        return (C328140Cmv) this.halfTopBannerComponent$delegate.getValue();
    }

    public final C330100Cq5 getMoreVideoComponent() {
        return (C330100Cq5) this.moreVideoComponent$delegate.getValue();
    }

    @Override // com.bytedance.android.shopping.anchorv3.compat.ToggleBottomSheetFragment, X.InterfaceC362880E4l
    public int getPeekHeight() {
        return getViewModel().pl1().LJIIJ;
    }

    public final C333020Cun getPendantContainerComponentProxy() {
        return (C333020Cun) this.pendantContainerComponentProxy$delegate.getValue();
    }

    public final C326970Cl2 getQuestionnaireEntranceComponent() {
        return (C326970Cl2) this.questionnaireEntranceComponent$delegate.getValue();
    }

    public final C331800Csp getSharedUIVariables() {
        return (C331800Csp) this.sharedUIVariables$delegate.getValue();
    }

    public final C331910Ct0 getStrandRelatedComponent() {
        return (C331910Ct0) this.strandRelatedComponent$delegate.getValue();
    }

    @Override // com.bytedance.android.shopping.anchorv3.compat.ToggleBottomSheetFragment
    public String getTAG() {
        String name = getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    public final TabBindAndScrollReactComponent getTabBindAndScrollReactComponent() {
        return (TabBindAndScrollReactComponent) this.tabBindAndScrollReactComponent$delegate.getValue();
    }

    public final C329560CpD getVideoAndLiveWindowComponent() {
        return (C329560CpD) this.videoAndLiveWindowComponent$delegate.getValue();
    }

    public final AnchorV4VM getViewModel() {
        return (AnchorV4VM) this.viewModel$delegate.getValue();
    }

    @Override // X.InterfaceC328590Cne
    public void onFirstScreenResponseSuccessReturn() {
        if (!C336090Czk.LIZ()) {
            checkLaw();
        } else {
            logEnterProductDetail("enter_product_detail");
        }
    }

    @Override // X.InterfaceC328590Cne
    public void onRemotePackFetched() {
        C334970Cxw c334970CxwLIZ = C328290CnA.LIZ(getViewModel());
        if (c334970CxwLIZ != null) {
            c334970CxwLIZ.LIZLLL(null);
        }
    }

    @Override // X.InterfaceC322940CeX
    public FragmentManager provideFragmentManager() {
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        return childFragmentManager;
    }

    @Override // X.C15PE
    public View provideTopRightViews() {
        return getTabBindAndScrollReactComponent().provideTopRightViews();
    }

    static {
        HeadVideoAutoPlayController.LIZ.LIZJ();
    }

    private final void checkLaw() {
        AnchorV3Starter.Companion companion = AnchorV3Starter.LJJJIL;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        CommonMeta commonMetaBl1 = getViewModel().bl1();
        ALambdaS891S0100000_7 aLambdaS891S0100000_7 = new ALambdaS891S0100000_7(this, 118);
        companion.getClass();
        AnchorV3Starter.Companion.LIZ(fragmentActivityRequireActivity, commonMetaBl1, aLambdaS891S0100000_7);
    }

    private final boolean clearScreenUponCard() {
        String clearScreenUpon;
        V4NativeParams nativeParams;
        AnchorV4Param anchorV4Param = getAnchorV4Param();
        if (anchorV4Param != null && (nativeParams = anchorV4Param.getNativeParams()) != null) {
            clearScreenUpon = nativeParams.getClearScreenUpon();
        } else {
            clearScreenUpon = null;
        }
        return Intrinsics.areEqual(clearScreenUpon, "clear_screen_upon_card");
    }

    private final boolean clearScreenUponList() {
        String clearScreenUpon;
        V4NativeParams nativeParams;
        AnchorV4Param anchorV4Param = getAnchorV4Param();
        if (anchorV4Param != null && (nativeParams = anchorV4Param.getNativeParams()) != null) {
            clearScreenUpon = nativeParams.getClearScreenUpon();
        } else {
            clearScreenUpon = null;
        }
        return Intrinsics.areEqual(clearScreenUpon, "clear_screen_upon_list");
    }

    private final void enableDialogDrag() {
        View viewFindViewById;
        Dialog dialog = getDialog();
        if (dialog != null) {
            viewFindViewById = dialog.findViewById(R.id.container);
        } else {
            viewFindViewById = null;
        }
        CompatFrameLayout compatFrameLayout = (CompatFrameLayout) viewFindViewById;
        if (compatFrameLayout != null) {
            compatFrameLayout.setForbiddenDrag(false);
        }
    }

    @Override // X.InterfaceC362880E4l
    public void forbiddenDialogDrag() {
        View viewFindViewById;
        Dialog dialog = getDialog();
        if (dialog != null) {
            viewFindViewById = dialog.findViewById(R.id.container);
        } else {
            viewFindViewById = null;
        }
        CompatFrameLayout compatFrameLayout = (CompatFrameLayout) viewFindViewById;
        if (compatFrameLayout != null) {
            compatFrameLayout.setForbiddenDrag(true);
        }
    }

    @Override // X.InterfaceC362880E4l
    public FrameLayout getProductListContainer() {
        FrameLayout frameLayout;
        View view = getView();
        if (view != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.i4__res_0x7f0a3e6b);
        } else {
            frameLayout = null;
        }
        if (!(frameLayout instanceof FrameLayout)) {
            return null;
        }
        return frameLayout;
    }

    @Override // X.InterfaceC362880E4l
    public ProductListDragHandle getProductListDragHandle() {
        ProductListDragHandle productListDragHandle;
        View view = getView();
        if (view != null) {
            productListDragHandle = (ProductListDragHandle) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.aug);
        } else {
            productListDragHandle = null;
        }
        if (!(productListDragHandle instanceof ProductListDragHandle)) {
            return null;
        }
        return productListDragHandle;
    }

    public View getRootView() {
        Window window;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        }
        return null;
    }

    @Override // X.InterfaceC327280ClX
    public void renderFinishFirstImageFrame() {
        enableDialogDrag();
        getViewModel().pl1().LJIIJJI = false;
        getWireFrameComponent().LJJIIZI();
    }

    private final String getPDPType() {
        V4NativeParams nativeParams;
        CommonMeta commonMetaBl1 = getViewModel().bl1();
        if (commonMetaBl1 != null && commonMetaBl1.getFromLive()) {
            return "live";
        }
        AnchorV4Param anchorV4Param = getViewModel().e;
        if (anchorV4Param != null && (nativeParams = anchorV4Param.getNativeParams()) != null && nativeParams.getFullMode()) {
            return "full";
        }
        return UGCMonitor.TYPE_VIDEO;
    }

    private final void initActionContext() {
        if (this.actionContext != null) {
            return;
        }
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ActionContext actionContext = new ActionContext(fragmentActivityRequireActivity, childFragmentManager, new C331300Cs1(contextRequireContext, getViewModel()));
        this.actionContext = actionContext;
        ActionContext.Companion.setActionContext(this, actionContext);
    }

    private final void setupTopAndBottomNav() {
        getViewModel().g2.LIZLLL = new InterfaceC327580Cm1() { // from class: X.0Cm3
            @Override // X.InterfaceC327580Cm1
            public final ViewGroup LIZ() {
                return null;
            }

            @Override // X.InterfaceC327580Cm1
            public final ViewGroup LIZIZ() {
                return null;
            }

            @Override // X.InterfaceC327580Cm1
            public final View getRootView() {
                Dialog dialog = this.LIZ.getDialog();
                if (dialog != null) {
                    return dialog.findViewById(R.id.container);
                }
                return null;
            }

            @Override // X.InterfaceC327580Cm1
            public final void LIZLLL(boolean z) {
                this.LIZ.initBottomNavByType(z);
            }

            @Override // X.InterfaceC327580Cm1
            public final void LIZJ(boolean z) {
                C323210Cey c323210Cey;
                C327300ClZ c327300ClZ;
                TabBindAndScrollReactComponent tabBindAndScrollReactComponent = this.LIZ.getTabBindAndScrollReactComponent();
                Dialog dialog = this.LIZ.getDialog();
                C325960CjP c325960CjP = null;
                if (dialog != null) {
                    c323210Cey = (C323210Cey) dialog.findViewById(R.id.avm);
                } else {
                    c323210Cey = null;
                }
                Dialog dialog2 = this.LIZ.getDialog();
                if (dialog2 != null) {
                    c327300ClZ = (C327300ClZ) dialog2.findViewById(R.id.avr);
                } else {
                    c327300ClZ = null;
                }
                Dialog dialog3 = this.LIZ.getDialog();
                if (dialog3 != null) {
                    c325960CjP = (C325960CjP) dialog3.findViewById(R.id.avo);
                }
                tabBindAndScrollReactComponent.LJJIJIIJI(z, c323210Cey, c327300ClZ, c325960CjP);
            }
        };
        C327570Cm0 c327570Cm0 = getViewModel().g2;
        c327570Cm0.LIZIZ();
        c327570Cm0.LIZ();
        initBottomNavByType(getViewModel().g2.LIZJ());
    }

    private final void subscribeRecyclerViewScrollY() {
        int i;
        View view = getView();
        if (view != null) {
            boolean z = C334320Cwt.LIZ;
            if (C334320Cwt.LIZLLL) {
                i = R.id.aui;
            } else {
                i = R.id.auh;
            }
            RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i);
            if (recyclerView != null) {
                recyclerView.addOnScrollListener(new ASListenerS3S0100000_7(this, 8));
            }
        }
    }

    public boolean isFromLiveCartList() {
        V4NativeParams nativeParams;
        AnchorV4Param anchorV4Param;
        V4NativeParams nativeParams2;
        AnchorV4Param anchorV4Param2 = getAnchorV4Param();
        if (anchorV4Param2 != null && (nativeParams = anchorV4Param2.getNativeParams()) != null && nativeParams.getFromLiveCartList() && ((anchorV4Param = getAnchorV4Param()) == null || (nativeParams2 = anchorV4Param.getNativeParams()) == null || !nativeParams2.getFromProductList())) {
            return true;
        }
        return false;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        IFragmentDispatcher fragmentDispatcher;
        getConfigPageAdapterComponent().onDestroy();
        super.onDestroyView();
        C329560CpD videoAndLiveWindowComponent = getVideoAndLiveWindowComponent();
        videoAndLiveWindowComponent.getClass();
        IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService != null && (fragmentDispatcher = iAdapterService.getFragmentDispatcher()) != null) {
            FrameLayout frameLayout = videoAndLiveWindowComponent.c;
            if (frameLayout != null) {
                fragmentDispatcher.onDestroyView(this, frameLayout);
            } else {
                "Required value was null.".toString();
                throw new IllegalStateException("Required value was null.");
            }
        }
    }

    @Override // com.bytedance.android.shopping.anchorv3.compat.ToggleBottomSheetFragment
    public void onDown() {
        super.onDown();
        AnchorV4VM viewModel = getViewModel();
        Iterator<InterfaceC328310CnC> it = viewModel.q.iterator();
        while (it.hasNext()) {
            it.next().LLLLILI(viewModel.pl1().LJFF);
        }
    }

    @Override // X.InterfaceC322340CdZ
    public void openShow() {
        String productId;
        CommonMeta commonMetaBl1 = getViewModel().bl1();
        if (commonMetaBl1 != null && (productId = commonMetaBl1.getProductId()) != null) {
            C334330Cwu c334330Cwu = AnchorV3DualStreamActivity.o;
            Context context = getContext();
            DualStreamParams dualStreamParams = new DualStreamParams(productId);
            c334330Cwu.getClass();
            C334330Cwu.LIZ(context, dualStreamParams);
        }
    }

    private final void adjustPanelHeight() {
        V4NativeParams nativeParams;
        int iIntValue;
        AnchorV4Param anchorV4Param = getViewModel().e;
        if (anchorV4Param != null && (nativeParams = anchorV4Param.getNativeParams()) != null && nativeParams.getFromLive()) {
            C322150CdG.LIZ.getClass();
            if (C322150CdG.LIZIZ == 2) {
                C322130CdE.LIZ.getClass();
                Integer num = C322130CdE.LIZJ;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = C322130CdE.LIZIZ;
                }
                if (iIntValue <= 0) {
                    getViewModel().pl1().LJIIJ = SharedUtils.Companion.getPREFERRED_DIALOG_HEIGHT_EIGHTY();
                }
            }
        }
        int iQl1 = getViewModel().ql1();
        if (iQl1 > 0) {
            getViewModel().pl1().LJIIJ = iQl1;
        }
    }

    private final void customizeStatusBar() {
        View viewFindViewById;
        Dialog dialog = getDialog();
        View viewFindViewById2 = null;
        if (dialog != null) {
            viewFindViewById = dialog.findViewById(R.id.d2u);
        } else {
            viewFindViewById = null;
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            viewFindViewById2 = dialog2.findViewById(R.id.kj7);
        }
        int statusBarHeight = StatusBarUtils.getStatusBarHeight(getContext());
        setContentTopMargin(viewFindViewById);
        C333840Cw7.LIZ.getClass();
        if (C333840Cw7.LIZ()) {
            if (viewFindViewById2 != null) {
                viewFindViewById2.setVisibility(8);
            }
        } else {
            if (viewFindViewById2 == null) {
                return;
            }
            ViewGroup.LayoutParams layoutParams = viewFindViewById2.getLayoutParams();
            layoutParams.height = statusBarHeight;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById2, layoutParams);
        }
    }

    public final void logAdEvent() {
        String strLIZIZ;
        String strOptString;
        String entranceInfo;
        JSONObject jSONObjectLJIJI;
        CommonMeta commonMetaBl1 = getViewModel().bl1();
        if (commonMetaBl1 != null && (strLIZIZ = C328180Cmz.LIZIZ(commonMetaBl1)) != null) {
            AdLogUtils adLogUtils = AdLogUtils.LIZ;
            CommonMeta commonMetaBl12 = getViewModel().bl1();
            Map<String, Object> mapLIZ = null;
            if (commonMetaBl12 != null && (entranceInfo = commonMetaBl12.getEntranceInfo()) != null && (jSONObjectLJIJI = C337620D5h.LJIJI(entranceInfo)) != null) {
                strOptString = jSONObjectLJIJI.optString("log_extra");
            } else {
                strOptString = null;
            }
            CommonMeta commonMetaBl13 = getViewModel().bl1();
            if (commonMetaBl13 != null) {
                mapLIZ = C328180Cmz.LIZ(commonMetaBl13);
            }
            adLogUtils.getClass();
            AdLogUtils.LIZJ(strLIZIZ, strOptString, mapLIZ, false);
        }
    }

    public final void realLogAndCloseAnchorV4() {
        IECPadSplitService splitService;
        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
        AnchorV4VM viewModel = getViewModel();
        c326810Ckm.getClass();
        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(viewModel);
        if (anchorV4TrackerImplLIZIZ != null) {
            anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("close_method", "click"));
            anchorV4TrackerImplLIZIZ.LIZ("close_product_detail", true, "", false, null);
        }
        getViewModel().pl1().LJII = true;
        logAdEvent();
        CommonMeta commonMetaBl1 = getViewModel().bl1();
        if (commonMetaBl1 != null && commonMetaBl1.getFromVideo()) {
            startOutZoomVideoAnimation();
        }
        IECPadSplitService splitService2 = getSplitService();
        if (splitService2 != null && splitService2.LJ(getActivity()) && (splitService = getSplitService()) != null) {
            splitService.LIZIZ(getActivity(), null);
        }
        dismissAllowingStateLoss();
    }

    public void scrollToGuessULikeSection() throws JSONException {
        Object adapter;
        C0CTJ c0ctj;
        TabBindAndScrollReactComponent tabBindAndScrollReactComponent = getTabBindAndScrollReactComponent();
        RecyclerView recyclerView = tabBindAndScrollReactComponent.d;
        C324600ChD c324600ChDLJJLJ = null;
        if (recyclerView != null) {
            adapter = recyclerView.getAdapter();
        } else {
            adapter = null;
        }
        if (adapter instanceof C0CTJ) {
            c0ctj = (C0CTJ) adapter;
        } else {
            c0ctj = null;
        }
        if (c0ctj != null) {
            c324600ChDLJJLJ = c0ctj.LJJLJ("id_recommend");
        }
        if (c324600ChDLJJLJ == null && !tabBindAndScrollReactComponent.c.pl1().LJJIIZ) {
            tabBindAndScrollReactComponent.c.hl1();
            C328220Cn3 c328220Cn3Pl1 = tabBindAndScrollReactComponent.c.pl1();
            c328220Cn3Pl1.LJJIIZI = true;
            c328220Cn3Pl1.LJJIIZ = true;
        } else {
            tabBindAndScrollReactComponent.LJJLJ("id_recommend");
        }
        CommonMeta commonMetaBl1 = tabBindAndScrollReactComponent.c.bl1();
        if (commonMetaBl1 != null) {
            commonMetaBl1.setHeadViewScrollToGUL(true);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        String maskColor;
        V4NativeParams nativeParams;
        Dialog dialog;
        Window window;
        Window window2;
        IFragmentDispatcher fragmentDispatcher;
        String maskColor2;
        View viewFindViewById;
        V4NativeParams nativeParams2;
        V4NativeParams nativeParams3;
        super.onStart();
        AnchorV4Param anchorV4Param = getAnchorV4Param();
        if (anchorV4Param != null && (nativeParams3 = anchorV4Param.getNativeParams()) != null) {
            maskColor = nativeParams3.getMaskColor();
        } else {
            maskColor = null;
        }
        if (C337620D5h.LIZJ(maskColor)) {
            ECColorUtils eCColorUtils = ECColorUtils.INSTANCE;
            AnchorV4Param anchorV4Param2 = getAnchorV4Param();
            if (anchorV4Param2 != null && (nativeParams2 = anchorV4Param2.getNativeParams()) != null) {
                maskColor2 = nativeParams2.getMaskColor();
            } else {
                maskColor2 = null;
            }
            eCColorUtils.getClass();
            Integer numLIZIZ = ECColorUtils.LIZIZ(maskColor2);
            if (numLIZIZ != null) {
                int iIntValue = numLIZIZ.intValue();
                Dialog dialog2 = getDialog();
                if (dialog2 != null && (viewFindViewById = dialog2.findViewById(R.id.container)) != null) {
                    viewFindViewById.setBackgroundColor(iIntValue);
                }
            }
        }
        C329560CpD videoAndLiveWindowComponent = getVideoAndLiveWindowComponent();
        videoAndLiveWindowComponent.getClass();
        ECSdk eCSdk = ECSdk.INSTANCE;
        IAdapterService iAdapterService = (IAdapterService) eCSdk.getService(IAdapterService.class);
        if (iAdapterService != null && (fragmentDispatcher = iAdapterService.getFragmentDispatcher()) != null) {
            FrameLayout frameLayout = videoAndLiveWindowComponent.c;
            if (frameLayout != null) {
                fragmentDispatcher.onStart(this, frameLayout);
            } else {
                "Required value was null.".toString();
                throw new IllegalStateException("Required value was null.");
            }
        }
        ILiveCommerceService iLiveCommerceService = (ILiveCommerceService) eCSdk.getService(ILiveCommerceService.class);
        if (iLiveCommerceService != null) {
            FragmentActivity activity = getActivity();
            String str = this.FULL_NAME;
            Dialog dialog3 = getDialog();
            if (dialog3 != null) {
                window2 = dialog3.getWindow();
            } else {
                window2 = null;
            }
            iLiveCommerceService.attachWindow(activity, str, window2, null);
        }
        AnchorV4Param anchorV4Param3 = getAnchorV4Param();
        if (anchorV4Param3 != null && (nativeParams = anchorV4Param3.getNativeParams()) != null && nativeParams.getFromProductList() && (dialog = getDialog()) != null && (window = dialog.getWindow()) != null) {
            window.setWindowAnimations(R.style.__res_0x7f120523);
        }
        IPageStateListenerHelper iPageStateListenerHelper = getViewModel().G2;
        if (iPageStateListenerHelper != null) {
            iPageStateListenerHelper.onStart();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        String fractionListenerId;
        V4NativeParams nativeParams;
        Window window;
        IFragmentDispatcher fragmentDispatcher;
        super.onStop();
        C329560CpD videoAndLiveWindowComponent = getVideoAndLiveWindowComponent();
        videoAndLiveWindowComponent.getClass();
        ECSdk eCSdk = ECSdk.INSTANCE;
        IAdapterService iAdapterService = (IAdapterService) eCSdk.getService(IAdapterService.class);
        if (iAdapterService != null && (fragmentDispatcher = iAdapterService.getFragmentDispatcher()) != null) {
            FrameLayout frameLayout = videoAndLiveWindowComponent.c;
            if (frameLayout != null) {
                fragmentDispatcher.onStop(this, frameLayout);
            } else {
                "Required value was null.".toString();
                throw new IllegalStateException("Required value was null.");
            }
        }
        if (getNeedInterceptVideo()) {
            C329560CpD videoAndLiveWindowComponent2 = getVideoAndLiveWindowComponent();
            Context context = getContext();
            if (!videoAndLiveWindowComponent2.f1468m) {
                C340310DFq.LIZIZ.interruptResumePlayerOnResume(true, context);
            }
        }
        ShoppingOpenAppBackLogWatcher.LIZ.getClass();
        if (ShoppingOpenAppBackLogWatcher.LIZLLL) {
            getViewModel().K = System.currentTimeMillis();
        }
        Observable observableDelay = Observable.just(0).delay(1L, TimeUnit.SECONDS);
        final AFLambdaS359S0000000_7 aFLambdaS359S0000000_7 = AFLambdaS359S0000000_7.get$arr$(86);
        Disposable disposableSubscribe = observableDelay.takeWhile(new Predicate(aFLambdaS359S0000000_7) { // from class: X.0CwY
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS359S0000000_7, "function");
                this.a = aFLambdaS359S0000000_7;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS891S0100000_7(this, 124), 24));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        DisposableScopeKt.addTo(disposableSubscribe, this);
        ILiveCommerceService iLiveCommerceService = (ILiveCommerceService) eCSdk.getService(ILiveCommerceService.class);
        if (iLiveCommerceService != null) {
            FragmentActivity activity = getActivity();
            String str = this.FULL_NAME;
            Dialog dialog = getDialog();
            if (dialog != null) {
                window = dialog.getWindow();
            } else {
                window = null;
            }
            iLiveCommerceService.detachWindow(activity, str, window);
        }
        ECAnchorV3Service.LIZ.getClass();
        Iterator<Function1<String, Unit>> it = ECAnchorV3Service.LJFF.iterator();
        while (it.hasNext()) {
            Function1<String, Unit> next = it.next();
            AnchorV4Param anchorV4Param = getAnchorV4Param();
            if (anchorV4Param != null && (nativeParams = anchorV4Param.getNativeParams()) != null) {
                fractionListenerId = nativeParams.getFractionListenerId();
            } else {
                fractionListenerId = null;
            }
            next.invoke(fractionListenerId);
        }
        IPageStateListenerHelper iPageStateListenerHelper = getViewModel().G2;
        if (iPageStateListenerHelper != null) {
            iPageStateListenerHelper.onStop();
        }
    }

    /* JADX WARN: Type inference failed for: r0v50, types: [X.0CwB] */
    public AnchorV4Fragment() {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(AnchorV4VM.class);
        ALambdaS838S0100000_7 aLambdaS838S0100000_7 = new ALambdaS838S0100000_7(orCreateKotlinClass, 315);
        this.viewModel$delegate = new lifecycleAwareLazy(this, aLambdaS838S0100000_7, new ALambdaS128S0400000_7(this, aLambdaS838S0100000_7, orCreateKotlinClass, AFLambdaS420S0000000_7.get$arr$(5), 4));
        this.TAG = "AnchorV4Fragment";
        this.FULL_NAME = "com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment";
        this.sharedUIVariables$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(294));
        this.anchorV4Param$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 299));
        this.jsEventHandler$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 303));
        this.firstResume = true;
        this.currentCommentMonitor = "";
        this.hostService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(293));
        this.splitService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(295));
        this.needInterceptVideo = true;
        this.configPageAdapterComponent$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 300));
        this.pageOffsetElementsOffsetComponent$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 310));
        this.videoAndLiveWindowComponent$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 319));
        this.strandRelatedComponent$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 316));
        this.halfTopBannerComponent$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 302));
        this.questionnaireEntranceComponent$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 312));
        this.pendantContainerComponentProxy$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 311));
        this.tabBindAndScrollReactComponent$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 317));
        this.wireFrameComponent$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 320));
        this.skuBindComponent$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 314));
        this.screenCaptureComponent$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 313));
        this.topGuideGaussComponent$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 318));
        this.debugComponent$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 301));
        this.halfPageFloatContainerListener = new IHalfPageFloatContainerListener() { // from class: X.0CwB
            @Override // com.bytedance.android.ec.model.sku.IHalfPageFloatContainerListener
            public final void showResult(boolean z) {
                View viewFindViewById;
                Dialog dialog = this.LIZ.getDialog();
                View viewFindViewById2 = null;
                if (dialog != null) {
                    viewFindViewById = dialog.findViewById(R.id.avi);
                } else {
                    viewFindViewById = null;
                }
                Dialog dialog2 = this.LIZ.getDialog();
                if (dialog2 != null) {
                    viewFindViewById2 = dialog2.findViewById(R.id.ava);
                }
                if (z) {
                    if (viewFindViewById != null) {
                        viewFindViewById.setVisibility(0);
                    }
                    if (viewFindViewById2 != null) {
                        viewFindViewById2.setVisibility(0);
                        return;
                    }
                    return;
                }
                if (viewFindViewById != null) {
                    viewFindViewById.setVisibility(8);
                }
                if (viewFindViewById2 == null) {
                    return;
                }
                viewFindViewById2.setVisibility(8);
            }
        };
        this.moreVideoComponent$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 304));
        this.instanceId = System.identityHashCode(this);
    }

    @Override // com.bytedance.android.shopping.anchorv3.compat.VideoZoomableToggleBottomSheetFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        String sessionId;
        IAdapterService iAdapterService;
        IVideoFloatWindowAdapter liveWindowService;
        V4NativeParams nativeParams;
        IFragmentDispatcher fragmentDispatcher;
        getViewModel().Jl1();
        ECProcessMonitor eCProcessMonitor = ECProcessMonitor.LIZ;
        long j = getViewModel().pl1().LJJII;
        String str = getViewModel().c;
        eCProcessMonitor.getClass();
        ECProcessMonitor.LJIIZILJ(j, str);
        super.onDestroy();
        BottomButtonComponent bottomButtonComponent = this.bottomButtonComponent;
        if (bottomButtonComponent != null) {
            EventBusWrapper.unregister(bottomButtonComponent);
            C325330CiO c325330CiO = bottomButtonComponent.c;
            if (c325330CiO != null) {
                c325330CiO.LIZJ();
            }
        }
        C329560CpD videoAndLiveWindowComponent = getVideoAndLiveWindowComponent();
        videoAndLiveWindowComponent.getClass();
        IAdapterService iAdapterService2 = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService2 != null && (fragmentDispatcher = iAdapterService2.getFragmentDispatcher()) != null) {
            fragmentDispatcher.onDestroy(this);
        }
        videoAndLiveWindowComponent.LJJL();
        getLifecycleOwner();
        getLifecycle().removeObserver(getViewModel());
        getViewModel().onDestroy();
        getQuestionnaireEntranceComponent().onDestroy();
        if (this.isPendantContainerComponentInit) {
            getPendantContainerComponentProxy().onDestroy();
        }
        GULShowManager gULShowManagerLl1 = getViewModel().ll1();
        gULShowManagerLl1.LIZ.clear();
        CompositeDisposable compositeDisposable = gULShowManagerLl1.LIZIZ;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        ECAnchorV3Service.LIZ.getClass();
        Iterator<Function1<String, Unit>> it = ECAnchorV3Service.LJI.iterator();
        while (true) {
            sessionId = null;
            if (!it.hasNext()) {
                break;
            }
            Function1<String, Unit> next = it.next();
            AnchorV4Param anchorV4Param = getAnchorV4Param();
            if (anchorV4Param != null && (nativeParams = anchorV4Param.getNativeParams()) != null) {
                sessionId = nativeParams.getFractionListenerId();
            }
            next.invoke(sessionId);
        }
        C328100Cmr.LIZIZ.LIZ = false;
        EventBusWrapper.post(new LivePDPExpandedEvent(false));
        EventBusWrapper.post(PageDestroyTypeEvent.PRODUCT_DETAIL_HALF);
        getJsEventHandler().LIZ();
        EventBusWrapper.unregister(this);
        if (this.isTabBindAndScrollReactComponentInit) {
            getTabBindAndScrollReactComponent().clearDisposable();
            InterfaceC327380Clh interfaceC327380Clh = getTabBindAndScrollReactComponent().s;
            if (interfaceC327380Clh != null) {
                interfaceC327380Clh.onDestroy();
            }
        }
        IEShoppingHostService hostService = getHostService();
        if (hostService != null) {
            hostService.onLeaveConvertPage(hashCode());
        }
        if (C0DSK.LIZ()) {
            Lazy lazy = CommentPreloadHelper.LIZ;
            CommentPreloadHelper.LIZJ(this.enterCommentCount, getContext());
        }
        configLiveAutoUnmute(true);
        if (enableFixLiveFloat && (iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class)) != null && (liveWindowService = iAdapterService.getLiveWindowService()) != null && liveWindowService.isFloatWindowShowing()) {
            liveWindowService.stopShowFloat();
        }
        getMoreVideoComponent().onDestroy();
        AnchorV4Param anchorV4Param2 = getAnchorV4Param();
        if (anchorV4Param2 != null) {
            sessionId = anchorV4Param2.getSessionId();
        }
        C333680Cvr.LIZIZ(sessionId);
        PdpOpenMonitor pdpOpenMonitor = getViewModel().G3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call AnchorV4Fragment.onDestroy this=");
        sb.append(this.instanceId);
        pdpOpenMonitor.LIZ(StringBuilderCache.release(sb), false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        V4NativeParams nativeParams;
        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ;
        IFragmentDispatcher fragmentDispatcher;
        super.onPause();
        BottomButtonComponent bottomButtonComponent = this.bottomButtonComponent;
        if (bottomButtonComponent != null) {
            bottomButtonComponent.j = true;
            C325330CiO c325330CiO = bottomButtonComponent.c;
            if (c325330CiO != null) {
                c325330CiO.LJFF(false);
            }
        }
        C329560CpD videoAndLiveWindowComponent = getVideoAndLiveWindowComponent();
        videoAndLiveWindowComponent.getClass();
        IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService != null && (fragmentDispatcher = iAdapterService.getFragmentDispatcher()) != null) {
            FrameLayout frameLayout = videoAndLiveWindowComponent.c;
            if (frameLayout != null) {
                fragmentDispatcher.onPause(this, frameLayout);
            } else {
                "Required value was null.".toString();
                throw new IllegalStateException("Required value was null.");
            }
        }
        getViewModel().Il1(false);
        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
        AnchorV4VM viewModel = getViewModel();
        c326810Ckm.getClass();
        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ2 = C326810Ckm.LIZIZ(viewModel);
        AdNationalTaskInfo taskInfo = null;
        if (anchorV4TrackerImplLIZIZ2 != null) {
            Pair[] pairArr = new Pair[3];
            pairArr[0] = TuplesKt.to("duration", Long.valueOf(getViewModel().kl1()));
            AnchorV4VM viewModel2 = getViewModel();
            if (!viewModel2.pl1().LJFF && viewModel2.pl1().LIZJ > 0) {
                viewModel2.pl1().LIZIZ += SystemClock.uptimeMillis() - viewModel2.pl1().LIZJ;
            }
            pairArr[1] = TuplesKt.to("half_duration", Long.valueOf(viewModel2.pl1().LIZIZ));
            pairArr[2] = TuplesKt.to("btm", "a1.b8094.c0.d0");
            anchorV4TrackerImplLIZIZ2.LIZLLL = MapsKt__MapsKt.mapOf(pairArr);
            anchorV4TrackerImplLIZIZ2.LIZLLL(getView(), "a1.b8094.c0.d0", null);
            anchorV4TrackerImplLIZIZ2.LIZ("commodity_duration", true, "", true, PageFinder.via((Fragment) this));
        }
        AnchorV4VM viewModel3 = getViewModel();
        if (!viewModel3.pl1().LJII && !viewModel3.pl1().LJIIIIZZ && (anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(getViewModel())) != null) {
            anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("close_method", "others"));
            anchorV4TrackerImplLIZIZ.LIZ("close_product_detail", true, "", false, null);
        }
        this.isPageActive = false;
        getViewModel().Zk1();
        getViewModel().onPause();
        getScreenCaptureComponent().onPause();
        getViewModel().tm1().LIZIZ();
        AnchorV4Param anchorV4Param = getAnchorV4Param();
        if (anchorV4Param != null && (nativeParams = anchorV4Param.getNativeParams()) != null) {
            taskInfo = nativeParams.getTaskInfo();
        }
        C0D56.LIZ(taskInfo);
        InterfaceC333750Cvy interfaceC333750Cvy = this.multiPdManager;
        if (interfaceC333750Cvy != null) {
            interfaceC333750Cvy.LIZJ(this);
        }
        IEShoppingHostService hostService = getHostService();
        if (hostService != null) {
            hostService.onConvertPagePause(hashCode());
        }
    }

    @Override // com.bytedance.android.shopping.anchorv3.compat.VideoZoomableToggleBottomSheetFragment, com.bytedance.android.shopping.anchorv3.compat.ToggleBottomSheetFragment, androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        int i;
        AdNationalTaskInfo taskInfo;
        IAdapterService iAdapterService;
        V4NativeParams nativeParams;
        String fractionListenerId;
        V4NativeParams nativeParams2;
        V4NativeParams nativeParams3;
        IFragmentDispatcher fragmentDispatcher;
        String normalSkuId;
        int i2;
        super.onResume();
        BottomButtonComponent bottomButtonComponent = this.bottomButtonComponent;
        if (bottomButtonComponent != null) {
            bottomButtonComponent.j = false;
            C325330CiO c325330CiO = bottomButtonComponent.c;
            if (c325330CiO != null) {
                c325330CiO.LJFF(true);
            }
        }
        AnchorV4DataManager anchorV4DataManager = AnchorV4DataManager.LIZ;
        String str = getViewModel().c;
        anchorV4DataManager.getClass();
        AnchorV4DataManager.LJ = str;
        if (clearScreenUponCard()) {
            ECLiveClearScreen eCLiveClearScreen = ECLiveClearScreen.INSTANCE;
            if (getViewModel().pl1().LJFF) {
                i2 = 2;
            } else {
                i2 = 1;
            }
            eCLiveClearScreen.clearScreen(i2, "clear_screen_upon_card");
        } else if (clearScreenUponList()) {
            ECLiveClearScreen eCLiveClearScreen2 = ECLiveClearScreen.INSTANCE;
            if (getViewModel().pl1().LJFF) {
                i = 2;
            } else {
                i = 1;
            }
            eCLiveClearScreen2.clearScreen(i, "clear_screen_upon_list");
            eCLiveClearScreen2.updateProductDetailStatus(true, 1);
        }
        if (!this.firstResume && ((ECExperiments.LJJIIJ() && getViewModel().b1) || !ECExperiments.LJJIIJ())) {
            getViewModel().jm1();
            getViewModel().b1 = false;
        }
        AnchorV4VM viewModel = getViewModel();
        String liveRoomId = null;
        if (viewModel.K > 0) {
            int iCurrentTimeMillis = (int) ((System.currentTimeMillis() - getViewModel().K) / 1000);
            getConfigPageAdapterComponent().LJIIL().LLLLLLLLL(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("background_time", Integer.valueOf(iCurrentTimeMillis))), false);
            AnchorV4TrackerImpl anchorV4TrackerImpl = getViewModel().H0;
            if (anchorV4TrackerImpl != null) {
                Pair[] pairArr = new Pair[2];
                pairArr[0] = TuplesKt.to("background_time", Integer.valueOf(iCurrentTimeMillis));
                CommonMeta commonMetaBl1 = getViewModel().bl1();
                if (commonMetaBl1 == null || (normalSkuId = commonMetaBl1.getNormalSkuId()) == null) {
                    normalSkuId = "";
                }
                pairArr[1] = TuplesKt.to("pdp_selected_sku_id", normalSkuId);
                anchorV4TrackerImpl.LIZLLL = MapsKt__MapsKt.mapOf(pairArr);
                anchorV4TrackerImpl.LIZ("leave_pdp_duration", true, "", false, null);
            }
            GlobalActionHandler globalActionHandler = viewModel.H2;
            if (globalActionHandler != null) {
                globalActionHandler.LJ();
            }
            viewModel.K = 0L;
        }
        this.firstResume = false;
        this.isPageActive = true;
        C329560CpD videoAndLiveWindowComponent = getVideoAndLiveWindowComponent();
        videoAndLiveWindowComponent.getClass();
        IAdapterService iAdapterService2 = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService2 != null && (fragmentDispatcher = iAdapterService2.getFragmentDispatcher()) != null) {
            FrameLayout frameLayout = videoAndLiveWindowComponent.c;
            if (frameLayout != null) {
                fragmentDispatcher.onResume(this, frameLayout);
            } else {
                "Required value was null.".toString();
                throw new IllegalStateException("Required value was null.");
            }
        }
        getVideoAndLiveWindowComponent().LJJLI();
        C329560CpD videoAndLiveWindowComponent2 = getVideoAndLiveWindowComponent();
        View view = getView();
        if (videoAndLiveWindowComponent2.o) {
            C340310DFq.LIZIZ.pauseVideoPlaying(view);
        }
        getViewModel().pl1().LJIIIIZZ = false;
        getViewModel().em1();
        getViewModel().onResume();
        getScreenCaptureComponent().onResume();
        getViewModel().tm1().LIZJ();
        AnchorV4Param anchorV4Param = getAnchorV4Param();
        if (anchorV4Param != null && (nativeParams3 = anchorV4Param.getNativeParams()) != null) {
            taskInfo = nativeParams3.getTaskInfo();
        } else {
            taskInfo = null;
        }
        C0D56.LIZIZ(taskInfo);
        ECAnchorV3Service.LIZ.getClass();
        Iterator<Function1<String, Unit>> it = ECAnchorV3Service.LJ.iterator();
        while (it.hasNext()) {
            Function1<String, Unit> next = it.next();
            AnchorV4Param anchorV4Param2 = getAnchorV4Param();
            if (anchorV4Param2 != null && (nativeParams2 = anchorV4Param2.getNativeParams()) != null) {
                fractionListenerId = nativeParams2.getFractionListenerId();
            } else {
                fractionListenerId = null;
            }
            next.invoke(fractionListenerId);
        }
        InterfaceC333750Cvy interfaceC333750Cvy = this.multiPdManager;
        if (interfaceC333750Cvy != null) {
            interfaceC333750Cvy.LIZLLL(this);
        }
        if (this.multiPdManager != null && ECExperiments.LJJII() && (iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class)) != null) {
            AnchorV4Param anchorV4Param3 = getAnchorV4Param();
            if (anchorV4Param3 != null && (nativeParams = anchorV4Param3.getNativeParams()) != null) {
                liveRoomId = nativeParams.getLiveRoomId();
            }
            iAdapterService.forceResumePlayer(liveRoomId);
        }
        IEShoppingHostService hostService = getHostService();
        if (hostService != null) {
            hostService.onConvertPageResume(hashCode());
        }
    }

    public final void setCommentShowing(boolean z) {
        this.isCommentShowing = z;
    }

    public final void setWrapperActivityCallback(Function0<Unit> function0) {
        this.wrapperActivityCallback = function0;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onProductDetailHalfPageCloseEvent(ProductDetailHalfPageCloseEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        closeAnchorV4(false, false);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        getViewModel().Ql1(outState);
    }

    @Override // com.bytedance.android.shopping.anchorv3.compat.ToggleBottomSheetFragment, android.content.DialogInterface.OnShowListener
    public void onShow(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onShow(dialog);
        doWhenShow(dialog);
    }

    @Override // X.InterfaceC327280ClX
    public void toggleStatusFont(boolean z) {
        Window window;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            C2186791AbS.LIZ(window, z);
        }
    }

    private final void hookStatusBarToOffset(float f) {
        View viewFindViewById;
        float fCoerceAtLeast = 1.0f - RangesKt___RangesKt.coerceAtLeast(0.0f, f);
        Dialog dialog = getDialog();
        if (dialog != null && (viewFindViewById = dialog.findViewById(R.id.kj7)) != null) {
            viewFindViewById.setAlpha(1.0f - fCoerceAtLeast);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [X.0CwA] */
    public void attachMultiPdManager(InterfaceC333750Cvy interfaceC333750Cvy) {
        this.multiPdManager = interfaceC333750Cvy;
        if (interfaceC333750Cvy != null) {
            interfaceC333750Cvy.LJI(this);
        }
        InterfaceC333750Cvy interfaceC333750Cvy2 = this.multiPdManager;
        if (interfaceC333750Cvy2 != 0) {
            interfaceC333750Cvy2.LJIIIIZZ(new InterfaceC334240Cwl() { // from class: X.0CwA
                @Override // X.InterfaceC334240Cwl
                public final void LIZ(int i) {
                    if (this.LIZ.getActivity() != null) {
                        this.LIZ.getViewModel().pm1(i);
                    }
                }
            });
        }
    }

    public final void notifyUpdateStatusBarColor(int i) {
        View viewFindViewById;
        Dialog dialog = getDialog();
        if (dialog != null && (viewFindViewById = dialog.findViewById(R.id.kj7)) != null) {
            viewFindViewById.setBackgroundResource(i);
        }
    }

    @Override // com.bytedance.android.shopping.anchorv3.compat.ToggleBottomSheetFragment, com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        ToggleBottomSheetDialog toggleBottomSheetDialog;
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        if ((dialogOnCreateDialog instanceof ToggleBottomSheetDialog) && (toggleBottomSheetDialog = (ToggleBottomSheetDialog) dialogOnCreateDialog) != null) {
            toggleBottomSheetDialog.setPeekHeight(0);
        }
        return dialogOnCreateDialog;
    }

    private final void configLiveAutoUnmute(boolean z) {
        AnchorV4Param anchorV4Param;
        V4NativeParams nativeParams;
        IAdapterService iAdapterService;
        if (ECExperiments.LJIIZILJ() && (anchorV4Param = getAnchorV4Param()) != null && (nativeParams = anchorV4Param.getNativeParams()) != null && nativeParams.getFromLive() && (iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class)) != null) {
            iAdapterService.setAutoUnmute(z);
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (getView() != null) {
            getPendantContainerComponentProxy().LJIJJ(C357840Dtj.LIZIZ(Integer.valueOf(newConfig.screenWidthDp)), C357840Dtj.LIZIZ(Integer.valueOf(newConfig.screenHeightDp)));
        }
    }

    public final void setContentTopMargin(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int iLIZ = C332600Cu7.LIZ();
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                if (C335350CyY.LIZ()) {
                    if (!getViewModel().M) {
                        iLIZ = 0;
                    }
                } else {
                    C333840Cw7.LIZ.getClass();
                    if (C333840Cw7.LIZ()) {
                        iLIZ = C333640Cvn.LIZ(R.dimen.__res_0x7f0702c4);
                    }
                }
                marginLayoutParams.topMargin = iLIZ;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
            }
        }
    }

    @Override // com.bytedance.android.shopping.anchorv3.compat.VideoZoomableToggleBottomSheetFragment
    public void zoomVideo(float f) {
        int height;
        int i;
        super.zoomVideo(f);
        int videoZoomPeekHeight = getVideoZoomPeekHeight();
        if (f <= 0.0f) {
            i = (int) (videoZoomPeekHeight * (1 + f));
        } else {
            RecyclerView recyclerView = getTabBindAndScrollReactComponent().d;
            if (recyclerView != null) {
                height = recyclerView.getHeight();
            } else {
                height = videoZoomPeekHeight;
            }
            i = (int) (videoZoomPeekHeight + ((height - videoZoomPeekHeight) * f));
        }
        IPageStateListenerHelper iPageStateListenerHelper = getViewModel().G2;
        if (iPageStateListenerHelper != null) {
            iPageStateListenerHelper.onPageHeightChange(i, videoZoomPeekHeight, f);
        }
    }

    private final void associatedActionWithStatusBar(boolean z) {
        View viewFindViewById;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Dialog dialog = getDialog();
        View viewFindViewById2 = null;
        if (dialog != null) {
            viewFindViewById = dialog.findViewById(R.id.d2u);
        } else {
            viewFindViewById = null;
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            viewFindViewById2 = dialog2.findViewById(R.id.kj7);
        }
        if (z) {
            customizeStatusBar();
            return;
        }
        int statusBarHeight = StatusBarUtils.getStatusBarHeight(getContext());
        if (viewFindViewById != null) {
            ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.topMargin = statusBarHeight;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById, marginLayoutParams);
            }
        }
        if (viewFindViewById2 == null) {
            return;
        }
        viewFindViewById2.setVisibility(0);
        viewFindViewById2.setAlpha(1.0f);
        ViewGroup.LayoutParams layoutParams2 = viewFindViewById2.getLayoutParams();
        layoutParams2.height = statusBarHeight;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById2, layoutParams2);
    }

    public final void doWhenShow(final DialogInterface dialog) {
        View view;
        String fractionListenerId;
        V4NativeParams nativeParams;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        ECAnchorV3Service.LIZ.getClass();
        Iterator<Function1<String, Unit>> it = ECAnchorV3Service.LIZLLL.iterator();
        while (it.hasNext()) {
            Function1<String, Unit> next = it.next();
            AnchorV4Param anchorV4Param = getAnchorV4Param();
            if (anchorV4Param != null && (nativeParams = anchorV4Param.getNativeParams()) != null) {
                fractionListenerId = nativeParams.getFractionListenerId();
            } else {
                fractionListenerId = null;
            }
            next.invoke(fractionListenerId);
        }
        InterfaceC333750Cvy interfaceC333750Cvy = this.multiPdManager;
        if (interfaceC333750Cvy != null) {
            interfaceC333750Cvy.LJFF(this);
        }
        if (this.multiPdManager != null && (view = getView()) != null) {
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0CwQ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ToggleBottomSheetDialog toggleBottomSheetDialog;
                    DialogInterface dialogInterface = dialog;
                    if ((dialogInterface instanceof ToggleBottomSheetDialog) && (toggleBottomSheetDialog = (ToggleBottomSheetDialog) dialogInterface) != null) {
                        toggleBottomSheetDialog.setCanceledOnTouchOutside(true);
                    }
                }
            }, 500L);
        }
    }

    public final void showOrHideNavTab(boolean z) {
        View viewFindViewById;
        if (getAnchorV4VM().P1 == null) {
            Dialog dialog = getDialog();
            View viewFindViewById2 = null;
            if (dialog != null) {
                viewFindViewById = dialog.findViewById(R.id.avm);
            } else {
                viewFindViewById = null;
            }
            Dialog dialog2 = getDialog();
            if (dialog2 != null) {
                viewFindViewById2 = dialog2.findViewById(R.id.avr);
            }
            if (viewFindViewById != null) {
                C0DU9.LJII(viewFindViewById, z);
            }
            if (viewFindViewById2 != null) {
                C0DU9.LJII(viewFindViewById2, z);
            }
            if (viewFindViewById != null) {
                viewFindViewById.setClickable(z);
            }
            if (viewFindViewById2 != null) {
                viewFindViewById2.setClickable(z);
            }
        } else {
            InterfaceC327940Cmb interfaceC327940Cmb = getAnchorV4VM().P1;
            if (interfaceC327940Cmb != null) {
                interfaceC327940Cmb.LJIIIIZZ(z);
            }
        }
        associatedActionWithStatusBar(z);
    }

    @Override // com.bytedance.android.shopping.anchorv3.compat.ToggleBottomSheetFragment
    public void whenRenderReady(int i) {
        int iLIZ;
        if (C335350CyY.LIZ()) {
            iLIZ = -StatusBarUtils.getStatusBarHeight(getContext());
        } else {
            C333840Cw7.LIZ.getClass();
            if (C333840Cw7.LIZ()) {
                iLIZ = C333640Cvn.LIZ(R.dimen.__res_0x7f0702c4) - StatusBarUtils.getStatusBarHeight(getContext());
            } else {
                iLIZ = 0;
            }
        }
        int i2 = i + iLIZ;
        C333700Cvt pageOffsetElementsOffsetComponent = getPageOffsetElementsOffsetComponent();
        pageOffsetElementsOffsetComponent.LIZ(0.0f);
        pageOffsetElementsOffsetComponent.LIZJ.LIZLLL = pageOffsetElementsOffsetComponent.LIZ.pl1().LJIIJ;
        if (pageOffsetElementsOffsetComponent.LIZ.M) {
            C331800Csp c331800Csp = pageOffsetElementsOffsetComponent.LIZJ;
            c331800Csp.LIZJ = (i2 - c331800Csp.LIZLLL) + C332600Cu7.LIZ();
        } else {
            C331800Csp c331800Csp2 = pageOffsetElementsOffsetComponent.LIZJ;
            c331800Csp2.LIZJ = i2 - c331800Csp2.LIZLLL;
        }
        if (isAdded()) {
            getConfigPageAdapterComponent().LJJIIJ(i2);
        }
        getWireFrameComponent().LJIILIIL(getSharedUIVariables().LIZLLL, false);
    }

    public final void initBottomNavByType(boolean z) {
        C325330CiO c325330CiO;
        int i;
        if (z) {
            if (this.bottomNavSliceComponent != null) {
                return;
            }
        } else if (this.bottomButtonComponent != null) {
            return;
        }
        RecyclerView recyclerView = null;
        C325890CjI c325890CjI = null;
        if (z) {
            BottomButtonComponent bottomButtonComponent = this.bottomButtonComponent;
            if (bottomButtonComponent != null) {
                bottomButtonComponent.a.b2 = null;
                EventBusWrapper.unregister(bottomButtonComponent);
                C325330CiO c325330CiO2 = bottomButtonComponent.c;
                if (c325330CiO2 != null) {
                    c325330CiO2.LIZJ();
                }
            }
            this.bottomButtonComponent = null;
            AnchorV4VM viewModel = getViewModel();
            Dialog dialog = getDialog();
            if (dialog != null) {
                c325890CjI = (C325890CjI) dialog.findViewById(R.id.arv);
            }
            this.bottomNavSliceComponent = new C325920CjL(viewModel, c325890CjI, getConfigPageAdapterComponent().LJIIL().I);
            return;
        }
        C325920CjL c325920CjL = this.bottomNavSliceComponent;
        if (c325920CjL != null) {
            c325920CjL.LJII();
        }
        this.bottomNavSliceComponent = null;
        AnchorV4VM viewModel2 = getViewModel();
        FragmentManager fragmentManager = getFragmentManager();
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            c325330CiO = (C325330CiO) dialog2.findViewById(R.id.aro);
        } else {
            c325330CiO = null;
        }
        View view = getView();
        if (view != null) {
            if (C334320Cwt.LIZLLL) {
                i = R.id.aui;
            } else {
                i = R.id.auh;
            }
            recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i);
        }
        this.bottomButtonComponent = new BottomButtonComponent(viewModel2, fragmentManager, c325330CiO, recyclerView, getConfigPageAdapterComponent().LJIIL().I);
    }

    @Override // com.bytedance.android.shopping.anchorv3.compat.ToggleBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String sessionId;
        String sourceBtmToken;
        String sessionId2;
        V4NativeParams nativeParams;
        boolean z;
        String fractionListenerId;
        V4NativeParams nativeParams2;
        IFragmentDispatcher fragmentDispatcher;
        C0D25 c0d25 = C0D25.LIZ;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        c0d25.getClass();
        C0D23.LIZ.getClass();
        if (C0D23.LIZ().LIZJ()) {
            long j = C0D25.LIZJ;
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService != null) {
                iShoppingPerfOptService.requestBlockGc(contextRequireContext, j);
            }
        }
        C329020CoL.LIZ.getClass();
        if (C334150Cwc.LIZ().LIZJ()) {
            long jLIZ = C334150Cwc.LIZ().LIZ();
            if (jLIZ > 0) {
                C329020CoL.LIZ(true);
                C329020CoL.LIZIZ.postDelayed(RunnableC334060CwT.a, jLIZ);
            }
        }
        super.onCreate(bundle);
        getViewModel().C2 = this;
        EventBusWrapper.register(this);
        getViewModel().pl1().LJJII = System.currentTimeMillis();
        PdpSliceRegister pdpSliceRegister = PdpSliceRegister.LIZ;
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        pdpSliceRegister.getClass();
        PdpSliceRegister.LIZ(contextRequireContext2);
        AnchorV4Param anchorV4Param = getAnchorV4Param();
        if (anchorV4Param != null) {
            sessionId = anchorV4Param.getSessionId();
        } else {
            sessionId = null;
        }
        C334280Cwp c334280Cwp = C333680Cvr.LIZ.get(sessionId);
        if (c334280Cwp != null) {
            c334280Cwp.LIZ = true;
        }
        getViewModel().cl1(getAnchorV4Param(), this, this, false, false);
        AnchorV4VM viewModel = getViewModel();
        viewModel.getClass();
        viewModel.o = this;
        viewModel.p = this;
        AnchorV4VM viewModel2 = getViewModel();
        Context contextRequireContext3 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
        viewModel2.Ol1(contextRequireContext3, bundle);
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        C334200Cwh.LIZ(fragmentActivityRequireActivity);
        EventBusWrapper.post(new AnchorV4OpenedEvent());
        if (this.multiPdManager == null || !ECExperiments.LJJII()) {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            AnchorV4Param anchorV4Param2 = getAnchorV4Param();
            if (anchorV4Param2 != null && (nativeParams = anchorV4Param2.getNativeParams()) != null) {
                sourceBtmToken = nativeParams.getSourceBtmToken();
            } else {
                sourceBtmToken = null;
            }
            btmSDK.registerBtmPageOnCreate(this, "a1.b8094", sourceBtmToken);
            AnchorV4Param anchorV4Param3 = getAnchorV4Param();
            if (anchorV4Param3 != null && (sessionId2 = anchorV4Param3.getSessionId()) != null) {
                AnchorV4DataManager.LIZ.getClass();
                AnchorV4DataManager.LJIIJ(this, sessionId2);
            }
        }
        getViewModel().d = BtmSDK.INSTANCE.getPageId(PageFinder.via((Fragment) this));
        getVideoAndLiveWindowComponent().getClass();
        IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService != null && (fragmentDispatcher = iAdapterService.getFragmentDispatcher()) != null) {
            fragmentDispatcher.onActivityCreated(this);
        }
        getLifecycleOwner();
        getLifecycle().addObserver(getViewModel());
        getViewModel().V0 = new ALambdaS838S0100000_7(this, 309);
        adjustPanelHeight();
        getJsEventHandler().LIZIZ(this);
        ECAnchorV3Service.LIZ.getClass();
        Iterator<Function1<String, Unit>> it = ECAnchorV3Service.LJII.iterator();
        while (it.hasNext()) {
            Function1<String, Unit> next = it.next();
            AnchorV4Param anchorV4Param4 = getAnchorV4Param();
            if (anchorV4Param4 != null && (nativeParams2 = anchorV4Param4.getNativeParams()) != null) {
                fractionListenerId = nativeParams2.getFractionListenerId();
            } else {
                fractionListenerId = null;
            }
            next.invoke(fractionListenerId);
        }
        IPreConnectAbility iPreConnectAbilityLIZ = C350570Di0.LIZ();
        if (iPreConnectAbilityLIZ != null) {
            PreConnectAbilityExt.INSTANCE.preConnectHost(iPreConnectAbilityLIZ, this, C415730GBs.LIZ, null);
        }
        configLiveAutoUnmute(false);
        IEShoppingHostService hostService = getHostService();
        if (hostService != null) {
            hostService.onEnterConvertPage(hashCode());
        }
        PdpOpenMonitor pdpOpenMonitor = getViewModel().G3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call AnchorV4Fragment.onCreate this=");
        sb.append(this.instanceId);
        sb.append(" restore=");
        if (bundle != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        String strRelease = StringBuilderCache.release(sb);
        Lazy<Integer> lazy = PdpOpenMonitor.LJ;
        pdpOpenMonitor.LIZ(strRelease, false);
        if (C335980CzZ.LIZ) {
            getViewModel().rm1(new C319600CXz(true, null));
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Window window;
        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ;
        IECUserTrackerMarketingService marketingService;
        String str;
        IFragmentDispatcher fragmentDispatcher;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        if (clearScreenUponCard()) {
            if (getViewModel().pl1().LJFF) {
                ECLiveClearScreen.INSTANCE.clearScreen(5, "clear_screen_upon_card");
            } else {
                ECLiveClearScreen.INSTANCE.clearScreen(4, "clear_screen_upon_card");
            }
        } else if (clearScreenUponList()) {
            if (getViewModel().pl1().LJFF) {
                ECLiveClearScreen.INSTANCE.clearScreen(3, "clear_screen_upon_list");
                ILiveCommerceService iLiveCommerceService = (ILiveCommerceService) ECSdk.INSTANCE.getService(ILiveCommerceService.class);
                if (iLiveCommerceService != null) {
                    FragmentActivity activity = getActivity();
                    String name = getClass().getName();
                    Dialog dialog2 = getDialog();
                    if (dialog2 != null) {
                        window = dialog2.getWindow();
                    } else {
                        window = null;
                    }
                    iLiveCommerceService.toHalfScreen(activity, name, window);
                }
            }
            ECLiveClearScreen.INSTANCE.updateProductDetailStatus(false, 1);
        }
        C329560CpD videoAndLiveWindowComponent = getVideoAndLiveWindowComponent();
        videoAndLiveWindowComponent.getClass();
        ECSdk eCSdk = ECSdk.INSTANCE;
        IAdapterService iAdapterService = (IAdapterService) eCSdk.getService(IAdapterService.class);
        if (iAdapterService != null && (fragmentDispatcher = iAdapterService.getFragmentDispatcher()) != null) {
            FrameLayout frameLayout = videoAndLiveWindowComponent.c;
            if (frameLayout != null) {
                fragmentDispatcher.onDismiss(this, frameLayout);
            } else {
                "Required value was null.".toString();
                throw new IllegalStateException("Required value was null.");
            }
        }
        if (getNeedInterceptVideo()) {
            C329560CpD videoAndLiveWindowComponent2 = getVideoAndLiveWindowComponent();
            Context context = getContext();
            videoAndLiveWindowComponent2.f1468m = true;
            C340310DFq c340310DFq = C340310DFq.LIZIZ;
            c340310DFq.interruptResumePlayerOnResume(false, context);
            boolean zIsPlaying = c340310DFq.isPlaying();
            if (videoAndLiveWindowComponent2.l && !zIsPlaying) {
                c340310DFq.recoverVideo();
            }
            c340310DFq.recoverAudio();
        }
        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
        AnchorV4VM viewModel = getViewModel();
        c326810Ckm.getClass();
        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ2 = C326810Ckm.LIZIZ(viewModel);
        if (anchorV4TrackerImplLIZIZ2 != null) {
            if (this.closeFromProductList) {
                str = "switch_products";
            } else {
                str = "slide";
            }
            anchorV4TrackerImplLIZIZ2.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("close_method", str));
            anchorV4TrackerImplLIZIZ2.LIZ("close_product_detail", true, "", false, null);
        }
        getViewModel().pl1().LJII = true;
        Context context2 = getContext();
        if (context2 != null) {
            IECUserTrackerService iECUserTrackerService = (IECUserTrackerService) eCSdk.getService(IECUserTrackerService.class);
            if (iECUserTrackerService != null && (marketingService = iECUserTrackerService.getMarketingService()) != null) {
                marketingService.postAction("product_detail_visit_seconds", PostActionType.END_DURATION, "product_detail");
            }
            IECUserTrackerService iECUserTrackerService2 = (IECUserTrackerService) eCSdk.getService(IECUserTrackerService.class);
            if (iECUserTrackerService2 != null) {
                iECUserTrackerService2.leavePage(new UserTrackerContext(context2, "product_detail", true, this, null));
            }
        }
        if (getViewModel().pl1().LJIIJJI && (anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(getViewModel())) != null) {
            anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("page_type", "half_screen"));
            anchorV4TrackerImplLIZIZ.LIZ("close_product_detail_preload", true, "", false, null);
        }
        Function0<Unit> function0 = this.wrapperActivityCallback;
        if (function0 != null) {
            function0.invoke();
        }
        Map<String, ECParamTracker> map = ECParamTrackerCenter.LIZ;
        ECParamTrackerCenter.LIZ(getViewModel().c);
        InterfaceC333750Cvy interfaceC333750Cvy = this.multiPdManager;
        if (interfaceC333750Cvy != null) {
            interfaceC333750Cvy.LJIIJ(this);
        }
        HalfPageFloatContainerManager.INSTANCE.removeContainerListener(this.halfPageFloatContainerListener);
    }

    @Override // com.bytedance.android.shopping.anchorv3.compat.ToggleBottomSheetFragment
    public void onExpandStateChanged(boolean z) {
        String entranceInfo;
        JSONObject jSONObjectLJIJI;
        String strOptString;
        String entranceInfo2;
        JSONObject jSONObjectLJIJI2;
        GlobalActionHandler globalActionHandler;
        Window window;
        Window window2;
        Window window3;
        Window window4;
        super.onExpandStateChanged(z);
        if (getNeedInterceptVideo()) {
            getVideoAndLiveWindowComponent().LJJLIIIIJ(z, isResumed());
        }
        EventBusWrapper.post(new LivePDPExpandedEvent(z));
        C328100Cmr.LIZIZ.LIZ = z;
        String strOptString2 = null;
        if (getViewModel().pl1().LJFF != z) {
            if (clearScreenUponCard()) {
                if (z) {
                    ECLiveClearScreen.INSTANCE.clearScreen(2, "clear_screen_upon_card");
                    ILiveCommerceService iLiveCommerceService = (ILiveCommerceService) ECSdk.INSTANCE.getService(ILiveCommerceService.class);
                    if (iLiveCommerceService != null) {
                        FragmentActivity activity = getActivity();
                        String name = getClass().getName();
                        Dialog dialog = getDialog();
                        if (dialog != null) {
                            window4 = dialog.getWindow();
                        } else {
                            window4 = null;
                        }
                        iLiveCommerceService.toFullScreen(activity, name, window4);
                    }
                } else {
                    ECLiveClearScreen.INSTANCE.clearScreen(3, "clear_screen_upon_card");
                    ILiveCommerceService iLiveCommerceService2 = (ILiveCommerceService) ECSdk.INSTANCE.getService(ILiveCommerceService.class);
                    if (iLiveCommerceService2 != null) {
                        FragmentActivity activity2 = getActivity();
                        String name2 = getClass().getName();
                        Dialog dialog2 = getDialog();
                        if (dialog2 != null) {
                            window3 = dialog2.getWindow();
                        } else {
                            window3 = null;
                        }
                        iLiveCommerceService2.toHalfScreen(activity2, name2, window3);
                    }
                }
            } else if (clearScreenUponList()) {
                if (z) {
                    ECLiveClearScreen.INSTANCE.clearScreen(2, "clear_screen_upon_list");
                    ILiveCommerceService iLiveCommerceService3 = (ILiveCommerceService) ECSdk.INSTANCE.getService(ILiveCommerceService.class);
                    if (iLiveCommerceService3 != null) {
                        FragmentActivity activity3 = getActivity();
                        String name3 = getClass().getName();
                        Dialog dialog3 = getDialog();
                        if (dialog3 != null) {
                            window2 = dialog3.getWindow();
                        } else {
                            window2 = null;
                        }
                        iLiveCommerceService3.toFullScreen(activity3, name3, window2);
                    }
                } else {
                    ECLiveClearScreen.INSTANCE.clearScreen(3, "clear_screen_upon_list");
                    ILiveCommerceService iLiveCommerceService4 = (ILiveCommerceService) ECSdk.INSTANCE.getService(ILiveCommerceService.class);
                    if (iLiveCommerceService4 != null) {
                        FragmentActivity activity4 = getActivity();
                        String name4 = getClass().getName();
                        Dialog dialog4 = getDialog();
                        if (dialog4 != null) {
                            window = dialog4.getWindow();
                        } else {
                            window = null;
                        }
                        iLiveCommerceService4.toHalfScreen(activity4, name4, window);
                    }
                }
            }
            IPageStateListenerHelper iPageStateListenerHelper = getViewModel().G2;
            if (iPageStateListenerHelper != null) {
                iPageStateListenerHelper.onPageExpandedStateChange(z);
            }
        }
        getViewModel().lm1(z);
        if (z && (globalActionHandler = getViewModel().H2) != null) {
            globalActionHandler.LJFF();
        }
        CommonMeta commonMetaBl1 = getViewModel().bl1();
        if (commonMetaBl1 != null && (entranceInfo = commonMetaBl1.getEntranceInfo()) != null && (jSONObjectLJIJI = C337620D5h.LJIJI(entranceInfo)) != null && (strOptString = jSONObjectLJIJI.optString("creative_id")) != null) {
            AdLogUtils adLogUtils = AdLogUtils.LIZ;
            CommonMeta commonMetaBl12 = getViewModel().bl1();
            if (commonMetaBl12 != null && (entranceInfo2 = commonMetaBl12.getEntranceInfo()) != null && (jSONObjectLJIJI2 = C337620D5h.LJIJI(entranceInfo2)) != null) {
                strOptString2 = jSONObjectLJIJI2.optString("log_extra");
            }
            adLogUtils.getClass();
            AdLogUtils.LJ(strOptString, strOptString2);
        }
    }

    @Override // com.bytedance.android.shopping.anchorv3.compat.VideoZoomableToggleBottomSheetFragment, com.bytedance.android.shopping.anchorv3.compat.ToggleBottomSheetFragment
    public void onOffset(float f) {
        String fractionListenerId;
        V4NativeParams nativeParams;
        super.onOffset(f);
        getConfigPageAdapterComponent().LJJIJIIJIL(f);
        C333700Cvt pageOffsetElementsOffsetComponent = getPageOffsetElementsOffsetComponent();
        pageOffsetElementsOffsetComponent.LIZ(f);
        if (pageOffsetElementsOffsetComponent.LIZJ.LIZ < 0.4f && f >= 0.4f) {
            BottomSheetBehavior<View> bottomSheetBehavior = pageOffsetElementsOffsetComponent.LIZLLL;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.setState(3);
            }
            View view = pageOffsetElementsOffsetComponent.LJ;
            if (view != null) {
                view.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
            }
            if (!pageOffsetElementsOffsetComponent.LIZIZ.isDetached() && !pageOffsetElementsOffsetComponent.LIZIZ.isRemoving() && pageOffsetElementsOffsetComponent.LIZIZ.getActivity() != null) {
                C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                AnchorV4VM anchorV4VM = pageOffsetElementsOffsetComponent.LIZ;
                c326810Ckm.getClass();
                AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                if (anchorV4TrackerImplLIZIZ != null) {
                    anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("btm", "a1.b8094.c0.d0"));
                    anchorV4TrackerImplLIZIZ.LIZ("draw_product_detail_page", false, "", true, PageFinder.via(pageOffsetElementsOffsetComponent.LIZIZ));
                }
            }
            Function1<Boolean, Unit> function1 = pageOffsetElementsOffsetComponent.LJII;
            if (function1 != null) {
                function1.invoke(Boolean.TRUE);
            }
            InterfaceC327280ClX interfaceC327280ClX = pageOffsetElementsOffsetComponent.LJI;
            if (interfaceC327280ClX != null) {
                interfaceC327280ClX.toggleStatusFont(true);
            }
        }
        if (pageOffsetElementsOffsetComponent.LIZJ.LIZ >= 0.4f && f < 0.4f) {
            BottomSheetBehavior<View> bottomSheetBehavior2 = pageOffsetElementsOffsetComponent.LIZLLL;
            if (bottomSheetBehavior2 != null) {
                bottomSheetBehavior2.setState(4);
            }
            View view2 = pageOffsetElementsOffsetComponent.LJ;
            if (view2 != null) {
                view2.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
            }
            Function1<Boolean, Unit> function12 = pageOffsetElementsOffsetComponent.LJII;
            if (function12 != null) {
                function12.invoke(Boolean.FALSE);
            }
            InterfaceC327280ClX interfaceC327280ClX2 = pageOffsetElementsOffsetComponent.LJI;
            if (interfaceC327280ClX2 != null) {
                interfaceC327280ClX2.toggleStatusFont(false);
            }
        }
        pageOffsetElementsOffsetComponent.LIZJ.LIZ = f;
        Iterator<InterfaceC328310CnC> it = pageOffsetElementsOffsetComponent.LIZ.q.iterator();
        while (it.hasNext()) {
            it.next().onOffset(f);
        }
        getStrandRelatedComponent().LJ(f);
        getHalfTopBannerComponent().LJ(f);
        getTabBindAndScrollReactComponent().LIZIZ(f);
        InterfaceC333750Cvy interfaceC333750Cvy = this.multiPdManager;
        if (interfaceC333750Cvy != null) {
            interfaceC333750Cvy.LJII(f, getPeekHeight());
        }
        hookStatusBarToOffset(f);
        ECAnchorV3Service.LIZ.getClass();
        Iterator<Function2<String, Float, Unit>> it2 = ECAnchorV3Service.LIZIZ.iterator();
        while (it2.hasNext()) {
            Function2<String, Float, Unit> next = it2.next();
            AnchorV4Param anchorV4Param = getAnchorV4Param();
            if (anchorV4Param != null && (nativeParams = anchorV4Param.getNativeParams()) != null) {
                fractionListenerId = nativeParams.getFractionListenerId();
            } else {
                fractionListenerId = null;
            }
            next.invoke(fractionListenerId, Float.valueOf(f));
        }
    }

    public final void logEnterProductDetail(String str) {
        int i;
        String skuId;
        Long productMinPrice;
        Long discountMinPrice;
        Long regularPrice;
        Long subsidyPrice;
        Long subsidyMarketPrice;
        String productBuyStatus;
        String frameCovImage;
        V4NativeParams nativeParams;
        String skuId2;
        Long productMinPrice2;
        Long discountMinPrice2;
        Long regularPrice2;
        Long subsidyPrice2;
        String productBuyStatus2;
        Long subsidyMarketPrice2;
        Object obj;
        Object obj2;
        String topLabelText;
        String frameCovImage2;
        String sourcePage;
        V4NativeParams nativeParams2;
        V4NativeParams nativeParams3;
        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
        AnchorV4VM viewModel = getViewModel();
        c326810Ckm.getClass();
        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(viewModel);
        String str2 = ProfileManager.VERSION;
        String str3 = "3_4";
        String sourcePage2 = null;
        if (anchorV4TrackerImplLIZIZ != null) {
            Pair[] pairArr = new Pair[15];
            pairArr[0] = TuplesKt.to("log_id", getViewModel().vl1().LIZIZ);
            CommonMeta commonMetaBl1 = getViewModel().bl1();
            if (commonMetaBl1 != null) {
                skuId2 = commonMetaBl1.getSkuId();
            } else {
                skuId2 = null;
            }
            pairArr[1] = TuplesKt.to("sku_id", skuId2);
            CommonMeta commonMetaBl12 = getViewModel().bl1();
            if (commonMetaBl12 != null) {
                productMinPrice2 = commonMetaBl12.getProductMinPrice();
            } else {
                productMinPrice2 = null;
            }
            pairArr[2] = TuplesKt.to("effective_min_price", productMinPrice2);
            CommonMeta commonMetaBl13 = getViewModel().bl1();
            if (commonMetaBl13 != null) {
                discountMinPrice2 = commonMetaBl13.getDiscountMinPrice();
            } else {
                discountMinPrice2 = null;
            }
            pairArr[3] = TuplesKt.to("discount_min_price", discountMinPrice2);
            CommonMeta commonMetaBl14 = getViewModel().bl1();
            if (commonMetaBl14 != null) {
                regularPrice2 = commonMetaBl14.getRegularPrice();
            } else {
                regularPrice2 = null;
            }
            pairArr[4] = TuplesKt.to("regular_price", regularPrice2);
            CommonMeta commonMetaBl15 = getViewModel().bl1();
            if (commonMetaBl15 != null) {
                subsidyPrice2 = commonMetaBl15.getSubsidyPrice();
            } else {
                subsidyPrice2 = null;
            }
            pairArr[5] = TuplesKt.to("subsidy_price", subsidyPrice2);
            CommonMeta commonMetaBl16 = getViewModel().bl1();
            if (commonMetaBl16 != null) {
                productBuyStatus2 = commonMetaBl16.getProductBuyStatus();
            } else {
                productBuyStatus2 = null;
            }
            pairArr[6] = TuplesKt.to("product_buy_status", productBuyStatus2);
            CommonMeta commonMetaBl17 = getViewModel().bl1();
            if (commonMetaBl17 != null) {
                subsidyMarketPrice2 = commonMetaBl17.getSubsidyMarketPrice();
            } else {
                subsidyMarketPrice2 = null;
            }
            pairArr[7] = TuplesKt.to("subsidy_market_price", subsidyMarketPrice2);
            if (getViewModel().pl1().LJIILLIIL) {
                obj = "3_4";
            } else {
                obj = "1_1";
            }
            pairArr[8] = TuplesKt.to("main_pic_size", obj);
            if (!((IECHostService) ECServiceManager.INSTANCE.getService(IECHostService.class)).getIECHostUserService().isLogin()) {
                obj2 = "0";
            } else {
                obj2 = ProfileManager.VERSION;
            }
            pairArr[9] = TuplesKt.to("is_auth", obj2);
            AnchorV4Param anchorV4Param = getViewModel().e;
            if (anchorV4Param != null && (nativeParams3 = anchorV4Param.getNativeParams()) != null) {
                topLabelText = nativeParams3.getTopLabelText();
            } else {
                topLabelText = null;
            }
            pairArr[10] = TuplesKt.to("friends_ecom_tag", topLabelText);
            AnchorV4Param anchorV4Param2 = getAnchorV4Param();
            if (anchorV4Param2 != null && (nativeParams2 = anchorV4Param2.getNativeParams()) != null) {
                frameCovImage2 = nativeParams2.getFrameCovImage();
            } else {
                frameCovImage2 = null;
            }
            pairArr[11] = TuplesKt.to("has_frame_image", Boolean.valueOf(C337620D5h.LIZJ(frameCovImage2)));
            CommonMeta commonMetaBl18 = getViewModel().bl1();
            if (commonMetaBl18 != null) {
                sourcePage = commonMetaBl18.getSourcePage();
            } else {
                sourcePage = null;
            }
            pairArr[12] = TuplesKt.to("frame_image_identifier", sourcePage);
            pairArr[13] = TuplesKt.to("btm", "a1.b8094.c0.d0");
            pairArr[14] = TuplesKt.to("schema", getViewModel().ol1());
            anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsKt.mapOf(pairArr);
            i = 14;
            anchorV4TrackerImplLIZIZ.LIZ(str, true, "", false, PageFinder.via((Fragment) this));
        } else {
            i = 14;
        }
        Pair[] pairArr2 = new Pair[i];
        pairArr2[0] = TuplesKt.to("log_id", getViewModel().vl1().LIZIZ);
        CommonMeta commonMetaBl19 = getViewModel().bl1();
        if (commonMetaBl19 != null) {
            skuId = commonMetaBl19.getSkuId();
        } else {
            skuId = null;
        }
        pairArr2[1] = TuplesKt.to("sku_id", skuId);
        CommonMeta commonMetaBl110 = getViewModel().bl1();
        if (commonMetaBl110 != null) {
            productMinPrice = commonMetaBl110.getProductMinPrice();
        } else {
            productMinPrice = null;
        }
        pairArr2[2] = TuplesKt.to("effective_min_price", productMinPrice);
        CommonMeta commonMetaBl111 = getViewModel().bl1();
        if (commonMetaBl111 != null) {
            discountMinPrice = commonMetaBl111.getDiscountMinPrice();
        } else {
            discountMinPrice = null;
        }
        pairArr2[3] = TuplesKt.to("discount_min_price", discountMinPrice);
        CommonMeta commonMetaBl112 = getViewModel().bl1();
        if (commonMetaBl112 != null) {
            regularPrice = commonMetaBl112.getRegularPrice();
        } else {
            regularPrice = null;
        }
        pairArr2[4] = TuplesKt.to("regular_price", regularPrice);
        CommonMeta commonMetaBl113 = getViewModel().bl1();
        if (commonMetaBl113 != null) {
            subsidyPrice = commonMetaBl113.getSubsidyPrice();
        } else {
            subsidyPrice = null;
        }
        pairArr2[5] = TuplesKt.to("subsidy_price", subsidyPrice);
        CommonMeta commonMetaBl114 = getViewModel().bl1();
        if (commonMetaBl114 != null) {
            subsidyMarketPrice = commonMetaBl114.getSubsidyMarketPrice();
        } else {
            subsidyMarketPrice = null;
        }
        pairArr2[6] = TuplesKt.to("subsidy_market_price", subsidyMarketPrice);
        CommonMeta commonMetaBl115 = getViewModel().bl1();
        if (commonMetaBl115 != null) {
            productBuyStatus = commonMetaBl115.getProductBuyStatus();
        } else {
            productBuyStatus = null;
        }
        pairArr2[7] = TuplesKt.to("product_buy_status", productBuyStatus);
        if (!getViewModel().pl1().LJIILLIIL) {
            str3 = "1_1";
        }
        pairArr2[8] = TuplesKt.to("main_pic_size", str3);
        if (!((IECHostService) ECServiceManager.INSTANCE.getService(IECHostService.class)).getIECHostUserService().isLogin()) {
            str2 = "0";
        }
        pairArr2[9] = TuplesKt.to("is_auth", str2);
        pairArr2[10] = TuplesKt.to("pdp_type", getPDPType());
        pairArr2[11] = TuplesKt.to("status", "0");
        AnchorV4Param anchorV4Param3 = getAnchorV4Param();
        if (anchorV4Param3 != null && (nativeParams = anchorV4Param3.getNativeParams()) != null) {
            frameCovImage = nativeParams.getFrameCovImage();
        } else {
            frameCovImage = null;
        }
        pairArr2[12] = TuplesKt.to("has_frame_image", Boolean.valueOf(C337620D5h.LIZJ(frameCovImage)));
        CommonMeta commonMetaBl116 = getViewModel().bl1();
        if (commonMetaBl116 != null) {
            sourcePage2 = commonMetaBl116.getSourcePage();
        }
        pairArr2[13] = TuplesKt.to("frame_image_identifier", sourcePage2);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr2);
        LinkedTreeMap<String, Object> linkedTreeMapIm1 = getViewModel().im1();
        if (linkedTreeMapIm1 != null) {
            mapMutableMapOf.putAll(linkedTreeMapIm1);
        }
        C338520D8t.LIZ.getClass();
        C338520D8t.LIZJ(mapMutableMapOf);
    }

    @Override // com.bytedance.android.shopping.anchorv3.compat.VideoZoomableToggleBottomSheetFragment, com.bytedance.android.shopping.anchorv3.compat.ToggleBottomSheetFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        AnchorV4SlideContainer anchorV4SlideContainer;
        CompatFrameLayout compatFrameLayout;
        ToggleBottomSheetDialog toggleBottomSheetDialog;
        Context context;
        IECUserTrackerMarketingService marketingService;
        IFragmentDispatcher fragmentDispatcher;
        AnchorV4Fragment anchorV4Fragment = this;
        super.onActivityCreated(bundle);
        anchorV4Fragment.initActionContext();
        anchorV4Fragment.setupTopAndBottomNav();
        anchorV4Fragment.getConfigPageAdapterComponent().LJJIJLIJ();
        anchorV4Fragment.getViewModel().y2.LLJJJJLIIL(anchorV4Fragment.getConfigPageAdapterComponent().c, anchorV4Fragment.getTabBindAndScrollReactComponent().s, anchorV4Fragment.getVideoAndLiveWindowComponent(), anchorV4Fragment.getMoreVideoComponent());
        C329650CpM c329650CpM = anchorV4Fragment.getViewModel().x2;
        FrameLayout frameLayout = anchorV4Fragment.getVideoAndLiveWindowComponent().d;
        ALambdaS838S0100000_7 aLambdaS838S0100000_7 = new ALambdaS838S0100000_7(anchorV4Fragment, 305);
        c329650CpM.getClass();
        c329650CpM.LIZLLL = frameLayout;
        c329650CpM.LJ.LIZJ = aLambdaS838S0100000_7;
        if (ECSettingKeys.getPDP_TOP_GUIDE_GAUSS()) {
            anchorV4Fragment.getTopGuideGaussComponent().LJJJJL();
        }
        anchorV4Fragment.getTabBindAndScrollReactComponent().LJIJJLI();
        anchorV4Fragment.getVideoAndLiveWindowComponent().getClass();
        ECSdk eCSdk = ECSdk.INSTANCE;
        IAdapterService iAdapterService = (IAdapterService) eCSdk.getService(IAdapterService.class);
        if (iAdapterService != null && (fragmentDispatcher = iAdapterService.getFragmentDispatcher()) != null) {
            fragmentDispatcher.onActivityCreated(anchorV4Fragment);
        }
        anchorV4Fragment.customizeStatusBar();
        AnchorV4VM viewModel = anchorV4Fragment.getViewModel();
        AnonymousClass2 anonymousClass2 = new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment.onActivityCreated.2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((AnchorV4State) obj).getShowGuessULike();
            }
        };
        SubscriptionConfig subscriptionConfig = new SubscriptionConfig();
        subscriptionConfig.setSkipInitial(C337140D3l.LJ());
        anchorV4Fragment.selectSubscribe(viewModel, anonymousClass2, subscriptionConfig, new ALambdaS944S0100000_7(anchorV4Fragment, 51));
        AnchorV4VM viewModel2 = anchorV4Fragment.getViewModel();
        AnonymousClass4 anonymousClass4 = new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment.onActivityCreated.4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((AnchorV4State) obj).getTemplates();
            }
        };
        SubscriptionConfig subscriptionConfig2 = new SubscriptionConfig();
        subscriptionConfig2.setSkipInitial(C337140D3l.LJ());
        anchorV4Fragment.selectSubscribe(viewModel2, anonymousClass4, subscriptionConfig2, new ALambdaS944S0100000_7(anchorV4Fragment, 59));
        AnchorV4VM viewModel3 = anchorV4Fragment.getViewModel();
        AnonymousClass6 anonymousClass6 = new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment.onActivityCreated.6
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((AnchorV4State) obj).getBottomTipsVisible();
            }
        };
        SubscriptionConfig subscriptionConfig3 = new SubscriptionConfig();
        subscriptionConfig3.setSkipInitial(C337140D3l.LJ());
        anchorV4Fragment.selectSubscribe(viewModel3, anonymousClass6, subscriptionConfig3, new ALambdaS944S0100000_7(anchorV4Fragment, 67));
        AnchorV4VM viewModel4 = anchorV4Fragment.getViewModel();
        AnonymousClass8 anonymousClass8 = new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment.onActivityCreated.8
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((AnchorV4State) obj).getShowMoreEntrance();
            }
        };
        AnonymousClass9 anonymousClass9 = new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment.onActivityCreated.9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((AnchorV4State) obj).getTopRightControlsVO();
            }
        };
        AnonymousClass10 anonymousClass10 = new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment.onActivityCreated.10
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((AnchorV4State) obj).getTopNavVO();
            }
        };
        SubscriptionConfig subscriptionConfig4 = new SubscriptionConfig();
        subscriptionConfig4.setSkipInitial(C337140D3l.LJ());
        anchorV4Fragment.selectSubscribe(viewModel4, anonymousClass8, anonymousClass9, anonymousClass10, subscriptionConfig4, new Function4<IdentitySubscriber, List<? extends String>, TopRightControlsVO, TopNavVO, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment.onActivityCreated.11
            {
                super(4);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(IdentitySubscriber identitySubscriber, List<? extends String> list, TopRightControlsVO topRightControlsVO, TopNavVO topNavVO) {
                IdentitySubscriber selectSubscribe = identitySubscriber;
                List<? extends String> list2 = list;
                TopRightControlsVO topRightControlsVO2 = topRightControlsVO;
                TopNavVO topNavVO2 = topNavVO;
                Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
                if (list2 != null && !list2.isEmpty()) {
                    if (topRightControlsVO2 != 0) {
                        topRightControlsVO2.setShowExtraElement(list2);
                    }
                    AnchorV4Fragment.this.getTabBindAndScrollReactComponent().LJJ(topRightControlsVO2, topNavVO2);
                }
                return Unit.INSTANCE;
            }
        });
        AnchorV4VM viewModel5 = anchorV4Fragment.getViewModel();
        AnonymousClass12 anonymousClass12 = new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment.onActivityCreated.12
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((AnchorV4State) obj).getQuestionnaireEntrance();
            }
        };
        SubscriptionConfig subscriptionConfig5 = new SubscriptionConfig();
        subscriptionConfig5.setSkipInitial(C337140D3l.LJ());
        anchorV4Fragment.selectSubscribe(viewModel5, anonymousClass12, subscriptionConfig5, new ALambdaS944S0100000_7(anchorV4Fragment, 42));
        AnchorV4VM viewModel6 = anchorV4Fragment.getViewModel();
        AnonymousClass14 anonymousClass14 = new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment.onActivityCreated.14
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((AnchorV4State) obj).getPendantContainerVO();
            }
        };
        SubscriptionConfig subscriptionConfig6 = new SubscriptionConfig();
        subscriptionConfig6.setSkipInitial(C337140D3l.LJ());
        anchorV4Fragment.selectSubscribe(viewModel6, anonymousClass14, subscriptionConfig6, new ALambdaS944S0100000_7(anchorV4Fragment, 43));
        AnchorV4VM viewModel7 = anchorV4Fragment.getViewModel();
        AnonymousClass16 anonymousClass16 = new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment.onActivityCreated.16
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((AnchorV4State) obj).getDetailImageList();
            }
        };
        SubscriptionConfig subscriptionConfig7 = new SubscriptionConfig();
        subscriptionConfig7.setSkipInitial(C337140D3l.LJ());
        anchorV4Fragment.selectSubscribe(viewModel7, anonymousClass16, subscriptionConfig7, new ALambdaS944S0100000_7(anchorV4Fragment, 44));
        AnchorV4VM viewModel8 = anchorV4Fragment.getViewModel();
        AnonymousClass18 anonymousClass18 = new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment.onActivityCreated.18
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((AnchorV4State) obj).getSupermarketCartBarData();
            }
        };
        SubscriptionConfig subscriptionConfig8 = new SubscriptionConfig();
        subscriptionConfig8.setSkipInitial(C337140D3l.LJ());
        anchorV4Fragment.selectSubscribe(viewModel8, anonymousClass18, subscriptionConfig8, new ALambdaS944S0100000_7(anchorV4Fragment, 45));
        AnchorV4VM viewModel9 = anchorV4Fragment.getViewModel();
        AnonymousClass20 anonymousClass20 = new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment.onActivityCreated.20
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((AnchorV4State) obj).getCommentPreloadData();
            }
        };
        SubscriptionConfig subscriptionConfig9 = new SubscriptionConfig();
        subscriptionConfig9.setSkipInitial(C337140D3l.LJ());
        anchorV4Fragment.selectSubscribe(viewModel9, anonymousClass20, subscriptionConfig9, new ALambdaS944S0100000_7(anchorV4Fragment, 46));
        AnchorV4VM viewModel10 = anchorV4Fragment.getViewModel();
        AnonymousClass22 anonymousClass22 = new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment.onActivityCreated.22
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((AnchorV4State) obj).getComponentVOS();
            }
        };
        AnonymousClass23 anonymousClass23 = new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment.onActivityCreated.23
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((AnchorV4State) obj).getDetailHeadVO();
            }
        };
        AnonymousClass24 anonymousClass24 = new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment.onActivityCreated.24
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((AnchorV4State) obj).getDetailImageVOS();
            }
        };
        AnonymousClass25 anonymousClass25 = new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment.onActivityCreated.25
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((AnchorV4State) obj).getUnifiedTipsVOS();
            }
        };
        AnonymousClass26 anonymousClass26 = new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment.onActivityCreated.26
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((AnchorV4State) obj).getGuessUVOS();
            }
        };
        SubscriptionConfig subscriptionConfig10 = new SubscriptionConfig();
        subscriptionConfig10.setSkipInitial(C337140D3l.LJ());
        anchorV4Fragment.selectSubscribe(viewModel10, anonymousClass22, anonymousClass23, anonymousClass24, anonymousClass25, anonymousClass26, subscriptionConfig10, new Function6<IdentitySubscriber, List<? extends ISlcAdapterItem>, C0CWZ, List<? extends C0CYK>, List<? extends C0CZO>, List<? extends C332620Cu9>, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment.onActivityCreated.27
            {
                super(6);
            }

            @Override // kotlin.jvm.functions.Function6
            public /* bridge */ /* synthetic */ Unit invoke(IdentitySubscriber identitySubscriber, List<? extends ISlcAdapterItem> list, C0CWZ c0cwz, List<? extends C0CYK> list2, List<? extends C0CZO> list3, List<? extends C332620Cu9> list4) {
                IdentitySubscriber selectSubscribe = identitySubscriber;
                Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
                selectSubscribe.withState(AnchorV4Fragment.this.getViewModel(), new ALambdaS21S0600000_7(AnchorV4Fragment.this, (AnchorV4Fragment) list, (List<? extends ISlcAdapterItem>) c0cwz, (C0CWZ) list2, (List<C0CYK>) list3, (List<C0CZO>) list4, (List<C332620Cu9>) 1));
                return Unit.INSTANCE;
            }
        });
        AnchorV4VM viewModel11 = anchorV4Fragment.getViewModel();
        AnonymousClass28 anonymousClass28 = new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment.onActivityCreated.28
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((AnchorV4State) obj).getShopRecommends();
            }
        };
        SubscriptionConfig subscriptionConfig11 = new SubscriptionConfig();
        subscriptionConfig11.setSkipInitial(C337140D3l.LJ());
        anchorV4Fragment.selectSubscribe(viewModel11, anonymousClass28, subscriptionConfig11, new ALambdaS944S0100000_7(anchorV4Fragment, 47));
        AnchorV4VM viewModel12 = anchorV4Fragment.getViewModel();
        AnonymousClass30 anonymousClass30 = new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment.onActivityCreated.30
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((AnchorV4State) obj).getInstantRevisionRecommendData();
            }
        };
        SubscriptionConfig subscriptionConfig12 = new SubscriptionConfig();
        subscriptionConfig12.setSkipInitial(C337140D3l.LJ());
        anchorV4Fragment.selectSubscribe(viewModel12, anonymousClass30, subscriptionConfig12, new ALambdaS944S0100000_7(anchorV4Fragment, 48));
        AnchorV4VM viewModel13 = anchorV4Fragment.getViewModel();
        AnonymousClass32 anonymousClass32 = new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment.onActivityCreated.32
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((AnchorV4State) obj).getCollapseInfo();
            }
        };
        SubscriptionConfig subscriptionConfig13 = new SubscriptionConfig();
        subscriptionConfig13.setSkipInitial(C337140D3l.LJ());
        anchorV4Fragment.selectSubscribe(viewModel13, anonymousClass32, subscriptionConfig13, new ALambdaS944S0100000_7(anchorV4Fragment, 49));
        AnchorV4VM viewModel14 = anchorV4Fragment.getViewModel();
        AnonymousClass34 anonymousClass34 = new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment.onActivityCreated.34
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((AnchorV4State) obj).getTopRightControlsVO();
            }
        };
        AnonymousClass35 anonymousClass35 = new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment.onActivityCreated.35
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((AnchorV4State) obj).getTopNavVO();
            }
        };
        SubscriptionConfig subscriptionConfig14 = new SubscriptionConfig();
        subscriptionConfig14.setSkipInitial(C337140D3l.LJ());
        anchorV4Fragment.selectSubscribe(viewModel14, anonymousClass34, anonymousClass35, subscriptionConfig14, new ALambdaS995S0100000_7(anchorV4Fragment, 5));
        AnchorV4VM viewModel15 = anchorV4Fragment.getViewModel();
        AnonymousClass37 anonymousClass37 = new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment.onActivityCreated.37
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((AnchorV4State) obj).getBottomButtonVO();
            }
        };
        SubscriptionConfig subscriptionConfig15 = new SubscriptionConfig();
        subscriptionConfig15.setSkipInitial(C337140D3l.LJ());
        anchorV4Fragment.selectSubscribe(viewModel15, anonymousClass37, subscriptionConfig15, new ALambdaS944S0100000_7(anchorV4Fragment, 50));
        AnchorV4VM viewModel16 = anchorV4Fragment.getViewModel();
        AnonymousClass39 anonymousClass39 = new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment.onActivityCreated.39
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((AnchorV4State) obj).getBottomNavVO();
            }
        };
        SubscriptionConfig subscriptionConfig16 = new SubscriptionConfig();
        subscriptionConfig16.setSkipInitial(C337140D3l.LJ());
        anchorV4Fragment.selectSubscribe(viewModel16, anonymousClass39, subscriptionConfig16, new ALambdaS944S0100000_7(anchorV4Fragment, 52));
        AnchorV4VM viewModel17 = anchorV4Fragment.getViewModel();
        AnonymousClass41 anonymousClass41 = new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment.onActivityCreated.41
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((AnchorV4State) obj).getHalfStrandVO();
            }
        };
        SubscriptionConfig subscriptionConfig17 = new SubscriptionConfig();
        subscriptionConfig17.setSkipInitial(C337140D3l.LJ());
        anchorV4Fragment.selectSubscribe(viewModel17, anonymousClass41, subscriptionConfig17, new ALambdaS944S0100000_7(anchorV4Fragment, 53));
        AnchorV4VM viewModel18 = anchorV4Fragment.getViewModel();
        AnonymousClass43 anonymousClass43 = new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment.onActivityCreated.43
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((AnchorV4State) obj).getScrollNodes();
            }
        };
        SubscriptionConfig subscriptionConfig18 = new SubscriptionConfig();
        subscriptionConfig18.setSkipInitial(C337140D3l.LJ());
        anchorV4Fragment.selectSubscribe(viewModel18, anonymousClass43, subscriptionConfig18, new ALambdaS944S0100000_7(anchorV4Fragment, 54));
        AnchorV4VM viewModel19 = anchorV4Fragment.getViewModel();
        AnonymousClass45 anonymousClass45 = new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment.onActivityCreated.45
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((AnchorV4State) obj).getSearchSuggest();
            }
        };
        SubscriptionConfig subscriptionConfig19 = new SubscriptionConfig();
        subscriptionConfig19.setSkipInitial(C337140D3l.LJ());
        anchorV4Fragment.selectSubscribe(viewModel19, anonymousClass45, subscriptionConfig19, new ALambdaS944S0100000_7(anchorV4Fragment, 55));
        AnchorV4VM viewModel20 = anchorV4Fragment.getViewModel();
        AnonymousClass47 anonymousClass47 = new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment.onActivityCreated.47
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((AnchorV4State) obj).getTopBannerVO();
            }
        };
        AnonymousClass48 anonymousClass48 = new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment.onActivityCreated.48
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((AnchorV4State) obj).getSearchSuggest();
            }
        };
        SubscriptionConfig subscriptionConfig20 = new SubscriptionConfig();
        subscriptionConfig20.setSkipInitial(C337140D3l.LJ());
        anchorV4Fragment.selectSubscribe(viewModel20, anonymousClass47, anonymousClass48, subscriptionConfig20, new ALambdaS995S0100000_7(anchorV4Fragment, 6));
        AnchorV4VM viewModel21 = anchorV4Fragment.getViewModel();
        AnonymousClass50 anonymousClass50 = new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment.onActivityCreated.50
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((AnchorV4State) obj).getTitleSingleLineData();
            }
        };
        SubscriptionConfig subscriptionConfig21 = new SubscriptionConfig();
        subscriptionConfig21.setSkipInitial(C337140D3l.LJ());
        anchorV4Fragment.selectSubscribe(viewModel21, anonymousClass50, subscriptionConfig21, new ALambdaS944S0100000_7(anchorV4Fragment, 56));
        AnchorV4VM viewModel22 = anchorV4Fragment.getViewModel();
        AnonymousClass52 anonymousClass52 = new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment.onActivityCreated.52
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((AnchorV4State) obj).getSmallVideoWindowVO();
            }
        };
        SubscriptionConfig subscriptionConfig22 = new SubscriptionConfig();
        subscriptionConfig22.setSkipInitial(C337140D3l.LJ());
        anchorV4Fragment.selectSubscribe(viewModel22, anonymousClass52, subscriptionConfig22, new ALambdaS944S0100000_7(anchorV4Fragment, 57));
        AnchorV4VM viewModel23 = anchorV4Fragment.getViewModel();
        AnonymousClass54 anonymousClass54 = new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment.onActivityCreated.54
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((AnchorV4State) obj).getComponentVOS();
            }
        };
        AnonymousClass55 anonymousClass55 = new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment.onActivityCreated.55
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((AnchorV4State) obj).getLastPageState();
            }
        };
        SubscriptionConfig subscriptionConfig23 = new SubscriptionConfig();
        subscriptionConfig23.setSkipInitial(C337140D3l.LJ());
        anchorV4Fragment.selectSubscribe(viewModel23, anonymousClass54, anonymousClass55, subscriptionConfig23, new ALambdaS995S0100000_7(anchorV4Fragment, 7));
        AnchorV4VM viewModel24 = anchorV4Fragment.getViewModel();
        AnonymousClass57 anonymousClass57 = new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment.onActivityCreated.57
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((AnchorV4State) obj).getShopFloatEntry();
            }
        };
        SubscriptionConfig subscriptionConfig24 = new SubscriptionConfig();
        subscriptionConfig24.setSkipInitial(C337140D3l.LJ());
        anchorV4Fragment.selectSubscribe(viewModel24, anonymousClass57, subscriptionConfig24, new ALambdaS944S0100000_7(anchorV4Fragment, 58));
        AnchorV4VM viewModel25 = anchorV4Fragment.getViewModel();
        AnonymousClass59 anonymousClass59 = new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment.onActivityCreated.59
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((AnchorV4State) obj).getAddCartGuide();
            }
        };
        SubscriptionConfig subscriptionConfig25 = new SubscriptionConfig();
        subscriptionConfig25.setSkipInitial(C337140D3l.LJ());
        anchorV4Fragment.selectSubscribe(viewModel25, anonymousClass59, subscriptionConfig25, new ALambdaS944S0100000_7(anchorV4Fragment, 60));
        AnchorV4VM viewModel26 = anchorV4Fragment.getViewModel();
        AnonymousClass61 anonymousClass61 = new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment.onActivityCreated.61
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((AnchorV4State) obj).getPlayBackEntryVO();
            }
        };
        SubscriptionConfig subscriptionConfig26 = new SubscriptionConfig();
        subscriptionConfig26.setSkipInitial(C337140D3l.LJ());
        anchorV4Fragment.selectSubscribe(viewModel26, anonymousClass61, subscriptionConfig26, new ALambdaS944S0100000_7(anchorV4Fragment, 61));
        AnchorV4VM viewModel27 = anchorV4Fragment.getViewModel();
        AnonymousClass63 anonymousClass63 = new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment.onActivityCreated.63
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((AnchorV4State) obj).getPendantsVOS();
            }
        };
        SubscriptionConfig subscriptionConfig27 = new SubscriptionConfig();
        subscriptionConfig27.setSkipInitial(C337140D3l.LJ());
        anchorV4Fragment.selectSubscribe(viewModel27, anonymousClass63, subscriptionConfig27, new ALambdaS944S0100000_7(anchorV4Fragment, 62));
        AnchorV4VM viewModel28 = anchorV4Fragment.getViewModel();
        AnonymousClass65 anonymousClass65 = new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment.onActivityCreated.65
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((AnchorV4State) obj).getIFindSameGoods();
            }
        };
        SubscriptionConfig subscriptionConfig28 = new SubscriptionConfig();
        subscriptionConfig28.setSkipInitial(C337140D3l.LJ());
        anchorV4Fragment.selectSubscribe(viewModel28, anonymousClass65, subscriptionConfig28, new ALambdaS944S0100000_7(anchorV4Fragment, 63));
        AnchorV4VM viewModel29 = anchorV4Fragment.getViewModel();
        AnonymousClass67 anonymousClass67 = new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment.onActivityCreated.67
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((AnchorV4State) obj).getGalleryVO();
            }
        };
        SubscriptionConfig subscriptionConfig29 = new SubscriptionConfig();
        subscriptionConfig29.setSkipInitial(C337140D3l.LJ());
        anchorV4Fragment.selectSubscribe(viewModel29, anonymousClass67, subscriptionConfig29, new ALambdaS944S0100000_7(anchorV4Fragment, 64));
        AnchorV4VM viewModel30 = anchorV4Fragment.getViewModel();
        AnonymousClass69 anonymousClass69 = new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment.onActivityCreated.69
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((AnchorV4State) obj).getMoreVideo();
            }
        };
        SubscriptionConfig subscriptionConfig30 = new SubscriptionConfig();
        subscriptionConfig30.setSkipInitial(C337140D3l.LJ());
        anchorV4Fragment.selectSubscribe(viewModel30, anonymousClass69, subscriptionConfig30, new ALambdaS944S0100000_7(anchorV4Fragment, 65));
        AnchorV4VM viewModel31 = anchorV4Fragment.getViewModel();
        AnonymousClass71 anonymousClass71 = new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment.onActivityCreated.71
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((AnchorV4State) obj).getHeadV2();
            }
        };
        SubscriptionConfig subscriptionConfig31 = new SubscriptionConfig();
        subscriptionConfig31.setSkipInitial(C337140D3l.LJ());
        anchorV4Fragment.selectSubscribe(viewModel31, anonymousClass71, subscriptionConfig31, new ALambdaS944S0100000_7(anchorV4Fragment, 66));
        anchorV4Fragment.getViewModel().Nl1(anchorV4Fragment);
        anchorV4Fragment.getTabBindAndScrollReactComponent().LJJIFFI();
        anchorV4Fragment.setOnBackClickListener(new ALambdaS838S0100000_7(anchorV4Fragment, 308));
        anchorV4Fragment.forbiddenDialogDrag();
        Context context2 = anchorV4Fragment.getContext();
        if (context2 != null) {
            IECUserTrackerService iECUserTrackerService = (IECUserTrackerService) eCSdk.getService(IECUserTrackerService.class);
            if (iECUserTrackerService != null) {
                anchorV4Fragment = anchorV4Fragment;
                iECUserTrackerService.enterPage(new UserTrackerContext(context2, "product_detail", true, anchorV4Fragment, null));
            }
            IECUserTrackerService iECUserTrackerService2 = (IECUserTrackerService) eCSdk.getService(IECUserTrackerService.class);
            if (iECUserTrackerService2 != null && (marketingService = iECUserTrackerService2.getMarketingService()) != null) {
                marketingService.postAction("product_detail_visit_seconds", PostActionType.START_DURATION, "product_detail");
            }
        }
        if (!ECExperiments.LJJII() && anchorV4Fragment.isFromLiveCartList() && C335370Cya.LIZ() && (context = anchorV4Fragment.getContext()) != null) {
            anchorV4Fragment.attachMultiPdManager(new AnchorV4MultiPdManager(context, anchorV4Fragment.getAnchorV4Param()));
        }
        final InterfaceC333750Cvy interfaceC333750Cvy = anchorV4Fragment.multiPdManager;
        if (interfaceC333750Cvy != null) {
            anchorV4Fragment.getViewModel().pm1(interfaceC333750Cvy.LJIIIZ());
            anchorV4Fragment.getViewModel().f7054X = interfaceC333750Cvy;
            View view = anchorV4Fragment.getView();
            CompatFrameLayout compatFrameLayout2 = null;
            if (view != null) {
                anchorV4SlideContainer = (AnchorV4SlideContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.as__res_0x7f0a099a);
            } else {
                anchorV4SlideContainer = null;
            }
            if ((anchorV4SlideContainer instanceof AnchorV4SlideContainer) && anchorV4SlideContainer != null) {
                anchorV4SlideContainer.setAnchorV4VM(anchorV4Fragment.getViewModel());
            }
            Dialog dialog = anchorV4Fragment.getDialog();
            if ((dialog instanceof ToggleBottomSheetDialog) && (toggleBottomSheetDialog = (ToggleBottomSheetDialog) dialog) != null) {
                toggleBottomSheetDialog.setCanceledOnTouchOutside(false);
            }
            View designBottomSheet = anchorV4Fragment.getDesignBottomSheet();
            if ((designBottomSheet instanceof CompatFrameLayout) && (compatFrameLayout = (CompatFrameLayout) designBottomSheet) != null) {
                compatFrameLayout.setTouchInterceptor(new C08KV() { // from class: X.0Cwa
                    @Override // X.C08KV
                    public final int LIZ(MotionEvent ev, View view2) {
                        Intrinsics.checkNotNullParameter(view2, "view");
                        Intrinsics.checkNotNullParameter(ev, "ev");
                        return 2;
                    }
                });
            }
            Dialog dialog2 = anchorV4Fragment.getDialog();
            if (dialog2 != null) {
                compatFrameLayout2 = (CompatFrameLayout) dialog2.findViewById(R.id.container);
            }
            if ((compatFrameLayout2 instanceof CompatFrameLayout) && compatFrameLayout2 != null) {
                compatFrameLayout2.setTouchInterceptor(new C08KV() { // from class: X.0Cvx
                    public boolean LIZ;
                    public Integer LIZIZ;

                    /* JADX WARN: Removed duplicated region for block: B:17:0x003b  */
                    @Override // X.C08KV
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final int LIZ(android.view.MotionEvent r7, android.view.View r8) {
                        /*
                            r6 = this;
                            java.lang.String r0 = "view"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                            java.lang.String r0 = "ev"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                            int r0 = r7.getActionIndex()
                            int r4 = r7.getPointerId(r0)
                            X.0Cvy r0 = r1
                            int r5 = r0.LJIIIZ()
                            int r1 = r7.getAction()
                            r3 = 0
                            r2 = 1
                            if (r1 == 0) goto L41
                            if (r1 == r2) goto L3d
                            r0 = 3
                            if (r1 == r0) goto L3d
                            if (r5 == 0) goto L3b
                            int r0 = com.bytedance.android.shopping.anchorv4.productlist.ProductListManager.z
                            int r0 = com.bytedance.android.shopping.anchorv4.productlist.ProductListManager.z
                            if (r5 == r0) goto L3b
                            r1 = 1
                        L2e:
                            java.lang.Integer r0 = r6.LIZIZ
                            if (r0 == 0) goto L38
                            int r0 = r0.intValue()
                            if (r0 == r4) goto L58
                        L38:
                            if (r1 == 0) goto L58
                            return r2
                        L3b:
                            r1 = 0
                            goto L2e
                        L3d:
                            r0 = 0
                            r6.LIZIZ = r0
                            goto L58
                        L41:
                            float r1 = r7.getX()
                            int r0 = r8.getWidth()
                            int r0 = r0 - r5
                            float r0 = (float) r0
                            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
                            if (r0 > 0) goto L50
                            r2 = 0
                        L50:
                            r6.LIZ = r2
                            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
                            r6.LIZIZ = r0
                        L58:
                            boolean r0 = r6.LIZ
                            if (r0 == 0) goto L5d
                            r3 = 2
                        L5d:
                            return r3
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C333740Cvx.LIZ(android.view.MotionEvent, android.view.View):int");
                    }
                });
            }
        }
    }

    @Override // X.InterfaceC327280ClX
    public void closeAnchorV4(boolean z, boolean z2) {
        if (z) {
            getViewModel().el1();
        }
        if (z2 && getViewModel().El1(new ALambdaS891S0100000_7(this, 119), new ALambdaS891S0100000_7(this, 120))) {
            return;
        }
        realLogAndCloseAnchorV4();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Window window;
        IFragmentDispatcher fragmentDispatcher;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initActionContext();
        getWireFrameComponent();
        C329560CpD videoAndLiveWindowComponent = getVideoAndLiveWindowComponent();
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.asl);
        FrameLayout frameLayout2 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.asx);
        videoAndLiveWindowComponent.getClass();
        videoAndLiveWindowComponent.c = frameLayout;
        videoAndLiveWindowComponent.d = frameLayout2;
        IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService != null && (fragmentDispatcher = iAdapterService.getFragmentDispatcher()) != null) {
            if (frameLayout != null) {
                fragmentDispatcher.onViewCreated(this, frameLayout);
            } else {
                "Required value was null.".toString();
                throw new IllegalStateException("Required value was null.");
            }
        }
        if (C334320Cwt.LIZLLL) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.asl), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.auh));
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.asl), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.aui));
        }
        C324640ChH skuBindComponent = getSkuBindComponent();
        skuBindComponent.d.um1(skuBindComponent);
        AnchorV4VM viewModel = getViewModel();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.as__res_0x7f0a099a);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "null cannot be cast to non-null type com.bytedance.android.shopping.anchorv3.compat.UserInteractFrameLayout");
        viewModel.Dl1((UserInteractFrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        getDebugComponent().LJJJZ();
        C323820Cfx.LIZIZ(view, this);
        IEcTurnaroundService iECTurnaroundService = C2399551Ipq.LIZIZ.getIECTurnaroundService();
        Dialog dialog = getDialog();
        if (dialog != null) {
            window = dialog.getWindow();
        } else {
            window = null;
        }
        iECTurnaroundService.tryAddBackThirdPartyAppBtn(window);
        subscribeRecyclerViewScrollY();
        HalfPageFloatContainerManager.INSTANCE.requireToShow(this.halfPageFloatContainerListener);
        C334970Cxw c334970CxwLIZ = C328290CnA.LIZ(getViewModel());
        if (c334970CxwLIZ != null) {
            c334970CxwLIZ.LJI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.asl));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ef A[PHI: r13 r14 r19
      0x00ef: PHI (r13v2 boolean) = (r13v0 boolean), (r13v3 boolean) binds: [B:117:0x02d1, B:38:0x00ee] A[DONT_GENERATE, DONT_INLINE]
      0x00ef: PHI (r14v3 java.lang.String) = (r14v1 java.lang.String), (r14v4 java.lang.String) binds: [B:117:0x02d1, B:38:0x00ee] A[DONT_GENERATE, DONT_INLINE]
      0x00ef: PHI (r19v3 java.lang.String) = (r19v1 java.lang.String), (r19v4 java.lang.String) binds: [B:117:0x02d1, B:38:0x00ee] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0261  */
    @Override // X.C0CXE
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void openComment(com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem r37, int r38, java.lang.Integer r39, java.util.Map<java.lang.String, ? extends java.lang.Object> r40) {
        /*
            Method dump skipped, instructions count: 796
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment.openComment(com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem, int, java.lang.Integer, java.util.Map):void");
    }
}
