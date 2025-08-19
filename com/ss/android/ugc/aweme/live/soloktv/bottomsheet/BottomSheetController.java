package com.ss.android.ugc.aweme.live.soloktv.bottomsheet;

import X.C0MEZ;
import X.C1342980kwX;
import X.C16EX;
import X.C1ESG;
import X.InterfaceC1342460kvh;
import X.InterfaceC1343020kwb;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.widget.bottomsheet.core.BottomSheetConfigure;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.live.soloktv.bottomsheet.BottomSheetController;
import com.ss.android.ugc.aweme.live_ad.utils.LiveAdUtilsKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public final class BottomSheetController implements AppBarLayout.OnOffsetChangedListener, C0MEZ, ByteXGenericLifecycleObserver {
    public static final /* synthetic */ int s = 0;
    public final Fragment a;
    public final InterfaceC1343020kwb b;
    public boolean c;
    public int d;
    public int e;
    public View f;
    public View g;
    public int h;
    public float i;
    public final String j;
    public final String k;
    public final String l;

    /* renamed from: m, reason: collision with root package name */
    public final String f11058m;
    public boolean n;
    public boolean o;
    public int p;
    public InterfaceC1342460kvh q;
    public final C1342980kwX r;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_START) {
            onCreate();
        } else if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    private final void onCreate() {
        EventBusWrapper.register(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    private final void onDestroy() {
        EventBusWrapper.unregister(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    private final void onResume() {
        TimonTransmit.android_view_View_post(this.b.D2(), new Runnable() { // from class: X.0kwa
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BottomSheetController bottomSheetController = this.a;
                int i = bottomSheetController.p;
                if (i == 0) {
                    if (bottomSheetController.n) {
                        return;
                    }
                } else if (i != 1) {
                    return;
                }
                ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJIIIZ();
            }
        });
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        Lifecycle lifecycle = this.a.getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        return lifecycle;
    }

    public final InterfaceC1342460kvh LIZ() {
        InterfaceC1342460kvh interfaceC1342460kvh = this.q;
        if (interfaceC1342460kvh != null) {
            return interfaceC1342460kvh;
        }
        if (this.a.getParentFragment() instanceof InterfaceC1342460kvh) {
            ActivityResultCaller parentFragment = this.a.getParentFragment();
            Intrinsics.checkNotNull(parentFragment, "null cannot be cast to non-null type com.ss.android.ugc.aweme.live.soloktv.bottomsheet.IBottomSheetPanelFragment");
            this.q = (InterfaceC1342460kvh) parentFragment;
        }
        return this.q;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onPublishMessage(C16EX status) {
        Intrinsics.checkNotNullParameter(status, "status");
        if (status.LIZ == 2) {
            try {
                InterfaceC1342460kvh interfaceC1342460kvhLIZ = LIZ();
                if (interfaceC1342460kvhLIZ != null) {
                    interfaceC1342460kvhLIZ.hide();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.sol.bot2.bot38", "opubme", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0kwX] */
    public BottomSheetController(BottomSheetSoloKtvDetailFragment target, BottomSheetSoloKtvDetailFragment bottomSheetDetailView) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(bottomSheetDetailView, "bottomSheetDetailView");
        this.a = target;
        this.b = bottomSheetDetailView;
        target.getLifecycle().addObserver(this);
        this.c = true;
        this.i = 0.7f;
        this.j = "";
        this.k = "";
        this.l = "";
        this.f11058m = "";
        this.n = true;
        this.r = new C1ESG() { // from class: X.0kwX
            @Override // X.C1ESG
            public final void onShow() {
            }

            @Override // X.C1ESG
            public final void LIZIZ() {
                BottomSheetController bottomSheetController = this.LIZ;
                bottomSheetController.p = 0;
                if (!bottomSheetController.o) {
                    bottomSheetController.n = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying();
                    this.LIZ.o = true;
                }
            }

            @Override // X.C1ESG
            public final void LIZ() {
                String str;
                if (StringUtilsKt.isNonNullOrEmpty(this.LIZ.l)) {
                    str = this.LIZ.l;
                } else {
                    this.LIZ.b.LLJZIJLIL();
                    str = "";
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("anchor_type", this.LIZ.j);
                eventMapBuilderNewBuilder.appendParam("enter_from", this.LIZ.f11058m);
                eventMapBuilderNewBuilder.appendParam(this.LIZ.k, str);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("slide_up_anchor_layer", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.live.soloktv.bottomsheet.BottomSheetController", "com.ss.android.ugc.aweme.live.soloktv.bottomsheet.BottomSheetController$stateChangeListener$1", "onExpend", "()V", "0");
                if (this.LIZ.n) {
                    ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJIIIZ();
                }
                this.LIZ.p = 1;
            }

            @Override // X.C1ESG
            public final void onDismiss(String closeType) {
                String str;
                Intrinsics.checkNotNullParameter(closeType, "closeType");
                if (this.LIZ.n) {
                    ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).resumePlay();
                }
                if (StringUtilsKt.isNonNullOrEmpty(this.LIZ.l)) {
                    str = this.LIZ.l;
                } else {
                    this.LIZ.b.LLJZIJLIL();
                    str = "";
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("anchor_type", this.LIZ.j);
                eventMapBuilderNewBuilder.appendParam("enter_from", this.LIZ.f11058m);
                eventMapBuilderNewBuilder.appendParam(this.LIZ.k, str);
                eventMapBuilderNewBuilder.appendParam("enter_method", closeType);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("close_anchor_layer", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.live.soloktv.bottomsheet.BottomSheetController", "com.ss.android.ugc.aweme.live.soloktv.bottomsheet.BottomSheetController$stateChangeListener$1", "onDismiss", "(Ljava/lang/String;)V", "0");
            }

            @Override // X.C1ESG
            public final void LIZLLL(float f) {
                BottomSheetController bottomSheetController = this.LIZ;
                if (f <= 0.0f) {
                    bottomSheetController.getClass();
                } else {
                    View view = bottomSheetController.f;
                    if (view != null) {
                        int screenHeight = (int) (ScreenUtils.getScreenHeight(view.getContext()) * f * (1 - bottomSheetController.i) * 0.3f);
                        C2054807uZ.LIZ((bottomSheetController.d + screenHeight) - LiveAdUtilsKt.LIZJ(bottomSheetController.a.requireContext(), 28.0f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_empty));
                        C2054807uZ.LIZ(bottomSheetController.d + screenHeight, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bl9));
                    }
                }
                BottomSheetController bottomSheetController2 = this.LIZ;
                if (f <= 0.0f) {
                    bottomSheetController2.getClass();
                    return;
                }
                View view2 = bottomSheetController2.g;
                if (view2 == null) {
                    return;
                }
                C2054807uZ.LIZ(bottomSheetController2.e + ((int) ((((f * ScreenUtils.getScreenHeight(view2.getContext())) * (1 - bottomSheetController2.i)) - LiveAdUtilsKt.LIZJ(bottomSheetController2.a.requireContext(), 28.0f)) * 0.5f)), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.tv_title));
            }
        };
    }

    @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
    public final void onOffsetChanged(AppBarLayout appBarLayout, int i) {
        boolean z;
        boolean z2;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        int i2 = -i;
        View viewD2 = this.b.D2();
        View viewH = this.b.H();
        int height = viewD2.getHeight();
        int height2 = (height - viewH.getHeight()) - LiveAdUtilsKt.LIZJ(this.a.requireContext(), 16.0f);
        if (i2 > this.h) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            if (i2 > height2) {
                float fLIZJ = (i2 - height2) / LiveAdUtilsKt.LIZJ(this.a.requireContext(), 16.0f);
                if (fLIZJ > 1.0f) {
                    fLIZJ = 1.0f;
                }
                viewH.setAlpha(fLIZJ);
                viewD2.setAlpha(1.0f - fLIZJ);
                if (fLIZJ > 0.0f) {
                    viewH.setVisibility(0);
                }
            }
        } else {
            if (i2 < height - viewH.getHeight()) {
                float fLIZJ2 = (r8 - i2) / LiveAdUtilsKt.LIZJ(this.a.requireContext(), 16.0f);
                if (fLIZJ2 > 1.0f) {
                    fLIZJ2 = 1.0f;
                }
                viewD2.setAlpha(fLIZJ2);
                viewH.setAlpha(1.0f - fLIZJ2);
                if (fLIZJ2 >= 1.0f) {
                    viewH.setVisibility(4);
                }
            }
        }
        this.h = i2;
    }

    @Override // X.C0MEZ
    public final DmtStatusView.Builder pa(String str, String str2, Function0<Unit> onRetry) {
        final Float fValueOf;
        final Float fValueOf2;
        BottomSheetConfigure bottomSheetConfigureBottomSheetConfig;
        BottomSheetConfigure bottomSheetConfigureBottomSheetConfig2;
        Intrinsics.checkNotNullParameter(onRetry, "onRetry");
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(this.a.getContext());
        final Context context = this.a.getContext();
        Intrinsics.checkNotNull(context);
        InterfaceC1342460kvh interfaceC1342460kvhLIZ = LIZ();
        if (interfaceC1342460kvhLIZ != null && (bottomSheetConfigureBottomSheetConfig2 = interfaceC1342460kvhLIZ.bottomSheetConfig()) != null) {
            fValueOf = Float.valueOf(bottomSheetConfigureBottomSheetConfig2.getPeekHeightRatio());
        } else {
            fValueOf = null;
        }
        ALambdaS888S0100000_4 aLambdaS888S0100000_4 = new ALambdaS888S0100000_4(onRetry, (Function0<Unit>) 312);
        final View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2220, (ViewGroup) null);
        this.f = viewInflate;
        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.iv_empty)).setImageDrawable(ThemeHelperKt.getLightDrawable(context, R.drawable.__res_0x7f0840bf));
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tv_title)).setText(context.getString(R.string.__res_0x7f11b48d));
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tv_desc)).setText(context.getString(R.string.__res_0x7f11b489));
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.bl9)).setText(context.getString(R.string.__res_0x7f11b495));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.bl9), new ACListenerS40S0100000_2(aLambdaS888S0100000_4, (Function1<? super View, Unit>) 3052));
        TimonTransmit.android_view_View_post(viewInflate, new Runnable() { // from class: X.0kwZ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                float fFloatValue;
                BottomSheetController bottomSheetController = this.a;
                Float f = fValueOf;
                if (f != null) {
                    fFloatValue = f.floatValue();
                } else {
                    fFloatValue = bottomSheetController.i;
                }
                bottomSheetController.i = fFloatValue;
                this.a.d = (int) ((((((((int) (ScreenUtils.getScreenHeight(context) * this.a.i)) - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.iv_empty).getHeight()) - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tv_title).getHeight()) - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tv_desc).getHeight()) - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.bl9).getHeight()) - LiveAdUtilsKt.LIZJ(this.a.a.requireContext(), 44.0f)) * 0.3f);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.iv_empty);
                BottomSheetController bottomSheetController2 = this.a;
                C2054807uZ.LIZ(bottomSheetController2.d - LiveAdUtilsKt.LIZJ(bottomSheetController2.a.requireContext(), 28.0f), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                C2054807uZ.LIZ(this.a.d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.bl9));
            }
        });
        Intrinsics.checkNotNullExpressionValue(viewInflate, "apply(...)");
        builderCreateDefaultBuilder.setErrorView(viewInflate);
        if (StringUtilsKt.isNonNullOrEmpty(str)) {
            final Context context2 = this.a.getContext();
            Intrinsics.checkNotNull(context2);
            InterfaceC1342460kvh interfaceC1342460kvhLIZ2 = LIZ();
            if (interfaceC1342460kvhLIZ2 != null && (bottomSheetConfigureBottomSheetConfig = interfaceC1342460kvhLIZ2.bottomSheetConfig()) != null) {
                fValueOf2 = Float.valueOf(bottomSheetConfigureBottomSheetConfig.getPeekHeightRatio());
            } else {
                fValueOf2 = null;
            }
            if (str == null) {
                str = "";
            }
            if (str2 == null) {
                str2 = "";
            }
            final View viewInflate2 = LayoutInflater.from(context2).inflate(R.layout.__res_0x7f0d221f, (ViewGroup) null);
            this.g = viewInflate2;
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id.tv_title)).setText(str);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id.tv_desc)).setText(str2);
            TimonTransmit.android_view_View_post(viewInflate2, new Runnable() { // from class: X.0kwY
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    float fFloatValue;
                    BottomSheetController bottomSheetController = this.a;
                    Float f = fValueOf2;
                    if (f != null) {
                        fFloatValue = f.floatValue();
                    } else {
                        fFloatValue = bottomSheetController.i;
                    }
                    bottomSheetController.i = fFloatValue;
                    this.a.e = (int) (((((ScreenUtils.getScreenHeight(context2) * this.a.i) - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id.tv_title).getHeight()) - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id.tv_desc).getHeight()) - LiveAdUtilsKt.LIZJ(this.a.a.requireContext(), 12.0f)) * 0.5d);
                    C2054807uZ.LIZ(this.a.e, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id.tv_title));
                }
            });
            Intrinsics.checkNotNullExpressionValue(viewInflate2, "apply(...)");
            builderCreateDefaultBuilder.setEmptyView(viewInflate2);
        }
        Intrinsics.checkNotNull(builderCreateDefaultBuilder);
        return builderCreateDefaultBuilder;
    }
}
