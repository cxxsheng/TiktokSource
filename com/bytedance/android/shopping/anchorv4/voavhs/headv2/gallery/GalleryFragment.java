package com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery;

import X.AbstractC333320CvH;
import X.C05D7;
import X.C0D0O;
import X.C0DXA;
import X.C10875047a;
import X.C324850Chc;
import X.C326040CjX;
import X.C326050CjY;
import X.C329170Coa;
import X.C329240Coh;
import X.C330180CqD;
import X.C330730Cr6;
import X.C331160Crn;
import X.C331280Crz;
import X.C332170CtQ;
import X.C332220CtV;
import X.C332730CuK;
import X.C332790CuQ;
import X.C332810CuS;
import X.C332820CuT;
import X.C332840CuV;
import X.C332960Cuh;
import X.C333010Cum;
import X.C333060Cur;
import X.C333110Cuw;
import X.C333150Cv0;
import X.C333180Cv3;
import X.C333250CvA;
import X.C333310CvG;
import X.C333460CvV;
import X.C333510Cva;
import X.C337620D5h;
import X.C338030D6w;
import X.C338040D6x;
import X.C343520DRz;
import X.C357840Dtj;
import X.InterfaceC2347681GoN;
import X.InterfaceC324650ChI;
import X.InterfaceC331340Cs5;
import X.InterfaceC332230CtW;
import X.InterfaceC333270CvC;
import X.InterfaceC333300CvF;
import X.InterfaceC333330CvI;
import X.InterfaceC333590Cvi;
import Y.ACListenerS20S0200000_7;
import Y.ACListenerS41S0100000_3;
import Y.ACListenerS44S0100000_7;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.gallery2.IndexIndicator;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.legacy.StatusBarUtils;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ECUrlUtil;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.core.utils.UIUtils;
import com.bytedance.android.ec.host.api.fresco.DownloadImageToCacheCallback;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.GalleryMediaModel;
import com.bytedance.android.ec.model.GalleryModel;
import com.bytedance.android.ec.model.event.AddShopCartSuccessEvent;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECFrescoService;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.ec.sdk.helper.ECSPService;
import com.bytedance.android.ecom.arch.slice.ISlice;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.slices.SlcBaseViewHolderKt;
import com.bytedance.android.ecom.slice.ext.template.gecko.ISlcTemplateLoader;
import com.bytedance.android.shopping.anchorv4.components.ScreenCaptureManager;
import com.bytedance.android.shopping.anchorv4.containers.FullScreenGalleryDialogActivity;
import com.bytedance.android.shopping.anchorv4.containers.GalleryViewerParams;
import com.bytedance.android.shopping.anchorv4.containers.page.PdContext;
import com.bytedance.android.shopping.anchorv4.data.AnchorV4DataManager;
import com.bytedance.android.shopping.anchorv4.dto.ConfigModel;
import com.bytedance.android.shopping.anchorv4.dto.PendantContainer;
import com.bytedance.android.shopping.anchorv4.dto.business.GalleryBottom;
import com.bytedance.android.shopping.anchorv4.dto.business.GalleryBottomConfig;
import com.bytedance.android.shopping.anchorv4.dto.business.GalleryConfig;
import com.bytedance.android.shopping.anchorv4.dto.business.GalleryPendants;
import com.bytedance.android.shopping.anchorv4.dto.business.GallerySliceVisibilityConfig;
import com.bytedance.android.shopping.anchorv4.dto.business.GalleryVO;
import com.bytedance.android.shopping.anchorv4.floatwidget.pendantContainer.LynxElementVO;
import com.bytedance.android.shopping.anchorv4.floatwidget.pendantContainer.PendantContainerComponent;
import com.bytedance.android.shopping.anchorv4.floatwidget.pendantContainer.PendantContainerVO;
import com.bytedance.android.shopping.anchorv4.floatwidget.pendantContainer.PendantGravity;
import com.bytedance.android.shopping.anchorv4.params.AnchorV4Param;
import com.bytedance.android.shopping.anchorv4.params.V4NativeParams;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.head.gallery.GalleryViewerDialogFragment;
import com.bytedance.android.shopping.anchorv4.voavhs.head.gallery.PhotoViewDialogFragment;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.AnchorContainer;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.GalleryContext;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.GalleryFragment;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.GalleryLayerItemStateManager;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.GalleryViewModel;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.ShowDependsOn;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.State;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.widget.NextVideoIndicator;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.widget.TabIndicator;
import com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionLayout;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionViewHolder;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.ALambdaS61S0201000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt___RangesKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public final class GalleryFragment extends GalleryViewerDialogFragment implements InterfaceC324650ChI, InterfaceC333270CvC, C05D7 {
    public static final C332220CtV Companion = new C332220CtV();
    public static Integer statusBarHeight;
    public LinearLayout btnFindSimilar;
    public final InterfaceC332230CtW callback;
    public Rect enterAnimRect;
    public final C331280Crz eventManager;
    public final Function0<Rect> exitRectGetter;
    public int firstSkuItemIndex;
    public GalleryContext galleryContext;
    public boolean isPendantContainerComponentInit;
    public boolean isRootViewCreated;
    public List<? extends GalleryMediaModel> itemList;
    public Integer lastSelectPosition;
    public GalleryLayerItemStateManager layerStateManager;
    public final Lazy pendantContainerComponent$delegate;
    public final HashMap<String, Boolean> pendantFirstVisibleMap;
    public PendantContainerVO pendingLoadLynxPendantList;
    public ScreenCaptureManager screenCaptureManager;
    public C329170Coa sliceViewManager;
    public final TabIndicator tabIndicator;
    public List<C332790CuQ> tabList;
    public final Lazy viewModel$delegate;

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.head.gallery.GalleryViewerDialogFragment, com.bytedance.android.shopping.anchorv4.voavhs.head.gallery.PhotoViewDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/shopping/anchorv4/voavhs/headv2/gallery/GalleryFragment";
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.head.gallery.GalleryViewerDialogFragment, com.bytedance.android.shopping.anchorv4.voavhs.head.gallery.PhotoViewDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "GalleryFragment";
    }

    public final InterfaceC332230CtW getCallback() {
        return this.callback;
    }

    public GalleryFragment() {
        this(null, null);
    }

    private final GalleryViewerParams getGalleryParams() {
        FullScreenGalleryDialogActivity fullScreenGalleryDialogActivity;
        FragmentActivity activity = getActivity();
        if (!(activity instanceof FullScreenGalleryDialogActivity) || (fullScreenGalleryDialogActivity = (FullScreenGalleryDialogActivity) activity) == null) {
            return null;
        }
        return fullScreenGalleryDialogActivity.b;
    }

    public final PendantContainerComponent getPendantContainerComponent() {
        return (PendantContainerComponent) this.pendantContainerComponent$delegate.getValue();
    }

    public final GalleryViewModel getViewModel() {
        return (GalleryViewModel) this.viewModel$delegate.getValue();
    }

    public final boolean onBackPressed() {
        this.eventManager.LJFF = true;
        return dismissAnimated();
    }

    @Override // X.C05D7
    public void onLongPress() {
        C331280Crz c331280Crz = this.eventManager;
        if (c331280Crz != null) {
            C331280Crz.LIZLLL(c331280Crz, "pdp_long_press", null, null, "a1.b34986.c0.d0", 30);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        ImageView imageView;
        TabIndicator tabIndicator = this.tabIndicator;
        if (tabIndicator != null && (imageView = tabIndicator.LJIIIZ) != null) {
            TimonTransmit.android_view_View_removeCallbacks(imageView, tabIndicator.LJIILIIL);
        }
        super.onDestroyView();
    }

    public final boolean dismissAnimated() {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        TransitionViewHolder transitionViewHolder;
        TransitionLayout transitionLayout;
        if (C333150Cv0.LIZ() && (viewHolderFindViewHolderForAdapterPosition = getPager().findViewHolderForAdapterPosition(getCurrentPosition())) != null && (viewHolderFindViewHolderForAdapterPosition instanceof TransitionViewHolder) && (transitionViewHolder = (TransitionViewHolder) viewHolderFindViewHolderForAdapterPosition) != null && (transitionLayout = transitionViewHolder.getTransitionLayout()) != null && transitionLayout.isEnableDismissTransition()) {
            transitionLayout.dismissAnimated();
            return true;
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        GalleryCompatAdapter galleryCompatAdapter;
        super.onPause();
        C343520DRz galleryAdapter = getGalleryAdapter();
        if ((galleryAdapter instanceof GalleryCompatAdapter) && (galleryCompatAdapter = (GalleryCompatAdapter) galleryAdapter) != null) {
            Iterator it = ((ArrayList) galleryCompatAdapter.g).iterator();
            while (it.hasNext()) {
                ((InterfaceC333300CvF) it.next()).P();
            }
        }
        ScreenCaptureManager screenCaptureManager = this.screenCaptureManager;
        if (screenCaptureManager != null) {
            screenCaptureManager.LJFF();
        }
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.head.gallery.PhotoViewDialogFragment, androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        GalleryCompatAdapter galleryCompatAdapter;
        super.onResume();
        C343520DRz galleryAdapter = getGalleryAdapter();
        if ((galleryAdapter instanceof GalleryCompatAdapter) && (galleryCompatAdapter = (GalleryCompatAdapter) galleryAdapter) != null) {
            Iterator it = ((ArrayList) galleryCompatAdapter.g).iterator();
            while (it.hasNext()) {
                ((InterfaceC333300CvF) it.next()).LLLZIL();
            }
        }
        ScreenCaptureManager screenCaptureManager = this.screenCaptureManager;
        if (screenCaptureManager != null) {
            screenCaptureManager.LJI();
        }
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.head.gallery.PhotoViewDialogFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        long jCurrentTimeMillis;
        String str;
        GalleryCompatAdapter galleryCompatAdapter;
        C332820CuT c332820CuT;
        PendantContainerComponent pendantContainerComponent;
        super.onDestroy();
        if (this.isPendantContainerComponentInit && (pendantContainerComponent = getPendantContainerComponent()) != null) {
            pendantContainerComponent.LJ();
        }
        C331280Crz c331280Crz = this.eventManager;
        Long l = c331280Crz.LJ;
        if (l != null) {
            jCurrentTimeMillis = (System.currentTimeMillis() - l.longValue()) / 1000;
        } else {
            jCurrentTimeMillis = 0;
        }
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("duration", Long.valueOf(jCurrentTimeMillis));
        if (c331280Crz.LJFF) {
            str = "back";
        } else {
            str = "blank";
        }
        pairArr[1] = TuplesKt.to("click_area", str);
        C330730Cr6 c330730Cr6 = null;
        C331280Crz.LIZLLL(c331280Crz, "pdp_big_picture_click", MapsKt__MapsKt.mapOf(pairArr), null, "a1.b34986.c0.d0", 28);
        C329170Coa c329170Coa = this.sliceViewManager;
        if (c329170Coa != null) {
            C324850Chc c324850Chc = c329170Coa.LIZLLL;
            ISlcTemplateLoader iSlcTemplateLoader = c324850Chc.LIZJ;
            if (iSlcTemplateLoader != null) {
                iSlcTemplateLoader.release();
            }
            c324850Chc.LIZIZ.destroy();
        }
        if (C333150Cv0.LIZ()) {
            EventBusWrapper.unregister(this);
        }
        InterfaceC332230CtW interfaceC332230CtW = this.callback;
        if (interfaceC332230CtW != null) {
            getCurrentPosition();
            C332170CtQ galleryItem = getGalleryItem(getCurrentPosition());
            GalleryContext galleryContext = this.galleryContext;
            if (galleryContext != null && (c332820CuT = galleryContext.LJIIJ) != null) {
                c330730Cr6 = c332820CuT.LIZIZ;
            }
            interfaceC332230CtW.LJIIIIZZ(galleryItem, c330730Cr6);
        }
        C343520DRz galleryAdapter = getGalleryAdapter();
        if ((galleryAdapter instanceof GalleryCompatAdapter) && (galleryCompatAdapter = (GalleryCompatAdapter) galleryAdapter) != null) {
            Iterator it = ((ArrayList) galleryCompatAdapter.g).iterator();
            while (it.hasNext()) {
                ((InterfaceC333300CvF) it.next()).r0();
            }
        }
        this.pendantFirstVisibleMap.clear();
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.head.gallery.PhotoViewDialogFragment
    public void dispatchScroll(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        GalleryLayerItemStateManager galleryLayerItemStateManager = this.layerStateManager;
        if (galleryLayerItemStateManager != null) {
            galleryLayerItemStateManager.LIZIZ(recyclerView, galleryLayerItemStateManager.LJIIIZ);
        }
    }

    public final C332170CtQ getGalleryItem(int i) {
        C332810CuS mediaModel = getMediaModel(i);
        if (mediaModel != null) {
            return mediaModel.LIZIZ;
        }
        return null;
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.head.gallery.GalleryViewerDialogFragment, com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener
    public void onTransitionEnd(int i) {
        super.onTransitionEnd(i);
        if (i == 0) {
            PhotoViewDialogFragment.onPageSelected$default(this, getCurrentPosition(), false, 2, null);
        }
    }

    private final C332810CuS getMediaModel(int i) {
        GalleryModel galleryModel;
        List<? extends GalleryModel> list = getGalleryAdapter().b;
        if (list != null) {
            galleryModel = (GalleryModel) CollectionsKt___CollectionsKt.getOrNull(list, i);
        } else {
            galleryModel = null;
        }
        if (!(galleryModel instanceof C332810CuS)) {
            return null;
        }
        return (C332810CuS) galleryModel;
    }

    @Override // X.InterfaceC324650ChI
    public void notifyGallerySkuPreviewChange(String specId) {
        int iFindTargetPositionBySkuSpecId;
        Intrinsics.checkNotNullParameter(specId, "specId");
        if (this.isRootViewCreated && (iFindTargetPositionBySkuSpecId = findTargetPositionBySkuSpecId(specId)) >= 0 && iFindTargetPositionBySkuSpecId != getCurrentPosition()) {
            getPager().scrollToPosition(iFindTargetPositionBySkuSpecId);
        }
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.head.gallery.PhotoViewDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (this.callback == null) {
            dismiss();
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
        if (C333150Cv0.LIZ()) {
            EventBusWrapper.register(this);
        }
    }

    public final void onEnterAnimStatusChange(int i) {
        if (i == 3) {
            C332170CtQ galleryItem = getGalleryItem(getCurrentPosition());
            InterfaceC332230CtW interfaceC332230CtW = this.callback;
            if (interfaceC332230CtW != null) {
                interfaceC332230CtW.LJIIIZ(getCurrentPosition(), galleryItem, true);
            }
        }
    }

    @Override // X.InterfaceC333270CvC
    public void onShowAnimEnd(final State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        Lazy lazy = UIUtils.LIZ;
        UIUtils.LIZIZ().post(new Runnable() { // from class: X.0Cux
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.getViewModel().Zk1(ShowDependsOn.GALLERY_FIND_SIMILAR, state);
            }
        });
    }

    @Override // X.InterfaceC333270CvC
    public void openSimilar(String componentName) {
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        openSimilar(getGalleryItem(getCurrentPosition()), this.eventManager, componentName);
    }

    @Override // X.InterfaceC324650ChI
    public void refreshGallery(GalleryVO galleryVO) {
        C329170Coa c329170Coa;
        Intrinsics.checkNotNullParameter(galleryVO, "galleryVO");
        if (this.isRootViewCreated && (c329170Coa = this.sliceViewManager) != null) {
            c329170Coa.LIZ(galleryVO);
        }
    }

    private final Pair<Integer, Integer> calIndicatorIndex(int i) {
        int size;
        int i2;
        List<? extends GalleryModel> list = getGalleryAdapter().b;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        int i3 = this.firstSkuItemIndex;
        if (i3 == -1) {
            i2 = size;
        } else {
            i2 = i3;
        }
        if (i < i3) {
            return new Pair<>(Integer.valueOf(i), Integer.valueOf(i2));
        }
        return new Pair<>(Integer.valueOf(i - i3), Integer.valueOf(size - i2));
    }

    private final void setupScreenCapture(Context context) {
        GalleryVO galleryVOLIZLLL;
        GalleryConfig config;
        GalleryContext galleryContext;
        InterfaceC332230CtW interfaceC332230CtW = this.callback;
        if (interfaceC332230CtW != null && (galleryVOLIZLLL = interfaceC332230CtW.LIZLLL()) != null && (config = galleryVOLIZLLL.getConfig()) != null && config.getEnableScreenShot() && (galleryContext = this.galleryContext) != null && galleryContext.LIZ()) {
            AnchorV4VM anchorV4VM = this.callback.getAnchorV4VM();
            PageFinder pageFinderVia = PageFinder.via((Fragment) this);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            this.screenCaptureManager = new ScreenCaptureManager(context, anchorV4VM, pageFinderVia, new InterfaceC2347681GoN() { // from class: X.0CtP
                @Override // X.InterfaceC2347681GoN
                public final boolean LIZIZ() {
                    return true;
                }

                @Override // X.InterfaceC2347681GoN
                public final String LIZJ() {
                    return null;
                }

                /* JADX WARN: Removed duplicated region for block: B:11:0x0024  */
                @Override // X.InterfaceC2347681GoN
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Boolean LIZ() {
                    /*
                        r2 = this;
                        com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.GalleryFragment r1 = r2.LIZ
                        int r0 = r1.getCurrentPosition()
                        X.0CtQ r1 = r1.getGalleryItem(r0)
                        if (r1 == 0) goto L24
                        X.0CtV r0 = com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.GalleryFragment.Companion
                        r0.getClass()
                        java.lang.Integer r0 = X.C332220CtV.LIZ(r1)
                        if (r0 == 0) goto L24
                        int r1 = r0.intValue()
                        r0 = 2
                        if (r1 != r0) goto L24
                        r0 = 1
                    L1f:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                        return r0
                    L24:
                        r0 = 0
                        goto L1f
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C332160CtP.LIZ():java.lang.Boolean");
                }

                @Override // X.InterfaceC2347681GoN
                public final String LIZLLL() {
                    boolean z;
                    C329160CoZ meta;
                    ECUrlModel eCUrlModel;
                    GalleryVO galleryVOLIZLLL2;
                    GalleryConfig config2;
                    GalleryFragment galleryFragment = this.LIZ;
                    C332170CtQ galleryItem = galleryFragment.getGalleryItem(galleryFragment.getCurrentPosition());
                    if (galleryItem != null && galleryItem.LJIIIIZZ == null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    String firstUrl = null;
                    if (!z) {
                        return null;
                    }
                    GalleryFragment.Companion.getClass();
                    Integer numLIZ = C332220CtV.LIZ(galleryItem);
                    if (numLIZ != null && numLIZ.intValue() == 2 && (galleryVOLIZLLL2 = this.LIZ.getCallback().LIZLLL()) != null && (config2 = galleryVOLIZLLL2.getConfig()) != null && config2.getScreenShotHideVideo()) {
                        return null;
                    }
                    String strLIZIZ = galleryItem.LJFF;
                    if (strLIZIZ == null) {
                        GalleryVO galleryVOLIZLLL3 = this.LIZ.getCallback().LIZLLL();
                        if (galleryVOLIZLLL3 == null || (meta = galleryVOLIZLLL3.getMeta()) == null || (strLIZIZ = meta.LIZIZ()) == null) {
                            return null;
                        }
                        if (galleryItem.LJIIIIZZ == null && galleryItem.LIZLLL == null && (eCUrlModel = galleryItem.LIZ) != null) {
                            firstUrl = eCUrlModel.getFirstUrl();
                        }
                        if (C337620D5h.LIZJ(firstUrl)) {
                            ECUrlUtil eCUrlUtil = ECUrlUtil.INSTANCE;
                            if (firstUrl == null) {
                                firstUrl = "";
                            }
                            return eCUrlUtil.replaceOrAppend(strLIZIZ, "search_image_url", firstUrl);
                        }
                    }
                    return strLIZIZ;
                }
            });
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void addShopCartSuccessEvent(AddShopCartSuccessEvent event) throws JSONException {
        GalleryVO galleryVO;
        GalleryBottom bottom;
        GalleryBottomConfig config;
        IAction addCartToast;
        Intrinsics.checkNotNullParameter(event, "event");
        if (isResumed()) {
            C329170Coa c329170Coa = this.sliceViewManager;
            if (c329170Coa != null && (galleryVO = c329170Coa.LJII) != null && (bottom = galleryVO.getBottom()) != null && (config = bottom.getConfig()) != null && (addCartToast = config.getAddCartToast()) != null) {
                SlcBaseViewHolderKt.handleAction(c329170Coa.LIZLLL.LIZIZ, null, addCartToast, c329170Coa.LJ.LIZ, null);
            }
            publishEvent(event.getCartId());
        }
    }

    @Override // X.InterfaceC333270CvC
    public boolean checkBubbleShow(String componentName) {
        C333460CvV c333460CvV;
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        if (Intrinsics.areEqual(componentName, "top_right_find_same")) {
            return this.tabIndicator.LJIIJJI;
        }
        if (!Intrinsics.areEqual(componentName, "bottom_left_find_same")) {
            return false;
        }
        LinearLayout linearLayout = this.btnFindSimilar;
        if (!(linearLayout instanceof C333460CvV) || (c333460CvV = (C333460CvV) linearLayout) == null) {
            return false;
        }
        return c333460CvV.getBubbleIsShown();
    }

    @Override // X.InterfaceC324650ChI
    public void refreshGalleryFindSameSchema(Map<Integer, String> galleryFindSameSchemaMap) {
        GalleryMediaModel galleryMediaModel;
        Intrinsics.checkNotNullParameter(galleryFindSameSchemaMap, "galleryFindSameSchemaMap");
        List<? extends GalleryModel> list = getGalleryAdapter().b;
        if (list != null) {
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                GalleryModel galleryModel = (GalleryModel) obj;
                if ((galleryModel instanceof C332810CuS) && (galleryMediaModel = (GalleryMediaModel) galleryModel) != null) {
                    galleryMediaModel.setFindSameGoodsSchema(galleryFindSameSchemaMap.get(Integer.valueOf(i)));
                }
                i = i2;
            }
        }
    }

    private final void dispatchVideoItem(int i) {
        InterfaceC331340Cs5 interfaceC331340Cs5;
        GalleryContext galleryContext;
        C331280Crz c331280Crz;
        InterfaceC333300CvF interfaceC333300CvF;
        Iterator<T> it = ViewKt.getChildren(getPager()).iterator();
        while (it.hasNext()) {
            Object objFindContainingViewHolder = getPager().findContainingViewHolder((View) it.next());
            if ((objFindContainingViewHolder instanceof InterfaceC333300CvF) && (interfaceC333300CvF = (InterfaceC333300CvF) objFindContainingViewHolder) != null) {
                interfaceC333300CvF.onPageSelected(i);
            }
        }
        C332810CuS mediaModel = getMediaModel(i);
        if (mediaModel != null && (interfaceC331340Cs5 = mediaModel.LIZ) != null && interfaceC331340Cs5.getPlayInfo() != null && (galleryContext = this.galleryContext) != null && (c331280Crz = galleryContext.LJFF) != null) {
            C331280Crz.LIZLLL(c331280Crz, "pd_video_show", c331280Crz.LIZJ(i), String.valueOf(i), null, 36);
        }
    }

    private final int findTargetPositionBySkuSpecId(String str) {
        C332810CuS c332810CuS;
        C332170CtQ c332170CtQ;
        String str2;
        C332170CtQ galleryItem = getGalleryItem(getCurrentPosition());
        if (str.length() == 0 && galleryItem != null && ((str2 = galleryItem.LIZJ) == null || str2.length() == 0)) {
            return getCurrentPosition();
        }
        List<? extends GalleryModel> list = getGalleryAdapter().b;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                GalleryModel galleryModel = list.get(i);
                String str3 = null;
                if ((galleryModel instanceof C332810CuS) && (c332810CuS = (C332810CuS) galleryModel) != null && (c332170CtQ = c332810CuS.LIZIZ) != null) {
                    str3 = c332170CtQ.LIZJ;
                }
                if ((str.length() == 0 && (str3 == null || str3.length() == 0)) || Intrinsics.areEqual(str, str3)) {
                    return i;
                }
            }
            return -1;
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.String getFindSameGoodsSchema(X.C332170CtQ r5) {
        /*
            r4 = this;
            if (r5 == 0) goto L7
            java.lang.String r0 = r5.LJ
            if (r0 == 0) goto L7
            return r0
        L7:
            X.0CtW r0 = r4.callback
            r1 = 0
            if (r0 == 0) goto L3a
            com.bytedance.android.shopping.anchorv4.dto.business.GalleryVO r0 = r0.LIZLLL()
            if (r0 == 0) goto L3a
            X.0CoZ r0 = r0.getMeta()
            if (r0 == 0) goto L3a
            java.lang.String r3 = r0.LIZ()
            if (r3 == 0) goto L3a
            if (r5 == 0) goto L4a
            X.0CvO r0 = r5.LJIIIIZZ
            if (r0 != 0) goto L3b
            X.0Cs5 r0 = r5.LIZLLL
            if (r0 != 0) goto L3b
            com.bytedance.android.ec.model.ECUrlModel r0 = r5.LIZ
            if (r0 == 0) goto L4a
            java.lang.String r2 = r0.getFirstUrl()
        L30:
            if (r2 == 0) goto L4a
            com.bytedance.android.ec.core.utils.ECUrlUtil r1 = com.bytedance.android.ec.core.utils.ECUrlUtil.INSTANCE
            java.lang.String r0 = "search_image_url"
            java.lang.String r1 = r1.replaceOrAppend(r3, r0, r2)
        L3a:
            return r1
        L3b:
            X.0Cs5 r0 = r5.LIZLLL
            if (r0 == 0) goto L4a
            X.0CpK r0 = r0.getPlayInfo()
            if (r0 == 0) goto L4a
            java.lang.String r2 = r0.LJFF()
            goto L30
        L4a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.GalleryFragment.getFindSameGoodsSchema(X.0CtQ):java.lang.String");
    }

    private final void publishEvent(String str) throws JSONException {
        String pdpEventTransparentId;
        AnchorV4VM anchorV4VM;
        PdContext pdContext;
        AnchorV4Param anchorV4Param;
        V4NativeParams nativeParams;
        if (str != null && str.length() != 0) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("cart_id", str);
                InterfaceC332230CtW interfaceC332230CtW = this.callback;
                if (interfaceC332230CtW != null && (anchorV4VM = interfaceC332230CtW.getAnchorV4VM()) != null && (pdContext = anchorV4VM.L) != null && (anchorV4Param = pdContext.LIZLLL) != null && (nativeParams = anchorV4Param.getNativeParams()) != null) {
                    pdpEventTransparentId = nativeParams.getPdpEventTransparentId();
                } else {
                    pdpEventTransparentId = null;
                }
                jSONObject.put("pdp_event_transparent_id", String.valueOf(pdpEventTransparentId));
                ECLiveHybridUtil.enqueueEvent("ecom.pdp.add_cart", jSONObject);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.hea13.gal.GalleryFragment", "pube", "org/json/JSONException", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
            }
        }
    }

    private final void updateIndexIndicatorUI(int i) {
        if (!C333150Cv0.LIZ()) {
            IndexIndicator indexIndicator = getIndexIndicator();
            indexIndicator.getClass();
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            int i2 = 0;
            indexIndicator.setPadding(DimensUtilKt.getDp(5), 0, DimensUtilKt.getDp(5), 0);
            layoutParams.rightMargin = DimensUtilKt.getDp(16);
            layoutParams.bottomMargin = DimensUtilKt.getDp(62);
            layoutParams.gravity = 85;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(indexIndicator, layoutParams);
            IndexIndicator indexIndicator2 = getIndexIndicator();
            C332810CuS mediaModel = getMediaModel(i);
            if (mediaModel != null && mediaModel.getType() == 8) {
                i2 = 8;
            }
            indexIndicator2.setVisibility(i2);
        }
    }

    @Override // X.InterfaceC333270CvC
    public void logShowFindSimilar(String componentName) {
        int i;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        C332170CtQ galleryItem = getGalleryItem(getCurrentPosition());
        if (galleryItem == null) {
            return;
        }
        if (C337620D5h.LIZJ(galleryItem.LIZIZ)) {
            i = 2;
        } else {
            i = 1;
        }
        if (galleryItem.LIZLLL != null) {
            str = UGCMonitor.TYPE_VIDEO;
        } else {
            str = "image";
        }
        if (Intrinsics.areEqual(componentName, "top_right_find_same")) {
            str2 = ProfileManager.VERSION;
        } else if (Intrinsics.areEqual(componentName, "bottom_left_find_same")) {
            str2 = "2";
        } else {
            str2 = null;
        }
        this.eventManager.LIZ(i, str, str2);
    }

    @Override // X.InterfaceC324650ChI
    public void rebindGallerySlice(String sliceId) {
        C329170Coa c329170Coa;
        ISlice iSlice;
        GalleryPendants pendants;
        List<ISlice> slices;
        GalleryBottom bottom;
        List<ISlice> slices2;
        Object next;
        Intrinsics.checkNotNullParameter(sliceId, "sliceId");
        if (this.isRootViewCreated && (c329170Coa = this.sliceViewManager) != null) {
            GalleryVO galleryVO = c329170Coa.LJII;
            Object obj = null;
            if (galleryVO != null && (bottom = galleryVO.getBottom()) != null && (slices2 = bottom.getSlices()) != null) {
                Iterator<T> it = slices2.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((ISlice) next).getSliceId(), sliceId)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                iSlice = (ISlice) next;
            } else {
                iSlice = null;
            }
            if (iSlice != null) {
                C326040CjX c326040CjX = c329170Coa.LJ;
                c326040CjX.getClass();
                c326040CjX.LIZIZ.LIZJ(iSlice);
                return;
            }
            if (galleryVO == null || (pendants = galleryVO.getPendants()) == null || (slices = pendants.getSlices()) == null) {
                return;
            }
            Iterator<T> it2 = slices.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                if (Intrinsics.areEqual(((ISlice) next2).getSliceId(), sliceId)) {
                    obj = next2;
                    break;
                }
            }
            ISlice iSlice2 = (ISlice) obj;
            if (iSlice2 == null) {
                return;
            }
            C326050CjY c326050CjY = c329170Coa.LJI;
            c326050CjY.getClass();
            c326050CjY.LIZJ.LIZJ(iSlice2);
        }
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.head.gallery.GalleryViewerDialogFragment, com.bytedance.android.shopping.anchorv4.voavhs.head.gallery.PhotoViewDialogFragment
    public void initAllViews(Context context) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        int i;
        int i2;
        InterfaceC332230CtW interfaceC332230CtW;
        ViewGroup.MarginLayoutParams marginLayoutParams4;
        Intrinsics.checkNotNullParameter(context, "context");
        List<? extends GalleryMediaModel> list = this.itemList;
        List<C332790CuQ> list2 = this.tabList;
        GalleryViewModel viewModel = getViewModel();
        C331280Crz c331280Crz = this.eventManager;
        InterfaceC332230CtW interfaceC332230CtW2 = this.callback;
        GalleryLayerItemStateManager galleryLayerItemStateManager = this.layerStateManager;
        GalleryViewerParams galleryParams = getGalleryParams();
        PageFinder pageFinderVia = PageFinder.via((Fragment) this);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        this.galleryContext = new GalleryContext(list, list2, context, this, viewModel, c331280Crz, interfaceC332230CtW2, galleryLayerItemStateManager, galleryParams, pageFinderVia);
        super.initAllViews(context);
        if (C333150Cv0.LIZ()) {
            FrameLayout rootContainer = getRootContainer();
            View view = new View(context);
            view.setBackgroundResource(R.drawable.__res_0x7f080434);
            GalleryLayerItemStateManager galleryLayerItemStateManager2 = this.layerStateManager;
            if (galleryLayerItemStateManager2 != null) {
                galleryLayerItemStateManager2.LIZ(new C332840CuV(view, false, true, false, 16));
            }
            rootContainer.addView(view, new ViewGroup.LayoutParams(-1, C357840Dtj.LIZ(100)));
        }
        GalleryContext galleryContext = this.galleryContext;
        int i3 = 0;
        if (galleryContext != null && galleryContext.LIZIZ()) {
            GalleryViewModel.Yk1(getViewModel().a, Boolean.TRUE);
        }
        TabIndicator tabIndicator = this.tabIndicator;
        FrameLayout parent = getRootContainer();
        GalleryContext galleryContext2 = this.galleryContext;
        tabIndicator.getClass();
        Intrinsics.checkNotNullParameter(parent, "parent");
        tabIndicator.LJIIIIZZ = galleryContext2;
        Context context2 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        Intrinsics.checkNotNull(PluginResourcesKt.inflate(context2, R.layout.__res_0x7f0d0cd0, parent, true), "null cannot be cast to non-null type android.widget.FrameLayout");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.ib1);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "null cannot be cast to non-null type android.widget.FrameLayout");
        if (C333150Cv0.LIZ()) {
            ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            if (!(layoutParams2 instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams2) == null) {
                marginLayoutParams4 = new ViewGroup.MarginLayoutParams(-2, -2);
            }
            marginLayoutParams4.topMargin = StatusBarUtils.getStatusBarHeight(parent.getContext());
            marginLayoutParams4.height = TabIndicator.LJIILJJIL;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, marginLayoutParams4);
        } else {
            ViewGroup.LayoutParams layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            if (!(layoutParams3 instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3) == null) {
                marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
            }
            marginLayoutParams.topMargin = StatusBarUtils.getStatusBarHeight(parent.getContext()) + C357840Dtj.LIZIZ(10);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, marginLayoutParams);
        }
        tabIndicator.LJII = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.iv_close);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS41S0100000_3(tabIndicator, 245));
        }
        tabIndicator.LJIIL = new C333250CvA();
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.mzz);
        tabIndicator.LJIIIZ = imageView;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS44S0100000_7(tabIndicator, 22));
        }
        if (ECSettingKeys.getADD_GALLERY_SHARE_ENTRANCE() && (interfaceC332230CtW = tabIndicator.LIZLLL) != null && interfaceC332230CtW.LJ()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.kcj);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(0);
            }
            C331280Crz c331280Crz2 = tabIndicator.LIZJ;
            c331280Crz2.getClass();
            C331280Crz.LIZLLL(c331280Crz2, "ecom_share_button_show", MapsKt__MapsKt.hashMapOf(TuplesKt.to("button_location", "gallery")), null, null, 60);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.kcj);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, new ACListenerS41S0100000_3(tabIndicator, 246));
            }
        } else {
            ImageView imageView2 = tabIndicator.LJIIIZ;
            if (imageView2 != null) {
                layoutParams = imageView2.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if ((layoutParams instanceof FrameLayout.LayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams2.setMarginEnd(C357840Dtj.LIZIZ(16));
                ImageView imageView3 = tabIndicator.LJIIIZ;
                if (imageView3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView3, marginLayoutParams2);
                }
            }
        }
        if (tabIndicator.LJFF.size() > 1 || (galleryContext2 != null && galleryContext2.LIZIZ())) {
            ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.xjh);
            tabIndicator.LJI = viewGroup;
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
            }
            int i4 = 0;
            for (Object obj : tabIndicator.LJFF) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C332790CuQ c332790CuQ = (C332790CuQ) obj;
                Context context3 = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                C10875047a c10875047a = new C10875047a(context3);
                c10875047a.setPadding(i3, C357840Dtj.LIZIZ(8), i3, C357840Dtj.LIZIZ(8));
                c10875047a.setText(c332790CuQ.LIZJ);
                c10875047a.setTextSize(17.0f);
                int[][] iArr = new int[2][];
                int[] iArr2 = new int[1];
                iArr2[i3] = 16842913;
                iArr[i3] = iArr2;
                iArr[1] = new int[i3];
                int[] iArr3 = new int[2];
                iArr3[i3] = -1;
                iArr3[1] = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context3.getResources(), R.color.__res_0x7f061962);
                c10875047a.setTextColor(new ColorStateList(iArr, iArr3));
                ViewGroup.LayoutParams layoutParams4 = c10875047a.getLayoutParams();
                if (!(layoutParams4 instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams4) == null) {
                    marginLayoutParams3 = new ViewGroup.MarginLayoutParams(-2, -2);
                }
                if (i4 == 0) {
                    i3 = 0;
                    i = 0;
                } else {
                    i3 = 0;
                    i = 16;
                }
                marginLayoutParams3.leftMargin = C357840Dtj.LIZIZ(i);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c10875047a, marginLayoutParams3);
                ViewGroup.LayoutParams layoutParams5 = c10875047a.getLayoutParams();
                if (layoutParams5 == null) {
                    i2 = -2;
                    layoutParams5 = new ViewGroup.LayoutParams(-2, -2);
                } else {
                    i2 = -2;
                }
                layoutParams5.width = i2;
                layoutParams5.height = i2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c10875047a, layoutParams5);
                ViewGroup viewGroup2 = tabIndicator.LJI;
                if (viewGroup2 != null) {
                    viewGroup2.addView(c10875047a);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c10875047a, new ACListenerS20S0200000_7(c332790CuQ, tabIndicator, 10));
                C331280Crz c331280Crz3 = tabIndicator.LIZJ;
                String str = c332790CuQ.LIZLLL;
                c331280Crz3.getClass();
                if (str == null) {
                    str = "";
                }
                C331280Crz.LIZLLL(c331280Crz3, "pdp_module_show", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("tab_name", str)), null, "a1.b34986.c442582.d324529", 28);
                i4 = i5;
            }
        }
        if (C331160Crn.LIZ) {
            new NextVideoIndicator(context).LIZ(getRootContainer(), this.galleryContext);
        }
    }

    private final boolean checkFindSimilarBtnPositionShow(GallerySliceVisibilityConfig gallerySliceVisibilityConfig, int i) {
        if (gallerySliceVisibilityConfig.getShow() != null && (!r0.isEmpty())) {
            return gallerySliceVisibilityConfig.getShow().contains(Integer.valueOf(i));
        }
        if (gallerySliceVisibilityConfig.getHide() == null || !(!r0.isEmpty()) || gallerySliceVisibilityConfig.getHide().contains(Integer.valueOf(i))) {
            return false;
        }
        return true;
    }

    public final boolean checkPositionShow(GallerySliceVisibilityConfig gallerySliceVisibilityConfig, int i) {
        if (gallerySliceVisibilityConfig.getShow() != null && (!r0.isEmpty())) {
            return gallerySliceVisibilityConfig.getShow().contains(Integer.valueOf(i));
        }
        if (gallerySliceVisibilityConfig.getHide() != null && (!r0.isEmpty()) && gallerySliceVisibilityConfig.getHide().contains(Integer.valueOf(i))) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC333270CvC
    public boolean isFindSimilarVisible(String componentName, Integer num) {
        GalleryVO galleryVOLIZLLL;
        GalleryConfig config;
        Map<String, GallerySliceVisibilityConfig> visibility;
        GallerySliceVisibilityConfig gallerySliceVisibilityConfig;
        int currentPosition;
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        InterfaceC332230CtW interfaceC332230CtW = this.callback;
        if (interfaceC332230CtW != null && (galleryVOLIZLLL = interfaceC332230CtW.LIZLLL()) != null && (config = galleryVOLIZLLL.getConfig()) != null && (visibility = config.getVisibility()) != null && (gallerySliceVisibilityConfig = visibility.get(componentName)) != null) {
            if (num != null) {
                currentPosition = num.intValue();
            } else {
                currentPosition = getCurrentPosition();
            }
            return checkFindSimilarBtnPositionShow(gallerySliceVisibilityConfig, currentPosition);
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0029, code lost:
    
        r3.LIZIZ(r8, r3.LJIIIZ);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0030, code lost:
    
        if (r3.LIZIZ == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
    
        r1 = r8.findViewHolderForAdapterPosition(r3.LJIILL);
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003b, code lost:
    
        if ((r1 instanceof X.C0DSC) == false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003d, code lost:
    
        r1 = (X.C0DSC) r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003f, code lost:
    
        if (r1 == null) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
    
        r0 = r1.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0043, code lost:
    
        if (r0 == null) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0045, code lost:
    
        r2 = java.lang.Float.valueOf(r0.getScaleFactor());
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0053, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r2, 1.0f) == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0055, code lost:
    
        r3.LJFF(1.0f);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0058, code lost:
    
        r3.LIZJ(false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005b, code lost:
    
        return;
     */
    @Override // com.bytedance.android.shopping.anchorv4.voavhs.head.gallery.PhotoViewDialogFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void dispatchScrollStateChanged(androidx.recyclerview.widget.RecyclerView r8, int r9) {
        /*
            r7 = this;
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.GalleryLayerItemStateManager r3 = r7.layerStateManager
            if (r3 == 0) goto L5b
            r0 = 1
            if (r9 != 0) goto L5f
            int r6 = r8.getChildCount()
            r4 = 0
            r5 = 0
        L12:
            r2 = 0
            if (r5 >= r6) goto L29
            android.view.View r1 = r8.getChildAt(r5)
            float r0 = r1.getX()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 < 0) goto L5c
            float r0 = r1.getX()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L5b
        L29:
            java.util.List<X.0CvH> r0 = r3.LJIIIZ
            r3.LIZIZ(r8, r0)
            boolean r0 = r3.LIZIZ
            if (r0 == 0) goto L58
            int r0 = r3.LJIILL
            androidx.recyclerview.widget.RecyclerView$ViewHolder r1 = r8.findViewHolderForAdapterPosition(r0)
            boolean r0 = r1 instanceof X.C0DSC
            r2 = 0
            if (r0 == 0) goto L4d
            X.0DSC r1 = (X.C0DSC) r1
            if (r1 == 0) goto L4d
            com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionPhotoDraweeView r0 = r1.a
            if (r0 == 0) goto L4d
            float r0 = r0.getScaleFactor()
            java.lang.Float r2 = java.lang.Float.valueOf(r0)
        L4d:
            r1 = 1065353216(0x3f800000, float:1.0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r1)
            if (r0 == 0) goto L58
            r3.LJFF(r1)
        L58:
            r3.LIZJ(r4)
        L5b:
            return
        L5c:
            int r5 = r5 + 1
            goto L12
        L5f:
            r3.LIZJ(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.GalleryFragment.dispatchScrollStateChanged(androidx.recyclerview.widget.RecyclerView, int):void");
    }

    public GalleryFragment(InterfaceC332230CtW interfaceC332230CtW, Rect rect) {
        AnchorV4VM anchorV4VM;
        GalleryFromType fromType;
        GalleryCompatAdapter galleryCompatAdapter;
        boolean z;
        GalleryCompatAdapter galleryCompatAdapter2;
        super(new GalleryCompatAdapter());
        this.callback = interfaceC332230CtW;
        this.enterAnimRect = rect;
        this.viewModel$delegate = C0DXA.LIZ(this, Reflection.getOrCreateKotlinClass(GalleryViewModel.class), new ALambdaS838S0100000_7((Function0) new ALambdaS838S0100000_7((Fragment) this, 481), 482), AFLambdaS303S0000000_7.get$arr$(330));
        GalleryLayerItemStateManager galleryLayerItemStateManager = null;
        if (interfaceC332230CtW != null) {
            anchorV4VM = interfaceC332230CtW.getAnchorV4VM();
            fromType = interfaceC332230CtW.getFromType();
        } else {
            anchorV4VM = null;
            fromType = null;
        }
        C331280Crz c331280Crz = new C331280Crz(anchorV4VM, fromType);
        C343520DRz galleryAdapter = getGalleryAdapter();
        if ((galleryAdapter instanceof GalleryCompatAdapter) && (galleryCompatAdapter2 = (GalleryCompatAdapter) galleryAdapter) != null) {
            galleryCompatAdapter2.i = c331280Crz;
        }
        this.eventManager = c331280Crz;
        this.tabIndicator = new TabIndicator(new ALambdaS838S0100000_7(this, 464), new ALambdaS891S0100000_7(this, 249), c331280Crz, interfaceC332230CtW, this);
        this.firstSkuItemIndex = -1;
        if (C333150Cv0.LIZ()) {
            if (this.enterAnimRect != null) {
                z = true;
            } else {
                z = false;
            }
            galleryLayerItemStateManager = new GalleryLayerItemStateManager(z, new ALambdaS838S0100000_7(this, 462));
        }
        this.layerStateManager = galleryLayerItemStateManager;
        this.exitRectGetter = new ALambdaS838S0100000_7(this, 461);
        this.pendantContainerComponent$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 463));
        this.pendantFirstVisibleMap = new HashMap<>();
        C343520DRz galleryAdapter2 = getGalleryAdapter();
        if ((galleryAdapter2 instanceof GalleryCompatAdapter) && (galleryCompatAdapter = (GalleryCompatAdapter) galleryAdapter2) != null) {
            galleryCompatAdapter.h = new InterfaceC333330CvI() { // from class: X.0Cul
                @Override // X.InterfaceC333330CvI
                public final GalleryContext LIZ() {
                    return this.LIZ.galleryContext;
                }

                @Override // X.InterfaceC333330CvI
                public final GalleryLayerItemStateManager LIZJ() {
                    return this.LIZ.layerStateManager;
                }

                @Override // X.InterfaceC333330CvI
                public final RecyclerView getRecyclerView() {
                    return this.LIZ.getPager();
                }

                @Override // X.InterfaceC333330CvI
                public final Function0<Rect> LJFF() {
                    GalleryFragment galleryFragment = this.LIZ;
                    if (galleryFragment.enterAnimRect == null) {
                        return null;
                    }
                    return galleryFragment.exitRectGetter;
                }

                @Override // X.InterfaceC333330CvI
                public final int LIZLLL() {
                    int statusBarHeight2;
                    int i = TabIndicator.LJIILJJIL;
                    C332220CtV c332220CtV = GalleryFragment.Companion;
                    Context contextRequireContext = this.LIZ.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    c332220CtV.getClass();
                    Integer num = GalleryFragment.statusBarHeight;
                    if (num != null) {
                        statusBarHeight2 = num.intValue();
                    } else {
                        statusBarHeight2 = StatusBarUtils.getStatusBarHeight(contextRequireContext);
                        GalleryFragment.statusBarHeight = Integer.valueOf(statusBarHeight2);
                    }
                    return i + statusBarHeight2;
                }

                @Override // X.InterfaceC333330CvI
                public final int LJ() {
                    GalleryVO galleryVO;
                    GalleryVO galleryVO2;
                    C329170Coa c329170Coa = this.LIZ.sliceViewManager;
                    if (c329170Coa != null && (galleryVO2 = c329170Coa.LJII) != null && galleryVO2.getHasSkuPreview()) {
                        return C357840Dtj.LIZ(116);
                    }
                    C329170Coa c329170Coa2 = this.LIZ.sliceViewManager;
                    if (c329170Coa2 == null || (galleryVO = c329170Coa2.LJII) == null || !galleryVO.getHasBottomButton()) {
                        return 0;
                    }
                    return C357840Dtj.LIZ(52);
                }

                @Override // X.InterfaceC333330CvI
                public final void LIZIZ(View view, RectF rect2) {
                    Object objCreateFailure;
                    ViewGroup.LayoutParams layoutParams;
                    FrameLayout.LayoutParams layoutParams2;
                    Object tag;
                    LynxElementVO lynxElementVO;
                    PendantGravity gravity;
                    View view2;
                    View view3;
                    Object objCreateFailure2;
                    Object tag2;
                    LynxElementVO lynxElementVO2;
                    String anchorContainer;
                    View view4;
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(rect2, "rect");
                    C333090Cuu c333090Cuu = new C333090Cuu(rect2.top - view.getTop(), view.getBottom() - rect2.bottom, rect2.left - view.getLeft(), view.getRight() - rect2.right);
                    GalleryViewModel viewModel = this.LIZ.getViewModel();
                    AnchorContainer container = AnchorContainer.GALLERY_PIC;
                    State state = State.SHOW;
                    C333110Cuw c333110Cuw = new C333110Cuw(state, c333090Cuu);
                    viewModel.getClass();
                    Intrinsics.checkNotNullParameter(container, "container");
                    Map mapEmptyMap = (Map) viewModel.g.getValue();
                    if (mapEmptyMap == null) {
                        mapEmptyMap = MapsKt__MapsKt.emptyMap();
                    }
                    GalleryViewModel.Yk1(viewModel.g, MapsKt__MapsKt.plus(mapEmptyMap, TuplesKt.to(container, c333110Cuw)));
                    PendantContainerComponent pendantContainerComponent = this.LIZ.getPendantContainerComponent();
                    if (pendantContainerComponent != null) {
                        C333110Cuw c333110Cuw2 = new C333110Cuw(state, c333090Cuu);
                        if (pendantContainerComponent.LJIIJ != null) {
                            try {
                                Iterator<Map.Entry<String, C333060Cur>> it = pendantContainerComponent.LJIIIIZZ.entrySet().iterator();
                                while (it.hasNext()) {
                                    C333060Cur value = it.next().getValue();
                                    if (value != null && (view4 = value.LIZ) != null) {
                                        tag2 = view4.getTag();
                                    } else {
                                        tag2 = null;
                                    }
                                    if ((tag2 instanceof LynxElementVO) && (lynxElementVO2 = (LynxElementVO) tag2) != null) {
                                        C333180Cv3 c333180Cv3 = AnchorContainer.Companion;
                                        ConfigModel config = lynxElementVO2.getConfig();
                                        if (config != null) {
                                            anchorContainer = config.getAnchorContainer();
                                        } else {
                                            anchorContainer = null;
                                        }
                                        c333180Cv3.getClass();
                                        if (C333180Cv3.LIZ(anchorContainer) == container) {
                                            lynxElementVO2.updateReactMargin(c333110Cuw2.LIZIZ);
                                        }
                                    }
                                }
                                objCreateFailure2 = Unit.INSTANCE;
                                Result.m1866constructorimpl(objCreateFailure2);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.flo7.pen2.pen3", "updateRectMargin", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure2 = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure2);
                            }
                            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure2);
                            if (thM1869exceptionOrNullimpl != null) {
                                ECExceptionMonitor.ensureNotReachHere(thM1869exceptionOrNullimpl);
                            }
                        }
                    }
                    PendantContainerComponent pendantContainerComponent2 = this.LIZ.getPendantContainerComponent();
                    if (pendantContainerComponent2 != null && pendantContainerComponent2.LJIIJ != null) {
                        try {
                            for (Map.Entry<String, C333060Cur> entry : pendantContainerComponent2.LJIIIIZZ.entrySet()) {
                                C333060Cur value2 = entry.getValue();
                                if (value2 != null && (view3 = value2.LIZ) != null) {
                                    layoutParams = view3.getLayoutParams();
                                } else {
                                    layoutParams = null;
                                }
                                if ((layoutParams instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) layoutParams) != null) {
                                    C333060Cur value3 = entry.getValue();
                                    if (value3 != null && (view2 = value3.LIZ) != null) {
                                        tag = view2.getTag();
                                    } else {
                                        tag = null;
                                    }
                                    if ((tag instanceof LynxElementVO) && (lynxElementVO = (LynxElementVO) tag) != null && (gravity = lynxElementVO.getGravity()) != null) {
                                        int i = C329260Coj.LIZ[gravity.ordinal()];
                                        if (i != 1) {
                                            if (i != 2) {
                                                if (i != 3) {
                                                    if (i == 4) {
                                                        layoutParams2.topMargin = lynxElementVO.getUseTopMargin();
                                                        layoutParams2.leftMargin = lynxElementVO.getUseLeftMargin();
                                                        layoutParams2.gravity = 8388659;
                                                    } else {
                                                        throw new NoWhenBranchMatchedException();
                                                    }
                                                } else {
                                                    layoutParams2.bottomMargin = lynxElementVO.getUseBottomMargin();
                                                    layoutParams2.rightMargin = lynxElementVO.getUseRightMargin();
                                                    layoutParams2.gravity = 8388693;
                                                }
                                            } else {
                                                layoutParams2.topMargin = lynxElementVO.getUseTopMargin();
                                                layoutParams2.rightMargin = lynxElementVO.getUseRightMargin();
                                                layoutParams2.gravity = 8388661;
                                            }
                                        } else {
                                            layoutParams2.bottomMargin = lynxElementVO.getUseBottomMargin();
                                            layoutParams2.leftMargin = lynxElementVO.getUseLeftMargin();
                                            layoutParams2.gravity = 8388691;
                                        }
                                    }
                                }
                            }
                            objCreateFailure = Unit.INSTANCE;
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.b.a.sh.anc1.flo7.pen2.pen3", "notifyReactMargin", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th2);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        Throwable thM1869exceptionOrNullimpl2 = Result.m1869exceptionOrNullimpl(objCreateFailure);
                        if (thM1869exceptionOrNullimpl2 != null) {
                            ECExceptionMonitor.ensureNotReachHere(thM1869exceptionOrNullimpl2);
                        }
                        pendantContainerComponent2.LIZLLL();
                    }
                }
            };
        }
    }

    private final void sendPdpGalleryLynxPendantVisibleStatus(String str, C333060Cur c333060Cur) {
        boolean zCheckPositionShow;
        Object obj;
        AnchorV4VM anchorV4VM;
        ConcurrentHashMap<String, C333060Cur> concurrentHashMap;
        C333060Cur c333060Cur2;
        GalleryVO galleryVOLIZLLL;
        GalleryPendants pendants;
        GalleryConfig config;
        Map<String, GallerySliceVisibilityConfig> visibility;
        GallerySliceVisibilityConfig gallerySliceVisibilityConfig;
        InterfaceC332230CtW interfaceC332230CtW = this.callback;
        String str2 = null;
        if (interfaceC332230CtW != null && (galleryVOLIZLLL = interfaceC332230CtW.LIZLLL()) != null && (pendants = galleryVOLIZLLL.getPendants()) != null && (config = pendants.getConfig()) != null && (visibility = config.getVisibility()) != null && (gallerySliceVisibilityConfig = visibility.get(str)) != null) {
            zCheckPositionShow = checkPositionShow(gallerySliceVisibilityConfig, getCurrentPosition());
        } else {
            zCheckPositionShow = false;
        }
        if (c333060Cur != null && c333060Cur.LJ != zCheckPositionShow) {
            PendantContainerComponent pendantContainerComponent = getPendantContainerComponent();
            if (pendantContainerComponent != null && (concurrentHashMap = pendantContainerComponent.LJIIIIZZ) != null && (c333060Cur2 = concurrentHashMap.get(str)) != null) {
                c333060Cur2.LJ = zCheckPositionShow;
            }
            String str3 = c333060Cur.LIZJ;
            String str4 = ProfileManager.VERSION;
            if (str3 == null || !zCheckPositionShow || !Intrinsics.areEqual(this.pendantFirstVisibleMap.get(str3), Boolean.TRUE)) {
                obj = "0";
            } else {
                this.pendantFirstVisibleMap.put(str3, Boolean.FALSE);
                obj = ProfileManager.VERSION;
            }
            IECLiveHybridComponent iECLiveHybridComponent = c333060Cur.LIZIZ;
            if (iECLiveHybridComponent != null) {
                JSONObject jSONObject = new JSONObject();
                InterfaceC332230CtW interfaceC332230CtW2 = this.callback;
                if (interfaceC332230CtW2 != null && (anchorV4VM = interfaceC332230CtW2.getAnchorV4VM()) != null) {
                    str2 = anchorV4VM.c;
                }
                KtSafeMethodExtensionKt.safePut(jSONObject, "session_id", str2);
                if (!zCheckPositionShow) {
                    str4 = "0";
                }
                KtSafeMethodExtensionKt.safePut(jSONObject, "visible", str4);
                KtSafeMethodExtensionKt.safePut(jSONObject, "first_show", obj);
                KtSafeMethodExtensionKt.safePut(jSONObject, "component_name", c333060Cur.LIZJ);
                iECLiveHybridComponent.sendJsEvent("pdp_gallery_lynx_pendant_visible_status", jSONObject);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setGalleryData(java.util.List<X.C332170CtQ> r8, java.util.List<X.C332790CuQ> r9) {
        /*
            r7 = this;
            java.lang.String r0 = "galleryList"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "groupList"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r6 = r8.iterator()
        L13:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto Lba
            java.lang.Object r4 = r6.next()
            X.0CtQ r4 = (X.C332170CtQ) r4
            X.0CtV r0 = com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.GalleryFragment.Companion
            r0.getClass()
            java.lang.Integer r0 = X.C332220CtV.LIZ(r4)
            if (r0 == 0) goto L13
            int r1 = r0.intValue()
            X.0CuS r3 = new X.0CuS
            r3.<init>()
            r3.setType(r1)
            com.bytedance.android.ec.model.ECUrlModel r0 = r4.LIZ
            r5 = 0
            if (r0 == 0) goto Lb8
            java.lang.String r0 = r0.getFirstUrl()
        L3f:
            r3.setUrl(r0)
            com.bytedance.android.ec.model.ECUrlModel r0 = r4.LIZ
            if (r0 == 0) goto Lb6
            int r0 = r0.getWidth()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L4e:
            r3.setWidth(r0)
            com.bytedance.android.ec.model.ECUrlModel r0 = r4.LIZ
            if (r0 == 0) goto Lb4
            int r0 = r0.getHeight()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L5d:
            r3.setHeight(r0)
            java.lang.String r0 = r4.LJI
            r3.setContentDescription(r0)
            java.lang.String r0 = r4.LIZIZ
            r3.setSkuDescTitle(r0)
            java.lang.String r0 = r4.LJ
            r3.setFindSameGoodsSchema(r0)
            r0 = 2
            if (r1 != r0) goto L9e
            X.0Cs5 r0 = r4.LIZLLL
            if (r0 == 0) goto Lb1
            X.0CpK r1 = r0.getPlayInfo()
            if (r1 == 0) goto Lb2
            java.lang.String r0 = r1.LJ()
        L80:
            r3.setUrl(r0)
            if (r1 == 0) goto Laf
            java.lang.String r0 = r1.LJFF()
        L89:
            r3.setCoverUrl(r0)
            if (r1 == 0) goto Lad
            java.lang.Integer r0 = r1.LJIIIZ()
        L92:
            r3.setWidth(r0)
            if (r1 == 0) goto L9b
            java.lang.Integer r5 = r1.LIZJ()
        L9b:
            r3.setHeight(r5)
        L9e:
            r3.LIZIZ = r4
            X.0Cs5 r0 = r4.LIZLLL
            r3.LIZ = r0
            X.0CvO r0 = r4.LJIIIIZZ
            r3.LIZJ = r0
            r2.add(r3)
            goto L13
        Lad:
            r0 = r5
            goto L92
        Laf:
            r0 = r5
            goto L89
        Lb1:
            r1 = r5
        Lb2:
            r0 = r5
            goto L80
        Lb4:
            r0 = r5
            goto L5d
        Lb6:
            r0 = r5
            goto L4e
        Lb8:
            r0 = r5
            goto L3f
        Lba:
            X.0DRz r0 = r7.getGalleryAdapter()
            r0.b = r2
            com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.widget.TabIndicator r0 = r7.tabIndicator
            r0.getClass()
            r0.LJFF = r9
            r7.tabList = r9
            r7.itemList = r2
            java.util.Iterator r4 = r2.iterator()
            r3 = 0
        Ld0:
            boolean r0 = r4.hasNext()
            r2 = 1
            if (r0 == 0) goto Le7
            java.lang.Object r0 = r4.next()
            com.bytedance.android.ec.model.GalleryModel r0 = (com.bytedance.android.ec.model.GalleryModel) r0
            int r1 = r0.getType()
            r0 = 7
            if (r1 == r0) goto Le8
            int r3 = r3 + 1
            goto Ld0
        Le7:
            r3 = -1
        Le8:
            r7.firstSkuItemIndex = r3
            r7.setOpenLocation(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.GalleryFragment.setGalleryData(java.util.List, java.util.List):void");
    }

    @Override // X.InterfaceC324650ChI
    public void trySelectGalleryItem(int i, String str) {
        boolean z;
        String str2;
        C332810CuS c332810CuS;
        C332170CtQ c332170CtQ;
        C332810CuS c332810CuS2;
        C332170CtQ c332170CtQ2;
        String str3;
        if (!this.isRootViewCreated) {
            return;
        }
        if (i < 0) {
            if (str != null && str.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                List<? extends GalleryModel> list = getGalleryAdapter().b;
                if (list != null) {
                    int size = list.size();
                    i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        GalleryModel galleryModel = list.get(i);
                        if (galleryModel.getType() != 2 && galleryModel.getType() != 8) {
                            if ((!(galleryModel instanceof C332810CuS) || (c332810CuS2 = (C332810CuS) galleryModel) == null || (c332170CtQ2 = c332810CuS2.LIZIZ) == null || (str3 = c332170CtQ2.LIZJ) == null || str3.length() == 0) && i >= 0) {
                            }
                        } else {
                            i++;
                        }
                    }
                }
                i = 0;
            } else {
                List<? extends GalleryModel> list2 = getGalleryAdapter().b;
                if (list2 != null) {
                    i = 0;
                    for (GalleryModel galleryModel2 : list2) {
                        if ((galleryModel2 instanceof C332810CuS) && (c332810CuS = (C332810CuS) galleryModel2) != null && (c332170CtQ = c332810CuS.LIZIZ) != null) {
                            str2 = c332170CtQ.LIZJ;
                        } else {
                            str2 = null;
                        }
                        if (!Intrinsics.areEqual(str2, str)) {
                            i++;
                        }
                    }
                    return;
                }
                return;
            }
            if (i < 0) {
                return;
            }
        }
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtLeast(i, 0), getGalleryAdapter().getItemCount() - 1);
        if (iCoerceAtMost >= 0) {
            getPager().scrollToPosition(iCoerceAtMost);
        }
    }

    private final void bindPendantContainerComponent(PendantContainerVO pendantContainerVO, final InterfaceC332230CtW interfaceC332230CtW) {
        List<String> componentCacheKey;
        State state;
        State state2;
        final View view;
        LynxElementVO lynxElementVO;
        GallerySliceVisibilityConfig gallerySliceVisibilityConfig;
        String showDependsOn;
        ShowDependsOn showDependsOn2;
        boolean z;
        int animType;
        ConfigModel config;
        String str;
        GalleryPendants pendants;
        GalleryConfig config2;
        Map<String, GallerySliceVisibilityConfig> visibility;
        C333060Cur c333060Cur;
        ConcurrentHashMap<String, C333060Cur> concurrentHashMap;
        PendantContainerComponent pendantContainerComponent = getPendantContainerComponent();
        if (pendantContainerComponent != null) {
            pendantContainerComponent.LIZ(pendantContainerVO);
        }
        if (pendantContainerVO != null && (componentCacheKey = pendantContainerVO.getComponentCacheKey()) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(componentCacheKey, 10));
            for (Object obj : componentCacheKey) {
                PendantContainerComponent pendantContainerComponent2 = getPendantContainerComponent();
                if (pendantContainerComponent2 != null && (concurrentHashMap = pendantContainerComponent2.LJIIIIZZ) != null) {
                    c333060Cur = concurrentHashMap.get(obj);
                } else {
                    c333060Cur = null;
                }
                arrayList.add(TuplesKt.to(obj, c333060Cur));
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                final Pair pair = (Pair) it.next();
                C333060Cur c333060Cur2 = (C333060Cur) pair.getSecond();
                if (c333060Cur2 != null && (view = c333060Cur2.LIZ) != null) {
                    Object tag = view.getTag();
                    if (tag instanceof LynxElementVO) {
                        lynxElementVO = (LynxElementVO) tag;
                    } else {
                        lynxElementVO = null;
                    }
                    GalleryVO galleryVOLIZLLL = interfaceC332230CtW.LIZLLL();
                    if (galleryVOLIZLLL != null && (pendants = galleryVOLIZLLL.getPendants()) != null && (config2 = pendants.getConfig()) != null && (visibility = config2.getVisibility()) != null) {
                        gallerySliceVisibilityConfig = visibility.get(pair.getFirst());
                    } else {
                        gallerySliceVisibilityConfig = null;
                    }
                    C333060Cur c333060Cur3 = (C333060Cur) pair.getSecond();
                    if (c333060Cur3 != null && (str = c333060Cur3.LIZJ) != null) {
                        this.pendantFirstVisibleMap.put(str, Boolean.TRUE);
                    }
                    GalleryLayerItemStateManager galleryLayerItemStateManager = this.layerStateManager;
                    if (galleryLayerItemStateManager != null) {
                        C333510Cva c333510Cva = ShowDependsOn.Companion;
                        if (lynxElementVO != null && (config = lynxElementVO.getConfig()) != null) {
                            showDependsOn = config.getShowDependsOn();
                        } else {
                            showDependsOn = null;
                        }
                        c333510Cva.getClass();
                        ShowDependsOn[] showDependsOnArrValues = ShowDependsOn.values();
                        int length = showDependsOnArrValues.length;
                        int i = 0;
                        while (true) {
                            if (i < length) {
                                showDependsOn2 = showDependsOnArrValues[i];
                                if (Intrinsics.areEqual(showDependsOn2.getValue(), showDependsOn)) {
                                    break;
                                } else {
                                    i++;
                                }
                            } else {
                                showDependsOn2 = null;
                                break;
                            }
                        }
                        if (showDependsOn2 == ShowDependsOn.GALLERY_FIND_SIMILAR) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (gallerySliceVisibilityConfig != null) {
                            animType = gallerySliceVisibilityConfig.getAnimType();
                        } else {
                            animType = 1;
                        }
                        final C333310CvG c333310CvG = new C333310CvG(true, animType, true, z, false, 48);
                        galleryLayerItemStateManager.LIZ(new AbstractC333320CvH(view, c333310CvG) { // from class: X.0CqE
                            @Override // X.AbstractC333320CvH
                            public final boolean LIZ(int i2) {
                                GalleryPendants pendants2;
                                GalleryConfig config3;
                                Map<String, GallerySliceVisibilityConfig> visibility2;
                                GallerySliceVisibilityConfig gallerySliceVisibilityConfig2;
                                GalleryVO galleryVOLIZLLL2 = interfaceC332230CtW.LIZLLL();
                                if (galleryVOLIZLLL2 != null && (pendants2 = galleryVOLIZLLL2.getPendants()) != null && (config3 = pendants2.getConfig()) != null && (visibility2 = config3.getVisibility()) != null && (gallerySliceVisibilityConfig2 = visibility2.get(pair.getFirst())) != null) {
                                    return this.checkPositionShow(gallerySliceVisibilityConfig2, i2);
                                }
                                return false;
                            }
                        });
                    }
                }
                C333060Cur c333060Cur4 = (C333060Cur) pair.getSecond();
                if (c333060Cur4 != null && c333060Cur4.LIZLLL != null) {
                    C333060Cur c333060Cur5 = (C333060Cur) pair.getSecond();
                    if (c333060Cur5 != null) {
                        state = c333060Cur5.LIZLLL;
                    } else {
                        state = null;
                    }
                    if (state != State.NORMAL) {
                        C333060Cur c333060Cur6 = (C333060Cur) pair.getSecond();
                        if (c333060Cur6 != null) {
                            state2 = c333060Cur6.LIZLLL;
                        } else {
                            state2 = null;
                        }
                        if (state2 != State.SHOW) {
                            sendPdpGalleryLynxPendantVisibleStatus((String) pair.getFirst(), (C333060Cur) pair.getSecond());
                        }
                    }
                }
            }
        }
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.head.gallery.PhotoViewDialogFragment
    public void onPageSelected(int i, boolean z) {
        Boolean boolValueOf;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        C333010Cum c333010Cum;
        PendantContainerComponent pendantContainerComponent;
        ConcurrentHashMap<String, C333060Cur> concurrentHashMap;
        GalleryViewModel galleryViewModel;
        C331280Crz c331280Crz;
        C332790CuQ c332790CuQ;
        String str;
        C333460CvV c333460CvV;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        View childAt;
        C10875047a c10875047a;
        boolean z2;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        int i2;
        ViewGroup.MarginLayoutParams marginLayoutParams4;
        int i3;
        super.onPageSelected(i, z);
        TabIndicator tabIndicator = this.tabIndicator;
        InterfaceC333270CvC interfaceC333270CvC = tabIndicator.LJ;
        String str2 = null;
        if (interfaceC333270CvC != null) {
            boolValueOf = Boolean.valueOf(interfaceC333270CvC.isFindSimilarVisible(TabIndicator.LJIILL, Integer.valueOf(i)));
        } else {
            boolValueOf = null;
        }
        int i4 = 0;
        for (Object obj : tabIndicator.LJFF) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C332790CuQ c332790CuQ2 = (C332790CuQ) obj;
            ViewGroup viewGroup = tabIndicator.LJI;
            if (viewGroup != null) {
                childAt = viewGroup.getChildAt(i4);
            } else {
                childAt = null;
            }
            if ((childAt instanceof C10875047a) && (c10875047a = (C10875047a) childAt) != null) {
                int i6 = c332790CuQ2.LIZ;
                if (i6 <= i && i < i6 + c332790CuQ2.LIZIZ) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                c10875047a.setSelected(z2);
                if (tabIndicator.LJFF.size() > 1) {
                    c10875047a.a = z2;
                }
                c10875047a.setText(c332790CuQ2.LIZ(i));
                if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                    ViewGroup.LayoutParams layoutParams = c10875047a.getLayoutParams();
                    if (!(layoutParams instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams) == null) {
                        marginLayoutParams4 = new ViewGroup.MarginLayoutParams(-2, -2);
                    }
                    if (i4 == 0) {
                        i3 = 0;
                    } else {
                        i3 = 8;
                    }
                    marginLayoutParams4.leftMargin = C357840Dtj.LIZIZ(i3);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c10875047a, marginLayoutParams4);
                } else {
                    ViewGroup.LayoutParams layoutParams2 = c10875047a.getLayoutParams();
                    if (!(layoutParams2 instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams2) == null) {
                        marginLayoutParams3 = new ViewGroup.MarginLayoutParams(-2, -2);
                    }
                    if (i4 == 0) {
                        i2 = 0;
                    } else {
                        i2 = 16;
                    }
                    marginLayoutParams3.leftMargin = C357840Dtj.LIZIZ(i2);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c10875047a, marginLayoutParams3);
                }
            }
            i4 = i5;
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            InterfaceC333270CvC interfaceC333270CvC2 = tabIndicator.LJ;
            if (interfaceC333270CvC2 != null) {
                interfaceC333270CvC2.logShowFindSimilar(TabIndicator.LJIILL);
            }
            ImageView imageView = tabIndicator.LJIIIZ;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            if (tabIndicator.LJIIJ) {
                tabIndicator.LJIIJ = false;
                ImageView imageView2 = tabIndicator.LJIIIZ;
                if (imageView2 != null) {
                    TimonTransmit.android_view_View_postDelayed(imageView2, tabIndicator.LJIILIIL, C333150Cv0.LIZLLL * 1000);
                }
            }
            ViewGroup viewGroup2 = tabIndicator.LJI;
            if (viewGroup2 != null) {
                ViewGroup.LayoutParams layoutParams3 = viewGroup2.getLayoutParams();
                if (!(layoutParams3 instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams3) == null) {
                    marginLayoutParams2 = new ViewGroup.MarginLayoutParams(-2, -2);
                }
                marginLayoutParams2.rightMargin = C357840Dtj.LIZIZ(24);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup2, marginLayoutParams2);
            }
        } else {
            ImageView imageView3 = tabIndicator.LJIIIZ;
            if (imageView3 != null) {
                imageView3.setVisibility(4);
            }
            ImageView imageView4 = tabIndicator.LJIIIZ;
            if (imageView4 != null) {
                TimonTransmit.android_view_View_removeCallbacks(imageView4, tabIndicator.LJIILIIL);
            }
            C333250CvA c333250CvA = tabIndicator.LJIIL;
            if (c333250CvA != null) {
                View view = c333250CvA.LIZIZ;
                if (view != null) {
                    TimonTransmit.android_view_View_removeCallbacks(view, c333250CvA.LIZJ);
                }
                PopupWindow popupWindow = c333250CvA.LIZ;
                if (popupWindow != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow);
                }
            }
            ViewGroup viewGroup3 = tabIndicator.LJI;
            if (viewGroup3 != null) {
                ViewGroup.LayoutParams layoutParams4 = viewGroup3.getLayoutParams();
                if (!(layoutParams4 instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams4) == null) {
                    marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
                }
                marginLayoutParams.rightMargin = C357840Dtj.LIZIZ(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup3, marginLayoutParams);
            }
        }
        LinearLayout linearLayout = this.btnFindSimilar;
        if ((linearLayout instanceof C333460CvV) && (c333460CvV = (C333460CvV) linearLayout) != null) {
            InterfaceC333270CvC interfaceC333270CvC3 = c333460CvV.a;
            String str3 = C333460CvV.y;
            if (interfaceC333270CvC3.isFindSimilarVisible(str3, Integer.valueOf(i))) {
                c333460CvV.a.logShowFindSimilar(str3);
            }
        } else if ((linearLayout instanceof C333010Cum) && (c333010Cum = (C333010Cum) linearLayout) != null) {
            if (c333010Cum.a.isFindSimilarVisible("bottom_left_find_same", Integer.valueOf(i))) {
                c333010Cum.setVisibility(0);
                c333010Cum.a.logShowFindSimilar("bottom_left_find_same");
            } else {
                ExtensionsKt.gone(c333010Cum);
            }
        }
        if (this.firstSkuItemIndex >= 0) {
            Pair<Integer, Integer> pairCalIndicatorIndex = calIndicatorIndex(i);
            getIndexIndicator().setCurrentPos(pairCalIndicatorIndex.getFirst().intValue());
            getIndexIndicator().setCount(pairCalIndicatorIndex.getSecond().intValue());
        }
        C332170CtQ galleryItem = getGalleryItem(i);
        updateIndexIndicatorUI(i);
        GalleryLayerItemStateManager galleryLayerItemStateManager = this.layerStateManager;
        if (galleryLayerItemStateManager != null) {
            galleryLayerItemStateManager.LJIILL = i;
            if (galleryLayerItemStateManager.LJIILLIIL) {
                if (galleryLayerItemStateManager.LJIILIIL > 0) {
                    List<AbstractC333320CvH> list = galleryLayerItemStateManager.LJIIIZ;
                    ArrayList arrayList = new ArrayList();
                    Iterator it = ((ArrayList) list).iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        if (((AbstractC333320CvH) next).LIZIZ.LIZLLL == 1) {
                            arrayList.add(next);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        galleryLayerItemStateManager.LJII = GalleryLayerItemStateManager.LJII(galleryLayerItemStateManager, galleryLayerItemStateManager.LJII, 0.0f, 0.0f, false, new ALambdaS61S0201000_7((List) arrayList, (List<? extends AbstractC333320CvH>) i, (int) galleryLayerItemStateManager, (GalleryLayerItemStateManager) 1), 6);
                    }
                }
                if (galleryLayerItemStateManager.LIZ.invoke().getScrollState() == 0) {
                    galleryLayerItemStateManager.LJIIIIZZ(galleryLayerItemStateManager.LJIIIZ);
                }
            }
        }
        C329170Coa c329170Coa = this.sliceViewManager;
        String str4 = "";
        if (c329170Coa != null) {
            if (galleryItem == null || (str = galleryItem.LIZJ) == null) {
                str = "";
            }
            c329170Coa.LIZJ(str);
        }
        Integer num = this.lastSelectPosition;
        if ((num != null && num.intValue() != i) || z) {
            InterfaceC332230CtW interfaceC332230CtW = this.callback;
            if (interfaceC332230CtW != null) {
                interfaceC332230CtW.LJIIIZ(i, galleryItem, false);
            }
            GalleryContext galleryContext = this.galleryContext;
            if (galleryContext != null && (c331280Crz = galleryContext.LJFF) != null) {
                if (galleryItem != null && (c332790CuQ = galleryItem.LJIIIZ) != null) {
                    str2 = c332790CuQ.LIZLLL;
                }
                Pair[] pairArr = new Pair[3];
                pairArr[0] = TuplesKt.to("item_order", Integer.valueOf(i + 1));
                pairArr[1] = TuplesKt.to("enter_method_pic", "main_picture");
                if (str2 != null) {
                    str4 = str2;
                }
                pairArr[2] = TuplesKt.to("type", str4);
                C331280Crz.LIZLLL(c331280Crz, "slide_product_big_picture", MapsKt__MapsKt.mutableMapOf(pairArr), null, null, 60);
            }
        }
        this.lastSelectPosition = Integer.valueOf(i);
        GalleryContext galleryContext2 = this.galleryContext;
        if (galleryContext2 != null && (galleryViewModel = galleryContext2.LJ) != null) {
            GalleryViewModel.Yk1(galleryViewModel.d, Integer.valueOf(i));
        }
        if (C333150Cv0.LIZIZ()) {
            dispatchVideoItem(i);
        }
        if (!z && (pendantContainerComponent = getPendantContainerComponent()) != null && (concurrentHashMap = pendantContainerComponent.LJIIIIZZ) != null) {
            for (Map.Entry<String, C333060Cur> entry : concurrentHashMap.entrySet()) {
                sendPdpGalleryLynxPendantVisibleStatus(entry.getKey(), entry.getValue());
            }
        }
    }

    public final void onPendantContainerStateChange(Map<AnchorContainer, C333110Cuw> map, Map<ShowDependsOn, ? extends State> map2) {
        InterfaceC332230CtW interfaceC332230CtW;
        ConfigModel config;
        ConfigModel config2;
        ConfigModel config3;
        ConfigModel config4;
        String anchorContainer;
        ConfigModel config5;
        String anchorContainer2;
        ConfigModel config6;
        String anchorContainer3;
        ConfigModel config7;
        String anchorContainer4;
        ConfigModel config8;
        PendantContainerVO pendantContainerVO = this.pendingLoadLynxPendantList;
        if (pendantContainerVO == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        PendantContainerVO pendantContainerVO2 = null;
        if (map != null) {
            for (Map.Entry<AnchorContainer, C333110Cuw> entry : map.entrySet()) {
                AnchorContainer key = entry.getKey();
                C333110Cuw value = entry.getValue();
                if (value.LIZ == State.SHOW) {
                    List<LynxElementVO> leftBottom = pendantContainerVO.getLeftBottom();
                    if (leftBottom != null) {
                        ArrayList arrayList5 = new ArrayList();
                        for (Object obj : leftBottom) {
                            LynxElementVO lynxElementVO = (LynxElementVO) obj;
                            C333180Cv3 c333180Cv3 = AnchorContainer.Companion;
                            if (lynxElementVO != null && (config8 = lynxElementVO.getConfig()) != null) {
                                anchorContainer4 = config8.getAnchorContainer();
                            } else {
                                anchorContainer4 = null;
                            }
                            c333180Cv3.getClass();
                            if (C333180Cv3.LIZ(anchorContainer4) == key) {
                                arrayList5.add(obj);
                            }
                        }
                        ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList5, 10));
                        Iterator it = arrayList5.iterator();
                        while (it.hasNext()) {
                            LynxElementVO lynxElementVO2 = (LynxElementVO) it.next();
                            if (lynxElementVO2 != null) {
                                lynxElementVO2.updateReactMargin(value.LIZIZ);
                            } else {
                                lynxElementVO2 = null;
                            }
                            arrayList6.add(lynxElementVO2);
                        }
                        arrayList.addAll(arrayList6);
                    }
                    List<LynxElementVO> rightBottom = pendantContainerVO.getRightBottom();
                    if (rightBottom != null) {
                        ArrayList arrayList7 = new ArrayList();
                        for (Object obj2 : rightBottom) {
                            LynxElementVO lynxElementVO3 = (LynxElementVO) obj2;
                            C333180Cv3 c333180Cv32 = AnchorContainer.Companion;
                            if (lynxElementVO3 != null && (config7 = lynxElementVO3.getConfig()) != null) {
                                anchorContainer3 = config7.getAnchorContainer();
                            } else {
                                anchorContainer3 = null;
                            }
                            c333180Cv32.getClass();
                            if (C333180Cv3.LIZ(anchorContainer3) == key) {
                                arrayList7.add(obj2);
                            }
                        }
                        ArrayList arrayList8 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList7, 10));
                        Iterator it2 = arrayList7.iterator();
                        while (it2.hasNext()) {
                            LynxElementVO lynxElementVO4 = (LynxElementVO) it2.next();
                            if (lynxElementVO4 != null) {
                                lynxElementVO4.updateReactMargin(value.LIZIZ);
                            } else {
                                lynxElementVO4 = null;
                            }
                            arrayList8.add(lynxElementVO4);
                        }
                        arrayList2.addAll(arrayList8);
                    }
                    List<LynxElementVO> topRight = pendantContainerVO.getTopRight();
                    if (topRight != null) {
                        ArrayList arrayList9 = new ArrayList();
                        for (Object obj3 : topRight) {
                            LynxElementVO lynxElementVO5 = (LynxElementVO) obj3;
                            C333180Cv3 c333180Cv33 = AnchorContainer.Companion;
                            if (lynxElementVO5 != null && (config6 = lynxElementVO5.getConfig()) != null) {
                                anchorContainer2 = config6.getAnchorContainer();
                            } else {
                                anchorContainer2 = null;
                            }
                            c333180Cv33.getClass();
                            if (C333180Cv3.LIZ(anchorContainer2) == key) {
                                arrayList9.add(obj3);
                            }
                        }
                        ArrayList arrayList10 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList9, 10));
                        Iterator it3 = arrayList9.iterator();
                        while (it3.hasNext()) {
                            LynxElementVO lynxElementVO6 = (LynxElementVO) it3.next();
                            if (lynxElementVO6 != null) {
                                lynxElementVO6.updateReactMargin(value.LIZIZ);
                            } else {
                                lynxElementVO6 = null;
                            }
                            arrayList10.add(lynxElementVO6);
                        }
                        arrayList3.addAll(arrayList10);
                    }
                    List<LynxElementVO> topLeft = pendantContainerVO.getTopLeft();
                    if (topLeft != null) {
                        ArrayList arrayList11 = new ArrayList();
                        for (Object obj4 : topLeft) {
                            LynxElementVO lynxElementVO7 = (LynxElementVO) obj4;
                            C333180Cv3 c333180Cv34 = AnchorContainer.Companion;
                            if (lynxElementVO7 != null && (config5 = lynxElementVO7.getConfig()) != null) {
                                anchorContainer = config5.getAnchorContainer();
                            } else {
                                anchorContainer = null;
                            }
                            c333180Cv34.getClass();
                            if (C333180Cv3.LIZ(anchorContainer) == key) {
                                arrayList11.add(obj4);
                            }
                        }
                        ArrayList arrayList12 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList11, 10));
                        Iterator it4 = arrayList11.iterator();
                        while (it4.hasNext()) {
                            LynxElementVO lynxElementVO8 = (LynxElementVO) it4.next();
                            if (lynxElementVO8 != null) {
                                lynxElementVO8.updateReactMargin(value.LIZIZ);
                            } else {
                                lynxElementVO8 = null;
                            }
                            arrayList12.add(lynxElementVO8);
                        }
                        arrayList4.addAll(arrayList12);
                    }
                }
            }
        }
        ArrayList arrayList13 = new ArrayList();
        ArrayList arrayList14 = new ArrayList();
        ArrayList arrayList15 = new ArrayList();
        ArrayList arrayList16 = new ArrayList();
        ArrayList arrayList17 = new ArrayList();
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            Object next = it5.next();
            LynxElementVO lynxElementVO9 = (LynxElementVO) next;
            if (lynxElementVO9 == null || (config4 = lynxElementVO9.getConfig()) == null || config4.getShowDependsOn() == null) {
                arrayList17.add(next);
            }
        }
        arrayList13.addAll(arrayList17);
        ArrayList arrayList18 = new ArrayList();
        Iterator it6 = arrayList2.iterator();
        while (it6.hasNext()) {
            Object next2 = it6.next();
            LynxElementVO lynxElementVO10 = (LynxElementVO) next2;
            if (lynxElementVO10 == null || (config3 = lynxElementVO10.getConfig()) == null || config3.getShowDependsOn() == null) {
                arrayList18.add(next2);
            }
        }
        arrayList14.addAll(arrayList18);
        ArrayList arrayList19 = new ArrayList();
        Iterator it7 = arrayList3.iterator();
        while (it7.hasNext()) {
            Object next3 = it7.next();
            LynxElementVO lynxElementVO11 = (LynxElementVO) next3;
            if (lynxElementVO11 == null || (config2 = lynxElementVO11.getConfig()) == null || config2.getShowDependsOn() == null) {
                arrayList19.add(next3);
            }
        }
        arrayList15.addAll(arrayList19);
        ArrayList arrayList20 = new ArrayList();
        Iterator it8 = arrayList4.iterator();
        while (it8.hasNext()) {
            Object next4 = it8.next();
            LynxElementVO lynxElementVO12 = (LynxElementVO) next4;
            if (lynxElementVO12 == null || (config = lynxElementVO12.getConfig()) == null || config.getShowDependsOn() == null) {
                arrayList20.add(next4);
            }
        }
        arrayList16.addAll(arrayList20);
        if (map2 != null) {
            for (Map.Entry<ShowDependsOn, ? extends State> entry2 : map2.entrySet()) {
                ShowDependsOn key2 = entry2.getKey();
                State value2 = entry2.getValue();
                if (value2 == State.SHOW || value2 == State.ANIM_END) {
                    arrayList13.addAll(onPendantContainerStateChange$filterNeedBindData(arrayList, key2, value2));
                    arrayList14.addAll(onPendantContainerStateChange$filterNeedBindData(arrayList2, key2, value2));
                    arrayList15.addAll(onPendantContainerStateChange$filterNeedBindData(arrayList3, key2, value2));
                    arrayList16.addAll(onPendantContainerStateChange$filterNeedBindData(arrayList4, key2, value2));
                }
            }
        }
        C329240Coh c329240Coh = PendantContainerVO.Companion;
        List<LynxElementVO> leftBottom2 = pendantContainerVO.getLeftBottom();
        c329240Coh.getClass();
        PendantContainerVO pendantContainerVOCopy = pendantContainerVO.copy(C329240Coh.LIZLLL(leftBottom2, arrayList13), C329240Coh.LIZLLL(pendantContainerVO.getRightBottom(), arrayList14), C329240Coh.LIZLLL(pendantContainerVO.getTopRight(), arrayList15), C329240Coh.LIZLLL(pendantContainerVO.getTopLeft(), arrayList16));
        if ((pendantContainerVOCopy.getLeftBottom() != null && !pendantContainerVOCopy.getLeftBottom().isEmpty()) || ((pendantContainerVOCopy.getRightBottom() != null && !pendantContainerVOCopy.getRightBottom().isEmpty()) || ((pendantContainerVOCopy.getTopRight() != null && !pendantContainerVOCopy.getTopRight().isEmpty()) || (pendantContainerVOCopy.getTopLeft() != null && !pendantContainerVOCopy.getTopLeft().isEmpty())))) {
            pendantContainerVO2 = pendantContainerVOCopy;
        }
        this.pendingLoadLynxPendantList = pendantContainerVO2;
        if ((!arrayList13.isEmpty() || !arrayList14.isEmpty() || !arrayList15.isEmpty() || !arrayList16.isEmpty()) && (interfaceC332230CtW = this.callback) != null) {
            bindPendantContainerComponent(new PendantContainerVO(arrayList13, arrayList14, arrayList15, arrayList16), interfaceC332230CtW);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        GalleryLayerItemStateManager galleryLayerItemStateManager;
        FrameLayout.LayoutParams layoutParams;
        int statusBarHeight2;
        GalleryPendants pendants;
        PendantContainer lynxs;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        GalleryLayerItemStateManager galleryLayerItemStateManager2;
        int galleryIndex;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.isRootViewCreated = true;
        GalleryLayerItemStateManager galleryLayerItemStateManager3 = this.layerStateManager;
        if (galleryLayerItemStateManager3 != null) {
            GalleryViewModel viewModel = getViewModel();
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            galleryLayerItemStateManager3.LJ = viewModel;
        }
        GalleryViewerParams galleryParams = getGalleryParams();
        if (galleryParams != null) {
            if (galleryParams.getGalleryIndex() >= getTransitionAdapter().getItemCount()) {
                galleryIndex = 0;
            } else {
                galleryIndex = galleryParams.getGalleryIndex();
            }
            setCurrentPosInternal(galleryIndex);
            getPager().scrollToPosition(galleryParams.getGalleryIndex());
            Rect rect = this.enterAnimRect;
            if (rect != null) {
                getTransitionAdapter().setEnterAnimationParams(galleryParams.getGalleryIndex(), rect);
            }
            getTransitionAdapter().setHideViewBeforeEnterAnim(true);
        }
        GalleryContext galleryContext = this.galleryContext;
        if (galleryContext != null && C331160Crn.LIZ) {
            final C332960Cuh c332960Cuh = new C332960Cuh(galleryContext, getRootContainer(), new ALambdaS891S0100000_7(this, 247));
            GalleryContext galleryContext2 = c332960Cuh.LIZ;
            galleryContext2.getClass();
            if (C331160Crn.LIZ && ((List) galleryContext2.LJIIJJI.getValue()).size() > 1) {
                List list = (List) c332960Cuh.LIZ.LJIIJJI.getValue();
                FrameLayout frameLayout = c332960Cuh.LIZIZ;
                FrameLayout frameLayout2 = new FrameLayout(c332960Cuh.LIZIZ.getContext());
                c332960Cuh.LIZLLL = frameLayout2;
                frameLayout2.setPadding(C357840Dtj.LIZ(16), C357840Dtj.LIZ(2), C357840Dtj.LIZ(16), C357840Dtj.LIZ(12));
                RecyclerView recyclerView = new RecyclerView(frameLayout2.getContext());
                c332960Cuh.LJ = recyclerView;
                recyclerView.setLayoutManager(new LinearLayoutManager(frameLayout2.getContext(), 0, false));
                recyclerView.setAdapter(new C332730CuK(list, c332960Cuh.LIZ, new ALambdaS480S0200000_7(c332960Cuh, recyclerView, 81)));
                frameLayout2.addView(recyclerView, new ViewGroup.LayoutParams(-1, -2));
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
                layoutParams2.gravity = 80;
                frameLayout.addView(frameLayout2, layoutParams2);
                FrameLayout frameLayout3 = c332960Cuh.LIZLLL;
                if (frameLayout3 != null) {
                    frameLayout3.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0Cui
                        @Override // android.view.View.OnLayoutChangeListener
                        public final void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                            GalleryViewModel.Yk1(c332960Cuh.LIZ.LJ.c, Integer.valueOf(view2.getHeight()));
                            c332960Cuh.LIZIZ(false);
                        }
                    });
                }
                GalleryContext galleryContext3 = c332960Cuh.LIZ;
                galleryContext3.LJ.a.observe(galleryContext3.LIZLLL, new C338040D6x(new ALambdaS891S0100000_7(c332960Cuh, 250)));
                GalleryContext galleryContext4 = c332960Cuh.LIZ;
                galleryContext4.LJ.b.observe(galleryContext4.LIZLLL, new C338040D6x(new ALambdaS891S0100000_7(c332960Cuh, 251)));
                GalleryContext galleryContext5 = c332960Cuh.LIZ;
                galleryContext5.LJ.d.observe(galleryContext5.LIZLLL, new C338040D6x(new ALambdaS891S0100000_7(c332960Cuh, 252)));
                final FrameLayout frameLayout4 = c332960Cuh.LIZLLL;
                if (frameLayout4 != null && (galleryLayerItemStateManager2 = c332960Cuh.LIZ.LJII) != null) {
                    final C333310CvG c333310CvG = new C333310CvG(true, 0, true, false, false, 52);
                    galleryLayerItemStateManager2.LIZ(new AbstractC333320CvH(frameLayout4, c333310CvG) { // from class: X.0Cug
                        @Override // X.AbstractC333320CvH
                        public final boolean LIZ(int i) {
                            Iterator it = ((List) c332960Cuh.LIZ.LJIIJJI.getValue()).iterator();
                            while (it.hasNext()) {
                                if (((C332850CuW) it.next()).LIZJ == i) {
                                    return true;
                                }
                            }
                            return false;
                        }
                    });
                }
            }
        }
        if (C333150Cv0.LIZ() && this.callback != null) {
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            C329170Coa c329170Coa = new C329170Coa(fragmentActivityRequireActivity, this.layerStateManager, this.galleryContext, new C330180CqD(this));
            this.sliceViewManager = c329170Coa;
            FrameLayout rootView = getRootContainer();
            Intrinsics.checkNotNullParameter(rootView, "rootView");
            LinearLayout linearLayout = c329170Coa.LJ.LIZ;
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -2);
            layoutParams3.gravity = 80;
            rootView.addView(linearLayout, layoutParams3);
            rootView.addView(c329170Coa.LJI.LIZIZ, new FrameLayout.LayoutParams(-1, -1));
            C329170Coa c329170Coa2 = this.sliceViewManager;
            if (c329170Coa2 != null) {
                c329170Coa2.LIZ(this.callback.LIZLLL());
            }
            InterfaceC332230CtW interfaceC332230CtW = this.callback;
            GalleryVO galleryVOLIZLLL = interfaceC332230CtW.LIZLLL();
            if (galleryVOLIZLLL != null && (pendants = galleryVOLIZLLL.getPendants()) != null && (lynxs = pendants.getLynxs()) != null) {
                PendantContainerVO.Companion.getClass();
                PendantContainerVO pendantContainerVOLIZJ = C329240Coh.LIZJ(lynxs);
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = new ArrayList();
                ArrayList arrayList8 = new ArrayList();
                if (pendantContainerVOLIZJ != null) {
                    List<LynxElementVO> leftBottom = pendantContainerVOLIZJ.getLeftBottom();
                    if (leftBottom != null) {
                        arrayList = new ArrayList();
                        for (Object obj : leftBottom) {
                            if (C329240Coh.LIZIZ((LynxElementVO) obj, arrayList5)) {
                                arrayList.add(obj);
                            }
                        }
                    } else {
                        arrayList = null;
                    }
                    List<LynxElementVO> topRight = pendantContainerVOLIZJ.getTopRight();
                    if (topRight != null) {
                        arrayList2 = new ArrayList();
                        for (Object obj2 : topRight) {
                            if (C329240Coh.LIZIZ((LynxElementVO) obj2, arrayList6)) {
                                arrayList2.add(obj2);
                            }
                        }
                    } else {
                        arrayList2 = null;
                    }
                    List<LynxElementVO> topLeft = pendantContainerVOLIZJ.getTopLeft();
                    if (topLeft != null) {
                        arrayList3 = new ArrayList();
                        for (Object obj3 : topLeft) {
                            if (C329240Coh.LIZIZ((LynxElementVO) obj3, arrayList7)) {
                                arrayList3.add(obj3);
                            }
                        }
                    } else {
                        arrayList3 = null;
                    }
                    List<LynxElementVO> rightBottom = pendantContainerVOLIZJ.getRightBottom();
                    if (rightBottom != null) {
                        arrayList4 = new ArrayList();
                        for (Object obj4 : rightBottom) {
                            if (C329240Coh.LIZIZ((LynxElementVO) obj4, arrayList8)) {
                                arrayList4.add(obj4);
                            }
                        }
                    } else {
                        arrayList4 = null;
                    }
                    Pair pair = TuplesKt.to(new PendantContainerVO(arrayList, arrayList4, arrayList2, arrayList3), new PendantContainerVO(arrayList5, arrayList8, arrayList6, arrayList7));
                    if (pair != null) {
                        PendantContainerVO pendantContainerVO = (PendantContainerVO) pair.getFirst();
                        this.pendingLoadLynxPendantList = (PendantContainerVO) pair.getSecond();
                        bindPendantContainerComponent(pendantContainerVO, interfaceC332230CtW);
                    }
                }
            }
            getViewModel().i.observe(getViewLifecycleOwner(), new C338030D6w(new ALambdaS891S0100000_7(this, 248)));
            long j = ECSPService.INSTANCE.getLong("anchor_v4_find_similar_button_last_show_time", -1L);
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            if (j > 0 && jCurrentTimeMillis - j < C333150Cv0.LIZIZ) {
                FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
                C333010Cum c333010Cum = new C333010Cum(fragmentActivityRequireActivity2, this);
                FrameLayout rootContainer = getRootContainer();
                FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, C333010Cum.e);
                layoutParams4.leftMargin = C357840Dtj.LIZ(12);
                rootContainer.addView(c333010Cum, layoutParams4);
                GalleryLayerItemStateManager galleryLayerItemStateManager4 = this.layerStateManager;
                if (galleryLayerItemStateManager4 != null) {
                    galleryLayerItemStateManager4.LIZ(c333010Cum.getLayerItem());
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c333010Cum, new ACListenerS44S0100000_7(this, 20));
                getViewModel().Zk1(ShowDependsOn.GALLERY_FIND_SIMILAR, State.SHOW);
                this.btnFindSimilar = c333010Cum;
            } else {
                FragmentActivity fragmentActivityRequireActivity3 = requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity3, "requireActivity(...)");
                C333460CvV c333460CvV = new C333460CvV(fragmentActivityRequireActivity3, this);
                FrameLayout rootContainer2 = getRootContainer();
                FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-2, C333460CvV.x);
                layoutParams5.leftMargin = C357840Dtj.LIZ(12);
                rootContainer2.addView(c333460CvV, layoutParams5);
                GalleryLayerItemStateManager galleryLayerItemStateManager5 = this.layerStateManager;
                if (galleryLayerItemStateManager5 != null) {
                    galleryLayerItemStateManager5.LIZ(c333460CvV.getLayerItem());
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c333460CvV, new ACListenerS44S0100000_7(this, 19));
                this.btnFindSimilar = c333460CvV;
            }
            IndexIndicator indexIndicator = getIndexIndicator();
            indexIndicator.setTextColor(1946157055);
            ViewGroup.LayoutParams layoutParams6 = indexIndicator.getLayoutParams();
            if ((layoutParams6 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams6) != null) {
                layoutParams.gravity = 8388661;
                int i = TabIndicator.LJIILJJIL;
                C332220CtV c332220CtV = Companion;
                Context context = indexIndicator.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                c332220CtV.getClass();
                Integer num = statusBarHeight;
                if (num != null) {
                    statusBarHeight2 = num.intValue();
                } else {
                    statusBarHeight2 = StatusBarUtils.getStatusBarHeight(context);
                    statusBarHeight = Integer.valueOf(statusBarHeight2);
                }
                layoutParams.topMargin = i + statusBarHeight2 + C357840Dtj.LIZ(20);
                layoutParams.rightMargin = C357840Dtj.LIZ(20);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(indexIndicator, layoutParams);
            }
            getIndexIndicator().setDisableUpdateVisibilityInternal(true);
            GalleryContext galleryContext6 = this.galleryContext;
            if (galleryContext6 != null && galleryContext6.LIZIZ()) {
                getIndexIndicator().setVisibility(8);
            } else {
                GalleryLayerItemStateManager galleryLayerItemStateManager6 = this.layerStateManager;
                if (galleryLayerItemStateManager6 != null) {
                    final IndexIndicator indexIndicator2 = getIndexIndicator();
                    final C333310CvG c333310CvG2 = new C333310CvG(true, 1, true, false, false, 52);
                    galleryLayerItemStateManager6.LIZ(new AbstractC333320CvH(indexIndicator2, c333310CvG2) { // from class: X.0Cuk
                        @Override // X.AbstractC333320CvH
                        public final boolean LIZ(int i2) {
                            C332170CtQ galleryItem = this.LIZJ.getGalleryItem(i2);
                            if (galleryItem == null) {
                                return false;
                            }
                            String str = galleryItem.LIZJ;
                            if ((str != null && str.length() != 0) || galleryItem.LJIIIIZZ != null) {
                                return false;
                            }
                            return true;
                        }
                    });
                }
            }
            View view2 = this.tabIndicator.LJII;
            if (view2 != null && (galleryLayerItemStateManager = this.layerStateManager) != null) {
                galleryLayerItemStateManager.LIZ(new C332840CuV(view2, false, false, false, 16));
            }
        }
        C331280Crz c331280Crz = this.eventManager;
        c331280Crz.getClass();
        c331280Crz.LJ = Long.valueOf(System.currentTimeMillis());
        C331280Crz.LIZLLL(c331280Crz, "pdp_big_picture_show", null, null, "a1.b34986.c0.d0", 30);
        C343520DRz galleryAdapter = getGalleryAdapter();
        if ((galleryAdapter instanceof GalleryCompatAdapter) && galleryAdapter != null) {
            galleryAdapter.f = this;
        }
        if (this.enterAnimRect != null) {
            getViewModel().f.observe(getViewLifecycleOwner(), new C338030D6w(new ALambdaS891S0100000_7(this, 246)));
        } else {
            PhotoViewDialogFragment.onPageSelected$default(this, getCurrentPosition(), false, 2, null);
        }
        Context context2 = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        setupScreenCapture(context2);
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.head.gallery.PhotoViewDialogFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (this.enterAnimRect != null) {
            setAnimatedShow(true);
        }
        return super.onCreateView(inflater, viewGroup, bundle);
    }

    public static final List<LynxElementVO> onPendantContainerStateChange$filterNeedBindData(List<LynxElementVO> list, ShowDependsOn showDependsOn, State state) {
        String showDependsOn2;
        ShowDependsOn showDependsOn3;
        Map<String, ? extends Object> linkedHashMap;
        String str;
        ConfigModel config;
        ArrayList arrayList = new ArrayList();
        for (LynxElementVO lynxElementVO : list) {
            C333510Cva c333510Cva = ShowDependsOn.Companion;
            LynxElementVO lynxElementVOCopy = null;
            if (lynxElementVO != null && (config = lynxElementVO.getConfig()) != null) {
                showDependsOn2 = config.getShowDependsOn();
            } else {
                showDependsOn2 = null;
            }
            c333510Cva.getClass();
            ShowDependsOn[] showDependsOnArrValues = ShowDependsOn.values();
            int length = showDependsOnArrValues.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    showDependsOn3 = showDependsOnArrValues[i];
                    if (Intrinsics.areEqual(showDependsOn3.getValue(), showDependsOn2)) {
                        break;
                    }
                    i++;
                } else {
                    showDependsOn3 = null;
                    break;
                }
            }
            if (showDependsOn3 == showDependsOn) {
                if (lynxElementVO != null) {
                    Map<String, Object> queryData = lynxElementVO.getQueryData();
                    if (queryData == null || (linkedHashMap = MapsKt__MapsKt.toMutableMap(queryData)) == null) {
                        linkedHashMap = new LinkedHashMap<>();
                    }
                    if (state == State.ANIM_END) {
                        str = ProfileManager.VERSION;
                    } else {
                        str = "0";
                    }
                    linkedHashMap.put("need_anim", str);
                    lynxElementVOCopy = lynxElementVO.copy(lynxElementVO.schema, lynxElementVO.megaData, linkedHashMap, lynxElementVO.width, lynxElementVO.height, lynxElementVO.lynxId, lynxElementVO.bottomMargin, lynxElementVO.leftMargin, lynxElementVO.rightMarin, lynxElementVO.topMargin, lynxElementVO.location, lynxElementVO.gravity, lynxElementVO.config, lynxElementVO.reactBottomMargin, lynxElementVO.reactLeftMargin, lynxElementVO.reactRightMargin, lynxElementVO.reactTopMargin, state);
                }
                arrayList.add(lynxElementVOCopy);
            }
        }
        return arrayList;
    }

    public final void openSimilar(C332170CtQ c332170CtQ, final InterfaceC333590Cvi interfaceC333590Cvi, String str) {
        final int i;
        final String str2;
        List<String> urlList;
        if (c332170CtQ == null) {
            return;
        }
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via((Fragment) this);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        String str3 = null;
        final String str4 = null;
        final String strCreateJumpSourceBtmToken = btmSDK.createJumpSourceBtmToken("a1.b8094.c86220.d94403", pageFinderVia, null);
        ECUrlModel eCUrlModel = c332170CtQ.LIZ;
        if (eCUrlModel != null && (urlList = eCUrlModel.getUrlList()) != null) {
            str3 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
        }
        final String findSameGoodsSchema = getFindSameGoodsSchema(c332170CtQ);
        if (C337620D5h.LIZJ(c332170CtQ.LIZIZ)) {
            i = 2;
        } else {
            i = 1;
        }
        if (c332170CtQ.LIZLLL != null) {
            str2 = UGCMonitor.TYPE_VIDEO;
        } else {
            str2 = "image";
        }
        if (Intrinsics.areEqual(str, "top_right_find_same")) {
            str4 = ProfileManager.VERSION;
        } else if (Intrinsics.areEqual(str, "bottom_left_find_same")) {
            str4 = "2";
        }
        final Activity currentActivity = ECAppInfoService.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            if (str3 != null) {
                ECFrescoService.INSTANCE.downloadImageToCache(currentActivity, str3, new DownloadImageToCacheCallback() { // from class: X.0Cuq
                    @Override // com.bytedance.android.ec.host.api.fresco.DownloadImageToCacheCallback
                    public final void onError(String str5) {
                    }

                    @Override // com.bytedance.android.ec.host.api.fresco.DownloadImageToCacheCallback
                    public final void onFinish(String path) {
                        Intrinsics.checkNotNullParameter(path, "path");
                        String str5 = findSameGoodsSchema;
                        if (str5 != null) {
                            String str6 = strCreateJumpSourceBtmToken;
                            Activity activity = currentActivity;
                            InterfaceC333590Cvi interfaceC333590Cvi2 = interfaceC333590Cvi;
                            int i2 = i;
                            String str7 = str2;
                            String str8 = str4;
                            Uri.Builder builderBuildUpon = Uri.parse(str5).buildUpon();
                            builderBuildUpon.appendQueryParameter("file_path", path);
                            AnchorV4DataManager.LIZ.getClass();
                            builderBuildUpon.appendQueryParameter("identifier", AnchorV4DataManager.LJ);
                            ECRouterService eCRouterService = ECRouterService.INSTANCE;
                            String string = builderBuildUpon.build().toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            eCRouterService.openAllSchema(C0D0O.LIZLLL(string, str6), activity);
                            if (interfaceC333590Cvi2 != null) {
                                interfaceC333590Cvi2.LIZIZ(i2, str7, str8);
                            }
                        }
                    }
                });
                return;
            }
            if (findSameGoodsSchema == null) {
                return;
            }
            Uri.Builder builderBuildUpon = Uri.parse(findSameGoodsSchema).buildUpon();
            AnchorV4DataManager.LIZ.getClass();
            builderBuildUpon.appendQueryParameter("identifier", AnchorV4DataManager.LJ);
            ECRouterService eCRouterService = ECRouterService.INSTANCE;
            String string = builderBuildUpon.build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            eCRouterService.openAllSchema(C0D0O.LIZLLL(string, strCreateJumpSourceBtmToken), currentActivity);
            if (interfaceC333590Cvi == null) {
                return;
            }
            interfaceC333590Cvi.LIZIZ(i, str2, str4);
        }
    }
}
