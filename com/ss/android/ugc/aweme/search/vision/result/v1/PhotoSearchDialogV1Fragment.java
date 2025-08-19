package com.ss.android.ugc.aweme.search.vision.result.v1;

import X.AnimationAnimationListenerC1199550hDC;
import X.C06UG;
import X.C1179070ggA;
import X.C1184050goC;
import X.C1188180gur;
import X.C1189180gwT;
import X.C1196920h8x;
import X.C1197870hAU;
import X.C1197950hAc;
import X.C1198370hBI;
import X.C1198640hBj;
import X.C1198820hC1;
import X.C1198830hC2;
import X.C1199430hD0;
import X.C1199450hD2;
import X.C1199590hDG;
import X.C1IUN;
import X.C2396611Il6;
import X.C8398039t;
import X.C877210YMq;
import X.C877770YOu;
import X.C888640Ymp;
import X.InterfaceC1198860hC5;
import X.InterfaceC1199710hDS;
import X.InterfaceC1199770hDY;
import X.InterfaceC1992507kW;
import Y.AUListenerS0S0102001_14;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.graphics.ColorUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.model.InnerContextEntity;
import com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService;
import com.bytedance.android.shopping.api.host.IECPlayerHostService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.commerce.event.ECMallBackViewClickEvent;
import com.ss.android.ugc.aweme.commerce.sdk.search.SearchMallServiceImpl;
import com.ss.android.ugc.aweme.commerce.service.search.ISearchMallService;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.ECSearchCommodityResponse;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService;
import com.ss.android.ugc.aweme.search.channelmob.ChannelLogData;
import com.ss.android.ugc.aweme.search.mob.ECSearchPageActionEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.vision.PhotoSearchSharePanelBehavior;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoSearchUIConfig;
import com.ss.android.ugc.aweme.search.vision.result.PhotoBaseBottomSheetDialogFragment;
import com.ss.android.ugc.aweme.search.vision.result.abtest.PhotoSearchHalfBidStyleAB;
import com.ss.android.ugc.aweme.search.vision.result.abtest.PhotoSearchSortV2770AB;
import com.ss.android.ugc.aweme.search.vision.result.content.card.PicSearchCloseEvent;
import com.ss.android.ugc.aweme.search.vision.result.panel.widget.PhotoSearchConstraintLayout;
import com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchDialogV1Fragment;
import com.ss.android.ugc.aweme.search.vision.settings.HeaderLynxPreloadConfig;
import com.ss.android.ugc.aweme.search.vision.settings.PhotoSearchDelayShowExperiment;
import com.ss.android.ugc.aweme.search.vision.settings.PhotoSearchDialogDelayExperiment;
import com.ss.android.ugc.aweme.search.vision.settings.PhotoSearchHeaderLynxPreloadExperiment;
import com.ss.android.ugc.aweme.search.vision.settings.PhotoSearchVideoPlayControlSettings;
import com.ss.android.ugc.aweme.search.vision.util.Utils;
import com.ss.android.ugc.aweme.util.ColorUtil;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS1012S0100000_26;
import kotlin.jvm.internal.ALambdaS499S0200000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class PhotoSearchDialogV1Fragment extends PhotoBaseBottomSheetDialogFragment implements C06UG, DialogInterface.OnKeyListener, InterfaceC1199710hDS, InterfaceC1198860hC5 {
    public static final C1198820hC1 Companion = new Object() { // from class: X.0hC1
    };
    public Animation animation;
    public View appBar;
    public View backGroundView;
    public View bidBackBtn;
    public View bidBar;
    public CountDownTimer countDown;
    public Integer curDialogHeight;
    public ImageView filterCloseIcon;
    public ImageView filterImageIcon;
    public TextView filterTitleView;
    public View filterView;
    public FindSimilarSearchV1Fragment fragment;
    public boolean hadExpaned;
    public boolean hasAddStateCallback;
    public boolean hasShowSharePanel;
    public boolean isExpanded;
    public boolean isOriginVideoPlaying;
    public boolean isRenderComplete;
    public boolean needShowSharePanel;
    public PhotoEnterModel photoEnterModel;
    public PhotoSearchUIConfig photoSearchUIConfig;
    public C1199430hD0 sharePanelAnimHelper;
    public LinearLayout sharePanelContainer;
    public C1199590hDG sharePanelView;
    public View smallBar;
    public View smallBarLayoutContainer;
    public ValueAnimator valueAnimator;
    public final String TAG = "PhotoSearchDialogV1Fragment";
    public final Lazy photoSearchModel$delegate = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(PhotoSearchModelV1.class), new ALambdaS857S0100000_26(new ALambdaS857S0100000_26((Fragment) this, 1002), 1003), null);
    public final Lazy photoSearchParamModel$delegate = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(C1189180gwT.class), new ALambdaS857S0100000_26(new ALambdaS857S0100000_26((Fragment) this, 1004), 1005), null);
    public float filterTitleViewMarginLeft = DuxUnitExtensionKt.dp2px(30.0f);
    public final int bidBarInitialHeight = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public boolean isFirstResume = true;
    public boolean shouldShowBidWhenCollapsed = true;
    public final Lazy iECHostPlayerService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(866));
    public boolean isFirstPreloadLynxCard = true;
    public boolean isFirstPreloadHeaderLynxCard = true;
    public final C1199450hD2 resultFragmentLifeCycleObserver = new ByteXGenericLifecycleObserver() { // from class: X.0hD2
        @Override // androidx.lifecycle.LifecycleEventObserver
        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            if (event == Lifecycle.Event.ON_CREATE) {
                onCreate();
            }
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
        public final void onCreate() {
            this.a.onResultFragmentCreate();
        }
    };
    public boolean isDialogShow = true;
    public final Runnable dialogDelayShow = new Runnable() { // from class: X.0hDA
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() throws Resources.NotFoundException {
            this.a.showDialog();
        }
    };
    public float preOffset = -1.0f;
    public final int baseHeight = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 148, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));

    public static CountDownTimer android_os_CountDownTimer_fork_by_transmit_start(CountDownTimer countDownTimer) {
        if (countDownTimer != null) {
            CallbackContextCarrier.captureAndSet(countDownTimer);
        }
        return countDownTimer.start();
    }

    @Override // com.ss.android.ugc.aweme.search.vision.result.PhotoBaseBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/vision/result/v1/PhotoSearchDialogV1Fragment";
    }

    @Override // com.ss.android.ugc.aweme.search.vision.result.PhotoBaseBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "PhotoSearchDialogV1Fragment";
    }

    private final IECPlayerHostService getIECHostPlayerService() {
        return (IECPlayerHostService) this.iECHostPlayerService$delegate.getValue();
    }

    private final PhotoSearchModelV1 getPhotoSearchModel() {
        return (PhotoSearchModelV1) this.photoSearchModel$delegate.getValue();
    }

    private final C1189180gwT getPhotoSearchParamModel() {
        return (C1189180gwT) this.photoSearchParamModel$delegate.getValue();
    }

    private final String getSearchEntrance() {
        PhotoEnterModel photoEnterModel = getPhotoSearchParamModel().a;
        if (photoEnterModel != null) {
            return photoEnterModel.getSearchEntrance();
        }
        return null;
    }

    private final Window getWindow() {
        Dialog dialog = getDialog();
        if (dialog != null) {
            return dialog.getWindow();
        }
        return null;
    }

    private final void hideLiveFloat() {
        ILiveVideoFloatWindowService iLiveVideoFloatWindowService = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class);
        if (iLiveVideoFloatWindowService != null) {
            iLiveVideoFloatWindowService.stopShowFloat();
        }
    }

    private final void invokeDestoryListener() {
        Function1<? super String, Unit> function1 = C1179070ggA.LIZJ;
        if (function1 != null) {
            function1.invoke("topTabMall");
        }
    }

    private final boolean isBidNewStyle() {
        if (PhotoSearchHalfBidStyleAB.LIZ() && this.bidBar != null) {
            return true;
        }
        return false;
    }

    private final void startSharePanelCountDown() {
        CountDownTimer countDownTimer = new CountDownTimer() { // from class: com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchDialogV1Fragment.startSharePanelCountDown.1
            public AsyncContext _async_context;

            @Override // android.os.CountDownTimer
            public final void onTick(long j) {
            }

            @Override // android.os.CountDownTimer
            public final void onFinish() {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    PhotoSearchDialogV1Fragment photoSearchDialogV1Fragment = PhotoSearchDialogV1Fragment.this;
                    C1199430hD0 c1199430hD0 = photoSearchDialogV1Fragment.sharePanelAnimHelper;
                    if (c1199430hD0 != null) {
                        ALambdaS857S0100000_26 aLambdaS857S0100000_26 = new ALambdaS857S0100000_26(photoSearchDialogV1Fragment, 1006);
                        Animation animation = c1199430hD0.LIZJ;
                        if (animation != null) {
                            animation.setAnimationListener(new AnimationAnimationListenerC1199550hDC(aLambdaS857S0100000_26));
                        }
                        View view = c1199430hD0.LIZ;
                        if (view != null) {
                            view.startAnimation(c1199430hD0.LIZJ);
                        }
                    }
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            {
                super(5000L, 1000L);
            }
        };
        this.countDown = countDownTimer;
        android_os_CountDownTimer_fork_by_transmit_start(countDownTimer);
    }

    private final void addBehaviorStatesListener() {
        if (this.hasAddStateCallback) {
            return;
        }
        BottomSheetBehavior<View> behavior = getBehavior();
        if (behavior != null) {
            behavior.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0hCu
                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onStateChanged(View view, int i) throws Resources.NotFoundException {
                    Intrinsics.checkNotNullParameter(view, "view");
                    if (this.LIZ.getEnablePullUpExpand()) {
                        PhotoSearchDialogV1Fragment.setViewBackground$default(this.LIZ, i, false, 2, null);
                    }
                    if (i == 5) {
                        this.LIZ.updateDialogBackgroundColor(0);
                    }
                    this.LIZ.setLiveFloatState(i);
                    this.LIZ.setFragmentHeightByState(i);
                }

                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onSlide(View view, float f) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    if (this.LIZ.getEnablePullUpExpand()) {
                        this.LIZ.setFragmentHeight(-1);
                        this.LIZ.onDialogSlide(RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtLeast(f, 0.0f), 1.0f));
                        this.LIZ.uploadTitleStyle();
                        if (!this.LIZ.hadExpaned && !Float.isNaN(f)) {
                            if (f <= 0.2f) {
                                float f2 = 1.0f - (f / 0.2f);
                                C1199590hDG c1199590hDG = this.LIZ.sharePanelView;
                                if (c1199590hDG != null) {
                                    c1199590hDG.setAlpha(f2);
                                    return;
                                }
                                return;
                            }
                            LinearLayout linearLayout = this.LIZ.sharePanelContainer;
                            if (linearLayout == null) {
                                return;
                            }
                            linearLayout.setVisibility(8);
                        }
                    }
                }
            });
        }
        this.hasAddStateCallback = true;
    }

    @Override // com.ss.android.ugc.aweme.search.vision.result.PhotoBaseBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public void dismissAllowingStateLoss() {
        int iHashCode;
        invokeDestoryListener();
        EventBusWrapper.unregister(this);
        PhotoEnterModel photoEnterModel = this.photoEnterModel;
        if (photoEnterModel != null) {
            iHashCode = photoEnterModel.hashCode();
        } else {
            iHashCode = -1;
        }
        ECSearchPageActionEvent eCSearchPageActionEventLIZ = C1198830hC2.LIZ(iHashCode);
        if (eCSearchPageActionEventLIZ != null) {
            eCSearchPageActionEventLIZ.LJLJLJ();
        }
        super.dismissAllowingStateLoss();
    }

    @Override // com.ss.android.ugc.aweme.search.vision.result.PhotoBaseBottomSheetDialogFragment
    public void onOutSideClick() throws Resources.NotFoundException {
        int iHashCode;
        PhotoEnterModel photoEnterModel = this.photoEnterModel;
        if (photoEnterModel != null) {
            iHashCode = photoEnterModel.hashCode();
        } else {
            iHashCode = -1;
        }
        ECSearchPageActionEvent eCSearchPageActionEventLIZ = C1198830hC2.LIZ(iHashCode);
        if (eCSearchPageActionEventLIZ != null) {
            eCSearchPageActionEventLIZ.LJLJL();
        }
        exitAnimator(200L);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        int state;
        super.onPause();
        BottomSheetBehavior<View> behavior = getBehavior();
        if (behavior != null) {
            state = behavior.getState();
        } else {
            state = 4;
        }
        setLastBehaviorState(state);
    }

    @Override // com.ss.android.ugc.aweme.search.vision.result.PhotoBaseBottomSheetDialogFragment
    public void showNow() throws Resources.NotFoundException {
        if (!this.isDialogShow) {
            View view = getView();
            if (view != null) {
                TimonTransmit.android_view_View_removeCallbacks(view, this.dialogDelayShow);
            }
            showDialog();
        }
    }

    private final void showLiveFloat() {
        FrameLayout frameLayout;
        ILiveVideoFloatWindowService iLiveVideoFloatWindowService;
        View view = getView();
        View rootView = null;
        if (view != null) {
            rootView = view.getRootView();
        }
        if ((rootView instanceof FrameLayout) && (frameLayout = (FrameLayout) rootView) != null && (iLiveVideoFloatWindowService = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class)) != null) {
            iLiveVideoFloatWindowService.startShowFloat(this, frameLayout, new InnerContextEntity.InnerFloatExtra());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C1IUN.LIZJ.LLIIZ(null);
        ((ConcurrentHashMap) C1198370hBI.LIZ).clear();
        ((ConcurrentHashMap) C1198370hBI.LIZIZ).clear();
        ICommodityBusinessService.LIZ.getClass();
        ICommodityBusinessService iCommodityBusinessServiceLIZ = C877770YOu.LIZ();
        if (iCommodityBusinessServiceLIZ != null) {
            iCommodityBusinessServiceLIZ.LJJIFFI();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        C1199430hD0 c1199430hD0 = this.sharePanelAnimHelper;
        if (c1199430hD0 != null) {
            Animation animation = c1199430hD0.LIZIZ;
            if (animation != null) {
                animation.cancel();
            }
            Animation animation2 = c1199430hD0.LIZJ;
            if (animation2 != null) {
                animation2.cancel();
            }
            c1199430hD0.LIZ = null;
        }
        this.sharePanelAnimHelper = null;
        View view = getView();
        if (view != null) {
            TimonTransmit.android_view_View_removeCallbacks(view, this.dialogDelayShow);
        }
        ValueAnimator valueAnimator = this.valueAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        Animation animation3 = this.animation;
        if (animation3 != null) {
            animation3.cancel();
        }
        super.onDestroyView();
    }

    @Override // X.InterfaceC1198860hC5
    public void onRenderComplete() throws Resources.NotFoundException {
        if (PhotoSearchDelayShowExperiment.LIZIZ() == -1 && !this.isDialogShow) {
            View view = getView();
            if (view != null) {
                TimonTransmit.android_view_View_removeCallbacks(view, this.dialogDelayShow);
            }
            showDialog();
        }
        if (this.needShowSharePanel) {
            showSharePanelView();
        }
        this.isRenderComplete = true;
    }

    public final void showDialog() throws Resources.NotFoundException {
        View rootView;
        View view = getView();
        if (view != null && (rootView = view.getRootView()) != null) {
            rootView.setVisibility(0);
        }
        enterAnimator();
        BottomSheetBehavior<View> behavior = getBehavior();
        if (behavior != null) {
            behavior.setState(4);
        }
        this.isDialogShow = true;
        setOnOutSideClickListener();
    }

    private final void preloadLynxCard() {
        String searchEntrance;
        Context context;
        Context context2;
        HeaderLynxPreloadConfig headerLynxPreloadConfig = PhotoSearchHeaderLynxPreloadExperiment.LIZ;
        PhotoEnterModel photoEnterModel = this.photoEnterModel;
        if (photoEnterModel != null) {
            searchEntrance = photoEnterModel.getSearchEntrance();
        } else {
            searchEntrance = null;
        }
        if (PhotoSearchHeaderLynxPreloadExperiment.LIZ(searchEntrance) && (context2 = getContext()) != null) {
            ICommodityBusinessService.LIZ.getClass();
            ICommodityBusinessService iCommodityBusinessServiceLIZ = C877770YOu.LIZ();
            if (iCommodityBusinessServiceLIZ != null) {
                iCommodityBusinessServiceLIZ.LJJJJI(175, context2, this.isFirstPreloadHeaderLynxCard);
            }
            this.isFirstPreloadHeaderLynxCard = false;
        }
        if (C1197870hAU.LIZ() && (context = getContext()) != null) {
            ICommodityBusinessService.LIZ.getClass();
            ICommodityBusinessService iCommodityBusinessServiceLIZ2 = C877770YOu.LIZ();
            if (iCommodityBusinessServiceLIZ2 != null) {
                iCommodityBusinessServiceLIZ2.LJJJJI(Utils.LIZLLL(this.photoEnterModel), context, this.isFirstPreloadLynxCard);
            }
            this.isFirstPreloadLynxCard = false;
        }
    }

    public final void onResultFragmentCreate() {
        FindSimilarSearchResultV1Fragment findSimilarSearchResultV1FragmentUV;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.TAG);
        sb.append(": onResultFragmentCreate Start");
        C1184050goC.LIZIZ(StringBuilderCache.release(sb));
        FindSimilarSearchV1Fragment findSimilarSearchV1Fragment = this.fragment;
        if (findSimilarSearchV1Fragment == null || (findSimilarSearchResultV1FragmentUV = findSimilarSearchV1Fragment.uV()) == null || !findSimilarSearchResultV1FragmentUV.isAdded()) {
            return;
        }
        C1196920h8x c1196920h8xLIZ = C1188180gur.LIZ(findSimilarSearchResultV1FragmentUV);
        c1196920h8xLIZ.b = new ALambdaS910S0100000_26(this, 610);
        c1196920h8xLIZ.a = new ALambdaS1012S0100000_26(this, 14);
        c1196920h8xLIZ.c = new Function5<View, View, View, View, View, Unit>() { // from class: com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchDialogV1Fragment$onResultFragmentCreate$1$3
            {
                super(5);
            }

            @Override // kotlin.jvm.functions.Function5
            public /* bridge */ /* synthetic */ Unit invoke(View view, View view2, View view3, View view4, View view5) {
                this.this$0.onBidBarCreate(view, view2, view3, view4, view5);
                return Unit.INSTANCE;
            }
        };
        c1196920h8xLIZ.d = new ALambdaS910S0100000_26(this, 611);
        c1196920h8xLIZ.e = new ALambdaS857S0100000_26(this, 1001);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.TAG);
        sb2.append(": onResultFragmentCreate UI");
        C1184050goC.LIZIZ(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(this.TAG);
        sb3.append(": onResultFragmentCreate End");
        C1184050goC.LIZIZ(StringBuilderCache.release(sb3));
    }

    @Override // com.ss.android.ugc.aweme.search.vision.result.PhotoBaseBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        FrameLayout frameLayout;
        super.onStart();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.TAG);
        sb.append(": onStart Start");
        C1184050goC.LIZIZ(StringBuilderCache.release(sb));
        addBehaviorStatesListener();
        View view = getView();
        View rootView = null;
        if (view != null) {
            rootView = view.getRootView();
        }
        if ((rootView instanceof FrameLayout) && (frameLayout = (FrameLayout) rootView) != null) {
            C2396611Il6.LIZ.onStart(this, frameLayout);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.TAG);
        sb2.append(": onStart End");
        C1184050goC.LIZIZ(StringBuilderCache.release(sb2));
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        Dialog dialog;
        Window window;
        FrameLayout frameLayout;
        super.onStop();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.TAG);
        sb.append(": onStop Start");
        C1184050goC.LIZIZ(StringBuilderCache.release(sb));
        View view = getView();
        View rootView = null;
        if (view != null) {
            rootView = view.getRootView();
        }
        if ((rootView instanceof FrameLayout) && (frameLayout = (FrameLayout) rootView) != null) {
            C2396611Il6.LIZ.onStop(this, frameLayout);
        }
        if (Build.VERSION.SDK_INT >= 28 && (dialog = getDialog()) != null && (window = dialog.getWindow()) != null) {
            window.setWindowAnimations(-1);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.TAG);
        sb2.append(": onStop End");
        C1184050goC.LIZIZ(StringBuilderCache.release(sb2));
    }

    public final void uploadTitleStyle() {
        PhotoEnterModel photoEnterModel;
        View view;
        PhotoSearchModelV1 photoSearchModel = getPhotoSearchModel();
        if (photoSearchModel != null) {
            photoEnterModel = photoSearchModel.e;
        } else {
            photoEnterModel = null;
        }
        if (Utils.LJIIJJI(photoEnterModel) && getEnablePullUpExpand() && (view = this.filterView) != null) {
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
            float statusBarHeight = iArr[1] - StatusBarUtil.getStatusBarHeight();
            if (0.0f <= statusBarHeight && statusBarHeight <= this.baseHeight) {
                float f = statusBarHeight / this.baseHeight;
                ImageView imageView = this.filterCloseIcon;
                if (imageView != null) {
                    imageView.setAlpha(1 - f);
                }
                TextView textView = this.filterTitleView;
                if (textView != null) {
                    textView.setTranslationX((-this.filterTitleViewMarginLeft) * f);
                }
            }
        }
    }

    private final void enterAnimator() throws Resources.NotFoundException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.TAG);
        sb.append(": enterAnimator Start");
        C1184050goC.LIZIZ(StringBuilderCache.release(sb));
        if (getActivity() != null) {
            FragmentActivity activity = getActivity();
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            if (activity != null && activity.getResources() != null) {
                View view = getView();
                if (view != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tad);
                }
                Animation animationLoadAnimation = AnimationUtils.loadAnimation(getActivity(), R.anim.__res_0x7f0103b5);
                this.animation = animationLoadAnimation;
                if (animationLoadAnimation != null) {
                    animationLoadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: X.0hDB
                        @Override // android.view.animation.Animation.AnimationListener
                        public final void onAnimationRepeat(Animation animation) {
                        }

                        @Override // android.view.animation.Animation.AnimationListener
                        public final void onAnimationStart(Animation animation) {
                        }

                        @Override // android.view.animation.Animation.AnimationListener
                        public final void onAnimationEnd(Animation animation) {
                            this.a.showSharePanelView();
                        }
                    });
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.startAnimation(this.animation);
                }
                bgAnimator(0.0f, 1.0f, 200L);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.TAG);
                sb2.append(": enterAnimator End");
                C1184050goC.LIZIZ(StringBuilderCache.release(sb2));
                return;
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(this.TAG);
        sb3.append(": enterAnimator Error");
        C1184050goC.LIZIZ(StringBuilderCache.release(sb3));
    }

    @Override // com.ss.android.ugc.aweme.search.vision.result.PhotoBaseBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onResume() {
        int state;
        FrameLayout frameLayout;
        IECPlayerHostService iECHostPlayerService;
        boolean zIsPlaying;
        super.onResume();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.TAG);
        sb.append(": onResume Start");
        C1184050goC.LIZIZ(StringBuilderCache.release(sb));
        if (PhotoSearchVideoPlayControlSettings.LIZ()) {
            if (this.isFirstResume) {
                IECPlayerHostService iECHostPlayerService2 = getIECHostPlayerService();
                if (iECHostPlayerService2 != null) {
                    zIsPlaying = iECHostPlayerService2.isPlaying();
                } else {
                    zIsPlaying = false;
                }
                this.isOriginVideoPlaying = zIsPlaying;
                this.isFirstResume = false;
            }
            if (this.isExpanded && (iECHostPlayerService = getIECHostPlayerService()) != null) {
                iECHostPlayerService.pauseVideoPlaying(getView());
            }
        }
        View view = getView();
        View rootView = null;
        if (view != null) {
            rootView = view.getRootView();
        }
        if ((rootView instanceof FrameLayout) && (frameLayout = (FrameLayout) rootView) != null) {
            C2396611Il6.LIZ.onResume(this, frameLayout);
        }
        if (this.isDialogShow) {
            BottomSheetBehavior<View> behavior = getBehavior();
            if (behavior != null) {
                state = behavior.getState();
            } else {
                state = 4;
            }
            setViewBackground(state, true);
        } else {
            BottomSheetBehavior<View> behavior2 = getBehavior();
            if (behavior2 != null) {
                behavior2.setState(5);
            }
        }
        Function1<? super String, Unit> function1 = C1179070ggA.LIZ;
        if (function1 != null) {
            function1.invoke("topTabMall");
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.TAG);
        sb2.append(": onResume End");
        C1184050goC.LIZIZ(StringBuilderCache.release(sb2));
    }

    public final void showSharePanelView() {
        PhotoEnterModel photoEnterModel;
        PhotoEnterModel photoEnterModel2;
        String shotFilePath;
        Context context;
        ViewGroup.LayoutParams layoutParams;
        CoordinatorLayout.LayoutParams layoutParams2;
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        LinearLayout linearLayout;
        PhotoSearchModelV1 photoSearchModel = getPhotoSearchModel();
        int top = 0;
        if (photoSearchModel != null && (photoEnterModel = photoSearchModel.e) != null && photoEnterModel.getShowScreenShotPanel() && !this.hasShowSharePanel && (photoEnterModel2 = this.photoEnterModel) != null && (shotFilePath = photoEnterModel2.getShotFilePath()) != null && StringExtKt.isNotNullOrEmpty(shotFilePath) && (context = getContext()) != null) {
            this.hasShowSharePanel = true;
            this.sharePanelView = new C1199590hDG(context);
            this.sharePanelContainer = new LinearLayout(context);
            this.sharePanelAnimHelper = new C1199430hD0(context, this.sharePanelView);
            C1199590hDG c1199590hDG = this.sharePanelView;
            if (c1199590hDG != null && (linearLayout = this.sharePanelContainer) != null) {
                LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
                layoutParams3.gravity = 3;
                layoutParams3.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                layoutParams3.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 18, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                linearLayout.addView(c1199590hDG, 0, layoutParams3);
            }
            CoordinatorLayout coordinator = getCoordinator();
            if (coordinator != null) {
                coordinator.addView(this.sharePanelContainer);
            }
            LinearLayout linearLayout2 = this.sharePanelContainer;
            PhotoEnterModel photoEnterModel3 = null;
            if (linearLayout2 != null) {
                layoutParams = linearLayout2.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
                layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams;
            } else {
                layoutParams2 = null;
            }
            PhotoSearchSharePanelBehavior photoSearchSharePanelBehavior = new PhotoSearchSharePanelBehavior(context, this.sharePanelContainer);
            if (layoutParams2 != null) {
                layoutParams2.setBehavior(photoSearchSharePanelBehavior);
                View view2 = getView();
                if (view2 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.ehu);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                }
                if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof FrameLayout) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    top = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getTop();
                }
                ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = top - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, BalanceExecutionNormalLow.ID, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                LinearLayout linearLayout3 = this.sharePanelContainer;
                if (linearLayout3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout3, layoutParams2);
                }
            }
            C1199590hDG c1199590hDG2 = this.sharePanelView;
            if (c1199590hDG2 != null) {
                PhotoSearchModelV1 photoSearchModel2 = getPhotoSearchModel();
                if (photoSearchModel2 != null) {
                    photoEnterModel3 = photoSearchModel2.e;
                }
                c1199590hDG2.LIZ(photoEnterModel3, this);
            }
            startSharePanelCountDown();
            C1199430hD0 c1199430hD0 = this.sharePanelAnimHelper;
            if (c1199430hD0 != null && (view = c1199430hD0.LIZ) != null) {
                view.startAnimation(c1199430hD0.LIZIZ);
            }
        }
    }

    @Override // X.C06UG
    public void back(boolean z) {
        exitAnimator(200L);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        initDialog(dialogOnCreateDialog);
        return dialogOnCreateDialog;
    }

    public final void onSmallBarCreate(View view) {
        ArrayList<String> arrayList = PhotoSearchSortV2770AB.LIZ;
        if (PhotoSearchSortV2770AB.LIZ(getSearchEntrance(), true)) {
            this.smallBar = view;
        }
    }

    private final void initDialog(Dialog dialog) {
        Window window;
        ArrayList<String> arrayList = PhotoSearchSortV2770AB.LIZ;
        if (!PhotoSearchSortV2770AB.LIZ(getSearchEntrance(), true) || (window = dialog.getWindow()) == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
        window.setStatusBarColor(0);
    }

    public void onComplete(ECSearchCommodityResponse eCSearchCommodityResponse) throws Resources.NotFoundException {
        if (!this.isDialogShow) {
            View view = getView();
            if (view != null) {
                TimonTransmit.android_view_View_removeCallbacks(view, this.dialogDelayShow);
            }
            showDialog();
        }
    }

    @Subscribe
    public final void onEcMallBackViewEvent(ECMallBackViewClickEvent eCMallBackViewClickEvent) {
        Intrinsics.checkNotNullParameter(eCMallBackViewClickEvent, "eCMallBackViewClickEvent");
        try {
            dismissAllowingStateLoss();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.res.v1.pho5", "oecmalbacve", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void setLiveFloatState(int i) throws Resources.NotFoundException {
        if (i != 3) {
            if (i != 4) {
                if (i == 5) {
                    hideLiveFloat();
                    exitAnimator(50L);
                    return;
                }
                return;
            }
            hideLiveFloat();
            return;
        }
        showLiveFloat();
    }

    private final void setAppBarBg(boolean z) {
        if (z) {
            View view = this.appBar;
            if (view != null) {
                view.setBackground(null);
            }
            View view2 = this.smallBarLayoutContainer;
            if (view2 != null) {
                view2.setBackground(null);
                return;
            }
            return;
        }
        View view3 = this.appBar;
        if (view3 != null) {
            view3.setBackgroundResource(R.drawable.__res_0x7f081a48);
        }
        View view4 = this.smallBarLayoutContainer;
        if (view4 == null) {
            return;
        }
        view4.setBackgroundResource(R.drawable.__res_0x7f081a48);
    }

    private final void setStatusTextDark(boolean z) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2;
        Window window2;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView3;
        Window window3 = getWindow();
        if (window3 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window3)) != null) {
            int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
            if (z) {
                if ((iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility & 8192) != 8192 && (window2 = getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2)) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView3, iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility ^ 8192);
                    return;
                }
                return;
            }
            if ((iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility & 8192) != 8192 || (window = getWindow()) == null || (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2, iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility & (-8193));
        }
    }

    public final void setFragmentHeight(int i) {
        ViewGroup.LayoutParams layoutParams;
        if (this.fragment == null) {
            return;
        }
        Integer num = this.curDialogHeight;
        if (num != null && num.intValue() == i) {
            return;
        }
        this.curDialogHeight = Integer.valueOf(i);
        FindSimilarSearchV1Fragment findSimilarSearchV1Fragment = this.fragment;
        if (findSimilarSearchV1Fragment != null) {
            View view = findSimilarSearchV1Fragment.getView();
            if (view != null && (layoutParams = view.getLayoutParams()) != null) {
                layoutParams.height = i;
            }
            View view2 = findSimilarSearchV1Fragment.getView();
            if (view2 != null) {
                view2.requestLayout();
            }
        }
    }

    public final void updateDialogBackgroundColor(int i) {
        View rootView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        try {
            View view = getView();
            if (view != null && (rootView = view.getRootView()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, android.R.id.content)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(i);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.res.v1.pho5", "udibacol", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    private final void setBidBarLayout(float f) {
        int screenWidth;
        View view;
        View view2 = getView();
        if (view2 != null) {
            screenWidth = view2.getWidth();
        } else {
            screenWidth = ScreenUtils.getScreenWidth(getContext());
        }
        View view3 = this.bidBar;
        if (view3 != null) {
            ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = (int) (screenWidth - (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * f));
            }
            ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.height = (int) (this.bidBarInitialHeight + (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * f));
            }
        }
        View view4 = this.bidBar;
        if (view4 != null) {
            view4.requestLayout();
        }
        if (!this.shouldShowBidWhenCollapsed && (view = this.bidBar) != null) {
            view.setAlpha(f);
        }
        View view5 = this.bidBackBtn;
        if (view5 != null) {
            view5.setAlpha(f);
        }
    }

    private final void updateBackground(int i) {
        ArrayList<String> arrayList = PhotoSearchSortV2770AB.LIZ;
        if (PhotoSearchSortV2770AB.LIZ(getSearchEntrance(), true) && isBidNewStyle()) {
            return;
        }
        if (i == 3) {
            if (getEnablePullUpExpand()) {
                View view = getView();
                if (view != null) {
                    view.setBackgroundColor(-1);
                }
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    StatusBarUtil.setStatusBarColor(activity, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.white));
                    return;
                }
                return;
            }
            return;
        }
        View view2 = getView();
        if (view2 != null) {
            view2.setBackgroundResource(R.drawable.__res_0x7f085682);
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 == null) {
            return;
        }
        StatusBarUtil.setStatusBarColor(activity2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity2, R.color.transparent));
    }

    private final void updateDialogBackgroundImage(float f) {
        PhotoSearchUIConfig photoSearchUIConfig;
        String bgColor;
        C1189180gwT photoSearchParamModel = getPhotoSearchParamModel();
        if (photoSearchParamModel != null && (photoSearchUIConfig = photoSearchParamModel.b) != null && (bgColor = photoSearchUIConfig.getBgColor()) != null && bgColor.length() == 0) {
            return;
        }
        try {
            View view = this.backGroundView;
            if (view != null) {
                view.setAlpha((float) Math.sqrt(f));
            }
            if (f >= 1.0f) {
                setAppBarBg(false);
            } else {
                setAppBarBg(true);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.res.v1.pho5", "udibaim", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) throws JSONException {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.TAG);
        sb.append(": onDismiss Start");
        C1184050goC.LIZIZ(StringBuilderCache.release(sb));
        FragmentActivity activity = getActivity();
        if (activity != null) {
            StatusBarUtil.setStatusBarColor(activity, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.transparent));
        }
        PhotoEnterModel photoEnterModel = this.photoEnterModel;
        if (photoEnterModel != null && photoEnterModel.getNeedSendCloseMessage()) {
            ISearchMallService iSearchMallServiceLIZIZ = SearchMallServiceImpl.LIZIZ();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("search_scene", "7ppage_photo_search");
            iSearchMallServiceLIZIZ.LIZ("search_seven_page_close", jSONObject);
        }
        EventBusWrapper.unregister(this);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.TAG);
        sb2.append(": onDismiss End");
        C1184050goC.LIZIZ(StringBuilderCache.release(sb2));
    }

    public final void setFragmentHeightByState(int i) {
        IECPlayerHostService iECHostPlayerService;
        if (i != 3) {
            if (i == 4) {
                if (isBidNewStyle()) {
                    setFragmentHeight(getDialogHeight() + this.bidBarInitialHeight);
                } else {
                    setFragmentHeight(getDialogHeight());
                }
                if (PhotoSearchVideoPlayControlSettings.LIZ()) {
                    this.isExpanded = false;
                    if (this.isOriginVideoPlaying) {
                        IECPlayerHostService iECHostPlayerService2 = getIECHostPlayerService();
                        if (iECHostPlayerService2 != null) {
                            iECHostPlayerService2.recoverVideo();
                        }
                        IECPlayerHostService iECHostPlayerService3 = getIECHostPlayerService();
                        if (iECHostPlayerService3 != null) {
                            iECHostPlayerService3.recoverAudio();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        setFragmentHeight(-1);
        this.hadExpaned = true;
        if (!PhotoSearchVideoPlayControlSettings.LIZ()) {
            return;
        }
        this.isExpanded = true;
        if (!this.isOriginVideoPlaying || (iECHostPlayerService = getIECHostPlayerService()) == null) {
            return;
        }
        iECHostPlayerService.pauseVideoPlaying(getView());
    }

    private final void exitAnimator(long j) throws Resources.NotFoundException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.TAG);
        sb.append(": exitAnimator Start");
        C1184050goC.LIZIZ(StringBuilderCache.release(sb));
        if (getActivity() != null) {
            FragmentActivity activity = getActivity();
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            if (activity != null && activity.getResources() != null) {
                View view = getView();
                if (view != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tad);
                }
                if (isBidNewStyle()) {
                    updateDialogBackgroundImage(0.0f);
                }
                Animation animationLoadAnimation = AnimationUtils.loadAnimation(getActivity(), R.anim.__res_0x7f0103b6);
                this.animation = animationLoadAnimation;
                if (animationLoadAnimation != null) {
                    animationLoadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: X.0hD7
                        @Override // android.view.animation.Animation.AnimationListener
                        public final void onAnimationRepeat(Animation animation) {
                        }

                        @Override // android.view.animation.Animation.AnimationListener
                        public final void onAnimationStart(Animation animation) {
                        }

                        @Override // android.view.animation.Animation.AnimationListener
                        public final void onAnimationEnd(Animation animation) {
                            this.a.dismissAllowingStateLoss();
                        }
                    });
                }
                Animation animation = this.animation;
                if (animation != null) {
                    animation.setDuration(j);
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.startAnimation(this.animation);
                }
                bgAnimator(1.0f, 0.0f, j);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.TAG);
                sb2.append(": exitAnimator End");
                C1184050goC.LIZIZ(StringBuilderCache.release(sb2));
                return;
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(this.TAG);
        sb3.append(": exitAnimator Error");
        C1184050goC.LIZIZ(StringBuilderCache.release(sb3));
    }

    public final void onDialogSlide(float f) {
        boolean z;
        boolean z2;
        PhotoEnterModel photoEnterModel;
        TextView textView;
        ImageView imageView;
        PhotoSearchUIConfig photoSearchUIConfig;
        String bgColor;
        BottomSheetBehavior<View> behavior;
        ArrayList<String> arrayList = PhotoSearchSortV2770AB.LIZ;
        if (!PhotoSearchSortV2770AB.LIZ(getSearchEntrance(), true)) {
            return;
        }
        float f2 = this.preOffset;
        if (f2 == 1.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z && f2 == f && (behavior = getBehavior()) != null && behavior.getState() == 3) {
            if (isBidNewStyle()) {
                updateDialogBackgroundImage(1.0f);
                return;
            } else {
                updateDialogBackgroundColor(-1);
                return;
            }
        }
        this.preOffset = f;
        int colorWithAlpha = ColorUtil.getColorWithAlpha(f, -1);
        if (f > 0.5f) {
            z2 = true;
        } else {
            z2 = false;
        }
        C1189180gwT photoSearchParamModel = getPhotoSearchParamModel();
        if (photoSearchParamModel != null && (photoSearchUIConfig = photoSearchParamModel.b) != null && (bgColor = photoSearchUIConfig.getBgColor()) != null && bgColor.length() > 0) {
            try {
                colorWithAlpha = ColorUtils.setAlphaComponent(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(bgColor), (int) ((1 - f) * Color.alpha(r2)));
                z2 = true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.res.v1.pho5", "odisl", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        updateDialogBackgroundColor(colorWithAlpha);
        PhotoSearchModelV1 photoSearchModel = getPhotoSearchModel();
        PhotoEnterModel photoEnterModel2 = null;
        if (photoSearchModel != null) {
            photoEnterModel = photoSearchModel.e;
        } else {
            photoEnterModel = null;
        }
        if (!Utils.LJIIJJI(photoEnterModel) && (imageView = this.filterCloseIcon) != null) {
            imageView.setAlpha(f);
        }
        if (isBidNewStyle()) {
            setBidBarLayout(f);
            updateDialogBackgroundImage(f);
        } else {
            PhotoSearchModelV1 photoSearchModel2 = getPhotoSearchModel();
            if (photoSearchModel2 != null) {
                photoEnterModel2 = photoSearchModel2.e;
            }
            if (!Utils.LJIIJJI(photoEnterModel2) && (textView = this.filterTitleView) != null) {
                textView.setTranslationX((-this.filterTitleViewMarginLeft) * (1 - f));
            }
            setStatusTextDark(z2);
        }
        View view = this.smallBar;
        if (view != null) {
            view.setAlpha(1 - f);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.vision.result.PhotoBaseBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String searchEntrance;
        int iHashCode;
        boolean enablePullUpExpand;
        String enterFrom;
        String enterFromSecond;
        String extraTrackParams;
        super.onCreate(bundle);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.TAG);
        sb.append(": onCreate Start");
        C1184050goC.LIZIZ(StringBuilderCache.release(sb));
        Object obj = requireArguments().get("param");
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel");
        this.photoEnterModel = (PhotoEnterModel) obj;
        getPhotoSearchModel().rl1(this.photoEnterModel);
        Object obj2 = requireArguments().get("style_config");
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.vision.model.data.PhotoSearchUIConfig");
        this.photoSearchUIConfig = (PhotoSearchUIConfig) obj2;
        getPhotoSearchParamModel().a = this.photoEnterModel;
        getPhotoSearchParamModel().b = this.photoSearchUIConfig;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            ISearchBusinessService.LIZ.getClass();
            ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
            if (iSearchBusinessServiceLIZIZ != null) {
                PhotoEnterModel photoEnterModel = this.photoEnterModel;
                if (photoEnterModel != null) {
                    enterFrom = photoEnterModel.getEnterFrom();
                } else {
                    enterFrom = null;
                }
                PhotoEnterModel photoEnterModel2 = this.photoEnterModel;
                if (photoEnterModel2 != null) {
                    enterFromSecond = photoEnterModel2.getEnterFromSecond();
                } else {
                    enterFromSecond = null;
                }
                PhotoEnterModel photoEnterModel3 = this.photoEnterModel;
                if (photoEnterModel3 != null) {
                    extraTrackParams = photoEnterModel3.getExtraTrackParams();
                } else {
                    extraTrackParams = null;
                }
                iSearchBusinessServiceLIZIZ.LJJIIJZLJL(activity, new SearchEnterParam(null, enterFrom, "", enterFromSecond, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, false, false, null, false, false, false, null, null, null, null, 0L, 0L, null, null, null, "", null, 1, "general", null, -1, null, null, null, null, null, null, null, null, null, -1, -1, -1, false, new ChannelLogData(null, null, null), false, null, -1, false, null, null, null, extraTrackParams, "", "", null, null, null, null, null, "", null, 0, "", "", null, null, null, null, null, null, null, null, null, null, null, null, 1, 0.7f, 0, 0, 0, null, null, true, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, 0, true, false, null, null, null, null, null, null, null, null, null, 0L, 0L, null, null, 0, null, null, null, null, null, null, false, false, null, null, null, null, null, null));
            }
            C888640Ymp.LIZ(activity).c = "";
        }
        PhotoEnterModel photoEnterModel4 = this.photoEnterModel;
        if (photoEnterModel4 != null) {
            searchEntrance = photoEnterModel4.getSearchEntrance();
        } else {
            searchEntrance = null;
        }
        C1198640hBj.LIZ = searchEntrance;
        PhotoEnterModel photoEnterModel5 = this.photoEnterModel;
        if (photoEnterModel5 != null) {
            iHashCode = photoEnterModel5.hashCode();
        } else {
            iHashCode = -1;
        }
        C1198830hC2.LIZIZ(iHashCode);
        Utils.LJIJI(getPhotoSearchParamModel());
        PhotoSearchUIConfig photoSearchUIConfig = this.photoSearchUIConfig;
        if (photoSearchUIConfig != null) {
            setFloatScreen(photoSearchUIConfig.getFloatScreen());
        }
        setEnablePullDownClose(false);
        PhotoSearchUIConfig photoSearchUIConfig2 = this.photoSearchUIConfig;
        if (photoSearchUIConfig2 != null) {
            enablePullUpExpand = photoSearchUIConfig2.getEnablePullUpExpand();
        } else {
            enablePullUpExpand = true;
        }
        setEnablePullUpExpand(enablePullUpExpand);
        C1IUN.LIZJ.LLIIZ(new WeakReference<>(requireActivity()));
        C2396611Il6.LIZ.onCreate(this);
        preloadLynxCard();
        EventBusWrapper.register(this);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.TAG);
        sb2.append(": onCreate End");
        C1184050goC.LIZIZ(StringBuilderCache.release(sb2));
    }

    @Override // com.ss.android.ugc.aweme.search.vision.result.PhotoBaseBottomSheetDialogFragment
    public QUIModule createRootModule(LayoutInflater inflater, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d27c4, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new ECPhotoSearchDialogModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    private final void setViewBackground(int i, boolean z) {
        PhotoSearchUIConfig photoSearchUIConfig;
        View rootView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        PhotoSearchUIConfig photoSearchUIConfig2;
        PhotoSearchUIConfig photoSearchUIConfig3;
        ArrayList<String> arrayList = PhotoSearchSortV2770AB.LIZ;
        String bgColor = null;
        if (PhotoSearchSortV2770AB.LIZ(getSearchEntrance(), true)) {
            C1189180gwT photoSearchParamModel = getPhotoSearchParamModel();
            if (photoSearchParamModel != null && (photoSearchUIConfig3 = photoSearchParamModel.b) != null && photoSearchUIConfig3.getBgColor() != null) {
                try {
                    updateBackground(i);
                    if (i == 3) {
                        if (isBidNewStyle()) {
                            updateDialogBackgroundImage(1.0f);
                            return;
                        } else {
                            if (getEnablePullUpExpand()) {
                                updateDialogBackgroundColor(-1);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.res.v1.pho5", "sevba", "java/lang/Exception", ProfileManager.VERSION);
                    return;
                }
            }
            return;
        }
        PhotoSearchUIConfig photoSearchUIConfig4 = this.photoSearchUIConfig;
        if (photoSearchUIConfig4 != null && !photoSearchUIConfig4.getNoCropImage()) {
            View view = getView();
            if (view != null) {
                view.setBackgroundColor(0);
            }
            C1189180gwT photoSearchParamModel2 = getPhotoSearchParamModel();
            if (photoSearchParamModel2 != null && (photoSearchUIConfig = photoSearchParamModel2.b) != null && photoSearchUIConfig.getBgColor() != null) {
                try {
                    View view2 = getView();
                    if (view2 != null && (rootView = view2.getRootView()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, android.R.id.content)) != null) {
                        C1189180gwT photoSearchParamModel3 = getPhotoSearchParamModel();
                        if (photoSearchParamModel3 != null && (photoSearchUIConfig2 = photoSearchParamModel3.b) != null) {
                            bgColor = photoSearchUIConfig2.getBgColor();
                        }
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(bgColor));
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.vis.res.v1.pho5", "sevba", "java/lang/Exception", ProfileManager.VERSION);
                    return;
                }
            }
            return;
        }
        updateBackground(i);
    }

    @Override // com.ss.android.ugc.aweme.search.vision.result.PhotoBaseBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        boolean z;
        boolean z2;
        ViewGroup viewGroup;
        FindSimilarSearchV1Fragment findSimilarSearchV1Fragment;
        FindSimilarSearchResultV1Fragment findSimilarSearchResultV1FragmentUV;
        Lifecycle lifecycle;
        String enterFrom;
        String enterFromSecond;
        String extraTrackParams;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.TAG);
        sb.append(": onViewCreated Start");
        C1184050goC.LIZIZ(StringBuilderCache.release(sb));
        Object obj = requireArguments().get("param");
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel");
        this.photoEnterModel = (PhotoEnterModel) obj;
        getPhotoSearchModel().rl1(this.photoEnterModel);
        Object obj2 = requireArguments().get("style_config");
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.vision.model.data.PhotoSearchUIConfig");
        this.photoSearchUIConfig = (PhotoSearchUIConfig) obj2;
        getPhotoSearchParamModel().a = this.photoEnterModel;
        getPhotoSearchParamModel().b = this.photoSearchUIConfig;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            ISearchBusinessService.LIZ.getClass();
            ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
            if (iSearchBusinessServiceLIZIZ != null) {
                PhotoEnterModel photoEnterModel = this.photoEnterModel;
                if (photoEnterModel != null) {
                    enterFrom = photoEnterModel.getEnterFrom();
                } else {
                    enterFrom = null;
                }
                PhotoEnterModel photoEnterModel2 = this.photoEnterModel;
                if (photoEnterModel2 != null) {
                    enterFromSecond = photoEnterModel2.getEnterFromSecond();
                } else {
                    enterFromSecond = null;
                }
                PhotoEnterModel photoEnterModel3 = this.photoEnterModel;
                if (photoEnterModel3 != null) {
                    extraTrackParams = photoEnterModel3.getExtraTrackParams();
                } else {
                    extraTrackParams = null;
                }
                iSearchBusinessServiceLIZIZ.LJJIIJZLJL(activity, new SearchEnterParam(null, enterFrom, "", enterFromSecond, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, false, false, null, false, false, false, null, null, null, null, 0L, 0L, null, null, null, "", null, 1, "general", null, -1, null, null, null, null, null, null, null, null, null, -1, -1, -1, false, new ChannelLogData(null, null, null), false, null, -1, false, null, null, null, extraTrackParams, "", "", null, null, null, null, null, "", null, 0, "", "", null, null, null, null, null, null, null, null, null, null, null, null, 1, 0.7f, 0, 0, 0, null, null, true, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, 0, true, false, null, null, null, null, null, null, null, null, null, 0L, 0L, null, null, 0, null, null, null, null, null, null, false, false, null, null, null, null, null, null));
            }
            C888640Ymp.LIZ(activity).c = "";
        }
        PhotoSearchUIConfig photoSearchUIConfig = this.photoSearchUIConfig;
        if (photoSearchUIConfig != null && photoSearchUIConfig.getEnablePullDownClose()) {
            z = true;
        } else {
            z = false;
        }
        setEnablePullDownClose(z);
        PhotoSearchUIConfig photoSearchUIConfig2 = this.photoSearchUIConfig;
        if (photoSearchUIConfig2 != null && photoSearchUIConfig2.getEnableSkipCollapsed()) {
            z2 = true;
        } else {
            z2 = false;
        }
        setEnableCollapseState(z2);
        View rootView = view.getRootView();
        if (rootView instanceof ViewGroup) {
            viewGroup = (ViewGroup) rootView;
        } else {
            viewGroup = null;
        }
        View view2 = new View(getContext());
        this.backGroundView = view2;
        view2.setBackgroundResource(R.drawable.__res_0x7f081a48);
        View view3 = this.backGroundView;
        if (view3 != null) {
            view3.setAlpha(0.0f);
        }
        if (viewGroup != null) {
            viewGroup.addView(this.backGroundView, 0, new ViewGroup.LayoutParams(-1, -1));
        }
        PhotoSearchConstraintLayout photoSearchConstraintLayout = (PhotoSearchConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tad);
        if (photoSearchConstraintLayout != null) {
            photoSearchConstraintLayout.setEnableRoundHeader(true ^ getEnablePullUpExpand());
            photoSearchConstraintLayout.setPhotoEnterModel(this.photoEnterModel);
        }
        try {
            PhotoEnterModel photoEnterModel4 = this.photoEnterModel;
            if (photoEnterModel4 != null) {
                Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag("FindSimilarSearchV1Fragment");
                if (fragmentFindFragmentByTag instanceof FindSimilarSearchV1Fragment) {
                    findSimilarSearchV1Fragment = (FindSimilarSearchV1Fragment) fragmentFindFragmentByTag;
                } else {
                    findSimilarSearchV1Fragment = null;
                }
                this.fragment = findSimilarSearchV1Fragment;
                if (findSimilarSearchV1Fragment == null) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putSerializable("photo_search_param", photoEnterModel4);
                    FindSimilarSearchV1Fragment findSimilarSearchV1Fragment2 = new FindSimilarSearchV1Fragment();
                    findSimilarSearchV1Fragment2.setArguments(bundle2);
                    this.fragment = findSimilarSearchV1Fragment2;
                }
                FindSimilarSearchV1Fragment findSimilarSearchV1Fragment3 = this.fragment;
                if (findSimilarSearchV1Fragment3 != null) {
                    findSimilarSearchV1Fragment3.g = this;
                    findSimilarSearchV1Fragment3.j = this;
                }
                FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
                FindSimilarSearchV1Fragment findSimilarSearchV1Fragment4 = this.fragment;
                Intrinsics.checkNotNull(findSimilarSearchV1Fragment4);
                fragmentTransactionBeginTransaction.replace(R.id.taf, findSimilarSearchV1Fragment4, "FindSimilarSearchV1Fragment");
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                FindSimilarSearchV1Fragment findSimilarSearchV1Fragment5 = this.fragment;
                if (findSimilarSearchV1Fragment5 != null && (findSimilarSearchResultV1FragmentUV = findSimilarSearchV1Fragment5.uV()) != null && (lifecycle = findSimilarSearchResultV1FragmentUV.getLifecycle()) != null) {
                    lifecycle.addObserver(this.resultFragmentLifeCycleObserver);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.res.v1.pho5", "ovcr", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.TAG);
            sb2.append(": onViewCreated");
            C1184050goC.LIZ(StringBuilderCache.release(sb2), e);
        }
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnKeyListener(this);
        }
        Lazy lazy = PhotoSearchDelayShowExperiment.LIZ;
        if (PhotoSearchDelayShowExperiment.LIZ(this.photoEnterModel)) {
            View rootView2 = view.getRootView();
            if (rootView2 != null) {
                rootView2.setVisibility(4);
            }
            this.isDialogShow = false;
            TimonTransmit.android_view_View_postDelayed(view, this.dialogDelayShow, ((Number) PhotoSearchDialogDelayExperiment.LIZ.getValue()).longValue());
        } else {
            enterAnimator();
            setOnOutSideClickListener();
        }
        Utils.LJIJ(this);
        C1184050goC.LIZIZ(this.TAG + ": onViewCreated End");
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) throws Resources.NotFoundException {
        if (i != 4 || keyEvent == null || keyEvent.getAction() != 1) {
            return false;
        }
        exitAnimator(200L);
        return true;
    }

    @Override // X.InterfaceC1199710hDS
    public void onShareItemClick(InterfaceC1199770hDY interfaceC1199770hDY, int i, View view) {
        String searchEnterFrom;
        PicSearchCloseEvent picSearchCloseEvent = new PicSearchCloseEvent();
        picSearchCloseEvent.LJJI("return_type", "click_share_item_half_page");
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        picSearchCloseEvent.LJ("words_source", "photo_search", c8398039t);
        PhotoEnterModel photoEnterModel = this.photoEnterModel;
        if (photoEnterModel != null) {
            searchEnterFrom = photoEnterModel.getSearchEnterFrom();
        } else {
            searchEnterFrom = null;
        }
        picSearchCloseEvent.LJ("enter_from", searchEnterFrom, c8398039t);
        picSearchCloseEvent.post();
        back(true);
    }

    private final void bgAnimator(float f, float f2, long j) {
        C1189180gwT photoSearchParamModel;
        PhotoSearchUIConfig photoSearchUIConfig;
        String bgColor;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View rootView;
        ArrayList<String> arrayList = PhotoSearchSortV2770AB.LIZ;
        if (PhotoSearchSortV2770AB.LIZ(getSearchEntrance(), true) && (photoSearchParamModel = getPhotoSearchParamModel()) != null && (photoSearchUIConfig = photoSearchParamModel.b) != null && (bgColor = photoSearchUIConfig.getBgColor()) != null && bgColor.length() > 0) {
            int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(bgColor);
            int iAlpha = Color.alpha(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
            View view = getView();
            if (view != null && (rootView = view.getRootView()) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, android.R.id.content);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            ValueAnimator duration = ValueAnimator.ofFloat(f, f2).setDuration(j);
            this.valueAnimator = duration;
            if (duration != null) {
                duration.addUpdateListener(new AUListenerS0S0102001_14(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, f2, iAlpha, 1));
            }
            ValueAnimator valueAnimator = this.valueAnimator;
            if (valueAnimator != null) {
                valueAnimator.start();
            }
        }
    }

    public final void onFindSimilarTitleViewCreate(SmartImageView smartImageView, ImageView imageView, TextView textView) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.TAG);
        sb.append(": onFindSimilarTitleViewCreate Start");
        C1184050goC.LIZIZ(StringBuilderCache.release(sb));
        ArrayList<String> arrayList = PhotoSearchSortV2770AB.LIZ;
        if (PhotoSearchSortV2770AB.LIZ(getSearchEntrance(), true)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.TAG);
            sb2.append(": onFindSimilarTitleViewCreate Title Create");
            C1184050goC.LIZIZ(StringBuilderCache.release(sb2));
            ViewExtensionsKt.makeGone(smartImageView);
            ViewExtensionsKt.LJIIIIZZ(imageView);
            imageView.setAlpha(0.0f);
            this.filterImageIcon = smartImageView;
            this.filterCloseIcon = imageView;
            this.filterTitleView = textView;
            if (textView != null) {
                textView.setTranslationX(-this.filterTitleViewMarginLeft);
            }
            ImageView imageView2 = this.filterCloseIcon;
            if (imageView2 != null) {
                C1197950hAc.LIZ(500L, imageView2, new ALambdaS499S0200000_26(imageView, this, 95));
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(this.TAG);
        sb3.append(": onFindSimilarTitleViewCreate End");
        C1184050goC.LIZIZ(StringBuilderCache.release(sb3));
    }

    @Override // com.ss.android.ugc.aweme.search.vision.result.PhotoBaseBottomSheetDialogFragment
    public void showSharePanel(String filePath, String extra, String screenShotWithQr) throws JSONException {
        JSONObject jSONObject;
        String clientParams;
        String clientParams2;
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(screenShotWithQr, "screenShotWithQr");
        if (filePath.length() != 0 && !this.hasShowSharePanel) {
            PhotoEnterModel photoEnterModel = this.photoEnterModel;
            if (photoEnterModel != null) {
                photoEnterModel.setShotFilePath(filePath);
            }
            try {
                PhotoEnterModel photoEnterModel2 = this.photoEnterModel;
                if (photoEnterModel2 != null && (clientParams = photoEnterModel2.getClientParams()) != null && StringExtKt.isNotNullOrEmpty(clientParams)) {
                    PhotoEnterModel photoEnterModel3 = this.photoEnterModel;
                    if (photoEnterModel3 != null) {
                        clientParams2 = photoEnterModel3.getClientParams();
                    } else {
                        clientParams2 = null;
                    }
                    jSONObject = new JSONObject(clientParams2);
                } else {
                    jSONObject = new JSONObject();
                }
                jSONObject.put("ecom_share_track_params", extra);
                jSONObject.put("screen_shot_with_qr", screenShotWithQr);
                PhotoEnterModel photoEnterModel4 = this.photoEnterModel;
                if (photoEnterModel4 != null) {
                    photoEnterModel4.setClientParams(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.res.v1.pho5", "showSharePanel", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (this.isRenderComplete) {
                showSharePanelView();
            } else {
                this.needShowSharePanel = true;
            }
        }
    }

    public static /* synthetic */ void setViewBackground$default(PhotoSearchDialogV1Fragment photoSearchDialogV1Fragment, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        photoSearchDialogV1Fragment.setViewBackground(i, z);
    }

    public final void onBidBarCreate(View view, View view2, View view3, View view4, View view5) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.bidBar = view;
        this.bidBackBtn = view3;
        this.appBar = view4;
        this.smallBarLayoutContainer = view5;
        BottomSheetBehavior<View> behavior = getBehavior();
        if (behavior != null) {
            behavior.setPeekHeight(getDialogHeight() + this.bidBarInitialHeight);
        }
        setFragmentHeight(getDialogHeight() + this.bidBarInitialHeight);
        Float fValueOf = null;
        if (view != null) {
            fValueOf = Float.valueOf(view.getAlpha());
        }
        if (Intrinsics.areEqual(fValueOf, 0.0f)) {
            this.shouldShowBidWhenCollapsed = false;
        }
        if (view != null) {
            updateDialogBackgroundImage(0.0f);
            View view6 = getView();
            if (view6 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.tad)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(0);
            }
            ImageView imageView = this.filterCloseIcon;
            if (imageView != null) {
                ViewExtensionsKt.makeGone(imageView);
            }
            ImageView imageView2 = this.filterImageIcon;
            if (imageView2 != null) {
                ViewExtensionsKt.LJIIIIZZ(imageView2);
            }
            TextView textView = this.filterTitleView;
            if (textView != null) {
                textView.setTranslationX(0.0f);
            }
        }
        if (PhotoSearchHalfBidStyleAB.LIZ() && view2 != null) {
            view2.setBackgroundColor(-1);
        }
    }
}
