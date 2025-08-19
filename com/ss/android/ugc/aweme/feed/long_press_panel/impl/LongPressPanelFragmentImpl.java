package com.ss.android.ugc.aweme.feed.long_press_panel.impl;

import O.O;
import X.AnonymousClass1454;
import X.C0VO9;
import X.C1091170eOO;
import X.C1091190eOQ;
import X.C1092240eQ7;
import X.C1214150hak;
import X.C14HE;
import X.C1DE0;
import X.C1DE8;
import X.C1EDE;
import X.C21637019fJ;
import X.C2256591DDy;
import X.C391360FFz;
import X.C962650b36;
import X.InterfaceC1079200e55;
import X.InterfaceC1091230eOU;
import X.InterfaceC1091250eOW;
import X.InterfaceC1659530tB6;
import Y.ACListenerS37S0200000_24;
import Y.AObserverS254S0100000_24;
import Y.AUListenerS209S0100000_24;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.panel.BottomSheetBehavior;
import com.bytedance.dux.panel.DuxBasePanelDialog;
import com.bytedance.dux.panel.DuxBasicPanelFragment;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.long_press_panel.LongPressPanelLauncher;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LongPressPanelCleanModeExp;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LongPressPanelDataVerifyExp;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LongPressPanelDelegate;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LongPressPanelRootModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.impl.LongPressPanelFragmentImpl;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelContext;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelViewModel;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.LPPConfigManager;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.LPPConfigModuleFactory;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.DampReboundNestedScrollView;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.MaxHeightRelativeLayout;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelSoftInputManager;
import com.ss.android.ugc.aweme.feed.long_press_panel.utils.LongPressPanelItemDetector;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogAnchorConfig;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.experiment.ImFeedLppPostscriptAdjustExp;
import com.ss.android.ugc.aweme.im.service.experiment.ImShareInputEmoticonExp;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.pad_api.common.custom_view.dialog.PadBubbleDialogAnchorConfig;
import com.ss.android.ugc.aweme.pad_api.common.custom_view.dialog.PadBubbleDialogArrowDirection;
import com.ss.android.ugc.aweme.pad_api.common.custom_view.dialog.PadBubbleDialogArrowPosition;
import com.ss.android.ugc.aweme.pad_api.experiment.PadLongPressSpeedExperiment;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.share.viewmodel.SocialIMViewModel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.NavigationBarUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS549S0200000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class LongPressPanelFragmentImpl extends DuxBasicPanelFragment implements InterfaceC1091230eOU, C1DE8 {
    public static final C1091190eOQ Companion = new Object() { // from class: X.0eOQ
    };
    public static final int darkStyleCollapseBgColor = Color.argb(255, 36, 36, 36);
    public static final int darkStyleExpandBgColor = Color.argb(255, 36, 36, 36);
    public static final int lightStyleBgColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F8F8F8");
    public static final int panelViewLayoutId = R.layout.__res_0x7f0d093d;
    public final List<InterfaceC1091250eOW> backPressListeners;
    public Observer<BreakPointUpdate> breakPointObserver;
    public String exitMethod;
    public boolean hasTrackPanelLoadTime;
    public final Lazy homepagePanelView$delegate;
    public boolean is375BreakPointLower;
    public long launchStartTime;
    public final PadBubbleDialogAnchorConfig padBubbleAnchorConfig;
    public LongPressPanelContext panelContext;
    public LongPressPanelDelegate panelDelegate;
    public LongPressPanelSoftInputManager panelInputManager;
    public LongPressPanelParams panelParams;
    public boolean shouldTrackPanelScroll;
    public long viewCreatedFinishTime;
    public long viewCreatedStartTime;

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/feed/long_press_panel/impl/LongPressPanelFragmentImpl";
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "LongPressPanelFragmentImpl";
    }

    @Override // X.C1DE8
    public PadBubbleDialogAnchorConfig getPadBubbleAnchorConfig() {
        return this.padBubbleAnchorConfig;
    }

    private final int getPanelCollapseHeight() {
        return this.panelParams.L0;
    }

    private final int getPanelExpandableHeight() {
        return this.panelParams.P0;
    }

    @Override // X.InterfaceC1091230eOU
    public void hidePanel() {
        dismiss("direct_exit");
    }

    public LongPressPanelFragmentImpl() {
        this(new LongPressPanelParams());
    }

    private final DuxBasePanelDialog getBottomSheetDialog() {
        Dialog dialog = getDialog();
        if (dialog instanceof DuxBasePanelDialog) {
            return (DuxBasePanelDialog) dialog;
        }
        return null;
    }

    private final void observeBackPress() {
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0eOJ
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    if (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 4) {
                        List<InterfaceC1091250eOW> list = this.a.backPressListeners;
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            Iterator<T> it = list.iterator();
                            while (it.hasNext()) {
                                if (((InterfaceC1091250eOW) it.next()).LIZ()) {
                                    return true;
                                }
                            }
                        }
                    }
                    return false;
                }
            });
        }
    }

    public final BottomSheetBehavior<FrameLayout> getBottomSheetBehavior() {
        DuxBasePanelDialog bottomSheetDialog = getBottomSheetDialog();
        if (bottomSheetDialog != null) {
            return bottomSheetDialog.getBehavior();
        }
        return null;
    }

    public final FrameLayout getBottomSheetLayout() {
        DuxBasePanelDialog bottomSheetDialog = getBottomSheetDialog();
        if (bottomSheetDialog != null) {
            return bottomSheetDialog.getBottomSheet();
        }
        return null;
    }

    public final DampReboundNestedScrollView getHomepagePanelView() {
        Object value = this.homepagePanelView$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DampReboundNestedScrollView) value;
    }

    private final void onViewCreatedFinish() {
        this.viewCreatedFinishTime = System.currentTimeMillis();
        tryTrackPanelLoadTime$default(this, false, 1, null);
        View view = getView();
        if (view != null) {
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0eOP
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.onPanelShow();
                }
            }, 230L);
        }
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return new C2256591DDy(R.color.__res_0x7f060167, false, new C1DE0(0.0f, 16.0f, 0.0f, 0.0f), null, false, true, false, false, false, true, 3546);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        LongPressPanelViewModel longPressPanelViewModelLIZLLL;
        LiveData liveData;
        super.onPause();
        LongPressPanelContext longPressPanelContext = this.panelContext;
        if (longPressPanelContext != null && (longPressPanelViewModelLIZLLL = longPressPanelContext.LIZLLL()) != null && (liveData = (LiveData) longPressPanelViewModelLIZLLL.h.getValue()) != null) {
            liveData.setValue(Lifecycle.Event.ON_PAUSE);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        LongPressPanelViewModel longPressPanelViewModelLIZLLL;
        LiveData liveData;
        super.onResume();
        LongPressPanelContext longPressPanelContext = this.panelContext;
        if (longPressPanelContext != null && (longPressPanelViewModelLIZLLL = longPressPanelContext.LIZLLL()) != null && (liveData = (LiveData) longPressPanelViewModelLIZLLL.h.getValue()) != null) {
            liveData.setValue(Lifecycle.Event.ON_RESUME);
        }
    }

    private final void ensureBottomSheetWrapContentAlways() {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.ehu)) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById, R.id.tmc)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.07kJ
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    if (view.getLayoutParams().height != -2) {
                        view.getLayoutParams().height = -2;
                        view.requestLayout();
                    }
                }
            });
        }
    }

    private final boolean isCurrentPlayingAdData() {
        Aweme currentItem;
        IFeedDataContext iFeedDataContextFeedDataContext;
        AnonymousClass1454 anonymousClass1454 = AnonymousClass1454.LIZIZ;
        FragmentActivity activity = getActivity();
        LongPressPanelParams longPressPanelParams = this.panelParams;
        String str = longPressPanelParams.b;
        InterfaceC1659530tB6 interfaceC1659530tB6LIZLLL = longPressPanelParams.LIZLLL();
        if (interfaceC1659530tB6LIZLLL != null && (iFeedDataContextFeedDataContext = interfaceC1659530tB6LIZLLL.feedDataContext()) != null) {
            currentItem = iFeedDataContextFeedDataContext.getCurrentItem();
        } else {
            currentItem = null;
        }
        return anonymousClass1454.LJIL(activity, str, currentItem, this.panelParams.getAweme());
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.DialogFragment
    public void dismiss() {
        LiveData liveData;
        View view = getView();
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0e1l
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Object objCreateFailure;
                    KeyboardUtils.dismissKeyboard(this.a.getView());
                    LongPressPanelFragmentImpl longPressPanelFragmentImpl = this.a;
                    try {
                        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
                        Observer<BreakPointUpdate> observer = longPressPanelFragmentImpl.breakPointObserver;
                        duxWindowAdaptManager.getClass();
                        DuxWindowAdaptManager.LJIJ(observer);
                        super/*com.bytedance.dux.panel.DuxBasicPanelFragment*/.dismiss();
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.lon1.im.LongPressPanelFragmentImpl$dismiss$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        FeedCommonLogger.LIZ.e("LongPressPanelImpl", "dismiss", thM1869exceptionOrNullimpl);
                    }
                }
            });
        }
        LongPressPanelContext longPressPanelContext = this.panelContext;
        if (longPressPanelContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelContext");
            longPressPanelContext = null;
        }
        LongPressPanelViewModel longPressPanelViewModelLIZLLL = longPressPanelContext.LIZLLL();
        if (longPressPanelViewModelLIZLLL != null && (liveData = (LiveData) longPressPanelViewModelLIZLLL.c.getValue()) != null) {
            liveData.setValue(Boolean.TRUE);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        LongPressPanelViewModel longPressPanelViewModelLIZLLL;
        LiveData liveData;
        super.onStart();
        if (this.panelParams.H0.LIZIZ == LongPressPanelParams.Companion.StyleMode.DarkMode.DARK) {
            setBgColor(darkStyleCollapseBgColor);
        }
        LongPressPanelContext longPressPanelContext = this.panelContext;
        if (longPressPanelContext != null && (longPressPanelViewModelLIZLLL = longPressPanelContext.LIZLLL()) != null && (liveData = (LiveData) longPressPanelViewModelLIZLLL.h.getValue()) != null) {
            liveData.setValue(Lifecycle.Event.ON_START);
        }
    }

    public final void trackPanelScrollIfNeeded() {
        if (!this.shouldTrackPanelScroll) {
            this.shouldTrackPanelScroll = true;
            TrackerAttributionWrapper.mobClickHelperOnEventV3("scroll_cell", (Map<String, String>) MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_from", this.panelParams.b)), "com.ss.android.ugc.aweme.feed.long_press_panel.impl.LongPressPanelFragmentImpl", "com.ss.android.ugc.aweme.feed.long_press_panel.impl.LongPressPanelFragmentImpl", "trackPanelScrollIfNeeded", "()V", "0");
        }
    }

    private final void observePanelScrollStatus() {
        MutableLiveData<Boolean> mutableLiveData;
        NestedScrollView nestedScrollView;
        if (this.panelParams.H0.LIZIZ()) {
            BottomSheetBehavior<FrameLayout> bottomSheetBehavior = getBottomSheetBehavior();
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.LJFF(new C1EDE() { // from class: X.0eNw
                    @Override // X.C1EDE
                    public final void LIZJ(View bottomSheet, float f) {
                        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    }

                    @Override // X.C1EDE
                    public final void LIZLLL(View bottomSheet, int i) {
                        LiveData liveData;
                        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                        LongPressPanelContext longPressPanelContext = null;
                        if (i == 3) {
                            BottomSheetBehavior<FrameLayout> bottomSheetBehavior2 = this.a.getBottomSheetBehavior();
                            if (bottomSheetBehavior2 != null) {
                                bottomSheetBehavior2.n = true;
                            }
                            LongPressPanelContext longPressPanelContext2 = this.a.panelContext;
                            if (longPressPanelContext2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("panelContext");
                                longPressPanelContext2 = null;
                            }
                            ((LongPressPanelItemDetector) longPressPanelContext2.LJIIIZ.getValue()).LIZJ();
                        }
                        LongPressPanelContext longPressPanelContext3 = this.a.panelContext;
                        if (longPressPanelContext3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("panelContext");
                        } else {
                            longPressPanelContext = longPressPanelContext3;
                        }
                        LongPressPanelViewModel longPressPanelViewModelLIZLLL = longPressPanelContext.LIZLLL();
                        if (longPressPanelViewModelLIZLLL != null && (liveData = (LiveData) longPressPanelViewModelLIZLLL.e.getValue()) != null) {
                            liveData.setValue(Integer.valueOf(i));
                        }
                    }
                });
            }
        } else {
            BottomSheetBehavior<FrameLayout> bottomSheetBehavior2 = getBottomSheetBehavior();
            if (bottomSheetBehavior2 != null) {
                bottomSheetBehavior2.setState(3);
            }
        }
        View view = getView();
        if (view != null && (nestedScrollView = (NestedScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p3b)) != null) {
            nestedScrollView.setNestedScrollingEnabled(false);
            final ALambdaS855S0100000_24 aLambdaS855S0100000_24 = new ALambdaS855S0100000_24(this, 466);
            nestedScrollView.setOnScrollChangeListener(new NestedScrollView.OnScrollChangeListener(aLambdaS855S0100000_24) { // from class: X.0eOM
                public final Function0<Unit> a;

                {
                    Intrinsics.checkNotNullParameter(aLambdaS855S0100000_24, "onScrollChange");
                    this.a = aLambdaS855S0100000_24;
                }

                @Override // androidx.core.widget.NestedScrollView.OnScrollChangeListener
                public final void onScrollChange(NestedScrollView v, int i, int i2, int i3, int i4) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    if (i2 - i4 < 0 && i2 == 0) {
                        if (!v.canScrollVertically(-1) && v.isNestedScrollingEnabled()) {
                            if (v.isNestedScrollingEnabled()) {
                                v.setNestedScrollingEnabled(false);
                                v.requestLayout();
                            }
                        } else if (!v.isNestedScrollingEnabled()) {
                            v.setNestedScrollingEnabled(true);
                            v.requestLayout();
                        }
                    } else if (!v.isNestedScrollingEnabled()) {
                        v.setNestedScrollingEnabled(true);
                        v.requestLayout();
                    }
                    this.a.invoke();
                }
            });
        }
        LongPressPanelContext longPressPanelContext = this.panelContext;
        if (longPressPanelContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelContext");
            longPressPanelContext = null;
        }
        LongPressPanelViewModel longPressPanelViewModelLIZLLL = longPressPanelContext.LIZLLL();
        if (longPressPanelViewModelLIZLLL != null && (mutableLiveData = longPressPanelViewModelLIZLLL.i) != null) {
            mutableLiveData.observe(this, new C391360FFz(new ALambdaS908S0100000_24(this, 388)));
        }
    }

    private final boolean verifyDataAfterShow() {
        String aid;
        String aid2;
        IFeedDataContext iFeedDataContextFeedDataContext;
        Aweme currentItem;
        if (!((Boolean) LongPressPanelDataVerifyExp.LIZ.getValue()).booleanValue()) {
            return true;
        }
        InterfaceC1659530tB6 interfaceC1659530tB6LIZLLL = this.panelParams.LIZLLL();
        if (interfaceC1659530tB6LIZLLL != null && (iFeedDataContextFeedDataContext = interfaceC1659530tB6LIZLLL.feedDataContext()) != null && (currentItem = iFeedDataContextFeedDataContext.getCurrentItem()) != null) {
            aid = currentItem.getAid();
        } else {
            aid = null;
        }
        Aweme aweme = this.panelParams.getAweme();
        if (aweme != null) {
            aid2 = aweme.getAid();
        } else {
            aid2 = null;
        }
        if (aid == null || Intrinsics.areEqual(aid, aid2) || isCurrentPlayingAdData()) {
            return true;
        }
        FeedCommonLogger feedCommonLogger = FeedCommonLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("verifyDataAfterShow but aid changed viewHolderId: ");
        sb.append(aid);
        sb.append(", panelId: ");
        sb.append(aid2);
        feedCommonLogger.e("LongPressPanelImpl", StringBuilderCache.release(sb), null);
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() throws JSONException {
        LongPressPanelViewModel longPressPanelViewModelLIZLLL;
        LiveData liveData;
        IFeedViewHolder currentViewHolderP;
        FeedItemFragmentVM feedVM;
        MutableLiveData<Boolean> mutableLiveData;
        super.onDestroy();
        LongPressPanelDelegate longPressPanelDelegate = this.panelDelegate;
        if (longPressPanelDelegate != null) {
            if (longPressPanelDelegate.d != null) {
                longPressPanelDelegate.c.LIZ.unbind(LongPressPanelRootModule.class);
            }
            if (SharePrefCache.inst().getHasLongPressDislike().getCache().booleanValue()) {
                SharePrefCache.inst().getHasLongPressDislike().LIZLLL(Boolean.FALSE, false);
            }
            Lazy lazy = LPPConfigManager.LIZ;
            LPPConfigModuleFactory.LIZ.getClass();
            ((ConcurrentHashMap) LPPConfigModuleFactory.LIZJ.getValue()).clear();
            CoroutineScopeKt.cancel$default((CoroutineScope) longPressPanelDelegate.a.LJIIIIZZ.getValue(), null, 1, null);
            EventBusWrapper.unregister(longPressPanelDelegate);
            DialogShowingManager.Companion.getInstance(longPressPanelDelegate.a.LIZIZ()).setLongPressLayerShowing(false);
            InterfaceC1659530tB6 interfaceC1659530tB6LIZLLL = longPressPanelDelegate.b.LIZLLL();
            if (interfaceC1659530tB6LIZLLL != null && (currentViewHolderP = interfaceC1659530tB6LIZLLL.getCurrentViewHolderP()) != null && (feedVM = currentViewHolderP.getFeedVM()) != null && (mutableLiveData = feedVM.n5) != null) {
                mutableLiveData.setValue(Boolean.FALSE);
            }
        }
        LongPressPanelContext longPressPanelContext = this.panelContext;
        if (longPressPanelContext != null && (longPressPanelViewModelLIZLLL = longPressPanelContext.LIZLLL()) != null && (liveData = (LiveData) longPressPanelViewModelLIZLLL.h.getValue()) != null) {
            liveData.setValue(Lifecycle.Event.ON_DESTROY);
        }
        LongPressPanelLauncher.INSTANCE.getClass();
        LongPressPanelLauncher.LIZ = null;
        Lazy lazy2 = LongPressPanelCleanModeExp.LIZ;
        LongPressPanelCleanModeExp.LIZIZ(getActivity(), this.panelParams.b);
        tryTrackPanelLoadTime(true);
    }

    public final void onPanelShow() {
        LiveData liveData;
        MaxHeightRelativeLayout maxHeightRelativeLayout;
        if (!verifyDataAfterShow()) {
            dismiss("direct_exit");
            return;
        }
        View view = getView();
        LongPressPanelContext longPressPanelContext = null;
        if ((view instanceof MaxHeightRelativeLayout) && (maxHeightRelativeLayout = (MaxHeightRelativeLayout) view) != null && maxHeightRelativeLayout.getMeasuredHeight() < maxHeightRelativeLayout.getMaxHeight()) {
            maxHeightRelativeLayout.setMaxHeight(maxHeightRelativeLayout.getMeasuredHeight());
            maxHeightRelativeLayout.getLayoutParams().height = maxHeightRelativeLayout.getMeasuredHeight();
            maxHeightRelativeLayout.requestLayout();
        }
        LongPressPanelContext longPressPanelContext2 = this.panelContext;
        if (longPressPanelContext2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelContext");
        } else {
            longPressPanelContext = longPressPanelContext2;
        }
        LongPressPanelViewModel longPressPanelViewModelLIZLLL = longPressPanelContext.LIZLLL();
        if (longPressPanelViewModelLIZLLL != null && (liveData = (LiveData) longPressPanelViewModelLIZLLL.f.getValue()) != null) {
            liveData.setValue(Boolean.TRUE);
        }
        Dialog dialog = getDialog();
        if (dialog != null) {
            ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getShareService().LJIL(dialog, "a1128.b164795", 1, this.panelParams.y, "LongPressPanelFragmentImpl");
            ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getShareService().LJIL(dialog, "a1128.b164795", 2, this.panelParams.y, "LongPressPanelFragmentImpl");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0057 A[PHI: r5
      0x0057: PHI (r5v11 java.util.Set) = (r5v8 java.util.Set), (r5v12 java.util.Set) binds: [B:31:0x0075, B:21:0x0055] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0078 A[PHI: r5
      0x0078: PHI (r5v9 java.util.Set) = (r5v8 java.util.Set), (r5v11 java.util.Set) binds: [B:31:0x0075, B:23:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r8v2, types: [T, com.ss.android.ugc.aweme.app.event.EventMapBuilder, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void trackOnPanelDismiss() {
        /*
            Method dump skipped, instructions count: 461
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.long_press_panel.impl.LongPressPanelFragmentImpl.trackOnPanelDismiss():void");
    }

    public final void dismiss(String str) {
        this.exitMethod = str;
        dismiss();
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        return (Dialog) PadCommonServiceImpl.LIZJ().LJJIFFI(new ALambdaS549S0200000_24(this, bundle, 62), new ALambdaS549S0200000_24(this, bundle, 64));
    }

    public LongPressPanelFragmentImpl(LongPressPanelParams panelParams) {
        View viewLIZ;
        Pair<Integer, Integer> pairLIZIZ;
        Intrinsics.checkNotNullParameter(panelParams, "panelParams");
        this.panelParams = panelParams;
        this.backPressListeners = new ArrayList();
        this.homepagePanelView$delegate = FeedDescExternalKt.LIZLLL(new ALambdaS855S0100000_24(this, 465));
        this.exitMethod = "direct_exit";
        LongPressDialogAnchorConfig longPressDialogAnchorConfig = this.panelParams.T;
        if (longPressDialogAnchorConfig != null) {
            viewLIZ = longPressDialogAnchorConfig.LIZ();
        } else {
            viewLIZ = null;
        }
        PadBubbleDialogArrowDirection padBubbleDialogArrowDirection = PadBubbleDialogArrowDirection.END;
        PadBubbleDialogArrowPosition padBubbleDialogArrowPosition = PadBubbleDialogArrowPosition.END;
        LongPressDialogAnchorConfig longPressDialogAnchorConfig2 = this.panelParams.T;
        this.padBubbleAnchorConfig = C21637019fJ.LIZ(viewLIZ, padBubbleDialogArrowDirection, padBubbleDialogArrowPosition, (longPressDialogAnchorConfig2 == null || (pairLIZIZ = longPressDialogAnchorConfig2.LIZIZ()) == null) ? new Pair<>(0, 0) : pairLIZIZ, true, R.drawable.__res_0x7f0814ec, 632);
    }

    private final void initPanelViewAttrs(final View view) {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (!C14HE.LJIJI(getActivity()) && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p3c)) != null) {
            C1214150hak.LJFF(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 34, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.requestLayout();
        }
        final ACListenerS37S0200000_24 aCListenerS37S0200000_24 = new ACListenerS37S0200000_24(view, this, 33);
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0dqj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Window window2;
                View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById;
                Dialog dialog = this.a.getDialog();
                if (dialog != null && (window2 = dialog.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window2, R.id.v9__res_0x7f0a9185)) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById, aCListenerS37S0200000_24);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, aCListenerS37S0200000_24);
            }
        });
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setDimAmount(this.panelParams.f);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setCanceledOnTouchOutside(true);
        }
        DuxBasePanelDialog bottomSheetDialog = getBottomSheetDialog();
        if (bottomSheetDialog != null) {
            bottomSheetDialog.setInvokeOnStartOnce(true);
        }
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        LongPressPanelViewModel longPressPanelViewModelLIZLLL;
        MutableLiveData<Boolean> mutableLiveData;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getShareService().LJIL(dialog2, "a1128.b164795", 3, this.panelParams.y, "LongPressPanelFragmentImpl");
        }
        LongPressPanelLauncher.INSTANCE.getClass();
        LongPressPanelLauncher.LIZ = null;
        super.onDismiss(dialog);
        LongPressPanelContext longPressPanelContext = this.panelContext;
        if (longPressPanelContext != null && (longPressPanelViewModelLIZLLL = longPressPanelContext.LIZLLL()) != null && (mutableLiveData = longPressPanelViewModelLIZLLL.d) != null) {
            mutableLiveData.setValue(Boolean.FALSE);
        }
        DialogInterface.OnDismissListener onDismissListener = this.panelParams.l;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialog);
        }
        KeyboardUtils.dismissKeyboard(getView());
        trackOnPanelDismiss();
    }

    private final void observeViewModel(View view) {
        boolean z;
        MutableLiveData<Boolean> mutableLiveData;
        QLiveData<int[]> qLiveData;
        MutableLiveData<Long> mutableLiveData2;
        MutableLiveData<Long> mutableLiveData3;
        MutableLiveData<Boolean> mutableLiveData4;
        MutableLiveData<String> mutableLiveData5;
        LongPressPanelContext longPressPanelContext = this.panelContext;
        LongPressPanelContext longPressPanelContext2 = null;
        if (longPressPanelContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelContext");
            longPressPanelContext = null;
        }
        LongPressPanelViewModel longPressPanelViewModelLIZLLL = longPressPanelContext.LIZLLL();
        if (longPressPanelViewModelLIZLLL != null && (mutableLiveData5 = longPressPanelViewModelLIZLLL.a) != null) {
            mutableLiveData5.observe(this, new C391360FFz(new ALambdaS908S0100000_24(this, 389)));
        }
        LongPressPanelContext longPressPanelContext3 = this.panelContext;
        if (longPressPanelContext3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelContext");
            longPressPanelContext3 = null;
        }
        LongPressPanelViewModel longPressPanelViewModelLIZLLL2 = longPressPanelContext3.LIZLLL();
        if (longPressPanelViewModelLIZLLL2 != null && (mutableLiveData4 = longPressPanelViewModelLIZLLL2.b) != null) {
            mutableLiveData4.observe(this, new C391360FFz(new ALambdaS908S0100000_24(this, 390)));
        }
        LongPressPanelContext longPressPanelContext4 = this.panelContext;
        if (longPressPanelContext4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelContext");
            longPressPanelContext4 = null;
        }
        LongPressPanelViewModel longPressPanelViewModelLIZLLL3 = longPressPanelContext4.LIZLLL();
        if (longPressPanelViewModelLIZLLL3 != null && (mutableLiveData3 = longPressPanelViewModelLIZLLL3.s) != null) {
            mutableLiveData3.observe(this, new C391360FFz(new ALambdaS908S0100000_24(this, 391)));
        }
        LongPressPanelContext longPressPanelContext5 = this.panelContext;
        if (longPressPanelContext5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelContext");
            longPressPanelContext5 = null;
        }
        LongPressPanelViewModel longPressPanelViewModelLIZLLL4 = longPressPanelContext5.LIZLLL();
        if (longPressPanelViewModelLIZLLL4 != null && (mutableLiveData2 = longPressPanelViewModelLIZLLL4.u) != null) {
            mutableLiveData2.observe(this, new C391360FFz(new ALambdaS908S0100000_24(this, 392)));
        }
        LongPressPanelContext longPressPanelContext6 = this.panelContext;
        if (longPressPanelContext6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelContext");
            longPressPanelContext6 = null;
        }
        LongPressPanelViewModel longPressPanelViewModelLIZLLL5 = longPressPanelContext6.LIZLLL();
        if (longPressPanelViewModelLIZLLL5 != null && (qLiveData = longPressPanelViewModelLIZLLL5.r) != null) {
            qLiveData.observe(this, new AObserverS254S0100000_24(view, 6));
        }
        if (C962650b36.LIZIZ()) {
            LongPressPanelContext longPressPanelContext7 = this.panelContext;
            if (longPressPanelContext7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("panelContext");
            } else {
                longPressPanelContext2 = longPressPanelContext7;
            }
            SocialIMViewModel socialIMViewModelLJ = longPressPanelContext2.LJ();
            if (socialIMViewModelLJ != null && (mutableLiveData = socialIMViewModelLJ.a) != null) {
                mutableLiveData.observe(this, new C391360FFz(new ALambdaS908S0100000_24(this, 393)));
            }
        }
        if (PadLongPressSpeedExperiment.LIZ().LIZ()) {
            DuxWindowAdaptManager.INSTANCE.getClass();
            if (DuxWindowAdaptManager.LJIIIZ().LIZ < BreakPointClass.LJ.LIZ) {
                z = true;
            } else {
                z = false;
            }
            this.is375BreakPointLower = z;
            this.breakPointObserver = DuxWindowAdaptManager.LIZ(new BreakPointConfig(getContext()), new OnBreakPointChangeListener() { // from class: X.0eOL
                @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
                public final void onChange(BreakPointUpdate breakPointUpdate) {
                    boolean z2;
                    Intrinsics.checkNotNullParameter(breakPointUpdate, "breakPointUpdate");
                    int i = breakPointUpdate.getHorizontalBreakPoint().LIZ;
                    BreakPointClass breakPointClass = BreakPointClass.LIZJ;
                    if (i < BreakPointClass.LJ.LIZ) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    LongPressPanelFragmentImpl longPressPanelFragmentImpl = this.a;
                    if (longPressPanelFragmentImpl.is375BreakPointLower != z2) {
                        longPressPanelFragmentImpl.hidePanel();
                    }
                }
            });
        }
    }

    private final void tryTrackPanelLoadTime(boolean z) {
        long jLongValue;
        long jLongValue2;
        long jLongValue3;
        String aid;
        Integer numValueOf;
        if (!this.hasTrackPanelLoadTime && this.launchStartTime > 0) {
            LongPressPanelContext longPressPanelContext = this.panelContext;
            if (longPressPanelContext == null) {
                Intrinsics.throwUninitializedPropertyAccessException("panelContext");
                longPressPanelContext = null;
            }
            LongPressPanelViewModel longPressPanelViewModelLIZLLL = longPressPanelContext.LIZLLL();
            if (longPressPanelViewModelLIZLLL == null) {
                return;
            }
            Long value = longPressPanelViewModelLIZLLL.s.getValue();
            if (value != null) {
                jLongValue = value.longValue();
            } else {
                jLongValue = 0;
            }
            Long value2 = longPressPanelViewModelLIZLLL.u.getValue();
            if (value2 != null) {
                jLongValue2 = value2.longValue();
            } else {
                jLongValue2 = 0;
            }
            if (z || (jLongValue2 > 0 && jLongValue != 0)) {
                this.hasTrackPanelLoadTime = true;
                long j = this.launchStartTime;
                long j2 = this.viewCreatedStartTime;
                long j3 = this.viewCreatedFinishTime;
                Long value3 = longPressPanelViewModelLIZLLL.f9896t.getValue();
                if (value3 != null) {
                    jLongValue3 = value3.longValue();
                } else {
                    jLongValue3 = 0;
                }
                LongPressPanelParams longPressPanelParams = this.panelParams;
                long j4 = longPressPanelParams.f9890O;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                Aweme aweme = longPressPanelParams.getAweme();
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                eventMapBuilderNewBuilder.appendParam("group_id", aid);
                Aweme aweme2 = longPressPanelParams.getAweme();
                if (aweme2 != null) {
                    numValueOf = Integer.valueOf(aweme2.getAwemeType());
                } else {
                    numValueOf = null;
                }
                eventMapBuilderNewBuilder.appendParam("aweme_type", numValueOf);
                eventMapBuilderNewBuilder.appendParam("enter_from", longPressPanelParams.b);
                if (j > 0) {
                    eventMapBuilderNewBuilder.appendParam("view_created_start", j2 - j);
                    eventMapBuilderNewBuilder.appendParam("view_created_finish", j3 - j);
                    eventMapBuilderNewBuilder.appendParam("friend_module_layout", jLongValue - j);
                }
                if (j2 > 0) {
                    eventMapBuilderNewBuilder.appendParam("view_created_total", j3 - j2);
                }
                if (jLongValue3 > 0) {
                    eventMapBuilderNewBuilder.appendParam("module_load_total", jLongValue2 - jLongValue3);
                }
                if (j4 > 0) {
                    eventMapBuilderNewBuilder.appendParam("long_press_2_launch", j - j4);
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("long_press_panel_load_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.long_press_panel.utils.LongPressPanelTrackerKt", "com.ss.android.ugc.aweme.feed.long_press_panel.utils.LongPressPanelTrackerKt", "trackLongPressPanelLoadTime", "(JJJJJJJLcom/ss/android/ugc/aweme/feed/long_press_panel/model/LongPressPanelParams;)V", ProfileManager.VERSION);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x02c1  */
    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCreate(android.os.Bundle r16) {
        /*
            Method dump skipped, instructions count: 708
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.long_press_panel.impl.LongPressPanelFragmentImpl.onCreate(android.os.Bundle):void");
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Window window;
        Window window2;
        MutableLiveData<Boolean> mutableLiveData;
        MaxHeightRelativeLayout maxHeightRelativeLayout;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.viewCreatedStartTime = System.currentTimeMillis();
        LongPressPanelContext longPressPanelContext = null;
        if ((view instanceof MaxHeightRelativeLayout) && (maxHeightRelativeLayout = (MaxHeightRelativeLayout) view) != null) {
            maxHeightRelativeLayout.setMaxHeight(getPanelExpandableHeight() - MathKt__MathJVMKt.roundToInt(view.getContext().getResources().getDimension(R.dimen.__res_0x7f070079)));
        }
        initPanelViewAttrs(view);
        LongPressPanelContext longPressPanelContext2 = new LongPressPanelContext(view, this.backPressListeners);
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        longPressPanelContext2.LIZLLL = fragmentActivityRequireActivity;
        longPressPanelContext2.LIZJ = this;
        longPressPanelContext2.LJFF = getDialog();
        Dialog dialog = getDialog();
        if (dialog != null) {
            window = dialog.getWindow();
        } else {
            window = null;
        }
        longPressPanelContext2.LJI = window;
        longPressPanelContext2.LJII = LifecycleOwnerKt.getLifecycleScope(this);
        this.panelContext = longPressPanelContext2;
        LongPressPanelParams longPressPanelParams = this.panelParams;
        SharePackage sp = C1092240eQ7.LIZ(longPressPanelContext2, longPressPanelParams, new ALambdaS908S0100000_24(this, 394));
        longPressPanelParams.getClass();
        Intrinsics.checkNotNullParameter(sp, "sp");
        longPressPanelParams.y = sp;
        LongPressPanelContext longPressPanelContext3 = this.panelContext;
        if (longPressPanelContext3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelContext");
            longPressPanelContext3 = null;
        }
        LongPressPanelDelegate longPressPanelDelegate = new LongPressPanelDelegate(longPressPanelContext3, this.panelParams);
        this.panelDelegate = longPressPanelDelegate;
        longPressPanelDelegate.LIZ(view, bundle);
        LongPressPanelContext longPressPanelContext4 = this.panelContext;
        if (longPressPanelContext4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelContext");
            longPressPanelContext4 = null;
        }
        this.panelInputManager = new LongPressPanelSoftInputManager(longPressPanelContext4);
        observeViewModel(view);
        observePanelScrollStatus();
        ensureBottomSheetWrapContentAlways();
        LongPressPanelContext longPressPanelContext5 = this.panelContext;
        if (longPressPanelContext5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelContext");
        } else {
            longPressPanelContext = longPressPanelContext5;
        }
        LongPressPanelViewModel longPressPanelViewModelLIZLLL = longPressPanelContext.LIZLLL();
        if (longPressPanelViewModelLIZLLL != null && (mutableLiveData = longPressPanelViewModelLIZLLL.d) != null) {
            mutableLiveData.setValue(Boolean.TRUE);
        }
        Function1<? super InterfaceC1079200e55, Unit> function1 = this.panelParams.k;
        if (function1 != null) {
            function1.invoke(this);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window2 = dialog2.getWindow()) != null) {
            NavigationBarUtil.setLightNavigationBarColor(window2, true);
        }
        observeBackPress();
        onViewCreatedFinish();
    }

    @Override // X.InterfaceC1091230eOU
    public void showPanel(FragmentManager fragmentManager, String tag) {
        String aid;
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (fragmentManager == null) {
            LongPressPanelParams longPressPanelParams = this.panelParams;
            final String str = longPressPanelParams.b;
            final Aweme aweme = longPressPanelParams.getAweme();
            final boolean z = false;
            C0VO9.LIZ(new Runnable() { // from class: X.02RO
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    Integer numValueOf;
                    String authorUid;
                    String aid2;
                    JSONObject jSONObject = new JSONObject();
                    boolean z2 = z;
                    String str2 = str;
                    Aweme aweme2 = aweme;
                    jSONObject.put("status", !z2 ? 1 : 0);
                    jSONObject.put("enter_from", str2);
                    if (aweme2 != null) {
                        numValueOf = Integer.valueOf(aweme2.getAwemeType());
                    } else {
                        numValueOf = null;
                    }
                    jSONObject.put("aweme_type", numValueOf);
                    JSONObject jSONObject2 = new JSONObject();
                    Aweme aweme3 = aweme;
                    if (aweme3 != null) {
                        authorUid = aweme3.getAuthorUid();
                    } else {
                        authorUid = null;
                    }
                    jSONObject2.put("author_id", authorUid);
                    if (aweme3 != null) {
                        aid2 = aweme3.getAid();
                    } else {
                        aid2 = null;
                    }
                    jSONObject2.put("video_id", aid2);
                    MonitorUtils.monitorEvent("long_press_new_panel_show_success", jSONObject, null, jSONObject2);
                }
            });
            return;
        }
        String aid2 = null;
        try {
            this.launchStartTime = System.currentTimeMillis();
            show(fragmentManager, tag);
            Aweme aweme2 = this.panelParams.getAweme();
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            LongPressPanelLauncher.LIZ = new C1091170eOO(aid, System.currentTimeMillis());
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.lon1.im.lon24", "span", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        FeedCommonLogger feedCommonLogger = FeedCommonLogger.LIZ;
        String str2 = this.panelParams.b;
        Aweme aweme3 = this.panelParams.getAweme();
        if (aweme3 != null) {
            aid2 = aweme3.getAid();
        }
        feedCommonLogger.d("LongPressPanelImpl", O.C("showPanel: ", str2, " on ", aid2));
        LongPressPanelParams longPressPanelParams2 = this.panelParams;
        final String str3 = longPressPanelParams2.b;
        final Aweme aweme4 = longPressPanelParams2.getAweme();
        final boolean z2 = true;
        C0VO9.LIZ(new Runnable() { // from class: X.02RO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                Integer numValueOf;
                String authorUid;
                String aid22;
                JSONObject jSONObject = new JSONObject();
                boolean z22 = z2;
                String str22 = str3;
                Aweme aweme22 = aweme4;
                jSONObject.put("status", !z22 ? 1 : 0);
                jSONObject.put("enter_from", str22);
                if (aweme22 != null) {
                    numValueOf = Integer.valueOf(aweme22.getAwemeType());
                } else {
                    numValueOf = null;
                }
                jSONObject.put("aweme_type", numValueOf);
                JSONObject jSONObject2 = new JSONObject();
                Aweme aweme32 = aweme4;
                if (aweme32 != null) {
                    authorUid = aweme32.getAuthorUid();
                } else {
                    authorUid = null;
                }
                jSONObject2.put("author_id", authorUid);
                if (aweme32 != null) {
                    aid22 = aweme32.getAid();
                } else {
                    aid22 = null;
                }
                jSONObject2.put("video_id", aid22);
                MonitorUtils.monitorEvent("long_press_new_panel_show_success", jSONObject, null, jSONObject2);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Dialog dialog;
        Window window;
        final MaxHeightRelativeLayout maxHeightRelativeLayout;
        Window window2;
        Window window3;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window3 = dialog2.getWindow()) != null) {
            window3.setSoftInputMode(16);
        }
        if ((ImShareInputEmoticonExp.LIZ() || ImFeedLppPostscriptAdjustExp.LIZ()) && C962650b36.LIZIZ() && (dialog = getDialog()) != null && (window = dialog.getWindow()) != null) {
            window.setSoftInputMode(48);
        }
        final View viewInflate = inflater.inflate(panelViewLayoutId, viewGroup);
        if (this.panelParams.V0) {
            Dialog dialog3 = getDialog();
            if (dialog3 != null && (window2 = dialog3.getWindow()) != null) {
                window2.setWindowAnimations(-1);
            }
            DuxBasePanelDialog bottomSheetDialog = getBottomSheetDialog();
            if (bottomSheetDialog != null) {
                bottomSheetDialog.setDismissWithAnimation(true);
            }
            if ((viewInflate instanceof MaxHeightRelativeLayout) && (maxHeightRelativeLayout = (MaxHeightRelativeLayout) viewInflate) != null) {
                maxHeightRelativeLayout.LJIILIIL(4, 1, false);
                FrameLayout bottomSheetLayout = getBottomSheetLayout();
                if (bottomSheetLayout != null) {
                    bottomSheetLayout.setVisibility(4);
                }
                TimonTransmit.android_view_View_post(maxHeightRelativeLayout, new Runnable() { // from class: X.0dql
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.a.getBottomSheetLayout(), "translationY", viewInflate.getHeight(), 0.0f);
                        final LongPressPanelFragmentImpl longPressPanelFragmentImpl = this.a;
                        final MaxHeightRelativeLayout maxHeightRelativeLayout2 = maxHeightRelativeLayout;
                        objectAnimatorOfFloat.setDuration(230L);
                        objectAnimatorOfFloat.setInterpolator(new PathInterpolator(0.0f, 0.4f, 0.2f, 1.0f));
                        objectAnimatorOfFloat.addUpdateListener(new AUListenerS209S0100000_24(longPressPanelFragmentImpl, 25));
                        Intrinsics.checkNotNull(objectAnimatorOfFloat);
                        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0dqm
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animator) {
                                Intrinsics.checkNotNullParameter(animator, "animator");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animator) {
                                Intrinsics.checkNotNullParameter(animator, "animator");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationRepeat(Animator animator) {
                                Intrinsics.checkNotNullParameter(animator, "animator");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animator) {
                                Intrinsics.checkNotNullParameter(animator, "animator");
                                maxHeightRelativeLayout2.LJIILIIL(0, 1, true);
                                FrameLayout bottomSheetLayout2 = longPressPanelFragmentImpl.getBottomSheetLayout();
                                if (bottomSheetLayout2 != null) {
                                    bottomSheetLayout2.setVisibility(0);
                                }
                            }
                        });
                        objectAnimatorOfFloat.start();
                    }
                });
            }
        }
        return viewInflate;
    }

    public static /* synthetic */ void tryTrackPanelLoadTime$default(LongPressPanelFragmentImpl longPressPanelFragmentImpl, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        longPressPanelFragmentImpl.tryTrackPanelLoadTime(z);
    }
}
