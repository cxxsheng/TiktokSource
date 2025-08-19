package com.bytedance.ies.ugc.aweme.hunter.fullpage;

import X.AnonymousClass0126;
import X.C0KLP;
import X.C0WNG;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1683010tmy;
import X.C1AVL;
import X.C1C95;
import X.C1EH0;
import X.C1EH3;
import X.C2064007w3;
import X.C490510J5i;
import X.C853520XTn;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.ICustomToast;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.BulletContextManager;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.IBulletPerfClient;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IRouterAbilityProvider;
import com.bytedance.ies.bullet.service.base.router.config.StackManager;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.ies.bullet.service.router.RouterService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.hunter.ability.IHunterAbility;
import com.bytedance.ies.hunter.base.HunterContainerView;
import com.bytedance.ies.hunter.base.HunterContext;
import com.bytedance.ies.hunter.base.IHunterUri;
import com.bytedance.ies.hunter.base.IHunterView;
import com.bytedance.ies.hunter.base.OutAnimation;
import com.bytedance.ies.hunter.bullet.HunterBulletDelegate;
import com.bytedance.ies.hunter.data.HunterConfig;
import com.bytedance.ies.hunter.data.HunterDynamicData;
import com.bytedance.ies.hunter.model.HunterBindParams;
import com.bytedance.ies.hunter.model.HunterCreateViewParams;
import com.bytedance.ies.hunter.model.HunterLoadParams;
import com.bytedance.ies.hunter.model.HunterProcessParams;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.ies.ugc.aweme.hunter.fullpage.HunterContainerActivity;
import com.bytedance.ies.ugc.aweme.hunter.settings.HunterBizFrameConfig;
import com.bytedance.ies.ugc.aweme.hunter.view.HunterCommonTitleBar;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.ActivityResultListener;
import com.ss.android.ugc.aweme.base.activity.IActivityResult;
import com.ss.android.ugc.aweme.crossplatform.SkinHelper;
import com.ss.android.ugc.aweme.crossplatform.business.AVPublishInfo;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public final class HunterContainerActivity extends AppCompatActivity implements IActivityResult, IRouterAbilityProvider, C0KLP, ICustomToast {
    public HunterContainerView a;
    public HunterCommonTitleBar b;
    public Uri c;
    public HunterDynamicData d;
    public HunterConfig e;
    public ActivityResultListener g;
    public C1EH0 h;
    public C0WNG i;
    public boolean o;
    public final AVPublishInfo f = new AVPublishInfo();
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 102));
    public final AtomicBoolean k = new AtomicBoolean(false);
    public final AtomicBoolean l = new AtomicBoolean(false);

    /* renamed from: m, reason: collision with root package name */
    public long f7721m = -1;
    public long n = -1;

    @Override // com.bytedance.ies.bullet.service.base.IRouterAbilityProvider
    public final String getBid() {
        return "default_bid";
    }

    @Override // X.C0KLP
    public final AVPublishInfo N() {
        return this.f;
    }

    @Override // com.bytedance.ies.bullet.service.base.IRouterAbilityProvider
    public final void close() {
        finish();
    }

    @Override // com.bytedance.common.utility.ICustomToast
    public final void dismissCustomToast() {
        C0WNG c0wng = this.i;
        if (c0wng != null) {
            c0wng.LIZ();
        }
    }

    public final View W3() {
        return (View) this.j.getValue();
    }

    public final boolean checkIfCanShowToast() {
        if (isFinishing()) {
            return false;
        }
        if (this.i == null) {
            C0WNG c0wng = new C0WNG(this);
            this.i = c0wng;
            c0wng.LJFF = false;
            return true;
        }
        return true;
    }

    @Override // com.bytedance.ies.bullet.service.base.IRouterAbilityProvider
    public final String getBulletTag() {
        IHunterUri hunterUri;
        HunterContainerView hunterContainerView = this.a;
        if (hunterContainerView != null && (hunterUri = hunterContainerView.getHunterUri()) != null) {
            return hunterUri.LIZJ("bdx_tag");
        }
        return null;
    }

    @Override // com.bytedance.ies.bullet.service.base.IRouterAbilityProvider
    public final String getBundle() {
        IHunterUri hunterUri;
        String bundle;
        HunterContainerView hunterContainerView = this.a;
        if (hunterContainerView == null || (hunterUri = hunterContainerView.getHunterUri()) == null || (bundle = hunterUri.getBundle()) == null) {
            return "";
        }
        return bundle;
    }

    @Override // com.bytedance.ies.bullet.service.base.IRouterAbilityProvider
    public final String getChannel() {
        IHunterUri hunterUri;
        String channel;
        HunterContainerView hunterContainerView = this.a;
        if (hunterContainerView == null || (hunterUri = hunterContainerView.getHunterUri()) == null || (channel = hunterUri.getChannel()) == null) {
            return "";
        }
        return channel;
    }

    @Override // com.bytedance.ies.bullet.service.base.IRouterAbilityProvider
    public final String getContainerId() {
        HunterBulletDelegate hunterBulletDelegate;
        String containerId;
        HunterContainerView hunterContainerView = this.a;
        IHunterView hunterView = null;
        if (hunterContainerView != null) {
            hunterView = hunterContainerView.getHunterView();
        }
        if (!(hunterView instanceof HunterBulletDelegate) || (hunterBulletDelegate = (HunterBulletDelegate) hunterView) == null || (containerId = hunterBulletDelegate.getContainerId()) == null) {
            return "";
        }
        return containerId;
    }

    @Override // com.bytedance.ies.bullet.service.base.IRouterAbilityProvider
    public final Uri getSchema() {
        IHunterUri hunterUri;
        HunterContainerView hunterContainerView = this.a;
        if (hunterContainerView != null && (hunterUri = hunterContainerView.getHunterUri()) != null) {
            return hunterUri.getUri();
        }
        return null;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // android.app.Activity
    public final void finish() {
        int i;
        OutAnimation outAnimation;
        super.finish();
        C1EH0 c1eh0 = this.h;
        if (c1eh0 != null && (outAnimation = c1eh0.LJIILLIIL) != null) {
            i = C1C95.LIZ[outAnimation.ordinal()];
        } else {
            i = -1;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        overridePendingTransition(R.anim.__res_0x7f01019b, R.anim.__res_0x7f01019d);
                        return;
                    } else {
                        overridePendingTransition(0, R.anim.__res_0x7f01019d);
                        return;
                    }
                }
                overridePendingTransition(0, 0);
                return;
            }
            overridePendingTransition(0, R.anim.__res_0x7f01019d);
            return;
        }
        overridePendingTransition(0, R.anim.__res_0x7f010198);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        Uri uri;
        if (this.a != null && (uri = this.c) != null && uri.getBooleanQueryParameter("block_back_press", false) && this.k.get()) {
            HunterContainerView hunterContainerView = this.a;
            if (hunterContainerView != null) {
                hunterContainerView.LJIIZILJ("hunterOnBackPressAction", null);
            }
            HunterContainerView hunterContainerView2 = this.a;
            if (hunterContainerView2 != null) {
                hunterContainerView2.LJIIZILJ("bulletOnBackPressAction", null);
                return;
            }
            return;
        }
        super.onBackPressed();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        C0WNG c0wng;
        super.onDestroy();
        StackManager.Companion.getInstance().remove(this, "");
        EventBusWrapper.unregister(this);
        HunterContainerView hunterContainerView = this.a;
        if (hunterContainerView != null) {
            hunterContainerView.destroy();
        }
        if (!AnonymousClass0126.LIZ && (c0wng = this.i) != null && !c0wng.LJ) {
            QmiHandler.removeCallbacks2(c0wng.LJI, c0wng.LJII);
            c0wng.LIZ();
            c0wng.LJ = true;
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        HunterBulletDelegate hunterBulletDelegate;
        BulletContainerView bulletContainerView;
        super.onPause();
        HunterContainerView hunterContainerView = this.a;
        if (hunterContainerView != null) {
            if (hunterContainerView.h) {
                IHunterView iHunterView = hunterContainerView.e;
                if (iHunterView != null) {
                    iHunterView.enterBackground();
                }
            } else {
                ((ArrayList) hunterContainerView.i).add(new C1EH3("viewDisappear", new JSONObject()));
            }
        }
        HunterContainerView hunterContainerView2 = this.a;
        IHunterView hunterView = null;
        if (hunterContainerView2 != null) {
            hunterView = hunterContainerView2.getHunterView();
        }
        if ((hunterView instanceof HunterBulletDelegate) && (hunterBulletDelegate = (HunterBulletDelegate) hunterView) != null && (bulletContainerView = hunterBulletDelegate.LIZIZ) != null) {
            bulletContainerView.onClose();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        HunterBulletDelegate hunterBulletDelegate;
        BulletContainerView bulletContainerView;
        HunterContainerView hunterContainerView;
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        this.l.set(true);
        if (this.k.get() && (hunterContainerView = this.a) != null) {
            hunterContainerView.LJFF();
        }
        HunterContainerView hunterContainerView2 = this.a;
        IHunterView hunterView = null;
        if (hunterContainerView2 != null) {
            hunterView = hunterContainerView2.getHunterView();
        }
        if ((hunterView instanceof HunterBulletDelegate) && (hunterBulletDelegate = (HunterBulletDelegate) hunterView) != null && (bulletContainerView = hunterBulletDelegate.LIZIZ) != null) {
            bulletContainerView.onOpen();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.hu.fullpage.HunterContainerActivity", "com_bytedance_ies_ugc_aweme_hunter_fullpage_HunterContainerActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ie.u.aw.hu.fullpage.HunterContainerActivity", "com_bytedance_ies_ugc_aweme_hunter_fullpage_HunterContainerActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.IActivityResult
    public final void setActivityResultListener(ActivityResultListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.g = listener;
    }

    @Override // com.bytedance.common.utility.ICustomToast
    public final void showCustomToast(String str) {
        C0WNG c0wng;
        if (checkIfCanShowToast() && (c0wng = this.i) != null) {
            c0wng.LIZIZ(0, str, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
        }
    }

    public final void X3(C1EH0 c1eh0) {
        int statusBarColor;
        Boolean bool = c1eh0.LJIIIIZZ;
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool2)) {
            View viewW3 = W3();
            if (viewW3 != null) {
                TimonTransmit.android_view_View_post(viewW3, new Runnable() { // from class: X.1EH1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        View viewW32 = this.a.W3();
                        if (viewW32 != null) {
                            viewW32.setPadding(0, 0, 0, 0);
                        }
                    }
                });
            }
            C853520XTn.LJII(0, this);
            c1eh0.LJIIL = bool2;
        } else {
            Integer num = c1eh0.LJIIJ;
            if (num != null) {
                statusBarColor = num.intValue();
            } else {
                statusBarColor = getWindow().getStatusBarColor();
            }
            C853520XTn.LJII(statusBarColor, this);
        }
        if (Intrinsics.areEqual(c1eh0.LJIIIZ, bool2)) {
            C853520XTn.LJFF(getWindow());
            C853520XTn.LJIILJJIL(this);
            C853520XTn.LJIIJJI(this, false);
        }
        String str = c1eh0.LJIIJJI;
        if (Intrinsics.areEqual(str, "light")) {
            C853520XTn.LJIIIZ(this, false);
        } else if (Intrinsics.areEqual(str, "dark")) {
            C853520XTn.LJIIIZ(this, true);
        } else {
            C853520XTn.LJIIIZ(this, SkinHelper.isWhite());
        }
        if (!Intrinsics.areEqual(c1eh0.LJIIIIZZ, bool2) && !Intrinsics.areEqual(c1eh0.LJIIIZ, bool2)) {
            View viewW32 = W3();
            if (viewW32 != null) {
                viewW32.setFitsSystemWindows(true);
            }
            View viewW33 = W3();
            if (viewW33 != null) {
                viewW33.setPadding(0, C853520XTn.LIZLLL(this), 0, 0);
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Uri data;
        Integer num;
        HunterCommonTitleBar hunterCommonTitleBar;
        HunterContainerView hunterContainerView;
        Integer num2;
        HunterDynamicData hunterDynamicData;
        HunterConfig hunterConfig;
        String name = HunterContainerActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        this.n = System.currentTimeMillis();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d161c);
        Intent intent = getIntent();
        if (intent != null) {
            data = intent.getData();
        } else {
            data = null;
        }
        this.c = data;
        if (data != null) {
            C1EH0 c1eh0 = new C1EH0(data);
            X3(c1eh0);
            c1eh0.LIZLLL = Boolean.FALSE;
            if (c1eh0.LJ == null) {
                c1eh0.LJ = Boolean.TRUE;
            }
            this.h = c1eh0;
        }
        this.f7721m = getIntent().getLongExtra("open_time", -1L);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            C1AVL c1avlLIZ = C1683010tmy.LIZ.LIZ(extras.getInt("sessionId"));
            if (c1avlLIZ != null) {
                hunterDynamicData = c1avlLIZ.LIZ;
            } else {
                hunterDynamicData = null;
            }
            this.d = hunterDynamicData;
            if (c1avlLIZ != null) {
                hunterConfig = c1avlLIZ.LIZIZ;
            } else {
                hunterConfig = null;
            }
            this.e = hunterConfig;
        }
        C1EH0 c1eh02 = this.h;
        if (c1eh02 != null && (num2 = c1eh02.LJII) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, num2.intValue());
        }
        this.a = (HunterContainerView) findViewById(R.id.kwn);
        this.b = (HunterCommonTitleBar) findViewById(R.id.kwm);
        Uri uri = this.c;
        if (uri != null && (hunterContainerView = this.a) != null) {
            HunterDynamicData hunterDynamicData2 = this.d;
            if (hunterDynamicData2 == null) {
                hunterDynamicData2 = new HunterDynamicData(null, null, null, null, null, null, null, null, 1023);
            }
            long j = this.f7721m;
            if (j > 0) {
                hunterDynamicData2.LJIIJ = Long.valueOf(j);
            }
            long j2 = this.n;
            if (j2 > 0) {
                hunterDynamicData2.LJIIJJI = Long.valueOf(j2);
            }
            if (Intrinsics.areEqual(((C2064007w3) HunterBizFrameConfig.LIZIZ.getValue()).LIZ(), Boolean.TRUE)) {
                long jCurrentTimeMillis = this.f7721m;
                if (jCurrentTimeMillis <= 0) {
                    jCurrentTimeMillis = System.currentTimeMillis();
                }
                Bundle bundle2 = new Bundle();
                FragmentBundleDataDelegateKt.put(bundle2, "open_time", Long.valueOf(jCurrentTimeMillis));
                hunterDynamicData2.LJFF = bundle2;
            }
            HunterConfig hunterConfig2 = this.e;
            if (hunterConfig2 == null) {
                hunterConfig2 = new HunterConfig(null, null, null, null, false, null, null, NitaOptAB.OPEN_ALL);
            }
            hunterConfig2.LIZIZ = this.h;
            hunterConfig2.LJII = 1;
            hunterContainerView.LIZ(uri, hunterDynamicData2, hunterConfig2, new IHunterAbility() { // from class: X.1Fov
                public HunterContext a;

                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                public final IAnnieXLifeCycle getAnnieXLifecycle() {
                    return null;
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                public final void onDestroy() {
                    IHunterAbility.DefaultImpls.onDestroy(this);
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                public final void onJSRuntimeReady() {
                    IHunterAbility.DefaultImpls.onJSRuntimeReady(this);
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterAbility
                public final String getAbilityId() {
                    return IHunterAbility.DefaultImpls.getAbilityId(this);
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                public final IBulletLifeCycle getBulletLifecycle() {
                    return IHunterAbility.DefaultImpls.getBulletLifecycle(this);
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                public final IBulletPerfClient getBulletPerfClient() {
                    return IHunterAbility.DefaultImpls.getBulletPerfClient(this);
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterAbility
                public final List<View> getChildViews() {
                    return IHunterAbility.DefaultImpls.getChildViews(this);
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                public final void onHunterBind(HunterContext hunterContext) {
                    this.a = hunterContext;
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                public final void onHunterBindStart(HunterBindParams hunterBindParams) {
                    IHunterAbility.DefaultImpls.onHunterBindStart(this, hunterBindParams);
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                public final void onHunterCreateViewEnd(HunterCreateViewParams hunterCreateViewParams) {
                    IHunterAbility.DefaultImpls.onHunterCreateViewEnd(this, hunterCreateViewParams);
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                public final void onHunterCreateViewStart(HunterCreateViewParams hunterCreateViewParams) {
                    IHunterAbility.DefaultImpls.onHunterCreateViewStart(this, hunterCreateViewParams);
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                public final void onHunterLoadEnd(HunterLoadParams hunterLoadParams) {
                    IHunterAbility.DefaultImpls.onHunterLoadEnd(this, hunterLoadParams);
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                @Deprecated(message = "废弃，不建议使用")
                public final void onHunterProcessContextProviderFactory(ContextProviderFactory contextProviderFactory) {
                    IHunterAbility.DefaultImpls.onHunterProcessContextProviderFactory(this, contextProviderFactory);
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                public final void onHunterProcessEnd(HunterProcessParams hunterProcessParams) {
                    IHunterAbility.DefaultImpls.onHunterProcessEnd(this, hunterProcessParams);
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                public final void onHunterProcessStart(HunterProcessParams hunterProcessParams) {
                    IHunterAbility.DefaultImpls.onHunterProcessStart(this, hunterProcessParams);
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                public final void onHunterProcessTemplateData(LynxInitDataWrapper lynxInitDataWrapper) {
                    IHunterAbility.DefaultImpls.onHunterProcessTemplateData(this, lynxInitDataWrapper);
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                public final void onHunterProcessUri(IHunterUri iHunterUri) {
                    IHunterAbility.DefaultImpls.onHunterProcessUri(this, iHunterUri);
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterAbility
                public final void processRawSchema(IHunterUri iHunterUri) {
                    IHunterAbility.DefaultImpls.processRawSchema(this, iHunterUri);
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                @Deprecated(message = "废弃，不建议使用")
                public final void LLIZ(Bundle bundle3) {
                    Intrinsics.checkNotNullParameter(bundle3, "bundle");
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterAbility
                public final boolean matchRules(HunterContext hunterContext) {
                    return IHunterAbility.DefaultImpls.matchRules(this, hunterContext);
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                public final void onHunterLoadStart(HunterLoadParams params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    HunterContainerActivity hunterContainerActivity = this.b;
                    if (hunterContainerActivity.o) {
                        C1EH0 c1eh03 = hunterContainerActivity.h;
                        if (c1eh03 != null) {
                            hunterContainerActivity.X3(c1eh03);
                            HunterCommonTitleBar hunterCommonTitleBar2 = hunterContainerActivity.b;
                            if (hunterCommonTitleBar2 != null) {
                                hunterCommonTitleBar2.LIZ(c1eh03);
                            }
                        }
                        this.b.o = false;
                    }
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                public final void onLoadSuccess(String str) {
                    HunterContainerView hunterContainerView2;
                    IHunterAbility.DefaultImpls.onLoadSuccess(this, str);
                    this.b.k.set(true);
                    if (this.b.l.get() && (hunterContainerView2 = this.b.a) != null) {
                        hunterContainerView2.LJFF();
                    }
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                public final void onLoadFail(Throwable th) {
                    C1EH0 c1eh03 = this.b.h;
                    if (c1eh03 != null && Intrinsics.areEqual(c1eh03.LJ, Boolean.TRUE)) {
                        View viewW3 = this.b.W3();
                        if (viewW3 != null) {
                            viewW3.setFitsSystemWindows(true);
                        }
                        View viewW32 = this.b.W3();
                        if (viewW32 != null) {
                            viewW32.setPadding(0, C853520XTn.LIZLLL(this.b), 0, 0);
                        }
                        HunterContainerActivity hunterContainerActivity = this.b;
                        HunterCommonTitleBar hunterCommonTitleBar2 = hunterContainerActivity.b;
                        if (hunterCommonTitleBar2 != null) {
                            hunterCommonTitleBar2.LIZIZ(hunterContainerActivity.h);
                        }
                        this.b.o = true;
                    }
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                public final void onHunterBindEnd(HunterBindParams params) {
                    BulletContext context;
                    HunterContainerView hunterContainerView2;
                    String containerId;
                    Intrinsics.checkNotNullParameter(params, "params");
                    if (!AnonymousClass0126.LIZ) {
                        HunterContext hunterContext = this.a;
                        if (hunterContext != null && (hunterContainerView2 = hunterContext.LJIILJJIL) != null && (containerId = hunterContainerView2.getContainerId()) != null) {
                            context = BulletContextManager.Companion.getInstance().getContext(containerId);
                        } else {
                            context = null;
                        }
                        StandardServiceManager standardServiceManager = StandardServiceManager.INSTANCE;
                        this.b.getClass();
                        RouterService routerService = (RouterService) standardServiceManager.get("default_bid", RouterService.class);
                        if (routerService != null) {
                            routerService.tryCloseAffinity(context, this.b.getChannel(), this.b.getBundle(), this.b);
                        }
                    }
                }
            });
        }
        C1EH0 c1eh03 = this.h;
        if (c1eh03 != null && (hunterCommonTitleBar = this.b) != null) {
            hunterCommonTitleBar.LIZ(c1eh03);
        }
        C1EH0 c1eh04 = this.h;
        if (c1eh04 == null || !Intrinsics.areEqual(c1eh04.LJIIZILJ, Boolean.FALSE)) {
            getWindow().setSoftInputMode(32);
        }
        C1EH0 c1eh05 = this.h;
        if (c1eh05 != null && (num = c1eh05.LIZIZ) != null && Color.alpha(num.intValue()) != 255) {
            getWindow().setBackgroundDrawableResource(R.color.SDQuaternary);
            C490510J5i.LIZIZ(this, null);
        }
        EventBusWrapper.register(this);
        if (!AnonymousClass0126.LIZ) {
            StackManager.Companion.getInstance().add(this, "");
        }
    }

    @Override // com.bytedance.common.utility.ICustomToast
    public final void showCustomLongToast(int i, String str) {
        C0WNG c0wng;
        if (checkIfCanShowToast() && (c0wng = this.i) != null) {
            c0wng.LIZIZ(i, str, 3500);
        }
    }

    @Override // com.bytedance.common.utility.ICustomToast
    public final void showCustomToast(int i, String str) {
        C0WNG c0wng;
        if (checkIfCanShowToast() && (c0wng = this.i) != null) {
            c0wng.LIZIZ(i, str, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), HunterContainerActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.bytedance.common.utility.ICustomToast
    public final void showCustomToast(String str, int i, int i2) {
        C0WNG c0wng;
        if (checkIfCanShowToast() && (c0wng = this.i) != null) {
            c0wng.LIZIZ(0, str, i);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("HunterContainerActivity");
        }
        super.onActivityResult(i, i2, intent);
        ActivityResultListener activityResultListener = this.g;
        if (activityResultListener != null) {
            activityResultListener.onActivityResult(i, i2, intent);
        }
        SceneContextTracker.pop(zPush);
    }

    @Override // com.bytedance.common.utility.ICustomToast
    public final void showCustomToast(int i, String str, int i2, int i3) {
        C0WNG c0wng;
        if (checkIfCanShowToast() && (c0wng = this.i) != null) {
            c0wng.LIZIZ(i, str, i2);
        }
    }
}
