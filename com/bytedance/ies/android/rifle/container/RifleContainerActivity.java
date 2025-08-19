package com.bytedance.ies.android.rifle.container;

import X.C0KZV;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1515000pPz;
import X.C1540990q5u;
import X.C1541320q6R;
import X.C1541360q6V;
import X.C1543260q9Z;
import X.C1543300q9d;
import X.C1544500qBZ;
import X.C524860KbR;
import X.C853510XTm;
import X.InterfaceC1509600pHH;
import X.InterfaceC1513470pNW;
import X.InterfaceC1515020pQ1;
import X.InterfaceC1541330q6S;
import X.InterfaceC524980Kbd;
import X.InterfaceC525050Kbk;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.ICustomToast;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.bytedance.ies.android.rifle.initializer.BulletCoreManager;
import com.bytedance.ies.android.rifle.initializer.bridge.EventType;
import com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter;
import com.bytedance.ies.android.rifle.loader.RifleLoaderBuilder;
import com.bytedance.ies.android.rifle.utils.RifleEventCenter;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.service.schema.model.BDXPageModel;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.OutAnimation;
import com.bytedance.ies.bullet.service.sdk.param.OutAnimationParam;
import com.bytedance.ies.bullet.service.sdk.param.UIColorParam;
import com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity;
import com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.uikit.toast.PopupToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.ALambdaS150S0400000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class RifleContainerActivity extends AbsBulletContainerActivity implements ICustomToast, InterfaceC524980Kbd, InterfaceC1509600pHH {
    public static final /* synthetic */ KProperty[] l;

    /* renamed from: m, reason: collision with root package name */
    public static final HashMap<Uri, C1541320q6R> f7562m;
    public static final C1541360q6V n;
    public RifleLoaderBuilder a;
    public ContainerActivityStrategy b;
    public PopupToast c;
    public BDXPageModel d;
    public C1543260q9Z e;
    public InterfaceC525050Kbk f;
    public BaseBulletActivityDelegate g;
    public boolean i;
    public InterfaceC1541330q6S j;
    public boolean h = true;
    public final Lazy k = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(30));

    @Override // com.bytedance.common.utility.ICustomToast
    public final void dismissCustomToast() {
        PopupToast popupToast = this.c;
        if (popupToast != null) {
            popupToast.hidePopupToast();
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        PopupToast popupToast = this.c;
        if (popupToast != null) {
            popupToast.onPause();
        }
    }

    public final boolean checkIfCanShowToast() {
        if (isFinishing()) {
            return false;
        }
        if (this.c == null) {
            PopupToast popupToast = new PopupToast(this);
            this.c = popupToast;
            popupToast.hideSystemUI(false);
            return true;
        }
        return true;
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, X.InterfaceC1544030qAo
    public final boolean hideLoading() {
        try {
            BulletContainerView bulletContainerView = getBulletContainerView();
            if (bulletContainerView != null) {
                bulletContainerView.dispatchHideLoading();
                return true;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.con.rif2", "hiloa", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        PopupToast popupToast = this.c;
        if (popupToast != null) {
            popupToast.onResume();
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity
    public final View provideLoadingView() {
        ILoadingViewSetter iLoadingViewSetter;
        RifleLoaderBuilder rifleLoaderBuilder = this.a;
        View loadingView = null;
        if (rifleLoaderBuilder == null || !rifleLoaderBuilder.LJJIJL || ((iLoadingViewSetter = rifleLoaderBuilder.LJJIJIIJI) != null && (loadingView = iLoadingViewSetter.getLoadingView(this)) != null)) {
            return loadingView;
        }
        View viewLIZIZ = C1543300q9d.LIZIZ(this);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewLIZIZ, new View.OnTouchListener() { // from class: X.0q6W
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        });
        return viewLIZIZ;
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity
    public final boolean shouldStatusBarUseDarkFontByDefault() {
        String skinType;
        IHostContextDepend iHostContextDepend = C1544500qBZ.LIZLLL;
        if (iHostContextDepend != null && (skinType = iHostContextDepend.getSkinType()) != null) {
            return Intrinsics.areEqual(skinType, "white");
        }
        return super.shouldStatusBarUseDarkFontByDefault();
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, X.InterfaceC1544030qAo
    public final boolean showLoading() {
        try {
            BulletContainerView bulletContainerView = getBulletContainerView();
            if (bulletContainerView != null) {
                bulletContainerView.dispatchShowLoading();
                return true;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.con.rif2", "sloa", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0q6V] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(RifleContainerActivity.class), "callbackRefList", "getCallbackRefList()Ljava/util/HashMap;");
        Reflection.property1(propertyReference1Impl);
        l = new KProperty[]{propertyReference1Impl};
        n = new Object() { // from class: X.0q6V
        };
        f7562m = new HashMap<>();
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.bullet.service.base.IRouterAbilityProvider
    public final String getBid() {
        Object objCreateFailure;
        try {
            BulletCoreManager.LIZLLL.getClass();
            objCreateFailure = BulletCoreManager.LIZ();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.a.rif.con.rif2", "obtbulbid", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            C0KZV.LIZIZ("RifleContainerActivity");
            if (!isFinishing()) {
                finish();
            }
            objCreateFailure = "default_bid";
        }
        return (String) objCreateFailure;
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity
    public final void onActivityLoadUri() {
        BulletContainerView bulletContainerView;
        ContextProviderFactory providerFactory;
        ContextProviderFactory providerFactory2;
        InterfaceC1541330q6S interfaceC1541330q6S = this.j;
        if (interfaceC1541330q6S != null) {
            BulletContainerView bulletContainerView2 = getBulletContainerView();
            if (bulletContainerView2 != null && (providerFactory2 = bulletContainerView2.getProviderFactory()) != null) {
                providerFactory2.registerWeakHolder(InterfaceC1541330q6S.class, interfaceC1541330q6S);
            }
            BulletContainerView bulletContainerView3 = getBulletContainerView();
            if (bulletContainerView3 != null) {
                bulletContainerView3.addLifeCycleListener(interfaceC1541330q6S);
            }
            ContextProviderFactory contextProviderFactoryProvideContextProviderFactory = interfaceC1541330q6S.provideContextProviderFactory(this);
            if (contextProviderFactoryProvideContextProviderFactory != null && (bulletContainerView = getBulletContainerView()) != null && (providerFactory = bulletContainerView.getProviderFactory()) != null) {
                providerFactory.merge(contextProviderFactoryProvideContextProviderFactory);
            }
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.a.rif.con.rif2", "cobyieanrifcon4rif1cobysys1ent2on", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ie.a.rif.con.rif2", "cobyieanrifcon4rif1cossanugawlaact4on", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // android.app.Activity
    public final void finish() {
        OutAnimationParam needOutAnimation;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        View viewFindFocus;
        Object systemService;
        Window window = getWindow();
        OutAnimation value = null;
        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null && (viewFindFocus = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.findFocus()) != null) {
            try {
                systemService = getSystemService("input_method");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.ut.RifleViewUtils", "hikboa", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            if (systemService != null) {
                ((InputMethodManager) systemService).hideSoftInputFromWindow(viewFindFocus.getWindowToken(), 0);
                viewFindFocus.clearFocus();
            } else {
                throw new TypeCastException("null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            }
        }
        super.finish();
        BDXPageModel bDXPageModel = this.d;
        if (bDXPageModel != null && (needOutAnimation = bDXPageModel.getNeedOutAnimation()) != null) {
            value = needOutAnimation.getValue();
        }
        if (value != OutAnimation.BOTTOM) {
            overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        Intent intent;
        Uri data;
        super.onDestroy();
        if (isFinishing() && (intent = getIntent()) != null && (data = intent.getData()) != null) {
            f7562m.remove(data);
        }
        Lazy lazy = this.k;
        KProperty[] kPropertyArr = l;
        for (Map.Entry entry : ((HashMap) lazy.getValue()).entrySet()) {
            RifleEventCenter.LIZLLL.getClass();
            C1515000pPz.LIZ().LIZLLL((EventType) entry.getKey(), (InterfaceC1515020pQ1) entry.getValue());
        }
        Lazy lazy2 = this.k;
        KProperty[] kPropertyArr2 = l;
        ((HashMap) lazy2.getValue()).clear();
        PopupToast popupToast = this.c;
        if (popupToast != null) {
            popupToast.onDestroy();
        }
        C1543260q9Z c1543260q9Z = this.e;
        if (c1543260q9Z != null) {
            c1543260q9Z.LJIILL();
        }
        BaseBulletActivityDelegate baseBulletActivityDelegate = this.g;
        if (baseBulletActivityDelegate != null) {
            getActivityWrapper().LJ(baseBulletActivityDelegate);
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity
    public final FrameLayout.LayoutParams provideLoadingViewLayoutParams() {
        FrameLayout.LayoutParams layoutParams;
        int gravity;
        int i;
        int i2;
        int i3;
        ILoadingViewSetter iLoadingViewSetter;
        int[] margin;
        ILoadingViewSetter iLoadingViewSetter2;
        int[] margin2;
        ILoadingViewSetter iLoadingViewSetter3;
        int[] margin3;
        ILoadingViewSetter iLoadingViewSetter4;
        int[] margin4;
        ILoadingViewSetter iLoadingViewSetter5;
        ILoadingViewSetter iLoadingViewSetter6;
        RifleLoaderBuilder rifleLoaderBuilder = this.a;
        if (rifleLoaderBuilder == null || (iLoadingViewSetter6 = rifleLoaderBuilder.LJJIJIIJI) == null || (layoutParams = iLoadingViewSetter6.getLayoutParams()) == null) {
            layoutParams = new FrameLayout.LayoutParams(-1, -1);
        }
        RifleLoaderBuilder rifleLoaderBuilder2 = this.a;
        if (rifleLoaderBuilder2 != null && (iLoadingViewSetter5 = rifleLoaderBuilder2.LJJIJIIJI) != null) {
            gravity = iLoadingViewSetter5.getGravity();
        } else {
            gravity = 17;
        }
        layoutParams.gravity = gravity;
        RifleLoaderBuilder rifleLoaderBuilder3 = this.a;
        int i4 = 0;
        if (rifleLoaderBuilder3 != null && (iLoadingViewSetter4 = rifleLoaderBuilder3.LJJIJIIJI) != null && (margin4 = iLoadingViewSetter4.getMargin()) != null) {
            i = margin4[0];
        } else {
            i = 0;
        }
        layoutParams.leftMargin = i;
        RifleLoaderBuilder rifleLoaderBuilder4 = this.a;
        if (rifleLoaderBuilder4 != null && (iLoadingViewSetter3 = rifleLoaderBuilder4.LJJIJIIJI) != null && (margin3 = iLoadingViewSetter3.getMargin()) != null) {
            i2 = margin3[1];
        } else {
            i2 = 0;
        }
        layoutParams.topMargin = i2;
        RifleLoaderBuilder rifleLoaderBuilder5 = this.a;
        if (rifleLoaderBuilder5 != null && (iLoadingViewSetter2 = rifleLoaderBuilder5.LJJIJIIJI) != null && (margin2 = iLoadingViewSetter2.getMargin()) != null) {
            i3 = margin2[2];
        } else {
            i3 = 0;
        }
        layoutParams.rightMargin = i3;
        RifleLoaderBuilder rifleLoaderBuilder6 = this.a;
        if (rifleLoaderBuilder6 != null && (iLoadingViewSetter = rifleLoaderBuilder6.LJJIJIIJI) != null && (margin = iLoadingViewSetter.getMargin()) != null) {
            i4 = margin[3];
        }
        layoutParams.bottomMargin = i4;
        return layoutParams;
    }

    @Override // X.InterfaceC524980Kbd
    public final void P(C524860KbR c524860KbR) {
        this.f = c524860KbR;
    }

    @Override // X.InterfaceC1509600pHH
    public final void bJ(boolean z) {
        this.i = z;
    }

    @Override // com.bytedance.common.utility.ICustomToast
    public final void showCustomToast(String str) {
        PopupToast popupToast;
        if (checkIfCanShowToast() && (popupToast = this.c) != null) {
            popupToast.showToast(str);
        }
    }

    public final void W3(InterfaceC1541330q6S interfaceC1541330q6S) {
        if (!(interfaceC1541330q6S instanceof C1543260q9Z)) {
            interfaceC1541330q6S = null;
        }
        C1543260q9Z c1543260q9Z = (C1543260q9Z) interfaceC1541330q6S;
        this.e = c1543260q9Z;
        if (c1543260q9Z != null) {
            c1543260q9Z.f3408O = this;
            c1543260q9Z.A = getBulletContainerView();
        }
        RifleLoaderBuilder rifleLoaderBuilder = this.a;
        if (rifleLoaderBuilder != null) {
            C1540990q5u.LIZJ(rifleLoaderBuilder.LJ, rifleLoaderBuilder);
            C1543260q9Z c1543260q9Z2 = this.e;
            if (c1543260q9Z2 != null) {
                KProperty[] kPropertyArr = C1543260q9Z.U;
                c1543260q9Z2.LIZJ(this, rifleLoaderBuilder, false, null);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00c7  */
    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean initOuterContainer(android.net.Uri r6) {
        /*
            r5 = this;
            com.bytedance.ies.bullet.core.BulletContext r0 = r5.getBulletContext()
            if (r0 == 0) goto L5e
            X.0pLE r2 = new X.0pLE
            com.bytedance.ies.bullet.service.schema.SchemaModelUnion r0 = r0.getSchemaModelUnion()
            com.bytedance.ies.bullet.service.schema.ISchemaData r1 = r0.LIZ
            java.lang.String r0 = "packages"
            r4 = 0
            r2.<init>(r1, r0, r4)
            java.lang.Object r0 = r2.getValue()
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L5e
            java.util.Iterator r3 = r0.iterator()
        L20:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L5e
            java.lang.Object r2 = r3.next()
            java.lang.String r2 = (java.lang.String) r2
            com.bytedance.ies.bullet.service.base.impl.ServiceCenter$Companion r0 = com.bytedance.ies.bullet.service.base.impl.ServiceCenter.Companion
            com.bytedance.ies.bullet.service.base.api.IServiceCenter r1 = r0.instance()
            java.lang.Class<X.0q6U> r0 = X.InterfaceC1541350q6U.class
            com.bytedance.ies.bullet.service.base.api.IBulletService r1 = r1.get(r2, r0)
            X.0q6U r1 = (X.InterfaceC1541350q6U) r1
            if (r1 == 0) goto L5c
            java.lang.String r0 = r1.getBid()
        L40:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 == 0) goto L20
            com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r0 = r5.getContextProviderFactory()
            if (r0 != 0) goto L51
            com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r0 = new com.bytedance.ies.bullet.core.model.context.ContextProviderFactory
            r0.<init>()
        L51:
            X.0q6S r0 = r1.LIZ(r0)
            if (r0 != 0) goto L59
            X.0q6S r0 = r5.j
        L59:
            r5.j = r0
            goto L20
        L5c:
            r0 = r4
            goto L40
        L5e:
            X.0q6S r0 = r5.j
            if (r0 != 0) goto L89
            com.bytedance.ies.bullet.service.base.impl.ServiceCenter$Companion r0 = com.bytedance.ies.bullet.service.base.impl.ServiceCenter.Companion
            com.bytedance.ies.bullet.service.base.api.IServiceCenter r2 = r0.instance()
            java.lang.String r1 = r5.getBid()
            java.lang.Class<X.0q6U> r0 = X.InterfaceC1541350q6U.class
            com.bytedance.ies.bullet.service.base.api.IBulletService r1 = r2.get(r1, r0)
            X.0q6U r1 = (X.InterfaceC1541350q6U) r1
            if (r1 == 0) goto Lc7
            com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r0 = r5.getContextProviderFactory()
            if (r0 != 0) goto L81
            com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r0 = new com.bytedance.ies.bullet.core.model.context.ContextProviderFactory
            r0.<init>()
        L81:
            X.0q6S r0 = r1.LIZ(r0)
            if (r0 == 0) goto Lc7
        L87:
            r5.j = r0
        L89:
            X.0q6S r4 = r5.j
            if (r4 == 0) goto Lba
            android.view.ViewGroup r3 = r4.provideRootContainer(r5)
            com.GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(r5, r3)
            com.bytedance.ies.bullet.ui.common.BulletContainerView r2 = new com.bytedance.ies.bullet.ui.common.BulletContainerView
            r1 = 0
            r0 = 0
            r2.<init>(r5, r1, r0)
            r5.setBulletContainerView(r2)
            r5.setRootLayout(r3)
            android.view.ViewGroup r1 = r4.provideBulletContainer()
            com.bytedance.ies.bullet.ui.common.BulletContainerView r0 = r5.getBulletContainerView()
            r1.addView(r0)
            com.bytedance.ies.bullet.core.container.IBulletActivityWrapper r1 = r5.getActivityWrapper()
            com.bytedance.ies.bullet.core.container.IBulletActivityDelegate r0 = r4.provideActivityDelegate()
            r1.LJI(r0)
            r5.W3(r4)
        Lba:
            X.0q6S r0 = r5.j
            if (r0 == 0) goto Lc1
            r5.W3(r0)
        Lc1:
            X.0q6S r0 = r5.j
            if (r0 == 0) goto Lca
            r0 = 1
            return r0
        Lc7:
            X.0q6S r0 = r5.j
            goto L87
        Lca:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.android.rifle.container.RifleContainerActivity.initOuterContainer(android.net.Uri):boolean");
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        BaseBulletActivityDelegate activityDelegate;
        Uri data;
        RifleLoaderBuilder rifleLoaderBuilder;
        String name = RifleContainerActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        Intent intent = getIntent();
        if (intent != null && (data = intent.getData()) != null) {
            HashMap<Uri, C1541320q6R> map = f7562m;
            C1541320q6R c1541320q6R = map.get(data);
            ContainerActivityStrategy containerActivityStrategy = null;
            if (c1541320q6R != null) {
                rifleLoaderBuilder = c1541320q6R.LIZ;
            } else {
                rifleLoaderBuilder = null;
            }
            this.a = rifleLoaderBuilder;
            C1541320q6R c1541320q6R2 = map.get(data);
            if (c1541320q6R2 != null) {
                containerActivityStrategy = c1541320q6R2.LIZIZ;
            }
            this.b = containerActivityStrategy;
        }
        ContainerActivityStrategy containerActivityStrategy2 = this.b;
        if (containerActivityStrategy2 != null && (activityDelegate = containerActivityStrategy2.getActivityDelegate()) != null) {
            this.g = activityDelegate;
            getActivityWrapper().LJI(activityDelegate);
        }
        super.onCreate(bundle);
        RifleEventCenter.LIZLLL.getClass();
        RifleEventCenter rifleEventCenterLIZ = C1515000pPz.LIZ();
        EventType eventType = EventType.POP_GESTURE_CONTROL;
        InterfaceC1515020pQ1<InterfaceC1513470pNW> interfaceC1515020pQ1 = new InterfaceC1515020pQ1<InterfaceC1513470pNW>() { // from class: X.0pQ2
            @Override // X.InterfaceC1515020pQ1
            public final void LIZ(InterfaceC1513470pNW interfaceC1513470pNW) {
                if (interfaceC1513470pNW instanceof C1513660pNp) {
                    this.LIZ.h = ((C1513660pNp) interfaceC1513470pNW).LIZ;
                }
            }
        };
        Lazy lazy = this.k;
        KProperty[] kPropertyArr = l;
        ((HashMap) lazy.getValue()).put(eventType, interfaceC1515020pQ1);
        synchronized (rifleEventCenterLIZ) {
            rifleEventCenterLIZ.LIZJ(eventType, interfaceC1515020pQ1, rifleEventCenterLIZ.LIZIZ());
        }
        if (getIntent().getIntExtra("key_bundle_slide_anim_type", -1) == 3) {
            overridePendingTransition(R.anim.__res_0x7f0102e2, R.anim.__res_0x7f0102e3);
        }
    }

    @Override // com.bytedance.common.utility.ICustomToast
    public final void showCustomLongToast(int i, String str) {
        PopupToast popupToast;
        if (checkIfCanShowToast() && (popupToast = this.c) != null) {
            popupToast.showLongToast(i, str);
        }
    }

    @Override // com.bytedance.common.utility.ICustomToast
    public final void showCustomToast(int i, String str) {
        PopupToast popupToast;
        if (checkIfCanShowToast() && (popupToast = this.c) != null) {
            popupToast.showToast(i, str);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), RifleContainerActivity.class.getName(), null);
        }
        if (i == 4) {
            if (!this.h) {
                return true;
            }
        } else {
            if (i == 4) {
            }
            return super.onKeyDown(i, keyEvent);
        }
        if (this.i) {
            onEvent(new IEvent() { // from class: X.0q6T
                public final Object LIZ;

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final String getName() {
                    return "notification";
                }

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final Object getParams() {
                    return this.LIZ;
                }

                {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("eventName", "slide_back");
                    this.LIZ = jSONObject;
                }
            });
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
        Boolean value;
        Boolean value2;
        BooleanParam shouldFullScreen;
        BooleanParam transStatusBar;
        UIColorParam statusBarColor;
        super.onKitViewCreate(uri, iKitViewService);
        BDXPageModel bDXPageModel = this.d;
        KitType kitType = null;
        if (bDXPageModel == null || (statusBarColor = bDXPageModel.getStatusBarColor()) == null || statusBarColor.getValue() == null) {
            BDXPageModel bDXPageModel2 = this.d;
            if (bDXPageModel2 != null && (transStatusBar = bDXPageModel2.getTransStatusBar()) != null) {
                value = transStatusBar.getValue();
            } else {
                value = null;
            }
            Boolean bool = Boolean.TRUE;
            if (!Intrinsics.areEqual(value, bool)) {
                BDXPageModel bDXPageModel3 = this.d;
                if (bDXPageModel3 != null && (shouldFullScreen = bDXPageModel3.getShouldFullScreen()) != null) {
                    value2 = shouldFullScreen.getValue();
                } else {
                    value2 = null;
                }
                if (!Intrinsics.areEqual(value2, bool)) {
                    int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f061708);
                    boolean zShouldStatusBarUseDarkFontByDefault = shouldStatusBarUseDarkFontByDefault();
                    Window window = getWindow();
                    Intrinsics.checkExpressionValueIsNotNull(window, "activity.window");
                    window.setStatusBarColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                    C853510XTm.LIZLLL(this, getWindow(), zShouldStatusBarUseDarkFontByDefault);
                }
            }
        }
        if (iKitViewService != null) {
            kitType = iKitViewService.getKitType();
        }
        if (kitType == KitType.LYNX) {
            getWindow().setSoftInputMode(48);
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("RifleContainerActivity");
        }
        super.onActivityResult(i, i2, intent);
        InterfaceC525050Kbk interfaceC525050Kbk = this.f;
        if (interfaceC525050Kbk != null) {
            interfaceC525050Kbk.onActivityResult(i, i2, intent);
        }
        SceneContextTracker.pop(zPush);
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadModelSuccess(Uri uri, IKitViewService iKitViewService, SchemaModelUnion schemaModelUnion) {
        OutAnimationParam needOutAnimation;
        super.onLoadModelSuccess(uri, iKitViewService, schemaModelUnion);
        ISchemaModel iSchemaModel = schemaModelUnion.LIZJ;
        OutAnimation value = null;
        if (!(iSchemaModel instanceof BDXPageModel)) {
            iSchemaModel = null;
        }
        BDXPageModel bDXPageModel = (BDXPageModel) iSchemaModel;
        if (bDXPageModel != null) {
            this.d = bDXPageModel;
        }
        BDXPageModel bDXPageModel2 = this.d;
        if (bDXPageModel2 != null && (needOutAnimation = bDXPageModel2.getNeedOutAnimation()) != null) {
            value = needOutAnimation.getValue();
        }
        if (value != OutAnimation.BOTTOM) {
            overridePendingTransition(R.anim.__res_0x7f010294, R.anim.__res_0x7f010295);
        }
    }

    @Override // com.bytedance.common.utility.ICustomToast
    public final void showCustomToast(String str, int i, int i2) {
        PopupToast popupToast;
        if (checkIfCanShowToast() && (popupToast = this.c) != null) {
            popupToast.showToast(str, i, i2);
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity
    public final void loadUri(Uri uri, ContextProviderFactory contextProviderFactory, Bundle bundle) {
        AbsBulletMonitorCallback monitorCallback;
        String sessionId = null;
        if (getBulletContainerView() == null) {
            BulletLogger bulletLogger = BulletLogger.INSTANCE;
            BulletContext bulletContext = getBulletContext();
            if (bulletContext != null) {
                sessionId = bulletContext.getSessionId();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("load uri failed. reason: bulletContainerView is null, scheme: ");
            sb.append(uri);
            bulletLogger.printCoreLog(sessionId, StringBuilderCache.release(sb), "XPage", LogLevel.E);
            BulletContext bulletContext2 = getBulletContext();
            if (bulletContext2 != null && (monitorCallback = bulletContext2.getMonitorCallback()) != null) {
                monitorCallback.LJIIZILJ(AbsBulletMonitorCallback.ErrStage.Container, "activity view uninited", false);
            }
            finish();
            return;
        }
        BulletLogger bulletLogger2 = BulletLogger.INSTANCE;
        BulletContext bulletContext3 = getBulletContext();
        if (bulletContext3 != null) {
            sessionId = bulletContext3.getSessionId();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("load uri ");
        sb2.append(uri);
        bulletLogger2.printCoreLog(sessionId, StringBuilderCache.release(sb2), "XPage", LogLevel.I);
        C1540990q5u.LIZIZ(this.a, new ALambdaS150S0400000_31(this, uri, bundle, contextProviderFactory, 1));
    }

    @Override // com.bytedance.common.utility.ICustomToast
    public final void showCustomToast(int i, String str, int i2, int i3) {
        PopupToast popupToast;
        if (checkIfCanShowToast() && (popupToast = this.c) != null) {
            popupToast.showToast(i, str, i2, i3);
        }
    }
}
