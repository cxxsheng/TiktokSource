package com.minigame.merge.miniapp.game.directplay;

import X.ActivityC489520J1n;
import X.C040W;
import X.C0J2N;
import X.C0J3W;
import X.C0J5D;
import X.C0J5K;
import X.C0XNL;
import X.C1465405hh;
import X.C1783250wOe;
import X.C305640Brj;
import X.C482810Ipo;
import X.C489910J3a;
import X.C496360JRv;
import X.C496460JSf;
import android.app.Activity;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.EditText;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.minigame.merge.app.minigame.basic.titlebar.MiniGameTitleBarKt;
import com.bytedance.minigame.merge.appbase.titlebar.AbsBdpTitleBar;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.minigame.merge.launch.ui.MiniGameLaunchViewService;
import com.minigame.merge.miniapp.ad.GameAdManagerService;
import com.minigame.merge.miniapp.business.ui.BdpTitleBarService;
import com.minigame.merge.miniapp.component.game.GameBannerManager;
import com.minigame.merge.miniapp.component.game.GameButtonManager;
import com.minigame.merge.miniapp.experiment.MiniGameUIExperiment;
import com.minigame.merge.miniapp.game.directplay.MiniGameView;
import com.minigame.merge.miniapp.jsbridge.JscCoreService;
import com.minigame.merge.miniapp.jsbridge.TMGRuntime;
import com.minigame.merge.miniapp.keyboarddetect.KeyBoardHeightService;
import com.minigame.merge.miniapp.page.MiniAnchorView;
import com.minigame.merge.miniapp.pkg.PkgSources;
import com.minigame.merge.miniapp.view.TouchDetectFrameLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.tt.miniapp.debug.remote.RemoteDebugStatusView;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.launch.MiniAppLaunchConfig;
import com.tt.miniapphost.AppBrandLogger;
import defpackage.v2;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MiniGameView extends TouchDetectFrameLayout {
    public final BdpAppContext a;
    public final Lazy b;
    public C489910J3a c;
    public View d;
    public FrameLayout e;
    public C1465405hh f;
    public C305640Brj g;
    public RemoteDebugStatusView h;
    public AbsBdpTitleBar i;
    public MiniAnchorView j;
    public C040W k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f8304m;
    public volatile boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public int r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public final C0J2N f8305t;
    public TMGRuntime u;
    public boolean v;

    public final BdpAppContext getAppContext() {
        return this.a;
    }

    public final FrameLayout getBannerAdContainer() {
        return this.e;
    }

    public final String getMStarkTrace() {
        return this.s;
    }

    public final C040W getPlayableCountDownView() {
        return this.k;
    }

    private final TextWatcher getTextWatcher() {
        return new TextWatcher() { // from class: X.0J2F
            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable s) {
                Intrinsics.checkNotNullParameter(s, "s");
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence s, int i, int i2, int i3) {
                Intrinsics.checkNotNullParameter(s, "s");
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence s, int i, int i2, int i3) throws JSONException {
                Editable text;
                EditText editText;
                Intrinsics.checkNotNullParameter(s, "s");
                JSONObject jSONObject = new JSONObject();
                try {
                    C489910J3a c489910J3a = this.a.c;
                    if (c489910J3a != null && (editText = c489910J3a.a) != null) {
                        text = editText.getText();
                    } else {
                        text = null;
                    }
                    jSONObject.put("value", String.valueOf(text));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.dir.MiniGameView$getTextWatcher$1", "otecha1", "org/json/JSONException", ProfileManager.VERSION);
                    AppBrandLogger.stacktrace(6, "MiniGameView", e.getStackTrace());
                }
                ((JsRuntimeService) this.a.getAppContext().getService(JsRuntimeService.class)).sendMsgToJsCore("onKeyboardInput", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            }
        };
    }

    public final C1465405hh getBannerParent() {
        C1465405hh c1465405hh = this.f;
        if (c1465405hh != null) {
            return c1465405hh;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bannerParent");
        return null;
    }

    public final C0J5K getRootLayout() {
        return (C0J5K) this.b.getValue();
    }

    private final MiniAppLaunchConfig getLaunchConfig() {
        MiniAppLaunchConfig miniAppLaunchConfig = ((MiniAppStatusService) this.a.getService(MiniAppStatusService.class)).getMiniAppLaunchConfig();
        Intrinsics.checkNotNullExpressionValue(miniAppLaunchConfig, "appContext.getService(Mi…java).miniAppLaunchConfig");
        return miniAppLaunchConfig;
    }

    public final void LJ() {
        if (this.l) {
            return;
        }
        this.l = true;
        ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4l2_res_0x7f0ac68d);
        if (viewStub != null) {
            viewStub.setLayoutResource(R.layout.__res_0x7f0d258c);
            View viewInflate = viewStub.inflate();
            Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type com.minigame.merge.miniapp.page.MiniAnchorView");
            MiniAnchorView miniAnchorView = (MiniAnchorView) viewInflate;
            this.j = miniAnchorView;
            if (miniAnchorView != null) {
                miniAnchorView.setAppContext(this.a);
                miniAnchorView.LJI();
            }
        }
    }

    public final void LIZLLL() {
        EditText editText;
        EditText editText2;
        C489910J3a c489910J3a = this.c;
        if (c489910J3a != null && c489910J3a.getVisibility() == 8) {
            return;
        }
        C489910J3a c489910J3a2 = this.c;
        Editable text = null;
        if (c489910J3a2 != null) {
            editText = c489910J3a2.a;
        } else {
            editText = null;
        }
        C496460JSf.LIZIZ(editText, this.a.getApplicationContext());
        C489910J3a c489910J3a3 = this.c;
        if (c489910J3a3 != null) {
            c489910J3a3.setVisibility(8);
        }
        BdpLogger.i("MiniGameView", "keyboardInputView not null");
        JSONObject jSONObject = new JSONObject();
        try {
            C489910J3a c489910J3a4 = this.c;
            if (c489910J3a4 != null && (editText2 = c489910J3a4.a) != null) {
                text = editText2.getText();
            }
            jSONObject.put("value", String.valueOf(text));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.dir.min76", "hikeyinpwitani", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.printStacktrace(e);
        }
        ((JsRuntimeService) this.a.getService(JsRuntimeService.class)).sendMsgToJsCore("onKeyboardComplete", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
    }

    public final void LJI() {
        BdpLogger.d("MiniGameView", "initKeyBoardInputView ");
        this.c = new C489910J3a(this.a.getApplicationContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(C496360JRv.LJII(this.a.getApplicationContext()), -2);
        layoutParams.gravity = 80;
        C489910J3a c489910J3a = this.c;
        if (c489910J3a != null) {
            c489910J3a.setVisibility(8);
        }
        getRootLayout().addView(this.c, layoutParams);
        LIZIZ(getTextWatcher());
        ((GameAdManagerService) this.a.getService(GameAdManagerService.class)).setRootViewRenderComplete();
    }

    public final void LJFF() {
        ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.q25)).addView(getRootLayout());
        getRootLayout().setWindowSizeListener(new C0J3W() { // from class: X.0J2s
            @Override // X.C0J3W
            public final void onWindowSizeChange(int i, int i2) {
                ((JscCoreService) this.a.getAppContext().getService(JscCoreService.class)).sendOnWindowResize();
            }
        });
        getRootLayout().setCallback(this.f8305t);
        ((MiniAppStatusService) this.a.getService(MiniAppStatusService.class)).setMiniAppContainerView(getRootLayout());
        if (getLaunchConfig().getCapsuleButtonTypeWhenViewMode() != 0 && (!this.a.getAppInfo().isPlayableGame() || (!((FeedDirectPlayCardService) this.a.getService(FeedDirectPlayCardService.class)).launchFromFeedDirectPlay() && this.a.getAppInfo().isLocalTest()))) {
            this.i = MiniGameTitleBarKt.initTitleBarV2(this.a, getRootLayout(), new ALambdaS842S0100000_11(this, 401));
            AppConfig appConfigCache = ((PkgSources) this.a.getService(PkgSources.class)).getAppConfigCache();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("appConfig = ");
            sb.append(appConfigCache);
            sb.append(" when initTitleBar");
            BdpLogger.d("MiniGameView", StringBuilderCache.release(sb));
            boolean zAreEqual = Intrinsics.areEqual("light", MiniGameUIExperiment.LIZ().LIZ());
            if (appConfigCache != null) {
                String strLIZ = MiniGameUIExperiment.LIZ().LIZ();
                Intrinsics.checkNotNull(strLIZ);
                zAreEqual = Intrinsics.areEqual("light", appConfigCache.getMenuBarTheme(strLIZ));
            }
            AbsBdpTitleBar absBdpTitleBar = this.i;
            if (absBdpTitleBar != null) {
                absBdpTitleBar.setLightBackground(zAreEqual);
            }
            this.p = zAreEqual;
            AbsBdpTitleBar absBdpTitleBar2 = this.i;
            if (absBdpTitleBar2 != null) {
                getRootLayout().addView(absBdpTitleBar2.getRootView());
                BdpTitleBarService bdpTitleBarService = (BdpTitleBarService) this.a.getService(BdpTitleBarService.class);
                BdpAppContext bdpAppContext = this.a;
                BdpTitleBarService.Companion.getClass();
                bdpTitleBarService.observeState(bdpAppContext, BdpTitleBarService.Companion.LIZ(absBdpTitleBar2));
                ((BdpTitleBarService) this.a.getService(BdpTitleBarService.class)).setAbsGameTitleBar(absBdpTitleBar2);
            }
        }
        if (!C482810Ipo.LIZ()) {
            LJI();
        }
        if (getLaunchConfig().isShowLoading() && !this.o) {
            BdpLogger.d("MiniGameView", "initLoadingLayout ");
            MiniGameLaunchViewService miniGameLaunchViewService = (MiniGameLaunchViewService) this.a.getService(MiniGameLaunchViewService.class);
            miniGameLaunchViewService.addLaunchLoadingView(getRootLayout());
            BdpPool.runOnAsyncIfMain(new ALambdaS536S0200000_11(this, miniGameLaunchViewService, 84));
        }
        Activity currentActivity = this.a.getCurrentActivity();
        if (currentActivity != null && (currentActivity instanceof ActivityC489520J1n)) {
            ((KeyBoardHeightService) this.a.getService(KeyBoardHeightService.class)).bind((FragmentActivity) currentActivity);
        }
    }

    public final void setVConsoleViews(C305640Brj debugView) {
        Intrinsics.checkNotNullParameter(debugView, "debugView");
        this.g = debugView;
    }

    public final void LIZIZ(TextWatcher textWatcher) {
        C489910J3a c489910J3a;
        Intrinsics.checkNotNullParameter(textWatcher, "textWatcher");
        C489910J3a c489910J3a2 = this.c;
        if (c489910J3a2 != null && c489910J3a2.getEditText() != null && (c489910J3a = this.c) != null) {
            c489910J3a.setTextChangedListener(textWatcher);
        }
    }

    @Override // com.minigame.merge.miniapp.view.TouchDetectFrameLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.dir.min76", "com_minigame_merge_miniapp_game_directplay_MiniGameView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setTitleBarLightBackground(AppConfig appConfig) {
        if (appConfig != null) {
            String strLIZ = MiniGameUIExperiment.LIZ().LIZ();
            Intrinsics.checkNotNull(strLIZ);
            boolean zAreEqual = Intrinsics.areEqual("light", appConfig.getMenuBarTheme(strLIZ));
            if (this.p != zAreEqual) {
                AbsBdpTitleBar absBdpTitleBar = this.i;
                if (absBdpTitleBar != null) {
                    absBdpTitleBar.setLightBackground(zAreEqual);
                }
                this.p = zAreEqual;
            }
        }
    }

    public final C1465405hh LIZ(int i) {
        C1465405hh c1465405hh = new C1465405hh(this.a.getApplicationContext());
        getRootLayout().addView(c1465405hh, i);
        ((GameButtonManager) this.a.getService(GameButtonManager.class)).set(c1465405hh);
        C1465405hh c1465405hh2 = new C1465405hh(this.a.getApplicationContext());
        int i2 = i + 1;
        getRootLayout().addView(c1465405hh2, i2);
        ((GameBannerManager) this.a.getService(GameBannerManager.class)).set(c1465405hh2);
        this.e = new FrameLayout(this.a.getApplicationContext());
        getRootLayout().addView(this.e, i2 + 1);
        return c1465405hh2;
    }

    public final void LIZJ(C1783250wOe rootView) {
        TMGRuntime tMGRuntime;
        SurfaceView surfaceViewLJIIIIZZ;
        int childCount;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        if (rootView.getParent() == null && (tMGRuntime = this.u) != null && (surfaceViewLJIIIIZZ = tMGRuntime.LJIIIIZZ()) != null) {
            if (this.i != null) {
                childCount = getRootLayout().indexOfChild(this.i);
            } else {
                childCount = getRootLayout().getChildCount() - 1;
            }
            C0J5K rootLayout = getRootLayout();
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(surfaceViewLJIIIIZZ.getWidth(), surfaceViewLJIIIIZZ.getHeight());
            layoutParams.gravity = 17;
            rootLayout.addView(rootView, childCount, layoutParams);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0J2N] */
    public MiniGameView(BdpAppContext appContext) {
        super(appContext.getApplicationContext(), null);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.a = appContext;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 402));
        this.n = true;
        this.f8305t = new C0J5D() { // from class: X.0J2N
            @Override // X.C0J5D
            public final void finish(final int i, final int i2) {
                if (this.LIZ.n) {
                    this.LIZ.s = Arrays.toString(ThreadMethodProxy.currentThread().getStackTrace());
                }
                final MiniGameView miniGameView = this.LIZ;
                BdpPool.postMain(new Runnable() { // from class: X.0J2M
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("mContainerViewCallback#finish exitType:");
                        sb.append(i);
                        sb.append(" originExitType: ");
                        sb.append(i2);
                        BdpLogger.i("MiniGameView", StringBuilderCache.release(sb));
                        ((LaunchScheduler) miniGameView.getAppContext().getService(LaunchScheduler.class)).tryFinishApp(i, null, String.valueOf(i2));
                    }
                });
            }
        };
        setId(R.id.q5r);
        SceneContextHookUtil.setViewInvokePoint(this, "com.minigame.merge.miniapp.game.directplay.MiniGameView.<init>()");
        View frameLayout = new FrameLayout(getContext());
        frameLayout.setId(R.id.q25);
        SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.minigame.merge.miniapp.game.directplay.MiniGameView.<init>()");
        addView(frameLayout, new ViewGroup.LayoutParams(-1, -1));
        View viewStub = new ViewStub(getContext());
        viewStub.setId(R.id._4l2_res_0x7f0ac68d);
        SceneContextHookUtil.setViewInvokePoint(viewStub, "com.minigame.merge.miniapp.game.directplay.MiniGameView.<init>()");
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, (int) C496360JRv.LIZJ(54.0f));
        layoutParams.gravity = 81;
        addView(viewStub, layoutParams);
        View frameLayout2 = new FrameLayout(getContext());
        frameLayout2.setId(R.id.q7u);
        SceneContextHookUtil.setViewInvokePoint(frameLayout2, "com.minigame.merge.miniapp.game.directplay.MiniGameView.<init>()");
        addView(frameLayout2, new ViewGroup.LayoutParams(-1, -1));
        View frameLayout3 = new FrameLayout(getContext());
        frameLayout3.setId(R.id.q12);
        SceneContextHookUtil.setViewInvokePoint(frameLayout3, "com.minigame.merge.miniapp.game.directplay.MiniGameView.<init>()");
        addView(frameLayout3, new ViewGroup.LayoutParams(-1, -1));
    }
}
