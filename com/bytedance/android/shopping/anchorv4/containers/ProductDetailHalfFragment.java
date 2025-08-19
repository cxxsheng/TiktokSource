package com.bytedance.android.shopping.anchorv4.containers;

import X.C0B0T;
import X.C0D0D;
import X.C0D23;
import X.C0D25;
import X.C0D56;
import X.C2399551Ipq;
import X.C328100Cmr;
import X.C333670Cvq;
import X.C333930CwG;
import X.C333950CwI;
import X.C333980CwL;
import X.C334000CwN;
import X.C334170Cwe;
import X.C334180Cwf;
import X.C334690CxU;
import X.C334710CxW;
import X.C337620D5h;
import X.C340310DFq;
import X.InterfaceC330860CrJ;
import X.InterfaceC333710Cvu;
import X.InterfaceC333960CwJ;
import X.InterfaceC334070CwU;
import X.InterfaceC334100CwX;
import X.InterfaceC356450DrU;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelStore;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.IFragmentDispatcher;
import com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter;
import com.bytedance.android.ec.common.api.IECCommonService;
import com.bytedance.android.ec.common.api.ILiveCommerceService;
import com.bytedance.android.ec.common.api.IPageStateListenerHelper;
import com.bytedance.android.ec.common.api.opt.ECLiveClearScreen;
import com.bytedance.android.ec.common.api.usertracker.IECUserTrackerMarketingService;
import com.bytedance.android.ec.common.api.usertracker.IECUserTrackerService;
import com.bytedance.android.ec.common.api.usertracker.PostActionType;
import com.bytedance.android.ec.common.api.usertracker.UserTrackerContext;
import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.core.utils.SharedUtils;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.model.event.AnchorV4OpenedEvent;
import com.bytedance.android.ec.model.event.LivePDPExpandedEvent;
import com.bytedance.android.ec.model.live.LiveClearScreenMode;
import com.bytedance.android.ec.model.live.LiveScreenMoveMode;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.shopping.anchorv3.compat.AdNationalTaskInfo;
import com.bytedance.android.shopping.anchorv3.compat.CompatFrameLayout;
import com.bytedance.android.shopping.anchorv3.compat.VideoZoomableToggleBottomSheetFragment;
import com.bytedance.android.shopping.anchorv4.containers.ProductDetailHalfFragment;
import com.bytedance.android.shopping.anchorv4.containers.page.BaseProductDetailPage;
import com.bytedance.android.shopping.anchorv4.containers.page.HalfScreenProductDetailPage;
import com.bytedance.android.shopping.anchorv4.dto.PackResponseDTO;
import com.bytedance.android.shopping.anchorv4.params.AnchorV4Param;
import com.bytedance.android.shopping.anchorv4.params.V4NativeParams;
import com.bytedance.android.shopping.anchorv4.voavhs.headgausee.HeadGaussRecyclerView;
import com.bytedance.android.shopping.api.PageDestroyTypeEvent;
import com.bytedance.android.shopping.api.anchorv3.IEcTurnaroundService;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.android.shopping.service.ECAnchorV3Service;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.ss.android.ugc.aweme.R;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;

