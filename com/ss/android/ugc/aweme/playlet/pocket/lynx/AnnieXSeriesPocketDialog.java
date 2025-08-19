package com.ss.android.ugc.aweme.playlet.pocket.lynx;

import O.O;
import X.AbstractC1697850uAu;
import X.C0GZJ;
import X.C0OEC;
import X.C1696630u8w;
import X.C1696730u96;
import X.C1697960uB5;
import X.C1698070uBG;
import X.C1698200uBT;
import X.C1698220uBV;
import X.C1698260uBZ;
import X.C857520Xdj;
import X.InterfaceC1341470ku6;
import X.InterfaceC1362450lRw;
import X.InterfaceC1696360u8V;
import X.InterfaceC1696780u9B;
import X.InterfaceC1698100uBJ;
import X.InterfaceC1698140uBN;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.util.ThreadUtils;
import com.bytedance.android.anniex.container.util.ResUtil;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.detail.pocket.AbsPocketComponent;
import com.ss.android.ugc.aweme.detail.pocket.PocketDialogShowType;
import com.ss.android.ugc.aweme.exp.PlayletPerfDegradeExp;
import com.ss.android.ugc.aweme.favorites.presenter.CollectActionPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.playlet.model.PlayletVideoParam;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesDialogScale;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesFlowDataSet;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesViewModel;
import com.ss.android.ugc.aweme.playlet.pocket.lynx.AnnieXSeriesPocketDialog;
import com.ss.android.ugc.aweme.playlet.setting.PlayletPanelScaleVideoExp;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.NavigationBarUtil;
import com.ss.android.ugc.aweme.views.FpsRecyclerView;
import com.ss.android.ugc.aweme.views.PocketRefreshLayout;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.SeriesStatsStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS506S0200000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class AnnieXSeriesPocketDialog extends PocketBottomSheetDialogFragment implements InterfaceC1696360u8V<Aweme, SeriesFlowDataSet, SeriesViewModel>, InterfaceC1341470ku6, InterfaceC1698100uBJ, ByteXGenericLifecycleObserver {
    public static final C1696730u96 Companion = new Object() { // from class: X.0u96
    };
    public C0OEC annieXLoadResult;
    public AnnieXLynxView annieXView;
    public Bundle arguments;
    public View cacheView;
    public boolean configChanged;
    public FrameLayout containerView;
    public Aweme currentAweme;
    public PocketDialogShowType dialogShowType;
    public BottomSheetBehavior<View> mBehavior;
    public ArrayList<InterfaceC1698140uBN> mDialogAppearanceCallbackLists;
    public boolean mHasCollected;
    public boolean onFirstScreen;
    public FragmentActivity outerActivity;
    public FeedParam param;
    public InterfaceC1696780u9B<Aweme, SeriesFlowDataSet, SeriesViewModel> pocketComponent;
    public SeriesDialogScale seriesDialogScale;
    public PlayletVideoParam seriesParam;
    public Function0<? extends VideoItemParams> videoItemParamsGetter;
    public final CollectActionPresenter collectPresenter = new CollectActionPresenter();
    public String mCollectedSeriesId = "";
    public final AnnieXPocketRegister dialogRegister = new AnnieXPocketRegister();
    public final C1698070uBG relatedRegister = new C1698070uBG();

    @Override // X.InterfaceC1696870u9K
    public Aweme getCurrentAwemePlaying() {
        return null;
    }

    @Override // X.InterfaceC1696870u9K
    public Fragment getPocketFragment() {
        return this;
    }

    @Override // X.InterfaceC1696870u9K
    public String getPocketLabel() {
        return "series";
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onPageDestroyed();
        }
    }

    public final void preloadAnnieXView() {
    }

    @Override // X.InterfaceC1698100uBJ
    public void dismissDialog() {
        dismissAllowingStateLoss();
    }

    public final BottomSheetBehavior<View> getMBehavior() {
        return this.mBehavior;
    }

    public final FragmentActivity getOuterActivity() {
        return this.outerActivity;
    }

    public final Function0<VideoItemParams> getVideoItemParamsGetter() {
        return this.videoItemParamsGetter;
    }

    @Override // X.InterfaceC1696360u8V
    public void hide() {
        dismissAllowingStateLoss();
    }

    @Override // X.InterfaceC1696870u9K
    public Context getPocketContext() {
        return getContext();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        initDialogWindow();
    }

    private final void initDialogBehavior() {
        View view = this.cacheView;
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0uBY
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View viewFindViewById;
                    Dialog dialog = this.a.getDialog();
                    if (dialog != null && (viewFindViewById = dialog.findViewById(R.id.ehu)) != null) {
                        AnnieXSeriesPocketDialog annieXSeriesPocketDialog = this.a;
                        final BottomSheetBehavior<View> bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
                        final AnnieXSeriesPocketDialog annieXSeriesPocketDialog2 = this.a;
                        bottomSheetBehaviorFrom.setPeekHeight(viewFindViewById.getHeight());
                        viewFindViewById.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0uBc
                            @Override // android.view.View.OnLayoutChangeListener
                            public final void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                                int i9 = i4 - i2;
                                if (i9 > i8 - i6) {
                                    bottomSheetBehaviorFrom.setPeekHeight(i9);
                                }
                            }
                        });
                        bottomSheetBehaviorFrom.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0uBa
                            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                            public final void onSlide(View p0, float f) {
                                Intrinsics.checkNotNullParameter(p0, "p0");
                                annieXSeriesPocketDialog2.onBottomSheetSlide(p0, f);
                            }

                            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                            public final void onStateChanged(View p0, int i) {
                                Intrinsics.checkNotNullParameter(p0, "p0");
                                annieXSeriesPocketDialog2.onBottomSheetStateChanged(p0, i);
                            }
                        });
                        annieXSeriesPocketDialog.setMBehavior(bottomSheetBehaviorFrom);
                    }
                }
            });
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        SeriesDialogScale seriesDialogScale = this.seriesDialogScale;
        if (seriesDialogScale != null) {
            seriesDialogScale.LIZ(getDialog());
        }
        dismissAllowingStateLoss();
    }

    @Override // X.InterfaceC1696870u9K
    public FragmentActivity getPocketActivity() {
        FragmentActivity fragmentActivity = this.outerActivity;
        if (fragmentActivity == null) {
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            return fragmentActivityRequireActivity;
        }
        return fragmentActivity;
    }

    @Override // X.InterfaceC1696870u9K
    public InterfaceC1696780u9B<Aweme, SeriesFlowDataSet, SeriesViewModel> getPocketComponent() {
        if (this.pocketComponent == null) {
            this.pocketComponent = new AbsPocketComponent<SeriesFlowDataSet, SeriesViewModel, AbstractC1697850uAu>(this) { // from class: X.0uBV
                @Override // com.ss.android.ugc.aweme.detail.pocket.AbsPocketComponent, X.InterfaceC1696780u9B
                public final void W21(InterfaceC1698630uCA listener) {
                    Intrinsics.checkNotNullParameter(listener, "listener");
                }

                @Override // com.ss.android.ugc.aweme.detail.pocket.AbsPocketComponent, X.InterfaceC1696780u9B
                public final void dF(InterfaceC1698630uCA listener) {
                    Intrinsics.checkNotNullParameter(listener, "listener");
                }

                @Override // com.ss.android.ugc.aweme.detail.pocket.AbsPocketComponent, X.InterfaceC1696780u9B
                public final void hF0(String str, boolean z) {
                }

                @Override // com.ss.android.ugc.aweme.detail.pocket.AbsPocketComponent, X.InterfaceC1696780u9B
                public final void initStatusView(DmtStatusView view) {
                    Intrinsics.checkNotNullParameter(view, "view");
                }

                @Override // com.ss.android.ugc.aweme.detail.pocket.AbsPocketComponent, X.InterfaceC1696780u9B
                public final void mb(PocketRefreshLayout refreshLayout, FpsRecyclerView view, String label) {
                    Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(label, "label");
                }

                @Override // com.ss.android.ugc.aweme.detail.pocket.AbsPocketComponent, androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    super.onStateChanged(lifecycleOwner, event);
                }

                @Override // com.ss.android.ugc.aweme.detail.pocket.AbsPocketComponent, X.InterfaceC1696780u9B
                public final void scrollToTop() {
                }

                @Override // com.ss.android.ugc.aweme.detail.pocket.AbsPocketComponent
                public final C1697820uAr LIZLLL() {
                    return new C1697820uAr(this.a, this.f);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(this, new C781820Uev(0));
                    Intrinsics.checkNotNullParameter(this, "pocketContext");
                }

                @Override // com.ss.android.ugc.aweme.detail.pocket.AbsPocketComponent, X.InterfaceC1696780u9B
                public final void bx(InterfaceC1362450lRw listener) {
                    Intrinsics.checkNotNullParameter(listener, "listener");
                    this.f.remove(listener);
                }

                @Override // com.ss.android.ugc.aweme.detail.pocket.AbsPocketComponent, X.InterfaceC1696780u9B
                public final void qd1(InterfaceC1362450lRw listener) {
                    Intrinsics.checkNotNullParameter(listener, "listener");
                    if (!this.f.contains(listener)) {
                        this.f.add(listener);
                    }
                }
            };
        }
        return this.pocketComponent;
    }

    public boolean isShow() {
        Dialog dialog = getDialog();
        if (dialog != null) {
            return dialog.isShowing();
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        C1698200uBT.LIZJ("playlet", this.currentAweme, this.dialogShowType);
    }

    @Override // X.InterfaceC1696870u9K
    public SeriesViewModel getViewModel() {
        C857520Xdj c857520Xdj = C857520Xdj.LIZ;
        FragmentActivity pocketActivity = getPocketActivity();
        boolean zIsShareViewModel = isShareViewModel();
        c857520Xdj.getClass();
        return (SeriesViewModel) C857520Xdj.LJ(pocketActivity, null, zIsShareViewModel).get(SeriesViewModel.class);
    }

    private final void initArguments() {
        FeedParam feedParam;
        Bundle bundle = this.arguments;
        if (bundle != null) {
            Serializable serializable = bundle.getSerializable("feed_param");
            PlayletVideoParam playletVideoParam = null;
            if (serializable instanceof FeedParam) {
                feedParam = (FeedParam) serializable;
            } else {
                feedParam = null;
            }
            this.param = feedParam;
            Serializable serializable2 = bundle.getSerializable("playlet_video_list_params");
            if (serializable2 instanceof PlayletVideoParam) {
                playletVideoParam = (PlayletVideoParam) serializable2;
            }
            this.seriesParam = playletVideoParam;
            getViewModel().L0 = this.seriesParam;
        }
    }

    private final void resizeDialog() {
        VideoItemParams videoItemParamsInvoke;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) (ResUtil.INSTANCE.getScreenHeight() * 0.77d));
        View view = this.cacheView;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
        View view2 = this.cacheView;
        if (view2 != null) {
            view2.requestLayout();
        }
        SeriesDialogScale seriesDialogScale = this.seriesDialogScale;
        if (seriesDialogScale != null) {
            Function0<? extends VideoItemParams> function0 = this.videoItemParamsGetter;
            if (function0 != null) {
                videoItemParamsInvoke = function0.invoke();
            } else {
                videoItemParamsInvoke = null;
            }
            seriesDialogScale.LJ(videoItemParamsInvoke, getDialog());
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismissAllowingStateLoss() {
        SeriesDialogScale seriesDialogScale = this.seriesDialogScale;
        if (seriesDialogScale != null) {
            seriesDialogScale.LIZ(getDialog());
        }
        try {
            super.dismissAllowingStateLoss();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.poc.ly.ann62", "disall1sta1los", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("AnnieXSeriesPocket", O.C("dismissAllowingStateLoss fail reason: ", e.getMessage()));
        }
    }

    public boolean isShareViewModel() {
        String previousPage;
        FeedParam feedParam = this.param;
        String previousPage2 = null;
        if (feedParam != null) {
            previousPage = feedParam.getPreviousPage();
        } else {
            previousPage = null;
        }
        ALog.d("AnnieXSeriesPocket", String.valueOf(TextUtils.equals(previousPage, "playlet_detail")));
        FeedParam feedParam2 = this.param;
        if (feedParam2 != null) {
            previousPage2 = feedParam2.getPreviousPage();
        }
        return TextUtils.equals(previousPage2, "playlet_detail");
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onPageDestroyed() {
        try {
            AnnieXLynxView annieXLynxView = this.annieXView;
            if (annieXLynxView != null) {
                annieXLynxView.destroy();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.poc.ly.ann62", "onPageDestroyed", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("AnnieXSeriesPocket", "annieXView destory err : " + e.getStackTrace());
        }
        this.annieXView = null;
    }

    public AnnieXSeriesPocketDialog() {
        SeriesDialogScale seriesDialogScale;
        if (((Boolean) PlayletPanelScaleVideoExp.LIZ.getValue()).booleanValue() && !PlayletPerfDegradeExp.LIZ().LIZ()) {
            seriesDialogScale = new SeriesDialogScale();
            seriesDialogScale.LIZLLL = new ALambdaS864S0100000_33(this, 969);
        } else {
            seriesDialogScale = null;
        }
        this.seriesDialogScale = seriesDialogScale;
    }

    private final void initDialogWindow() {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        int screenHeight = UIUtils.getScreenHeight(getContext()) - UIUtils.getStatusBarHeight(getContext());
        Dialog dialog = getDialog();
        if (dialog != null) {
            window = dialog.getWindow();
        } else {
            window = null;
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setCanceledOnTouchOutside(true);
        }
        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null && viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.isAttachedToWindow()) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            if (screenHeight == 0) {
                screenHeight = -1;
            }
            window.setLayout(-1, screenHeight);
            window.setGravity(80);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = 80;
            window.setAttributes(attributes);
            window.setWindowAnimations(R.style.__res_0x7f120918);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161616"));
            NavigationBarUtil.navigationBarDark(window);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        AnnieXPocketRegister$registerJsb$1 annieXPocketRegister$registerJsb$1 = this.dialogRegister.LJFF;
        if (annieXPocketRegister$registerJsb$1 != null) {
            EventCenter.unregisterJsEventSubscriber("fetchSeriesPanelInitData", annieXPocketRegister$registerJsb$1);
            EventCenter.unregisterJsEventSubscriber("switchEpisode", annieXPocketRegister$registerJsb$1);
            EventCenter.unregisterJsEventSubscriber("collect", annieXPocketRegister$registerJsb$1);
            EventCenter.unregisterJsEventSubscriber("requestSeriesPanelData", annieXPocketRegister$registerJsb$1);
            EventCenter.unregisterJsEventSubscriber("dismissSeriesPanel", annieXPocketRegister$registerJsb$1);
            EventCenter.unregisterJsEventSubscriber("playlet_episode_panel_login", annieXPocketRegister$registerJsb$1);
            EventCenter.unregisterJsEventSubscriber("ent_bill_login_success", annieXPocketRegister$registerJsb$1);
            EventCenter.unregisterJsEventSubscriber("ent_bill_pay_status_change", annieXPocketRegister$registerJsb$1);
            EventCenter.unregisterJsEventSubscriber("gift_pay_status_change", annieXPocketRegister$registerJsb$1);
            EventCenter.unregisterJsEventSubscriber("jumpOrder", annieXPocketRegister$registerJsb$1);
        }
        C1697960uB5 c1697960uB5 = this.relatedRegister.LIZIZ;
        if (c1697960uB5 != null) {
            EventCenter.unregisterJsEventSubscriber("openPlatform.openAwemeInnerFeed", c1697960uB5);
        }
    }

    public final void onAnnieXFirstScreen() {
        String previousPage;
        if (this.outerActivity != null) {
            final AnnieXPocketRegister annieXPocketRegister = this.dialogRegister;
            Aweme aweme = this.currentAweme;
            FeedParam feedParam = this.param;
            PlayletVideoParam playletVideoParam = this.seriesParam;
            if (feedParam == null || (previousPage = feedParam.getPreviousPage()) == null) {
                previousPage = "";
            }
            AnnieXLynxView annieXLynxView = this.annieXView;
            FragmentActivity outerActivity = this.outerActivity;
            Intrinsics.checkNotNull(outerActivity);
            boolean zIsShareViewModel = isShareViewModel();
            annieXPocketRegister.getClass();
            Intrinsics.checkNotNullParameter(outerActivity, "outerActivity");
            annieXPocketRegister.LIZJ = annieXLynxView;
            annieXPocketRegister.LJIIIZ = feedParam;
            annieXPocketRegister.LJIIJ = playletVideoParam;
            annieXPocketRegister.LIZLLL = aweme;
            annieXPocketRegister.LJ = outerActivity;
            annieXPocketRegister.LJII = "playlet";
            annieXPocketRegister.LJI = this;
            annieXPocketRegister.LJIIIIZZ = previousPage;
            C857520Xdj.LIZ.getClass();
            SeriesViewModel seriesViewModel = (SeriesViewModel) C857520Xdj.LJ(outerActivity, null, zIsShareViewModel).get(SeriesViewModel.class);
            seriesViewModel.W.observe(outerActivity, new C0GZJ(new ALambdaS893S0100000_9(annieXPocketRegister, 262)));
            seriesViewModel.H0.observe(outerActivity, new C0GZJ(new ALambdaS893S0100000_9(annieXPocketRegister, 263)));
            seriesViewModel.ol1().observe(outerActivity, new C0GZJ(new ALambdaS506S0200000_33(annieXPocketRegister, seriesViewModel, 84)));
            seriesViewModel.y2.observe(outerActivity, new Observer() { // from class: com.ss.android.ugc.aweme.playlet.pocket.lynx.AnnieXPocketRegister$observeVMData$4
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass1(annieXPocketRegister, obj, null), 2, null);
                }

                @DebugMetadata(c = "com.ss.android.ugc.aweme.playlet.pocket.lynx.AnnieXPocketRegister$observeVMData$4$1", f = "AnnieXPocketRegister.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                /* renamed from: com.ss.android.ugc.aweme.playlet.pocket.lynx.AnnieXPocketRegister$observeVMData$4$1, reason: invalid class name */
                public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    public final /* synthetic */ Object $it;
                    public int label;
                    public final /* synthetic */ AnnieXPocketRegister this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass1(AnnieXPocketRegister annieXPocketRegister, Object obj, Continuation<? super AnonymousClass1> continuation) {
                        super(2, continuation);
                        this.this$0 = annieXPocketRegister;
                        this.$it = obj;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new AnonymousClass1(this.this$0, this.$it, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label == 0) {
                            ResultKt.throwOnFailure(obj);
                            AnnieXPocketRegister annieXPocketRegister = this.this$0;
                            HashMap map = new HashMap();
                            Object objEmptyMap = this.$it;
                            if (objEmptyMap == null) {
                                objEmptyMap = MapsKt__MapsKt.emptyMap();
                            }
                            map.put("marketingBarInfo", objEmptyMap);
                            annieXPocketRegister.LJII(map);
                            return Unit.INSTANCE;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
            });
            MutableLiveData<Boolean> mutableLiveData = BaseDataFlowViewModel.this.c;
            if (mutableLiveData != null) {
                FragmentActivity fragmentActivity = annieXPocketRegister.LJ;
                Intrinsics.checkNotNull(fragmentActivity);
                mutableLiveData.observe(fragmentActivity, new C0GZJ(new ALambdaS917S0100000_33(annieXPocketRegister, 583)));
            }
            NextLiveData<Boolean> nextLiveData = BaseDataFlowViewModel.this.j;
            if (nextLiveData != null) {
                FragmentActivity fragmentActivity2 = annieXPocketRegister.LJ;
                Intrinsics.checkNotNull(fragmentActivity2);
                nextLiveData.observe(fragmentActivity2, new C0GZJ(new ALambdaS917S0100000_33(annieXPocketRegister, 584)));
            }
            NextLiveData<Boolean> nextLiveData2 = BaseDataFlowViewModel.this.i;
            if (nextLiveData2 != null) {
                FragmentActivity fragmentActivity3 = annieXPocketRegister.LJ;
                Intrinsics.checkNotNull(fragmentActivity3);
                nextLiveData2.observe(fragmentActivity3, new C0GZJ(new ALambdaS917S0100000_33(annieXPocketRegister, 585)));
            }
            MutableLiveData<Boolean> mutableLiveData2 = BaseDataFlowViewModel.this.f;
            if (mutableLiveData2 != null) {
                FragmentActivity fragmentActivity4 = annieXPocketRegister.LJ;
                Intrinsics.checkNotNull(fragmentActivity4);
                mutableLiveData2.observe(fragmentActivity4, new C0GZJ(new ALambdaS917S0100000_33(annieXPocketRegister, 586)));
            }
            NextLiveData<Boolean> nextLiveData3 = BaseDataFlowViewModel.this.o;
            if (nextLiveData3 != null) {
                FragmentActivity fragmentActivity5 = annieXPocketRegister.LJ;
                Intrinsics.checkNotNull(fragmentActivity5);
                nextLiveData3.observe(fragmentActivity5, new C0GZJ(new ALambdaS917S0100000_33(annieXPocketRegister, 587)));
            }
            NextLiveData<Boolean> nextLiveData4 = BaseDataFlowViewModel.this.p;
            if (nextLiveData4 != null) {
                FragmentActivity fragmentActivity6 = annieXPocketRegister.LJ;
                Intrinsics.checkNotNull(fragmentActivity6);
                nextLiveData4.observe(fragmentActivity6, new C0GZJ(new ALambdaS917S0100000_33(annieXPocketRegister, 588)));
            }
            MutableLiveData<Boolean> mutableLiveData3 = BaseDataFlowViewModel.this.e;
            if (mutableLiveData3 != null) {
                FragmentActivity fragmentActivity7 = annieXPocketRegister.LJ;
                Intrinsics.checkNotNull(fragmentActivity7);
                mutableLiveData3.observe(fragmentActivity7, new C0GZJ(new ALambdaS917S0100000_33(annieXPocketRegister, 589)));
            }
            NextLiveData<Boolean> nextLiveData5 = BaseDataFlowViewModel.this.n;
            if (nextLiveData5 != null) {
                FragmentActivity fragmentActivity8 = annieXPocketRegister.LJ;
                Intrinsics.checkNotNull(fragmentActivity8);
                nextLiveData5.observe(fragmentActivity8, new C0GZJ(new ALambdaS917S0100000_33(annieXPocketRegister, 590)));
            }
            NextLiveData<Boolean> nextLiveData6 = BaseDataFlowViewModel.this.f10125m;
            if (nextLiveData6 != null) {
                FragmentActivity fragmentActivity9 = annieXPocketRegister.LJ;
                Intrinsics.checkNotNull(fragmentActivity9);
                nextLiveData6.observe(fragmentActivity9, new C0GZJ(new ALambdaS917S0100000_33(annieXPocketRegister, 591)));
            }
            annieXPocketRegister.LIZ(seriesViewModel);
            C1698070uBG c1698070uBG = this.relatedRegister;
            c1698070uBG.getClass();
            c1698070uBG.LIZ = this;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void initAnnieXView() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 593
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.pocket.lynx.AnnieXSeriesPocketDialog.initAnnieXView():void");
    }

    public final void setMBehavior(BottomSheetBehavior<View> bottomSheetBehavior) {
        this.mBehavior = bottomSheetBehavior;
    }

    public final void setOuterActivity(FragmentActivity fragmentActivity) {
        this.outerActivity = fragmentActivity;
    }

    public final void setVideoItemParamsGetter(Function0<? extends VideoItemParams> function0) {
        this.videoItemParamsGetter = function0;
    }

    @Override // X.InterfaceC1341470ku6
    public void onCollectFailed(Exception exc) {
        this.mHasCollected = !this.mHasCollected;
        this.mCollectedSeriesId = "";
    }

    @Override // X.InterfaceC1341470ku6
    public void onCollectSuccess(BaseResponse baseResponse) {
        EventBusWrapper.post(new C1696630u8w(this.mCollectedSeriesId, this.mHasCollected ? 1 : 0, true));
    }

    @Override // X.InterfaceC1696360u8V
    public void removeOnDialogAppearanceCallback(InterfaceC1698140uBN callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ArrayList<InterfaceC1698140uBN> arrayList = this.mDialogAppearanceCallbackLists;
        if (arrayList != null) {
            arrayList.remove(callback);
        }
    }

    @Override // X.InterfaceC1696360u8V
    public void addOnDialogAppearanceCallback(InterfaceC1698140uBN callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.mDialogAppearanceCallbackLists == null) {
            this.mDialogAppearanceCallbackLists = new ArrayList<>();
        }
        ArrayList<InterfaceC1698140uBN> arrayList = this.mDialogAppearanceCallbackLists;
        if (arrayList != null) {
            arrayList.add(callback);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        SeriesDialogScale seriesDialogScale = this.seriesDialogScale;
        if (seriesDialogScale != null) {
            seriesDialogScale.LIZ(getDialog());
        }
        super.onCancel(dialog);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        this.configChanged = true;
        resizeDialog();
        dismissAllowingStateLoss();
    }

    @Override // com.ss.android.ugc.aweme.playlet.pocket.lynx.PocketBottomSheetDialogFragment, com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Context contextRequireContext = this.outerActivity;
        if (contextRequireContext == null) {
            contextRequireContext = requireContext();
        }
        return new PocketBottomSheetDialog(contextRequireContext, getTheme());
    }

    @Override // X.InterfaceC1696360u8V
    public void updateCurrentAweme(Aweme aweme) {
        SeriesDialogScale seriesDialogScale;
        updateAweme(aweme, false);
        if (isAdded() && (seriesDialogScale = this.seriesDialogScale) != null) {
            seriesDialogScale.LJFF(getDialog(), this.videoItemParamsGetter);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        Lifecycle lifecycle;
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f1209f2);
        initArguments();
        Lifecycle lifecycle2 = getLifecycle();
        InterfaceC1696780u9B<Aweme, SeriesFlowDataSet, SeriesViewModel> pocketComponent = getPocketComponent();
        Intrinsics.checkNotNull(pocketComponent);
        lifecycle2.addObserver(pocketComponent);
        FragmentActivity fragmentActivity = this.outerActivity;
        if (fragmentActivity != null && (lifecycle = fragmentActivity.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        CopyOnWriteArrayList<C1698260uBZ> copyOnWriteArrayList;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        AnnieXLynxView annieXLynxView = this.annieXView;
        if (annieXLynxView != null) {
            annieXLynxView.onHide();
        }
        AnnieXPocketRegister annieXPocketRegister = this.dialogRegister;
        if (annieXPocketRegister != null && (copyOnWriteArrayList = annieXPocketRegister.LJIILIIL) != null) {
            copyOnWriteArrayList.clear();
        }
        ArrayList<InterfaceC1698140uBN> arrayList = this.mDialogAppearanceCallbackLists;
        if (arrayList != null) {
            Iterator<InterfaceC1698140uBN> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().onDialogEvent(false);
            }
        }
    }

    @Override // X.InterfaceC1698100uBJ
    public void switchEpisode(final Aweme aweme) {
        Long lValueOf;
        AbsPocketComponent absPocketComponent;
        SeriesStructV2 seriesStructV2;
        SeriesStatsStruct seriesStatsStruct;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("切换选集");
        ArrayList<InterfaceC1362450lRw> arrayList = null;
        if (aweme != null && (seriesStructV2 = aweme.seriesInfo) != null && (seriesStatsStruct = seriesStructV2.stats) != null) {
            lValueOf = Long.valueOf(seriesStatsStruct.currentEpisode);
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        ALog.d("AnnieXPocketRegister", StringBuilderCache.release(sb));
        InterfaceC1696780u9B<Aweme, SeriesFlowDataSet, SeriesViewModel> interfaceC1696780u9B = this.pocketComponent;
        if (interfaceC1696780u9B == null || !(interfaceC1696780u9B instanceof C1698220uBV)) {
            ALog.d("AnnieXPocketRegister", "pocketComponent类型错误 或为空");
        }
        InterfaceC1696780u9B<Aweme, SeriesFlowDataSet, SeriesViewModel> interfaceC1696780u9B2 = this.pocketComponent;
        if ((interfaceC1696780u9B2 instanceof C1698220uBV) && (absPocketComponent = (AbsPocketComponent) interfaceC1696780u9B2) != null) {
            arrayList = absPocketComponent.f;
        }
        if (CollectionUtils.isEmpty(arrayList)) {
            ALog.d("AnnieXPocketRegister", "切换选集绑定点击事件为空");
        }
        ThreadUtils.LIZJ(new Runnable() { // from class: X.0uBU
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AbsPocketComponent absPocketComponent2;
                ArrayList<InterfaceC1362450lRw> arrayList2;
                boolean z;
                AnnieXSeriesPocketDialog annieXSeriesPocketDialog = this.a;
                InterfaceC1696780u9B<Aweme, SeriesFlowDataSet, SeriesViewModel> interfaceC1696780u9B3 = annieXSeriesPocketDialog.pocketComponent;
                if ((interfaceC1696780u9B3 instanceof C1698220uBV) && (absPocketComponent2 = (AbsPocketComponent) interfaceC1696780u9B3) != null && (arrayList2 = absPocketComponent2.f) != null) {
                    Aweme aweme2 = aweme;
                    Iterator<InterfaceC1362450lRw> it = arrayList2.iterator();
                    while (it.hasNext()) {
                        InterfaceC1362450lRw next = it.next();
                        if (aweme2 != null && annieXSeriesPocketDialog.annieXView != null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("currentAweme is null:");
                            if (annieXSeriesPocketDialog.currentAweme == null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            sb2.append(z);
                            ALog.d("AnnieXPocketRegister", StringBuilderCache.release(sb2));
                            AnnieXLynxView annieXLynxView = annieXSeriesPocketDialog.annieXView;
                            Intrinsics.checkNotNull(annieXLynxView);
                            next.VN(annieXLynxView, aweme2, "AnnieXSeriesPocket", null, annieXSeriesPocketDialog.currentAweme);
                        }
                    }
                }
            }
        });
    }

    public final void onBottomSheetSlide(View view, float f) {
        SeriesDialogScale seriesDialogScale = this.seriesDialogScale;
        if (seriesDialogScale != null) {
            seriesDialogScale.LIZLLL(f);
        }
    }

    public final void onBottomSheetStateChanged(View view, int i) {
        if (i == 5) {
            SeriesDialogScale seriesDialogScale = this.seriesDialogScale;
            if (seriesDialogScale != null) {
                seriesDialogScale.LJ = true;
            }
            dismissAllowingStateLoss();
        }
    }

    private final void updateAweme(Aweme aweme, boolean z) {
        if (this.outerActivity != null) {
            if (aweme != null && aweme.isAd()) {
                return;
            }
            this.currentAweme = aweme;
            this.dialogRegister.LJIIIZ(aweme, getPocketActivity(), isShareViewModel(), z);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        VideoItemParams videoItemParamsInvoke;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.collectPresenter.LJJ(this);
        initDialogWindow();
        SeriesDialogScale seriesDialogScale = this.seriesDialogScale;
        if (seriesDialogScale != null) {
            Function0<? extends VideoItemParams> function0 = this.videoItemParamsGetter;
            if (function0 != null) {
                videoItemParamsInvoke = function0.invoke();
            } else {
                videoItemParamsInvoke = null;
            }
            seriesDialogScale.LJ(videoItemParamsInvoke, getDialog());
        }
    }

    @Override // X.InterfaceC1696360u8V
    public void show(final FragmentManager fragmentManager, final PocketDialogShowType type) throws JSONException {
        AnnieXLynxModel annieXLynxModel;
        AnnieXLynxView annieXLynxView;
        AnnieXLynxView annieXLynxView2;
        Intrinsics.checkNotNullParameter(type, "type");
        if (fragmentManager != null && !isStateSaved() && !isDetached()) {
            FragmentActivity activity = getActivity();
            if (activity != null && activity.isFinishing()) {
                return;
            }
            if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "AnnieXSeriesPocketDialog_show");
                transmitHandler.post(new Runnable() { // from class: X.0uBb
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        this.a.show(fragmentManager, type);
                    }
                });
                return;
            }
            if (fragmentManager.isDestroyed() || fragmentManager.isStateSaved()) {
                return;
            }
            try {
                this.dialogShowType = type;
                this.dialogRegister.LJIIL = type;
                FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
                fragmentTransactionBeginTransaction.remove(this);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                fragmentManager.executePendingTransactions();
                show(fragmentManager, "AnnieXSeriesPocket");
                ArrayList<InterfaceC1698140uBN> arrayList = this.mDialogAppearanceCallbackLists;
                if (arrayList != null) {
                    Iterator<InterfaceC1698140uBN> it = arrayList.iterator();
                    while (it.hasNext()) {
                        it.next().onDialogEvent(true);
                    }
                }
                if (this.configChanged) {
                    resizeDialog();
                }
                if (this.onFirstScreen && (annieXLynxView2 = this.annieXView) != null) {
                    annieXLynxView2.onShow();
                }
                C0OEC c0oec = this.annieXLoadResult;
                if (c0oec == null || (annieXLynxModel = c0oec.LIZIZ) == null || (annieXLynxView = c0oec.LIZ) == null) {
                    return;
                }
                annieXLynxView.markOpenTime(annieXLynxModel, Long.valueOf(System.currentTimeMillis()));
            } catch (IllegalStateException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.poc.ly.ann62", "s", "java/lang/IllegalStateException", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("dialog show exception ");
                sb.append(e.getMessage());
                ALog.i("AnnieXSeriesPocket", StringBuilderCache.release(sb));
            }
        }
    }

    @Override // X.InterfaceC1696360u8V
    public void show(FragmentManager fragmentManager, Aweme aweme, PocketDialogShowType type) throws JSONException {
        Intrinsics.checkNotNullParameter(type, "type");
        show(fragmentManager, type);
        updateAweme(aweme, true);
    }

    @Override // X.InterfaceC1698100uBJ
    public void switchRelatedItem(final String str, final String seriesId, final int i) {
        Intrinsics.checkNotNullParameter(seriesId, "seriesId");
        ThreadUtils.LIZJ(new Runnable() { // from class: X.0uBM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AbsPocketComponent absPocketComponent;
                ArrayList<InterfaceC1698120uBL> arrayList;
                InterfaceC1696780u9B<Aweme, SeriesFlowDataSet, SeriesViewModel> interfaceC1696780u9B = this.a.pocketComponent;
                if ((interfaceC1696780u9B instanceof AbsPocketComponent) && (absPocketComponent = (AbsPocketComponent) interfaceC1696780u9B) != null && (arrayList = absPocketComponent.g) != null) {
                    String str2 = str;
                    String str3 = seriesId;
                    int i2 = i;
                    Iterator<InterfaceC1698120uBL> it = arrayList.iterator();
                    while (it.hasNext()) {
                        it.next().LJZI(i2, str2, str3);
                    }
                }
            }
        });
    }

    @Override // X.InterfaceC1698100uBJ
    public void collectSeries(int i, String str, int i2) {
        boolean z;
        int i3 = 1;
        if (i2 != 0) {
            z = true;
        } else {
            z = false;
        }
        this.mHasCollected = z;
        this.mCollectedSeriesId = str;
        CollectActionPresenter collectActionPresenter = this.collectPresenter;
        Object[] objArr = new Object[3];
        objArr[0] = Integer.valueOf(i);
        objArr[1] = str;
        if (i2 == 0) {
            i3 = 0;
        }
        objArr[2] = Integer.valueOf(i3);
        collectActionPresenter.sendRequest(objArr);
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [com.bytedance.ies.xbridge.event.JsEventSubscriber, com.ss.android.ugc.aweme.playlet.pocket.lynx.AnnieXPocketRegister$registerJsb$1] */
    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws JSONException {
        ViewParent parent;
        ViewGroup viewGroup2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (this.cacheView == null) {
            this.cacheView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d025e, viewGroup, false);
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, (int) (ResUtil.INSTANCE.getScreenHeight() * 0.77d));
            View view = this.cacheView;
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            }
        }
        View view2 = this.cacheView;
        FrameLayout frameLayout = null;
        if (view2 != null && view2.getParent() != null) {
            View view3 = this.cacheView;
            if (view3 != null) {
                parent = view3.getParent();
            } else {
                parent = null;
            }
            if ((parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, this.cacheView);
            }
        }
        View view4 = this.cacheView;
        if (view4 != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.fxm);
        }
        this.containerView = frameLayout;
        initDialogBehavior();
        final AnnieXPocketRegister annieXPocketRegister = this.dialogRegister;
        if (annieXPocketRegister != null) {
            final SeriesViewModel viewModel = getViewModel();
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            ?? r1 = new JsEventSubscriber() { // from class: com.ss.android.ugc.aweme.playlet.pocket.lynx.AnnieXPocketRegister$registerJsb$1
                /* JADX WARN: Removed duplicated region for block: B:236:0x03be  */
                /* JADX WARN: Removed duplicated region for block: B:239:0x03d2  */
                /* JADX WARN: Removed duplicated region for block: B:23:0x0078  */
                /* JADX WARN: Removed duplicated region for block: B:253:0x042e  */
                /* JADX WARN: Removed duplicated region for block: B:254:0x0430  */
                /* JADX WARN: Removed duplicated region for block: B:255:0x0432  */
                /* JADX WARN: Removed duplicated region for block: B:256:0x0435  */
                /* JADX WARN: Removed duplicated region for block: B:259:0x0441 A[PHI: r20
                  0x0441: PHI (r20v5 java.lang.String) = (r20v0 java.lang.String), (r20v7 java.lang.String) binds: [B:257:0x043d, B:226:0x0398] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:58:0x013d A[PHI: r10
                  0x013d: PHI (r10v9 X.0uBX) = (r10v8 X.0uBX), (r10v11 X.0uBX) binds: [B:57:0x013c, B:22:0x0076] A[DONT_GENERATE, DONT_INLINE]] */
                @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public void onReceiveJsEvent(com.bytedance.ies.xbridge.event.Js2NativeEvent r40) {
                    /*
                        Method dump skipped, instructions count: 1378
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.pocket.lynx.AnnieXPocketRegister$registerJsb$1.onReceiveJsEvent(com.bytedance.ies.xbridge.event.Js2NativeEvent):void");
                }
            };
            annieXPocketRegister.LJFF = r1;
            EventCenter.registerJsEventSubscriber("fetchSeriesPanelInitData", r1);
            EventCenter.registerJsEventSubscriber("switchEpisode", r1);
            EventCenter.registerJsEventSubscriber("collect", r1);
            EventCenter.registerJsEventSubscriber("requestSeriesPanelData", r1);
            EventCenter.registerJsEventSubscriber("dismissSeriesPanel", r1);
            EventCenter.registerJsEventSubscriber("playlet_episode_panel_login", r1);
            EventCenter.registerJsEventSubscriber("ent_bill_login_success", r1);
            EventCenter.registerJsEventSubscriber("ent_bill_pay_status_change", r1);
            EventCenter.registerJsEventSubscriber("gift_pay_status_change", r1);
            EventCenter.registerJsEventSubscriber("jumpOrder", r1);
        }
        C1698070uBG c1698070uBG = this.relatedRegister;
        SeriesViewModel viewModel2 = getViewModel();
        c1698070uBG.getClass();
        Intrinsics.checkNotNullParameter(viewModel2, "viewModel");
        C1697960uB5 c1697960uB5 = new C1697960uB5(c1698070uBG, viewModel2);
        c1698070uBG.LIZIZ = c1697960uB5;
        EventCenter.registerJsEventSubscriber("openPlatform.openAwemeInnerFeed", c1697960uB5);
        initAnnieXView();
        return this.cacheView;
    }
}
