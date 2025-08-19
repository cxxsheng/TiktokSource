package com.ss.android.ugc.aweme.bullet.ui;

import X.C04EX;
import X.C0KLP;
import X.C0WNJ;
import X.C1034100cuL;
import X.C1224980hsD;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1272600j71;
import X.C1321660kO9;
import X.C1523320pdP;
import X.C1534970pwC;
import X.C1535630pxG;
import X.C1547740qGn;
import X.C1550160qKh;
import X.C1557280qWB;
import X.C19X2;
import X.C21400218iD;
import X.InterfaceC1547790qGs;
import X.InterfaceC1550590qLO;
import X.InterfaceC1557270qWA;
import X.RunnableC1547730qGm;
import Y.ACListenerS68S0100000_31;
import Y.ACallableS418S0100000_31;
import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.Window;
import android.webkit.ValueCallback;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.lifecycle.LifecycleObserver;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.ICustomToast;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.argus.api.ArgusContainerDelegate;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.BulletOptContext;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderService;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.service.schema.model.BDXPageModel;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.OutAnimation;
import com.bytedance.ies.bullet.service.sdk.param.OutAnimationParam;
import com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.bullet.ui.common.view.TitleBarConfig;
import com.bytedance.ies.bullet.ui.common.view.TitleBarRightBtn;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lynx.webview.TTWebSdk;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.bytedance.ug.sdk.luckydog.service.ILuckyDogContainerLifeCycleListener;
import com.bytedance.ug.sdk.luckydog.service.ILuckyDogContainerLifeCycleService;
import com.bytedance.ug.sdk.service.UgServiceMgr;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.bullet.container.IBaseBulletRootContainer;
import com.ss.android.ugc.aweme.ad.bullet.container.IBulletRootContainer;
import com.ss.android.ugc.aweme.base.activity.ActivityResultListener;
import com.ss.android.ugc.aweme.base.activity.IActivityResult;
import com.ss.android.ugc.aweme.bullet.impl.BulletPageBackEventObserver;
import com.ss.android.ugc.aweme.bullet.impl.BulletService;
import com.ss.android.ugc.aweme.bullet.ui.BulletContainerActivity;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.crossplatform.SkinHelper;
import com.ss.android.ugc.aweme.crossplatform.business.AVPublishInfo;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.landpage.IAdLandPageService;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.miniapp_api.MiniAppManager;
import com.ss.android.ugc.aweme.national_task_api.ICommerceNationalTaskService;
import com.ss.android.ugc.aweme.national_task_impl.NationalTaskServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS389S0000000_31;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class BulletContainerActivity extends AbsBulletContainerActivity implements ICustomToast, IActivityResult, InterfaceC1557270qWA, C0KLP {
    public static boolean r;
    public final String a = "BulletContainerActivity";
    public C0WNJ b;
    public ActivityResultListener c;
    public ScrollView d;
    public Bitmap e;
    public C04EX f;
    public ViewGroup g;
    public final TransmitHandler h;
    public InterfaceC1547790qGs i;
    public InterfaceC1550590qLO j;
    public IBulletRootContainer k;
    public AVPublishInfo l;

    /* renamed from: m, reason: collision with root package name */
    public BulletPageBackEventObserver f8786m;
    public final RunnableC1547730qGm n;
    public ICommerceNationalTaskService o;
    public LifecycleObserver p;
    public final C1547740qGn q;

    @Override // com.bytedance.common.utility.ICustomToast
    public final void dismissCustomToast() {
        C0WNJ c0wnj = this.b;
        if (c0wnj != null) {
            c0wnj.LIZ();
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.bullet.service.base.IRouterAbilityProvider
    public final String getBid() {
        return Y3();
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity
    public final boolean shouldStatusBarUseDarkFontByDefault() {
        return SkinHelper.isWhite();
    }

    @Override // X.C0KLP
    public final AVPublishInfo N() {
        if (this.l == null) {
            this.l = new AVPublishInfo();
        }
        return this.l;
    }

    @Override // android.app.Activity
    public final void finishAfterTransition() {
        if (this.e != null) {
            super.finish();
        } else {
            super.finishAfterTransition();
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        C0WNJ c0wnj = this.b;
        if (c0wnj != null) {
            c0wnj.LIZJ();
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity
    public final CharSequence provideTitleBarText() {
        String string = getString(R.string.__res_0x7f118579);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final String Y3() {
        String bid;
        BulletSdk.INSTANCE.ensureDefaultBidReady(this);
        BulletContext bulletContext = getBulletContext();
        if (bulletContext != null && (bid = bulletContext.getBid()) != null) {
            return bid;
        }
        return super.getBid();
    }

    public final boolean checkIfCanShowToast() {
        if (isFinishing()) {
            return false;
        }
        if (this.b == null) {
            C0WNJ c0wnj = new C0WNJ(this, false);
            this.b = c0wnj;
            c0wnj.LJI = false;
            return true;
        }
        return true;
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        BulletPageBackEventObserver bulletPageBackEventObserver = this.f8786m;
        if (bulletPageBackEventObserver != null) {
            bulletPageBackEventObserver.handleInterceptBackEvent(new ALambdaS862S0100000_31(this, 306));
        } else {
            super.onBackPressed();
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        C0WNJ c0wnj = this.b;
        if (c0wnj != null) {
            c0wnj.LJFF = false;
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity
    public final FrameLayout.LayoutParams provideLoadingViewLayoutParams() {
        if (a4()) {
            return new FrameLayout.LayoutParams(-1, (int) UIUtils.dip2Px(this, 2.0f));
        }
        return super.provideLoadingViewLayoutParams();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0qGm] */
    public BulletContainerActivity() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "BulletContainerActivity_<init>_mHandler");
        this.h = transmitHandler;
        this.n = new Runnable() { // from class: X.0qGm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BulletContainerActivity bulletContainerActivity = this.a;
                ViewGroup viewGroup = bulletContainerActivity.g;
                if (viewGroup != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, bulletContainerActivity.d);
                }
            }
        };
        this.q = new C1547740qGn(this);
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity
    public final void onActivityLoadUri() {
        BulletContainerView bulletContainerView;
        ContextProviderFactory providerFactory;
        ContextProviderFactory providerFactory2;
        IBulletRootContainer iBulletRootContainer = this.k;
        if (iBulletRootContainer != null) {
            BulletContainerView bulletContainerView2 = getBulletContainerView();
            if (bulletContainerView2 != null && (providerFactory2 = bulletContainerView2.getProviderFactory()) != null) {
                providerFactory2.registerWeakHolder(IBulletRootContainer.class, iBulletRootContainer);
            }
            BulletContainerView bulletContainerView3 = getBulletContainerView();
            if (bulletContainerView3 != null) {
                bulletContainerView3.addLifeCycleListener(iBulletRootContainer);
            }
            ContextProviderFactory contextProviderFactoryProvideContextProviderFactory = iBulletRootContainer.provideContextProviderFactory(this);
            if (contextProviderFactoryProvideContextProviderFactory != null && (bulletContainerView = getBulletContainerView()) != null && (providerFactory = bulletContainerView.getProviderFactory()) != null) {
                providerFactory.merge(contextProviderFactoryProvideContextProviderFactory);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity
    public final View provideLoadingView() {
        if (a4()) {
            IAdLandPageService.Companion.getClass();
            InterfaceC1547790qGs interfaceC1547790qGsCreateAdProgressBarView = C1550160qKh.LIZ().createAdProgressBarView(this);
            interfaceC1547790qGsCreateAdProgressBarView.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0616e6));
            this.i = interfaceC1547790qGsCreateAdProgressBarView;
            if (interfaceC1547790qGsCreateAdProgressBarView instanceof View) {
                return (View) interfaceC1547790qGsCreateAdProgressBarView;
            }
            return null;
        }
        return BulletService.createIBulletServicebyMonsterPlugin(false).getBulletLoadingView(this);
    }

    public final void Z3() {
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initAdBlock isAdBlockEnable == ");
        sb.append(r);
        bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "");
        if (!TTWebSdk.isAdblockEnable() && !r) {
            TTWebSdk.setAdblockEnable(true, new ValueCallback() { // from class: X.0W9N
                @Override // android.webkit.ValueCallback
                public final /* bridge */ /* synthetic */ void onReceiveValue(Object obj) {
                }
            });
            ResourceLoaderService resourceLoaderServiceWith = ResourceLoader.INSTANCE.with("default_bid", "default_bid");
            TaskConfig taskConfig = new TaskConfig("");
            taskConfig.setChannel("adblock");
            taskConfig.setBundle("ttwebview_block_rust_rules.txt");
            taskConfig.setUseAssetsLoader(false);
            taskConfig.setUseCdnLoader(false);
            taskConfig.setDynamic(1);
            resourceLoaderServiceWith.loadAsync("", taskConfig, AFLambdaS389S0000000_31.get$arr$(94), AFLambdaS389S0000000_31.get$arr$(95));
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        String string;
        ILuckyDogContainerLifeCycleListener iLuckyDogContainerLifeCycleListener;
        super.onDestroy();
        C0WNJ c0wnj = this.b;
        if (c0wnj != null) {
            c0wnj.LIZIZ();
        }
        Uri schema = getSchema();
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDestroy() called; uri = ");
        if (schema != null) {
            string = schema.toString();
        } else {
            string = null;
        }
        sb.append(string);
        ALog.i(str, StringBuilderCache.release(sb));
        if (schema != null && (iLuckyDogContainerLifeCycleListener = (ILuckyDogContainerLifeCycleListener) UgServiceMgr.get(ILuckyDogContainerLifeCycleService.class)) != null) {
            iLuckyDogContainerLifeCycleListener.onPageDestroy(schema.toString(), null);
        }
        LifecycleObserver lifecycleObserver = this.p;
        if (lifecycleObserver != null) {
            getLifecycle().removeObserver(lifecycleObserver);
        }
        this.p = null;
        ICommerceNationalTaskService iCommerceNationalTaskService = this.o;
        if (iCommerceNationalTaskService != null) {
            iCommerceNationalTaskService.setPageType(null, null);
        }
        C21400218iD.LIZ().reset();
        EventBusWrapper.unregister(this);
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        String string;
        ILuckyDogContainerLifeCycleListener iLuckyDogContainerLifeCycleListener;
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
        Uri schema = getSchema();
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStart() called; uri = ");
        if (schema != null) {
            string = schema.toString();
        } else {
            string = null;
        }
        sb.append(string);
        ALog.i(str, StringBuilderCache.release(sb));
        if (schema != null && (iLuckyDogContainerLifeCycleListener = (ILuckyDogContainerLifeCycleListener) UgServiceMgr.get(ILuckyDogContainerLifeCycleService.class)) != null) {
            iLuckyDogContainerLifeCycleListener.onPageShow(schema.toString(), null);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a4() {
        /*
            r7 = this;
            com.bytedance.ies.bullet.core.BulletContext r0 = r7.getBulletContext()
            r6 = 0
            r5 = 0
            if (r0 == 0) goto L74
            com.bytedance.ies.bullet.service.sdk.param.BooleanParam r2 = new com.bytedance.ies.bullet.service.sdk.param.BooleanParam
            com.bytedance.ies.bullet.service.schema.SchemaModelUnion r0 = r0.getSchemaModelUnion()
            com.bytedance.ies.bullet.service.schema.ISchemaData r1 = r0.LIZ
            java.lang.String r0 = "webview_progress_bar"
            r2.<init>(r1, r0, r5)
            java.lang.Object r1 = r2.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L74
            android.content.Intent r0 = r7.getIntent()
            if (r0 == 0) goto L2e
            android.net.Uri r1 = r0.getData()
        L2b:
            if (r1 == 0) goto L30
            goto L32
        L2e:
            r1 = r5
            goto L2b
        L30:
            r1 = r5
            goto L3e
        L32:
            java.lang.String r0 = "url"
            java.lang.String r0 = com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt.getQueryParameterSafely(r1, r0)     // Catch: java.lang.Throwable -> L42
            if (r0 == 0) goto L30
            android.net.Uri r1 = android.net.Uri.parse(r0)     // Catch: java.lang.Throwable -> L42
        L3e:
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L42
            goto L55
        L42:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.bul.ui.bul10"
            java.lang.String r2 = "gkityfsc"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L55:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 == 0) goto L5c
            r1 = r5
        L5c:
            android.net.Uri r1 = (android.net.Uri) r1
            if (r1 == 0) goto L6d
            java.lang.String r1 = r1.getScheme()
            if (r1 == 0) goto L6d
            int r0 = r1.hashCode()
            switch(r0) {
                case -1772600516: goto L96;
                case 3213448: goto L8b;
                case 99617003: goto L80;
                case 828638245: goto L75;
                default: goto L6d;
            }
        L6d:
            com.bytedance.ies.bullet.service.base.utils.KitType r1 = com.bytedance.ies.bullet.service.base.utils.KitType.UNKNOWN
        L6f:
            com.bytedance.ies.bullet.service.base.utils.KitType r0 = com.bytedance.ies.bullet.service.base.utils.KitType.WEB
            if (r1 != r0) goto L74
            r6 = 1
        L74:
            return r6
        L75:
            java.lang.String r0 = "react-native"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L6d
            com.bytedance.ies.bullet.service.base.utils.KitType r1 = com.bytedance.ies.bullet.service.base.utils.KitType.RN
            goto L6f
        L80:
            java.lang.String r0 = "https"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L6d
            com.bytedance.ies.bullet.service.base.utils.KitType r1 = com.bytedance.ies.bullet.service.base.utils.KitType.WEB
            goto L6f
        L8b:
            java.lang.String r0 = "http"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L6d
            com.bytedance.ies.bullet.service.base.utils.KitType r1 = com.bytedance.ies.bullet.service.base.utils.KitType.WEB
            goto L6f
        L96:
            java.lang.String r0 = "lynxview"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L6d
            com.bytedance.ies.bullet.service.base.utils.KitType r1 = com.bytedance.ies.bullet.service.base.utils.KitType.LYNX
            goto L6f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bullet.ui.BulletContainerActivity.a4():boolean");
    }

    @Override // android.app.Activity
    public final void finish() {
        int i;
        OutAnimationParam needOutAnimation;
        OutAnimation value;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        View viewFindFocus = null;
        if ((this instanceof Activity) && this != null && (window = getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            viewFindFocus = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.findFocus();
        }
        C1321660kO9.LIZ(this, viewFindFocus);
        super.finish();
        C1034100cuL.LIZ = null;
        Intent intent = getIntent();
        if (intent != null) {
            intent.removeExtra("VENDOR_BACK_INTENT_FOR_INTENT_KEY");
        }
        BDXPageModel uiModel = getUiModel();
        if (uiModel != null && (needOutAnimation = uiModel.getNeedOutAnimation()) != null && (value = needOutAnimation.getValue()) != null) {
            i = C1535630pxG.LIZ[value.ordinal()];
        } else {
            i = -1;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 4 && i != 6) {
                    super.overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
                } else {
                    super.overridePendingTransition(0, 0);
                }
            } else {
                super.overridePendingTransition(0, R.anim.__res_0x7f010088);
            }
        } else {
            super.overridePendingTransition(0, R.anim.__res_0x7f010085);
        }
        BulletContext bulletContext = getBulletContext();
        if (bulletContext == null || !Intrinsics.areEqual(new BooleanParam(bulletContext.getSchemaModelUnion().LIZ, "fix_main_destroy", null).getValue(), Boolean.TRUE)) {
            C1272600j71.LIZ(this);
        }
        String targetClass = MiniAppManager.inst().getTargetClass();
        if (!TextUtils.isEmpty(targetClass)) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, new Intent(this, (Class<?>) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(targetClass)));
            } catch (ClassNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.ui.bul10", "hpre14ac", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
                BulletLogger bulletLogger = BulletLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("go back to mini app failed with ");
                sb.append(targetClass);
                bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "");
            }
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        String string;
        boolean zAreEqual;
        String localClassName;
        ILuckyDogContainerLifeCycleListener iLuckyDogContainerLifeCycleListener;
        super.onStop();
        Uri schema = getSchema();
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStop() called; uri = ");
        if (schema != null) {
            string = schema.toString();
        } else {
            string = null;
        }
        sb.append(string);
        ALog.i(str, StringBuilderCache.release(sb));
        if (schema != null && (iLuckyDogContainerLifeCycleListener = (ILuckyDogContainerLifeCycleListener) UgServiceMgr.get(ILuckyDogContainerLifeCycleService.class)) != null) {
            iLuckyDogContainerLifeCycleListener.onPageHide(schema.toString(), null);
        }
        BulletContext bulletContext = getBulletContext();
        if (bulletContext != null) {
            zAreEqual = Intrinsics.areEqual(new BooleanParam(bulletContext.getSchemaModelUnion().LIZ, "finish_bullet_when_jump_main", null).getValue(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual && !isFinishing()) {
            try {
                Activity validTopActivity = ActivityStack.getValidTopActivity();
                if (validTopActivity == null || (localClassName = validTopActivity.getLocalClassName()) == null) {
                    localClassName = "";
                }
                if (!Intrinsics.areEqual(localClassName, "com.ss.android.ugc.aweme.main.MainActivity")) {
                    if (Intrinsics.areEqual(localClassName, "com.ss.android.ugc.aweme.splash.SplashActivity")) {
                        finish();
                        ALog.i(this.a, "checkIfNeedFinishSelf, finish");
                    }
                } else {
                    finish();
                    ALog.i(this.a, "checkIfNeedFinishSelf, finish");
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.ui.bul10", "isMainActivity", "java/lang/Exception", ProfileManager.VERSION);
                ALog.e(this.a, String.valueOf(e.getMessage()));
            }
        }
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bul.ui.bul10", "com_ss_android_ugc_aweme_bullet_ui_BulletContainerActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.bul.ui.bul10", "com_ss_android_ugc_aweme_bullet_ui_BulletContainerActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.IActivityResult
    public final void setActivityResultListener(ActivityResultListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.c = listener;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return X3(motionEvent);
        }
        boolean zX3 = X3(motionEvent);
        OperateMonitor.LIZJ(motionEvent);
        return zX3;
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.uikit.base.AbsActivity, android.app.Activity
    public final void onRestoreInstanceState(Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(savedInstanceState, "savedInstanceState");
        BulletLogger.INSTANCE.printLog("onRestoreInstanceState() called", LogLevel.I, "");
        super.onRestoreInstanceState(savedInstanceState);
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        Unit unit;
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        try {
            AVPublishInfo aVPublishInfo = this.l;
            if (aVPublishInfo != null) {
                outState.putSerializable("poi_av_publish_info", aVPublishInfo);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bul.ui.bul10", "osains1sta1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        BulletLogger.INSTANCE.printLog("onSaveInstanceState() called", LogLevel.I, "");
        outState.putBoolean("activity_is_restore", true);
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity
    public final void setTitleBarStatus(TitleBarConfig titleBarConfig) {
        TitleBarRightBtn titleBarRightBtn;
        ContextProviderFactory contextProviderFactory;
        C1534970pwC c1534970pwC;
        IBulletRootContainer iBulletRootContainer = this.k;
        if (iBulletRootContainer == null) {
            if (IConditionCallKt.enableThirdPartyWebUi(getBulletContext())) {
                if (titleBarConfig != null) {
                    titleBarRightBtn = titleBarConfig.LIZLLL;
                } else {
                    titleBarRightBtn = null;
                }
                if (titleBarRightBtn == TitleBarRightBtn.NONE && (contextProviderFactory = getContextProviderFactory()) != null && (c1534970pwC = (C1534970pwC) contextProviderFactory.provideInstance(C1534970pwC.class)) != null) {
                    c1534970pwC.LJI();
                    return;
                }
                return;
            }
            return;
        }
        if (iBulletRootContainer instanceof IBaseBulletRootContainer) {
            Intrinsics.checkNotNull(iBulletRootContainer, "null cannot be cast to non-null type com.ss.android.ugc.aweme.ad.bullet.container.IBaseBulletRootContainer");
            ((IBaseBulletRootContainer) iBulletRootContainer).setTitleBarStatus(titleBarConfig);
        }
    }

    public final boolean X3(MotionEvent ev) {
        ArgusContainerDelegate argusContainerDelegate;
        C19X2 c19x2;
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (this.p instanceof C19X2) {
            if (this.o == null) {
                this.o = NationalTaskServiceImpl.LJJIIJZLJL();
            }
            ICommerceNationalTaskService iCommerceNationalTaskService = this.o;
            if (iCommerceNationalTaskService != null) {
                LifecycleObserver lifecycleObserver = this.p;
                if (lifecycleObserver instanceof C19X2) {
                    c19x2 = (C19X2) lifecycleObserver;
                } else {
                    c19x2 = null;
                }
                iCommerceNationalTaskService.onDispatchTouchEvent(c19x2, ev);
            }
        }
        BulletContext bulletContext = getBulletContext();
        if (bulletContext != null && (argusContainerDelegate = bulletContext.getArgusContainerDelegate()) != null) {
            argusContainerDelegate.LIZJ(new C1523320pdP(ev, null, 6));
        }
        return super.dispatchTouchEvent(ev);
    }

    @Override // X.InterfaceC1557270qWA
    public final void LLLLJI(C1557280qWB response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.LJFF) {
            String str = response.LJI;
            if (TextUtils.isEmpty(str)) {
                str = "正在访问外部网站，请注意账号和财产安全";
            }
            C1547740qGn c1547740qGn = this.q;
            c1547740qGn.LIZLLL = str;
            Activity activity = c1547740qGn.LIZ;
            if (activity != null && activity.findViewById(R.id.cst) != null) {
                TrackerAttributionWrapper.LIZLLL("webview_warning_show", "com.ss.android.ugc.aweme.utils.SecurityHelper", "com.ss.android.ugc.aweme.utils.SecurityHelper", "showSecurityTitle", "()V", "0");
                if (c1547740qGn.LIZIZ != null) {
                    if (c1547740qGn.LIZJ != null && !TextUtils.isEmpty(c1547740qGn.LIZLLL)) {
                        c1547740qGn.LIZJ.setText(c1547740qGn.LIZLLL);
                    }
                    c1547740qGn.LIZIZ.setVisibility(0);
                    return;
                }
                c1547740qGn.LIZIZ = ((ViewStub) c1547740qGn.LIZ.findViewById(R.id.cst)).inflate();
                TextView textView = (TextView) c1547740qGn.LIZ.findViewById(R.id.xmd);
                c1547740qGn.LIZJ = textView;
                if (textView != null && !TextUtils.isEmpty(c1547740qGn.LIZLLL)) {
                    c1547740qGn.LIZJ.setText(c1547740qGn.LIZLLL);
                }
                View viewFindViewById = c1547740qGn.LIZ.findViewById(R.id.xl__res_0x7f0a9a63);
                if (viewFindViewById == null) {
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS68S0100000_31(c1547740qGn, 14));
                return;
            }
            return;
        }
        View view = this.q.LIZIZ;
        if (view == null) {
            return;
        }
        view.setVisibility(8);
    }

    @Override // com.bytedance.common.utility.ICustomToast
    public final void showCustomToast(String text) {
        C0WNJ c0wnj;
        Intrinsics.checkNotNullParameter(text, "text");
        if (checkIfCanShowToast() && (c0wnj = this.b) != null) {
            c0wnj.LIZLLL(0, text, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0127  */
    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean initOuterContainer(android.net.Uri r10) {
        /*
            Method dump skipped, instructions count: 310
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bullet.ui.BulletContainerActivity.initOuterContainer(android.net.Uri):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0166  */
    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r12) {
        /*
            Method dump skipped, instructions count: 929
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bullet.ui.BulletContainerActivity.onCreate(android.os.Bundle):void");
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        super.onLoadUriSuccess(uri, iKitViewService);
        this.h.postDelayed(this.n, 600L);
    }

    @Override // com.bytedance.common.utility.ICustomToast
    public final void showCustomLongToast(int i, String text) {
        C0WNJ c0wnj;
        Intrinsics.checkNotNullParameter(text, "text");
        if (checkIfCanShowToast() && (c0wnj = this.b) != null) {
            c0wnj.LIZLLL(i, text, 3500);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.bytedance.common.utility.ICustomToast
    public final void showCustomToast(int i, String text) {
        C0WNJ c0wnj;
        Intrinsics.checkNotNullParameter(text, "text");
        if (checkIfCanShowToast() && (c0wnj = this.b) != null) {
            c0wnj.LIZLLL(i, text, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.bullet.core.container.IActionModeProvider
    public final void callAction(int i, String extra) {
        String queryParameterSafely;
        BulletContext bulletContext;
        C1224980hsD uriIdentifier;
        Uri uri;
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (i == 1) {
            BulletContainerView bulletContainerView = getBulletContainerView();
            if (bulletContainerView != null && (bulletContext = bulletContainerView.getBulletContext()) != null && (uriIdentifier = bulletContext.getUriIdentifier()) != null && (uri = uriIdentifier.LIZ) != null) {
                queryParameterSafely = SchemaUtilsKt.getQueryParameterSafely(uri, "enter_from");
            } else {
                queryParameterSafely = null;
            }
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this, "aweme://search");
            smartRouteBuildRoute.withParam("keyword", extra);
            smartRouteBuildRoute.withParam("needBack2Origin", ProfileManager.VERSION);
            smartRouteBuildRoute.withParam("enter_from", queryParameterSafely);
            smartRouteBuildRoute.withParam("enter_method", "long_press_search");
            smartRouteBuildRoute.open();
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(getClass().getSimpleName());
        }
        super.onActivityResult(i, i2, intent);
        ActivityResultListener activityResultListener = this.c;
        if (activityResultListener != null) {
            activityResultListener.onActivityResult(i, i2, intent);
        }
        SceneContextTracker.pop(zPush);
    }

    @Override // com.bytedance.common.utility.ICustomToast
    public final void showCustomToast(String text, int i, int i2) {
        C0WNJ c0wnj;
        Intrinsics.checkNotNullParameter(text, "text");
        if (checkIfCanShowToast() && (c0wnj = this.b) != null) {
            c0wnj.LIZLLL(0, text, i);
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadModelSuccess(Uri uri, IKitViewService iKitViewService, SchemaModelUnion schemaModelUnion) {
        boolean z;
        BulletOptContext optimizeContext;
        OutAnimation value;
        int i;
        OutAnimationParam needOutAnimation;
        BulletOptContext optimizeContext2;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(schemaModelUnion, "schemaModelUnion");
        super.onLoadModelSuccess(uri, iKitViewService, schemaModelUnion);
        BulletContext bulletContext = getBulletContext();
        if (bulletContext != null && (optimizeContext2 = bulletContext.getOptimizeContext()) != null && optimizeContext2.getSkipAnimation()) {
            z = true;
        } else {
            z = false;
        }
        KitType kitType = null;
        if (!z) {
            BDXPageModel uiModel = getUiModel();
            if (uiModel != null && (needOutAnimation = uiModel.getNeedOutAnimation()) != null) {
                value = needOutAnimation.getValue();
            } else {
                value = null;
            }
            if (value == null) {
                i = -1;
            } else {
                i = C1535630pxG.LIZ[value.ordinal()];
            }
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4 && i != 5) {
                            if (getIntent() != null && getIntent().getIntExtra("key_bundle_slide_anim_type", -1) == 3) {
                                super.overridePendingTransition(R.anim.__res_0x7f0102e2, R.anim.__res_0x7f0102e3);
                            } else {
                                super.overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                            }
                        } else {
                            super.overridePendingTransition(0, 0);
                        }
                    } else {
                        super.overridePendingTransition(R.anim.slide_in_left, R.anim.__res_0x7f010086);
                    }
                } else {
                    super.overridePendingTransition(R.anim.slide_in_right, R.anim.__res_0x7f010086);
                }
            } else if (getIntent() != null && getIntent().getBooleanExtra("key_bundle_need_bottom_in_anim", false)) {
                super.overridePendingTransition(R.anim.__res_0x7f0102e2, 0);
            } else {
                super.overridePendingTransition(R.anim.__res_0x7f0102e2, R.anim.__res_0x7f010086);
            }
        }
        if (iKitViewService != null) {
            kitType = iKitViewService.getKitType();
        }
        if (kitType == KitType.WEB) {
            BulletContext bulletContext2 = getBulletContext();
            if (bulletContext2 != null && (optimizeContext = bulletContext2.getOptimizeContext()) != null && optimizeContext.LIZIZ) {
                Task.call(new ACallableS418S0100000_31(this, 19), Task.BACKGROUND_EXECUTOR);
            } else {
                Z3();
            }
        }
    }

    @Override // com.bytedance.common.utility.ICustomToast
    public final void showCustomToast(int i, String text, int i2, int i3) {
        C0WNJ c0wnj;
        Intrinsics.checkNotNullParameter(text, "text");
        if (checkIfCanShowToast() && (c0wnj = this.b) != null) {
            c0wnj.LIZLLL(i, text, i2);
        }
    }
}