/* loaded from: classes53.dex */
public final class ProductDetailHalfFragment extends VideoZoomableToggleBottomSheetFragment implements InterfaceC334070CwU, C0D0D, InterfaceC330860CrJ, InterfaceC356450DrU {
    public static final C334170Cwe Companion = new Object() { // from class: X.0Cwe
    };
    public ViewGroup contentContainer;
    public Bundle curSavedInstanceState;
    public boolean isExpanded;
    public C333930CwG pageManager;
    public IPageStateListenerHelper pageStateListenerHelper;
    public View statusBarGaussView;
    public C334000CwN transitionHelper;
    public Function0<Unit> wrapperActivityCallback;
    public final Lazy pageFinder$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 330));
    public final C333670Cvq videoLifecycleHelper = new C333670Cvq();
    public final Lazy hostService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(301));
    public final int instanceId = System.identityHashCode(this);
    public int normalPanelHeight = SharedUtils.Companion.getPREFERRED_DIALOG_HEIGHT();
    public final Lazy statusBarView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 331));

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> T checkNotNull(Object obj) {
        return obj;
    }

    @Override // com.bytedance.android.shopping.anchorv3.compat.ToggleBottomSheetFragment
    public int getDialogLayoutId() {
        return 0;
    }

    @Override // com.bytedance.android.shopping.anchorv3.compat.ToggleBottomSheetFragment
    public int getLayoutId() {
        return R.layout.__res_0x7f0d0d61;
    }

    @Override // com.bytedance.android.shopping.anchorv3.compat.VideoZoomableToggleBottomSheetFragment, com.bytedance.android.shopping.anchorv3.compat.ToggleBottomSheetFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/shopping/anchorv4/containers/ProductDetailHalfFragment";
    }

    @Override // com.bytedance.android.shopping.anchorv3.compat.VideoZoomableToggleBottomSheetFragment, com.bytedance.android.shopping.anchorv3.compat.ToggleBottomSheetFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ProductDetailHalfFragment";
    }

    @Override // com.bytedance.android.shopping.anchorv3.compat.ToggleBottomSheetFragment
    public String getTAG() {
        return "ProductDetailHalfFragment";
    }

    @Override // com.bytedance.android.shopping.anchorv3.compat.ToggleBottomSheetFragment, X.InterfaceC362880E4l
    public int getPeekHeight() {
        return this.normalPanelHeight;
    }

    public final Function0<Unit> getWrapperActivityCallback() {
        return this.wrapperActivityCallback;
    }

    @Override // X.InterfaceC356450DrU
    public LiveClearScreenMode liveClearScreenModeOnHover() {
        return LiveClearScreenMode.CLEAR_SCREEN_MODE_FULL;
    }

    @Override // X.InterfaceC356450DrU
    public LiveScreenMoveMode liveScreenMoveModeOnHover() {
        return LiveScreenMoveMode.LIVE_SCREEN_MOVE_UP;
    }

    @Override // com.bytedance.android.shopping.anchorv3.compat.VideoZoomableToggleBottomSheetFragment
    public int getVideoZoomPeekHeight() {
        return SharedUtils.Companion.getPREFERRED_DIALOG_HEIGHT();
    }

    private final FragmentActivity ensureContext() {
        Context context = getContext();
        checkNotNull(context);
        return (FragmentActivity) context;
    }

    private final IEShoppingHostService getHostService() {
        return (IEShoppingHostService) this.hostService$delegate.getValue();
    }

    private final View getStatusBarView() {
        return (View) this.statusBarView$delegate.getValue();
    }

    @Override // X.C0D0D
    public void closeComment() {
        InterfaceC333960CwJ interfaceC333960CwJ;
        C333930CwG c333930CwG = this.pageManager;
        if (c333930CwG != null && (interfaceC333960CwJ = c333930CwG.LIZJ) != null) {
            interfaceC333960CwJ.LJI();
        }
    }

    public final PageFinder getPageFinder() {
        return (PageFinder) this.pageFinder$delegate.getValue();
    }

    @Override // X.C0D0D
    public String getSessionId() {
        InterfaceC333960CwJ interfaceC333960CwJ;
        C333930CwG c333930CwG = this.pageManager;
        if (c333930CwG != null && (interfaceC333960CwJ = c333930CwG.LIZJ) != null) {
            return interfaceC333960CwJ.getSessionId();
        }
        return null;
    }

    @Override // X.C15PE
    public View provideTopRightViews() {
        InterfaceC333960CwJ interfaceC333960CwJ;
        C333930CwG c333930CwG = this.pageManager;
        if (c333930CwG != null && (interfaceC333960CwJ = c333930CwG.LIZJ) != null) {
            return interfaceC333960CwJ.provideTopRightViews();
        }
        return null;
    }

    private final boolean clearScreenUponCard() {
        String clearScreenUpon;
        V4NativeParams nativeParams;
        AnchorV4Param defaultPageParams = getDefaultPageParams();
        if (defaultPageParams != null && (nativeParams = defaultPageParams.getNativeParams()) != null) {
            clearScreenUpon = nativeParams.getClearScreenUpon();
        } else {
            clearScreenUpon = null;
        }
        return Intrinsics.areEqual(clearScreenUpon, "clear_screen_upon_card");
    }

    private final boolean clearScreenUponList() {
        String clearScreenUpon;
        V4NativeParams nativeParams;
        AnchorV4Param defaultPageParams = getDefaultPageParams();
        if (defaultPageParams != null && (nativeParams = defaultPageParams.getNativeParams()) != null) {
            clearScreenUpon = nativeParams.getClearScreenUpon();
        } else {
            clearScreenUpon = null;
        }
        return Intrinsics.areEqual(clearScreenUpon, "clear_screen_upon_list");
    }

    @Override // X.InterfaceC334070CwU
    public AnchorV4Param getDefaultPageParams() {
        Object obj;
        Bundle arguments = getArguments();
        if (arguments != null) {
            obj = arguments.get("param_key");
        } else {
            obj = null;
        }
        if (!(obj instanceof AnchorV4Param)) {
            return null;
        }
        return (AnchorV4Param) obj;
    }

    public final String getValidFractionListenerIdOrNull() {
        V4NativeParams nativeParams;
        String fractionListenerId;
        AnchorV4Param defaultPageParams = getDefaultPageParams();
        if (defaultPageParams == null || (nativeParams = defaultPageParams.getNativeParams()) == null || (fractionListenerId = nativeParams.getFractionListenerId()) == null || !C337620D5h.LIZJ(fractionListenerId)) {
            return null;
        }
        return fractionListenerId;
    }

    private final void configPanelHeight() {
        int heightByPercent;
        V4NativeParams nativeParams;
        V4NativeParams nativeParams2;
        AnchorV4Param defaultPageParams = getDefaultPageParams();
        if (defaultPageParams == null || (nativeParams2 = defaultPageParams.getNativeParams()) == null || (heightByPercent = nativeParams2.getPanelHeight()) <= 0) {
            SharedUtils.Companion companion = SharedUtils.Companion;
            AnchorV4Param defaultPageParams2 = getDefaultPageParams();
            Integer panelHeightPercent = null;
            if (defaultPageParams2 != null && (nativeParams = defaultPageParams2.getNativeParams()) != null) {
                panelHeightPercent = nativeParams.getPanelHeightPercent();
            }
            heightByPercent = companion.getHeightByPercent(panelHeightPercent, 0);
            if (heightByPercent <= 0) {
                return;
            }
        }
        this.normalPanelHeight = heightByPercent;
    }

    private final void setupPageStateListenerHelper() {
        V4NativeParams nativeParams;
        IPageStateListenerHelper iPageStateListenerHelperCreatePageStateListenerHelper;
        AnchorV4Param defaultPageParams = getDefaultPageParams();
        if (defaultPageParams != null && (nativeParams = defaultPageParams.getNativeParams()) != null && C337620D5h.LIZJ(nativeParams.getPageStateListenerId())) {
            IECCommonService iECCommonService = (IECCommonService) ECSdk.INSTANCE.getService(IECCommonService.class);
            if (iECCommonService != null) {
                iPageStateListenerHelperCreatePageStateListenerHelper = iECCommonService.createPageStateListenerHelper(nativeParams.getPageStateListenerId(), nativeParams.getPageStateListenerExtra());
            } else {
                iPageStateListenerHelperCreatePageStateListenerHelper = null;
            }
            this.pageStateListenerHelper = iPageStateListenerHelperCreatePageStateListenerHelper;
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        IAdapterService iAdapterService;
        IFragmentDispatcher fragmentDispatcher;
        super.onDestroyView();
        C333670Cvq c333670Cvq = this.videoLifecycleHelper;
        c333670Cvq.getClass();
        FrameLayout frameLayout = c333670Cvq.LJ;
        if (frameLayout != null && (iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class)) != null && (fragmentDispatcher = iAdapterService.getFragmentDispatcher()) != null) {
            fragmentDispatcher.onDestroyView(this, frameLayout);
        }
    }

    public final void resetEnableFullScreenCloseDirectly() {
        boolean zLIZIZ;
        InterfaceC334100CwX interfaceC334100CwX;
        C334180Cwf c334180Cwf = InterfaceC333960CwJ.LLLLIILLL;
        C333930CwG c333930CwG = this.pageManager;
        InterfaceC333960CwJ interfaceC333960CwJ = null;
        if (c333930CwG != null) {
            interfaceC333960CwJ = c333930CwG.LIZJ;
        }
        c334180Cwf.getClass();
        if ((interfaceC333960CwJ instanceof InterfaceC334100CwX) && (interfaceC334100CwX = (InterfaceC334100CwX) interfaceC333960CwJ) != null) {
            zLIZIZ = interfaceC334100CwX.LIZIZ();
        } else {
            zLIZIZ = false;
        }
        setEnableCollapseState(!zLIZIZ);
        C334000CwN c334000CwN = this.transitionHelper;
        if (c334000CwN != null) {
            c334000CwN.LIZJ = zLIZIZ;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void customizeStatusBar() {
        /*
            r4 = this;
            android.app.Dialog r1 = r4.getDialog()
            r3 = 0
            if (r1 == 0) goto Le
            r0 = 2131369565(0x7f0a1e5d, float:1.8359112E38)
            android.view.View r3 = r1.findViewById(r0)
        Le:
            int r2 = X.C332600Cu7.LIZ()
            if (r3 == 0) goto L34
            android.view.ViewGroup$LayoutParams r1 = r3.getLayoutParams()
            boolean r0 = r1 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r0 == 0) goto L34
            android.view.ViewGroup$MarginLayoutParams r1 = (android.view.ViewGroup.MarginLayoutParams) r1
            if (r1 == 0) goto L34
            boolean r0 = X.C335350CyY.LIZ()
            if (r0 == 0) goto L5d
            boolean r0 = X.C331160Crn.LJ
            if (r0 != 0) goto L5b
            android.view.View r0 = r4.statusBarGaussView
            if (r0 == 0) goto L5b
        L2e:
            r0 = r2
        L2f:
            r1.topMargin = r0
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r3, r1)
        L34:
            X.0Cw7 r0 = X.C333840Cw7.LIZ
            r0.getClass()
            boolean r0 = X.C333840Cw7.LIZ()
            if (r0 == 0) goto L4b
            android.view.View r1 = r4.getStatusBarView()
            if (r1 == 0) goto L4a
            r0 = 8
            r1.setVisibility(r0)
        L4a:
            return
        L4b:
            android.view.View r1 = r4.getStatusBarView()
            if (r1 == 0) goto L4a
            android.view.ViewGroup$LayoutParams r0 = r1.getLayoutParams()
            r0.height = r2
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r1, r0)
            return
        L5b:
            r0 = 0
            goto L2f
        L5d:
            X.0Cw7 r0 = X.C333840Cw7.LIZ
            r0.getClass()
            boolean r0 = X.C333840Cw7.LIZ()
            if (r0 == 0) goto L2e
            r0 = 2131165892(0x7f0702c4, float:1.7946014E38)
            int r0 = X.C333640Cvn.LIZ(r0)
            goto L2f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.containers.ProductDetailHalfFragment.customizeStatusBar():void");
    }

    @Override // com.bytedance.android.shopping.anchorv3.compat.VideoZoomableToggleBottomSheetFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        IVideoFloatWindowAdapter liveWindowService;
        super.onDestroy();
        configLiveAutoDisableMute(true);
        IPageStateListenerHelper iPageStateListenerHelper = this.pageStateListenerHelper;
        if (iPageStateListenerHelper != null) {
            iPageStateListenerHelper.onDestroy();
        }
        C328100Cmr.LIZIZ.LIZ = false;
        EventBusWrapper.post(new LivePDPExpandedEvent(false));
        EventBusWrapper.post(PageDestroyTypeEvent.PRODUCT_DETAIL_HALF);
        IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService != null && (liveWindowService = iAdapterService.getLiveWindowService()) != null && liveWindowService.isFloatWindowShowing()) {
            liveWindowService.stopShowFloat();
        }
        String validFractionListenerIdOrNull = getValidFractionListenerIdOrNull();
        if (validFractionListenerIdOrNull != null) {
            ECAnchorV3Service.LIZ.getClass();
            Iterator<Function1<String, Unit>> it = ECAnchorV3Service.LJI.iterator();
            while (it.hasNext()) {
                it.next().invoke(validFractionListenerIdOrNull);
            }
        }
        C333670Cvq c333670Cvq = this.videoLifecycleHelper;
        AnchorV4Param defaultPageParams = getDefaultPageParams();
        c333670Cvq.getClass();
        C333670Cvq.LIZ(this, defaultPageParams);
        IEShoppingHostService hostService = getHostService();
        if (hostService != null) {
            hostService.onLeaveConvertPage(this.instanceId);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        AdNationalTaskInfo taskInfo;
        V4NativeParams nativeParams;
        IAdapterService iAdapterService;
        IFragmentDispatcher fragmentDispatcher;
        super.onPause();
        IPageStateListenerHelper iPageStateListenerHelper = this.pageStateListenerHelper;
        if (iPageStateListenerHelper != null) {
            iPageStateListenerHelper.onPause();
        }
        FrameLayout frameLayout = this.videoLifecycleHelper.LJ;
        if (frameLayout != null && (iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class)) != null && (fragmentDispatcher = iAdapterService.getFragmentDispatcher()) != null) {
            fragmentDispatcher.onPause(this, frameLayout);
        }
        IEShoppingHostService hostService = getHostService();
        if (hostService != null) {
            hostService.onConvertPagePause(this.instanceId);
        }
        AnchorV4Param defaultPageParams = getDefaultPageParams();
        if (defaultPageParams != null && (nativeParams = defaultPageParams.getNativeParams()) != null) {
            taskInfo = nativeParams.getTaskInfo();
        } else {
            taskInfo = null;
        }
        C0D56.LIZ(taskInfo);
    }

    @Override // com.bytedance.android.shopping.anchorv3.compat.VideoZoomableToggleBottomSheetFragment, com.bytedance.android.shopping.anchorv3.compat.ToggleBottomSheetFragment, androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        AdNationalTaskInfo taskInfo;
        V4NativeParams nativeParams;
        super.onResume();
        IPageStateListenerHelper iPageStateListenerHelper = this.pageStateListenerHelper;
        if (iPageStateListenerHelper != null) {
            iPageStateListenerHelper.onResume();
        }
        int i = 2;
        if (clearScreenUponCard()) {
            ECLiveClearScreen eCLiveClearScreen = ECLiveClearScreen.INSTANCE;
            if (!this.isExpanded) {
                i = 1;
            }
            eCLiveClearScreen.clearScreen(i, "clear_screen_upon_card");
        } else if (clearScreenUponList()) {
            ECLiveClearScreen eCLiveClearScreen2 = ECLiveClearScreen.INSTANCE;
            if (!this.isExpanded) {
                i = 1;
            }
            eCLiveClearScreen2.clearScreen(i, "clear_screen_upon_list");
            eCLiveClearScreen2.updateProductDetailStatus(true, 1);
        }
        String validFractionListenerIdOrNull = getValidFractionListenerIdOrNull();
        if (validFractionListenerIdOrNull != null) {
            ECAnchorV3Service.LIZ.getClass();
            Iterator<Function1<String, Unit>> it = ECAnchorV3Service.LJ.iterator();
            while (it.hasNext()) {
                it.next().invoke(validFractionListenerIdOrNull);
            }
        }
        this.videoLifecycleHelper.LIZIZ(this);
        IEShoppingHostService hostService = getHostService();
        if (hostService != null) {
            hostService.onConvertPageResume(this.instanceId);
        }
        AnchorV4Param defaultPageParams = getDefaultPageParams();
        if (defaultPageParams != null && (nativeParams = defaultPageParams.getNativeParams()) != null) {
            taskInfo = nativeParams.getTaskInfo();
        } else {
            taskInfo = null;
        }
        C0D56.LIZIZ(taskInfo);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        String maskColor;
        IAdapterService iAdapterService;
        IFragmentDispatcher fragmentDispatcher;
        Window window;
        View viewFindViewById;
        V4NativeParams nativeParams;
        super.onStart();
        ECColorUtils eCColorUtils = ECColorUtils.INSTANCE;
        AnchorV4Param defaultPageParams = getDefaultPageParams();
        if (defaultPageParams != null && (nativeParams = defaultPageParams.getNativeParams()) != null) {
            maskColor = nativeParams.getMaskColor();
        } else {
            maskColor = null;
        }
        eCColorUtils.getClass();
        Integer numLIZIZ = ECColorUtils.LIZIZ(maskColor);
        if (numLIZIZ != null) {
            int iIntValue = numLIZIZ.intValue();
            Dialog dialog = getDialog();
            if (dialog != null && (viewFindViewById = dialog.findViewById(R.id.container)) != null) {
                viewFindViewById.setBackgroundColor(iIntValue);
            }
        }
        ECSdk eCSdk = ECSdk.INSTANCE;
        ILiveCommerceService iLiveCommerceService = (ILiveCommerceService) eCSdk.getService(ILiveCommerceService.class);
        if (iLiveCommerceService != null) {
            FragmentActivity activity = getActivity();
            Dialog dialog2 = getDialog();
            if (dialog2 != null) {
                window = dialog2.getWindow();
            } else {
                window = null;
            }
            iLiveCommerceService.attachWindow(activity, "com.bytedance.android.shopping.anchorv4.containers.ProductDetailHalfFragment", window, null);
        }
        IPageStateListenerHelper iPageStateListenerHelper = this.pageStateListenerHelper;
        if (iPageStateListenerHelper != null) {
            iPageStateListenerHelper.onStart();
        }
        FrameLayout frameLayout = this.videoLifecycleHelper.LJ;
        if (frameLayout != null && (iAdapterService = (IAdapterService) eCSdk.getService(IAdapterService.class)) != null && (fragmentDispatcher = iAdapterService.getFragmentDispatcher()) != null) {
            fragmentDispatcher.onStart(this, frameLayout);
        }
        Map<String, String> map = C334710CxW.LIZJ;
        C334690CxU.LIZ(-1, this);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        Window window;
        super.onStop();
        IPageStateListenerHelper iPageStateListenerHelper = this.pageStateListenerHelper;
        if (iPageStateListenerHelper != null) {
            iPageStateListenerHelper.onStop();
        }
        ILiveCommerceService iLiveCommerceService = (ILiveCommerceService) ECSdk.INSTANCE.getService(ILiveCommerceService.class);
        if (iLiveCommerceService != null) {
            FragmentActivity activity = getActivity();
            Dialog dialog = getDialog();
            if (dialog != null) {
                window = dialog.getWindow();
            } else {
                window = null;
            }
            iLiveCommerceService.detachWindow(activity, "com.bytedance.android.shopping.anchorv4.containers.ProductDetailHalfFragment", window);
        }
        String validFractionListenerIdOrNull = getValidFractionListenerIdOrNull();
        if (validFractionListenerIdOrNull != null) {
            ECAnchorV3Service.LIZ.getClass();
            Iterator<Function1<String, Unit>> it = ECAnchorV3Service.LJFF.iterator();
            while (it.hasNext()) {
                it.next().invoke(validFractionListenerIdOrNull);
            }
        }
        this.videoLifecycleHelper.LIZJ(this, getContext());
    }

    public final void setWrapperActivityCallback(Function0<Unit> function0) {
        this.wrapperActivityCallback = function0;
    }

    private final void hookStatusBarToOffset(float f) {
        float fCoerceAtLeast = 1.0f - RangesKt___RangesKt.coerceAtLeast(0.0f, f);
        View statusBarView = getStatusBarView();
        if (statusBarView != null) {
            statusBarView.setAlpha(1.0f - fCoerceAtLeast);
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        InterfaceC333960CwJ interfaceC333960CwJ;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        C333930CwG c333930CwG = this.pageManager;
        if (c333930CwG != null && (interfaceC333960CwJ = c333930CwG.LIZJ) != null) {
            interfaceC333960CwJ.onConfigurationChanged(newConfig);
        }
    }

    @Override // com.bytedance.android.shopping.anchorv3.compat.ToggleBottomSheetFragment, com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        ALambdaS838S0100000_7 aLambdaS838S0100000_7 = new ALambdaS838S0100000_7(this, 329);
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return new ProductDetailBottomSheetDialog(fragmentActivityRequireActivity, this, aLambdaS838S0100000_7, AFLambdaS303S0000000_7.get$arr$(302));
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        InterfaceC333960CwJ interfaceC333960CwJ;
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        C333930CwG c333930CwG = this.pageManager;
        if (c333930CwG != null && (interfaceC333960CwJ = c333930CwG.LIZJ) != null) {
            interfaceC333960CwJ.onSaveInstanceState(outState);
        }
    }

    private final void configLiveAutoDisableMute(boolean z) {
        IAdapterService iAdapterService;
        V4NativeParams nativeParams;
        AnchorV4Param defaultPageParams = getDefaultPageParams();
        boolean z2 = false;
        if (defaultPageParams != null && (nativeParams = defaultPageParams.getNativeParams()) != null && nativeParams.getFromLive()) {
            z2 = true;
        }
        if (ECAppInfoService.INSTANCE.isAweme() && z2 && (iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class)) != null) {
            iAdapterService.setAutoUnmute(z);
        }
    }

    @Override // com.bytedance.android.shopping.anchorv3.compat.ToggleBottomSheetFragment, X.InterfaceC336730D1w
    public void onDialogViewCreated(View view) throws JSONException {
        Intrinsics.checkNotNullParameter(view, "view");
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ojb);
        ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n_e_res_0x7f0a5faa);
        C333980CwL.LIZ(false);
        FragmentActivity fragmentActivityEnsureContext = ensureContext();
        ViewGroup viewGroup3 = this.contentContainer;
        Intrinsics.checkNotNull(viewGroup3);
        C333930CwG c333930CwG = new C333930CwG(fragmentActivityEnsureContext, new C333950CwI(viewGroup3, viewGroup, viewGroup2), this);
        this.pageManager = c333930CwG;
        c333930CwG.LIZIZ(this.curSavedInstanceState);
    }

    @Override // com.bytedance.android.shopping.anchorv3.compat.ToggleBottomSheetFragment
    public void onExpandStateChanged(boolean z) {
        InterfaceC334100CwX interfaceC334100CwX;
        C334180Cwf c334180Cwf = InterfaceC333960CwJ.LLLLIILLL;
        C333930CwG c333930CwG = this.pageManager;
        InterfaceC333960CwJ interfaceC333960CwJ = null;
        if (c333930CwG != null) {
            interfaceC333960CwJ = c333930CwG.LIZJ;
        }
        c334180Cwf.getClass();
        if ((interfaceC333960CwJ instanceof InterfaceC334100CwX) && (interfaceC334100CwX = (InterfaceC334100CwX) interfaceC333960CwJ) != null) {
            interfaceC334100CwX.LIZ(z);
        }
        IPageStateListenerHelper iPageStateListenerHelper = this.pageStateListenerHelper;
        if (iPageStateListenerHelper != null) {
            iPageStateListenerHelper.onPageExpandedStateChange(z);
        }
        this.isExpanded = z;
        C328100Cmr.LIZIZ.LIZ = z;
        EventBusWrapper.post(new LivePDPExpandedEvent(z));
        this.videoLifecycleHelper.LJ(z, isResumed());
        if (z) {
            resetEnableFullScreenCloseDirectly();
        }
    }

    @Override // com.bytedance.android.shopping.anchorv3.compat.ToggleBottomSheetFragment, android.content.DialogInterface.OnShowListener
    public void onShow(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onShow(dialog);
        this.transitionHelper = new C334000CwN(getBehavior(), getSheetView());
        String validFractionListenerIdOrNull = getValidFractionListenerIdOrNull();
        if (validFractionListenerIdOrNull != null) {
            ECAnchorV3Service.LIZ.getClass();
            Iterator<Function1<String, Unit>> it = ECAnchorV3Service.LIZLLL.iterator();
            while (it.hasNext()) {
                it.next().invoke(validFractionListenerIdOrNull);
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
            ViewGroup viewGroup = this.contentContainer;
            if (viewGroup != null) {
                height = viewGroup.getHeight();
            } else {
                height = videoZoomPeekHeight;
            }
            i = (int) (videoZoomPeekHeight + ((height - videoZoomPeekHeight) * f));
        }
        IPageStateListenerHelper iPageStateListenerHelper = this.pageStateListenerHelper;
        if (iPageStateListenerHelper != null) {
            iPageStateListenerHelper.onPageHeightChange(i, videoZoomPeekHeight, f);
        }
    }

    @Override // com.bytedance.android.shopping.anchorv3.compat.VideoZoomableToggleBottomSheetFragment, com.bytedance.android.shopping.anchorv3.compat.ToggleBottomSheetFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        KeyEvent.Callback callbackCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        IECUserTrackerMarketingService marketingService;
        super.onActivityCreated(bundle);
        customizeStatusBar();
        Context context = getContext();
        if (context != null) {
            ECSdk eCSdk = ECSdk.INSTANCE;
            IECUserTrackerService iECUserTrackerService = (IECUserTrackerService) eCSdk.getService(IECUserTrackerService.class);
            if (iECUserTrackerService != null) {
                iECUserTrackerService.enterPage(new UserTrackerContext(context, "product_detail", true, this, null));
            }
            IECUserTrackerService iECUserTrackerService2 = (IECUserTrackerService) eCSdk.getService(IECUserTrackerService.class);
            if (iECUserTrackerService2 != null && (marketingService = iECUserTrackerService2.getMarketingService()) != null) {
                marketingService.postAction("product_detail_visit_seconds", PostActionType.START_DURATION, "product_detail");
            }
        }
        C333670Cvq c333670Cvq = this.videoLifecycleHelper;
        Dialog dialog = getDialog();
        FrameLayout frameLayout = null;
        if (dialog != null) {
            window = dialog.getWindow();
        } else {
            window = null;
        }
        c333670Cvq.getClass();
        if (window != null) {
            callbackCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        } else {
            callbackCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        }
        if (callbackCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof FrameLayout) {
            frameLayout = (FrameLayout) callbackCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        }
        c333670Cvq.LJ = frameLayout;
        this.videoLifecycleHelper.LIZLLL(this);
    }

    @Override // com.bytedance.android.shopping.anchorv3.compat.ToggleBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String sourceBtmToken;
        V4NativeParams nativeParams;
        IFragmentDispatcher fragmentDispatcher;
        super.onCreate(bundle);
        this.curSavedInstanceState = bundle;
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
        configLiveAutoDisableMute(false);
        setupPageStateListenerHelper();
        IPageStateListenerHelper iPageStateListenerHelper = this.pageStateListenerHelper;
        if (iPageStateListenerHelper != null) {
            iPageStateListenerHelper.onCreate();
        }
        String validFractionListenerIdOrNull = getValidFractionListenerIdOrNull();
        if (validFractionListenerIdOrNull != null) {
            ECAnchorV3Service.LIZ.getClass();
            Iterator<Function1<String, Unit>> it = ECAnchorV3Service.LJII.iterator();
            while (it.hasNext()) {
                it.next().invoke(validFractionListenerIdOrNull);
            }
        }
        setOnBackClickListener(new ALambdaS838S0100000_7(this, 328));
        configPanelHeight();
        this.videoLifecycleHelper.getClass();
        IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService != null && (fragmentDispatcher = iAdapterService.getFragmentDispatcher()) != null) {
            fragmentDispatcher.onActivityCreated(this);
        }
        IEShoppingHostService hostService = getHostService();
        if (hostService != null) {
            hostService.onEnterConvertPage(this.instanceId);
        }
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        AnchorV4Param defaultPageParams = getDefaultPageParams();
        if (defaultPageParams != null && (nativeParams = defaultPageParams.getNativeParams()) != null) {
            sourceBtmToken = nativeParams.getSourceBtmToken();
        } else {
            sourceBtmToken = null;
        }
        btmSDK.registerBtmPageOnCreate(this, "a1.b8094", sourceBtmToken);
        EventBusWrapper.post(new AnchorV4OpenedEvent());
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Window window;
        IAdapterService iAdapterService;
        IFragmentDispatcher fragmentDispatcher;
        IECUserTrackerMarketingService marketingService;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        if (clearScreenUponCard()) {
            if (this.isExpanded) {
                ECLiveClearScreen.INSTANCE.clearScreen(5, "clear_screen_upon_card");
            } else {
                ECLiveClearScreen.INSTANCE.clearScreen(4, "clear_screen_upon_card");
            }
        } else if (clearScreenUponList()) {
            if (this.isExpanded) {
                ECLiveClearScreen.INSTANCE.clearScreen(3, "clear_screen_upon_list");
                ILiveCommerceService iLiveCommerceService = (ILiveCommerceService) ECSdk.INSTANCE.getService(ILiveCommerceService.class);
                if (iLiveCommerceService != null) {
                    FragmentActivity activity = getActivity();
                    String name = ProductDetailHalfFragment.class.getName();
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
        Context context = getContext();
        if (context != null) {
            ECSdk eCSdk = ECSdk.INSTANCE;
            IECUserTrackerService iECUserTrackerService = (IECUserTrackerService) eCSdk.getService(IECUserTrackerService.class);
            if (iECUserTrackerService != null && (marketingService = iECUserTrackerService.getMarketingService()) != null) {
                marketingService.postAction("product_detail_visit_seconds", PostActionType.END_DURATION, "product_detail");
            }
            IECUserTrackerService iECUserTrackerService2 = (IECUserTrackerService) eCSdk.getService(IECUserTrackerService.class);
            if (iECUserTrackerService2 != null) {
                iECUserTrackerService2.leavePage(new UserTrackerContext(context, "product_detail", true, this, null));
            }
        }
        Function0<Unit> function0 = this.wrapperActivityCallback;
        if (function0 != null) {
            function0.invoke();
        }
        C333670Cvq c333670Cvq = this.videoLifecycleHelper;
        c333670Cvq.getClass();
        FrameLayout frameLayout = c333670Cvq.LJ;
        if (frameLayout != null && (iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class)) != null && (fragmentDispatcher = iAdapterService.getFragmentDispatcher()) != null) {
            fragmentDispatcher.onDismiss(this, frameLayout);
        }
        Context context2 = getContext();
        c333670Cvq.LIZLLL = true;
        C340310DFq c340310DFq = C340310DFq.LIZIZ;
        c340310DFq.interruptResumePlayerOnResume(false, context2);
        boolean zIsPlaying = c340310DFq.isPlaying();
        if (c333670Cvq.LIZIZ && !zIsPlaying) {
            c340310DFq.recoverVideo();
        }
        c340310DFq.recoverAudio();
    }

    @Override // com.bytedance.android.shopping.anchorv3.compat.VideoZoomableToggleBottomSheetFragment, com.bytedance.android.shopping.anchorv3.compat.ToggleBottomSheetFragment
    public void onOffset(float f) {
        InterfaceC334100CwX interfaceC334100CwX;
        super.onOffset(f);
        C334000CwN c334000CwN = this.transitionHelper;
        if (c334000CwN != null) {
            if (!c334000CwN.LIZJ) {
                if (c334000CwN.LIZLLL < 0.4f && f >= 0.4f) {
                    BottomSheetBehavior<View> bottomSheetBehavior = c334000CwN.LIZ;
                    if (bottomSheetBehavior != null) {
                        bottomSheetBehavior.setState(3);
                    }
                    View view = c334000CwN.LIZIZ;
                    if (view != null) {
                        view.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                    }
                }
                if (c334000CwN.LIZLLL >= 0.4f && f < 0.4f) {
                    BottomSheetBehavior<View> bottomSheetBehavior2 = c334000CwN.LIZ;
                    if (bottomSheetBehavior2 != null) {
                        bottomSheetBehavior2.setState(4);
                    }
                    View view2 = c334000CwN.LIZIZ;
                    if (view2 != null) {
                        view2.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                    }
                }
            }
            c334000CwN.LIZLLL = f;
        }
        C334180Cwf c334180Cwf = InterfaceC333960CwJ.LLLLIILLL;
        C333930CwG c333930CwG = this.pageManager;
        InterfaceC333960CwJ interfaceC333960CwJ = null;
        if (c333930CwG != null) {
            interfaceC333960CwJ = c333930CwG.LIZJ;
        }
        c334180Cwf.getClass();
        if ((interfaceC333960CwJ instanceof InterfaceC334100CwX) && (interfaceC334100CwX = (InterfaceC334100CwX) interfaceC333960CwJ) != null) {
            interfaceC334100CwX.LJII(f);
        }
        hookStatusBarToOffset(f);
        String validFractionListenerIdOrNull = getValidFractionListenerIdOrNull();
        if (validFractionListenerIdOrNull != null) {
            ECAnchorV3Service.LIZ.getClass();
            Iterator<Function2<String, Float, Unit>> it = ECAnchorV3Service.LIZIZ.iterator();
            while (it.hasNext()) {
                it.next().invoke(validFractionListenerIdOrNull, Float.valueOf(f));
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Window window;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        IEcTurnaroundService iECTurnaroundService = C2399551Ipq.LIZIZ.getIECTurnaroundService();
        Dialog dialog = getDialog();
        if (dialog != null) {
            window = dialog.getWindow();
        } else {
            window = null;
        }
        iECTurnaroundService.tryAddBackThirdPartyAppBtn(window);
        this.videoLifecycleHelper.LIZLLL(this);
    }

    @Override // com.bytedance.android.shopping.anchorv3.compat.ToggleBottomSheetFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
        if (viewOnCreateView != null) {
            this.contentContainer = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.cz4);
            return viewOnCreateView;
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r9v0, types: [X.0CwF] */
    @Override // X.InterfaceC334070CwU
    public InterfaceC333960CwJ createPage(AnchorV4Param anchorV4Param, Bundle bundle, String viewModelKey) {
        Intrinsics.checkNotNullParameter(viewModelKey, "viewModelKey");
        FragmentActivity fragmentActivityEnsureContext = ensureContext();
        C0B0T c0b0t = new C0B0T(this);
        ViewModelStore viewModelStore = getViewModelStore();
        Intrinsics.checkNotNullExpressionValue(viewModelStore, "<get-viewModelStore>(...)");
        return new HalfScreenProductDetailPage(this, fragmentActivityEnsureContext, c0b0t, viewModelStore, viewModelKey, anchorV4Param, bundle, new InterfaceC333710Cvu() { // from class: X.0CwF
            @Override // X.InterfaceC333710Cvu
            public final Object LJI() {
                return this.LIZ;
            }

            @Override // X.InterfaceC333710Cvu
            public final Fragment getFragment() {
                return this.LIZ;
            }

            @Override // X.InterfaceC333710Cvu
            public final PageFinder LIZJ() {
                PageFinder pageFinder = this.LIZ.getPageFinder();
                Intrinsics.checkNotNullExpressionValue(pageFinder, "access$getPageFinder(...)");
                return pageFinder;
            }

            @Override // X.InterfaceC333710Cvu
            public final void LIZIZ(RecyclerView recyclerView) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            }

            @Override // X.InterfaceC333710Cvu
            public final void LIZLLL(PackResponseDTO packDTO) {
                Intrinsics.checkNotNullParameter(packDTO, "packDTO");
                ProductDetailHalfFragment productDetailHalfFragment = this.LIZ;
                if (productDetailHalfFragment.isExpanded) {
                    productDetailHalfFragment.resetEnableFullScreenCloseDirectly();
                }
            }

            @Override // X.InterfaceC333710Cvu
            public final void LJFF(HeadGaussRecyclerView view) {
                Intrinsics.checkNotNullParameter(view, "view");
                ProductDetailHalfFragment productDetailHalfFragment = this.LIZ;
                productDetailHalfFragment.statusBarGaussView = view;
                productDetailHalfFragment.customizeStatusBar();
            }

            @Override // X.InterfaceC333710Cvu
            public final void LJII(boolean z) {
                if (z) {
                    this.LIZ.startOutZoomVideoAnimation();
                }
                this.LIZ.dismissAllowingStateLoss();
            }

            @Override // X.InterfaceC333710Cvu
            public final void LJ(BaseProductDetailPage page) {
                RunnableC333970CwK runnableC333970CwK;
                Intrinsics.checkNotNullParameter(page, "page");
                C333930CwG c333930CwG = this.LIZ.pageManager;
                if (c333930CwG != null && Intrinsics.areEqual(page, c333930CwG.LIZJ) && (runnableC333970CwK = c333930CwG.LJ) != null) {
                    runnableC333970CwK.run();
                }
            }

            @Override // X.InterfaceC333710Cvu
            public final FragmentManager LJIIIIZZ(boolean z) {
                if (z) {
                    FragmentManager childFragmentManager = this.LIZ.getChildFragmentManager();
                    Intrinsics.checkNotNull(childFragmentManager);
                    return childFragmentManager;
                }
                ProductDetailHalfFragment productDetailHalfFragment = this.LIZ;
                FragmentManager fragmentManager = productDetailHalfFragment.getFragmentManager();
                productDetailHalfFragment.checkNotNull(fragmentManager);
                return fragmentManager;
            }

            @Override // X.InterfaceC333710Cvu
            public final void LJIIIZ(boolean z) {
                CompatFrameLayout compatFrameLayout;
                Dialog dialog = this.LIZ.getDialog();
                View viewFindViewById = null;
                if (dialog != null) {
                    viewFindViewById = dialog.findViewById(R.id.container);
                }
                if ((viewFindViewById instanceof CompatFrameLayout) && (compatFrameLayout = (CompatFrameLayout) viewFindViewById) != null) {
                    compatFrameLayout.setForbiddenDrag(!z);
                }
            }

            @Override // X.InterfaceC333710Cvu
            public final void toggleStatusFont(boolean z) {
                Window window;
                Dialog dialog = this.LIZ.getDialog();
                if (dialog != null && (window = dialog.getWindow()) != null) {
                    C2186791AbS.LIZ(window, z);
                }
            }

            @Override // X.InterfaceC333710Cvu
            public final void LIZ(RecyclerView recyclerView, int i) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                IPageStateListenerHelper iPageStateListenerHelper = this.LIZ.pageStateListenerHelper;
                if (iPageStateListenerHelper != null) {
                    iPageStateListenerHelper.onPageScroll(i);
                }
                String validFractionListenerIdOrNull = this.LIZ.getValidFractionListenerIdOrNull();
                if (validFractionListenerIdOrNull != null) {
                    ECAnchorV3Service.LIZ.getClass();
                    Iterator<Function2<String, Integer, Unit>> it = ECAnchorV3Service.LIZJ.iterator();
                    while (it.hasNext()) {
                        it.next().invoke(validFractionListenerIdOrNull, Integer.valueOf(i));
                    }
                }
            }
        });
    }
}
