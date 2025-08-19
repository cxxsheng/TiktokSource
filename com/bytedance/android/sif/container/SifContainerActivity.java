package com.bytedance.android.sif.container;

import X.AbstractC1543270q9a;
import X.AbstractC1544910qCE;
import X.C0KXD;
import X.C0KXG;
import X.C0KXH;
import X.C0KXK;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1513140pMz;
import X.C1541520q6l;
import X.C1541770q7A;
import X.C1542440q8F;
import X.C1544500qBZ;
import X.C19567211aF;
import X.C452130HhQ;
import X.InterfaceC1513170pN2;
import X.InterfaceC1541530q6m;
import X.InterfaceC1541550q6o;
import X.InterfaceC1541580q6r;
import X.InterfaceC1544030qAo;
import Y.ARunnableS367S0100000_31;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.bridges.event.BridgeEventCenter;
import com.bytedance.android.ad.bridges.event.EventType;
import com.bytedance.android.ad.bridges.utils.SifAdExecutors;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.sif.loader.SifLoaderBuilder;
import com.bytedance.android.sif.utils.SifLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.ICustomToast;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.service.schema.model.BDXContainerModel;
import com.bytedance.ies.bullet.service.schema.model.BDXPageModel;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.UIColorParam;
import com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity;
import com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.uikit.toast.PopupToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.gyf.barlibrary.FlymeOSStatusBarFontUtils;
import com.gyf.barlibrary.OSUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class SifContainerActivity extends AbsBulletContainerActivity implements ICustomToast, C0KXH, InterfaceC1544030qAo {

    /* renamed from: m, reason: collision with root package name */
    public static final HashMap<Uri, C1541520q6l> f7297m = new HashMap<>();
    public static final HashMap<Uri, AbstractC1543270q9a> n = new HashMap<>();
    public SifLoaderBuilder a;
    public AbstractC1544910qCE b;
    public PopupToast c;
    public BDXPageModel d;
    public BDXContainerModel e;
    public AbstractC1543270q9a f;
    public C0KXK g;
    public BaseBulletActivityDelegate h;
    public boolean i;
    public InterfaceC1541530q6m j;
    public boolean k;
    public final Lazy l;

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.bullet.service.base.IRouterAbilityProvider
    public final String getBid() {
        return "sif";
    }

    @Override // com.bytedance.common.utility.ICustomToast
    public final void dismissCustomToast() {
        PopupToast popupToast = this.c;
        if (popupToast != null) {
            popupToast.hidePopupToast();
        }
    }

    public SifContainerActivity() {
        new LinkedHashMap();
        this.i = true;
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(81));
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
            CatcherTrace.reportThrowable(e, "c.b.a.sif.con.sif1", "hiloa", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        PopupToast popupToast = this.c;
        if (popupToast != null) {
            popupToast.onPause();
        }
        SifAdExecutors.LIZ().execute(new ARunnableS367S0100000_31(this, 1));
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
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
            CatcherTrace.reportThrowable(e, "c.b.a.sif.con.sif1", "sloa", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity
    public final void onActivityLoadUri() {
        BulletContainerView bulletContainerView;
        ContextProviderFactory providerFactory;
        ContextProviderFactory providerFactory2;
        InterfaceC1541530q6m interfaceC1541530q6m = this.j;
        if (interfaceC1541530q6m != null) {
            BulletContainerView bulletContainerView2 = getBulletContainerView();
            if (bulletContainerView2 != null && (providerFactory2 = bulletContainerView2.getProviderFactory()) != null) {
                providerFactory2.registerWeakHolder(InterfaceC1541530q6m.class, interfaceC1541530q6m);
            }
            ContextProviderFactory contextProviderFactoryProvideContextProviderFactory = interfaceC1541530q6m.provideContextProviderFactory(this);
            if (contextProviderFactoryProvideContextProviderFactory != null && (bulletContainerView = getBulletContainerView()) != null && (providerFactory = bulletContainerView.getProviderFactory()) != null) {
                providerFactory.merge(contextProviderFactoryProvideContextProviderFactory);
            }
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
        SifAdExecutors.LIZ().execute(new ARunnableS367S0100000_31(this, 0));
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sif.con.sif1", "cobyansifcon4sif1cobysys1ent2on", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.sif.con.sif1", "cobyansifcon4sif1cossanugawlaact4on", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        Intent intent;
        Uri data;
        super.onDestroy();
        if (isFinishing() && (intent = getIntent()) != null && (data = intent.getData()) != null) {
            f7297m.remove(data);
            n.remove(data);
        }
        for (Map.Entry entry : ((HashMap) this.l.getValue()).entrySet()) {
            Lazy<BridgeEventCenter> lazy = BridgeEventCenter.LIZIZ;
            C1513140pMz.LIZ().LIZJ((EventType) entry.getKey(), (InterfaceC1541580q6r) entry.getValue());
        }
        ((HashMap) this.l.getValue()).clear();
        PopupToast popupToast = this.c;
        if (popupToast != null) {
            popupToast.onDestroy();
        }
        AbstractC1543270q9a abstractC1543270q9a = this.f;
        if (abstractC1543270q9a != null) {
            abstractC1543270q9a.LJIIL();
        }
        BaseBulletActivityDelegate baseBulletActivityDelegate = this.h;
        if (baseBulletActivityDelegate != null) {
            getActivityWrapper().LJ(baseBulletActivityDelegate);
        }
    }

    @Override // android.app.Activity
    public final void finish() {
        View viewFindFocus;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window = getWindow();
        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            viewFindFocus = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.findFocus();
        } else {
            viewFindFocus = null;
        }
        if (viewFindFocus != null) {
            try {
                Object systemService = getSystemService("input_method");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                ((InputMethodManager) systemService).hideSoftInputFromWindow(viewFindFocus.getWindowToken(), 0);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sif.ut.SifViewUtils", "hikboa", "java/lang/Exception", ProfileManager.VERSION);
            }
            viewFindFocus.clearFocus();
        }
        super.finish();
        try {
            int intExtra = getIntent().getIntExtra("bundle_out_anim_type", 0);
            if (intExtra != 1) {
                if (intExtra != 2) {
                    if (intExtra == 6) {
                        overridePendingTransition(0, R.anim.__res_0x7f010422);
                        return;
                    }
                    return;
                }
                overridePendingTransition(0, R.anim.__res_0x7f010426);
                return;
            }
            overridePendingTransition(0, R.anim.__res_0x7f0103e7);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.sif.con.sif1", "res6ouani1", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("activity finish: ");
            sb.append(e2.getMessage());
            SifLogger.e("Sif-", StringBuilderCache.release(sb), null);
        }
    }

    @Override // X.C0KXH
    public final void R0(C0KXD listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.g = listener;
    }

    @Override // com.bytedance.common.utility.ICustomToast
    public final void showCustomToast(String text) {
        PopupToast popupToast;
        Intrinsics.checkNotNullParameter(text, "text");
        if (checkIfCanShowToast() && (popupToast = this.c) != null) {
            popupToast.showToast(text);
        }
    }

    public final void W3(InterfaceC1541530q6m interfaceC1541530q6m) {
        AbstractC1543270q9a abstractC1543270q9a;
        Uri data;
        Bundle bundle;
        if (interfaceC1541530q6m instanceof AbstractC1543270q9a) {
            abstractC1543270q9a = (AbstractC1543270q9a) interfaceC1541530q6m;
        } else {
            abstractC1543270q9a = null;
        }
        this.f = abstractC1543270q9a;
        if (abstractC1543270q9a != null) {
            abstractC1543270q9a.L0 = this;
            abstractC1543270q9a.M = getBulletContainerView();
        }
        SifLoaderBuilder sifLoaderBuilder = this.a;
        if (sifLoaderBuilder != null) {
            C1541770q7A.LIZIZ(sifLoaderBuilder.LJFF, sifLoaderBuilder);
            AbstractC1543270q9a abstractC1543270q9a2 = this.f;
            if (abstractC1543270q9a2 != null) {
                abstractC1543270q9a2.LIZJ(this, sifLoaderBuilder, false, null);
            }
            if (this.f != null && (bundle = sifLoaderBuilder.LIZJ) != null) {
                Bundle bundle2 = new Bundle();
                bundle2.putString(MiPushMessage.KEY_TITLE, bundle.getString(MiPushMessage.KEY_TITLE));
                bundle2.putString("see_ad_reason", bundle.getString("see_ad_reason"));
                bundle2.putString("see_ad_reason_web_url", bundle.getString("see_ad_reason_web_url"));
                bundle2.putInt("ad_style_type", bundle.getInt("ad_style_type"));
                bundle2.putSerializable("ad_filter_words", bundle.getSerializable("ad_filter_words"));
                bundle2.putLong("ad_id", bundle.getLong("ad_id"));
                bundle2.putString("bundle_download_app_log_extra", bundle.getString("bundle_download_app_log_extra"));
                bundle2.putString("bundle_web_url", bundle.getString("bundle_web_url"));
            }
        }
        Intent intent = getIntent();
        if (intent != null && (data = intent.getData()) != null) {
            n.put(data, this.f);
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity
    public final boolean initOuterContainer(Uri uri) {
        InterfaceC1541530q6m interfaceC1541530q6mLIZ;
        Intrinsics.checkNotNullParameter(uri, "uri");
        ServiceCenter.Companion companion = ServiceCenter.Companion;
        InterfaceC1541550q6o interfaceC1541550q6o = (InterfaceC1541550q6o) companion.instance().get("sif", InterfaceC1541550q6o.class);
        InterfaceC1541530q6m interfaceC1541530q6mLIZ2 = null;
        if (interfaceC1541550q6o != null) {
            interfaceC1541530q6mLIZ = interfaceC1541550q6o.LIZ(new ContextProviderFactory());
        } else {
            interfaceC1541530q6mLIZ = null;
        }
        if (!(interfaceC1541530q6mLIZ instanceof AbstractC1543270q9a)) {
            interfaceC1541530q6mLIZ = null;
        }
        this.j = interfaceC1541530q6mLIZ;
        if (interfaceC1541530q6mLIZ == null) {
            InterfaceC1541550q6o interfaceC1541550q6o2 = (InterfaceC1541550q6o) companion.instance().get("sif", InterfaceC1541550q6o.class);
            if (interfaceC1541550q6o2 != null) {
                ContextProviderFactory contextProviderFactory = getContextProviderFactory();
                if (contextProviderFactory == null) {
                    contextProviderFactory = new ContextProviderFactory();
                }
                interfaceC1541530q6mLIZ2 = interfaceC1541550q6o2.LIZ(contextProviderFactory);
            }
            this.j = interfaceC1541530q6mLIZ2;
        }
        InterfaceC1541530q6m interfaceC1541530q6m = this.j;
        if (interfaceC1541530q6m != null) {
            ViewGroup viewGroupProvideRootContainer = interfaceC1541530q6m.provideRootContainer(this);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, viewGroupProvideRootContainer);
            setBulletContainerView(new BulletContainerView(this, null, 0));
            setRootLayout(viewGroupProvideRootContainer);
            interfaceC1541530q6m.provideBulletContainer().addView(getBulletContainerView());
            getActivityWrapper().LJI(interfaceC1541530q6m.provideActivityDelegate());
            W3(interfaceC1541530q6m);
            BulletContainerView bulletContainerView = getBulletContainerView();
            if (bulletContainerView != null) {
                bulletContainerView.addLifeCycleListener(interfaceC1541530q6m);
            }
        }
        InterfaceC1541530q6m interfaceC1541530q6m2 = this.j;
        if (interfaceC1541530q6m2 != null) {
            W3(interfaceC1541530q6m2);
        }
        if (this.j != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Integer numValueOf;
        BaseBulletActivityDelegate baseBulletActivityDelegateLIZ;
        Uri data;
        String queryParameter;
        Uri data2;
        SifLoaderBuilder sifLoaderBuilder;
        AbstractC1544910qCE abstractC1544910qCE;
        String name = SifContainerActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        Intent intent = getIntent();
        if (intent != null && (data2 = intent.getData()) != null) {
            HashMap<Uri, C1541520q6l> map = f7297m;
            C1541520q6l c1541520q6l = map.get(data2);
            if (c1541520q6l != null) {
                sifLoaderBuilder = c1541520q6l.LIZ;
            } else {
                sifLoaderBuilder = null;
            }
            this.a = sifLoaderBuilder;
            C1541520q6l c1541520q6l2 = map.get(data2);
            if (c1541520q6l2 != null) {
                abstractC1544910qCE = c1541520q6l2.LIZIZ;
            } else {
                abstractC1544910qCE = null;
            }
            this.b = abstractC1544910qCE;
        }
        Intent intent2 = getIntent();
        if (intent2 == null || (data = intent2.getData()) == null || (queryParameter = data.getQueryParameter("screen_orientation")) == null || (numValueOf = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter)) == null || numValueOf.intValue() == -1) {
            SifLoaderBuilder sifLoaderBuilder2 = this.a;
            if (sifLoaderBuilder2 != null) {
                numValueOf = Integer.valueOf(sifLoaderBuilder2.LJJI);
            } else {
                numValueOf = null;
            }
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() == 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, 0);
            } else if (numValueOf.intValue() == 1) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, 1);
            }
        }
        AbstractC1544910qCE abstractC1544910qCE2 = this.b;
        if (abstractC1544910qCE2 != null && (baseBulletActivityDelegateLIZ = abstractC1544910qCE2.LIZ()) != null) {
            this.h = baseBulletActivityDelegateLIZ;
            getActivityWrapper().LJI(baseBulletActivityDelegateLIZ);
        }
        super.onCreate(bundle);
        Lazy<BridgeEventCenter> lazy = BridgeEventCenter.LIZIZ;
        BridgeEventCenter bridgeEventCenterLIZ = C1513140pMz.LIZ();
        EventType eventType = EventType.POP_GESTURE_CONTROL;
        InterfaceC1541580q6r<InterfaceC1513170pN2> interfaceC1541580q6r = new InterfaceC1541580q6r<InterfaceC1513170pN2>() { // from class: X.0q6n
            @Override // X.InterfaceC1541580q6r
            public final void LIZ(InterfaceC1513170pN2 eventMsg) {
                Intrinsics.checkNotNullParameter(eventMsg, "eventMsg");
                if (eventMsg instanceof C1541560q6p) {
                    this.LIZ.i = ((C1541560q6p) eventMsg).LIZ;
                }
            }
        };
        ((HashMap) this.l.getValue()).put(eventType, interfaceC1541580q6r);
        synchronized (bridgeEventCenterLIZ) {
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            bridgeEventCenterLIZ.LIZIZ(eventType, interfaceC1541580q6r, (Map) bridgeEventCenterLIZ.LIZ.getValue());
        }
        try {
            int intExtra = getIntent().getIntExtra("bundle_slide_anim_type", 0);
            if (intExtra != 3) {
                if (intExtra != 4) {
                    if (intExtra == 5) {
                        overridePendingTransition(R.anim.__res_0x7f0103e5, R.anim.__res_0x7f0103e8);
                        return;
                    }
                    return;
                }
                overridePendingTransition(R.anim.__res_0x7f0103e6, R.anim.__res_0x7f0103e7);
                return;
            }
            overridePendingTransition(R.anim.__res_0x7f010425, R.anim.__res_0x7f010427);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sif.con.sif1", "sespani", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("activity splash: ");
            sb.append(e.getMessage());
            SifLogger.e("Sif-", StringBuilderCache.release(sb), null);
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onFallback(Uri uri, Throwable e) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
        super.onFallback(uri, e);
        this.k = true;
    }

    @Override // com.bytedance.common.utility.ICustomToast
    public final void showCustomLongToast(int i, String text) {
        PopupToast popupToast;
        Intrinsics.checkNotNullParameter(text, "text");
        if (checkIfCanShowToast() && (popupToast = this.c) != null) {
            popupToast.showLongToast(i, text);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        Boolean value;
        BooleanParam booleanParamLIZLLL;
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), SifContainerActivity.class.getName(), null);
        }
        if (i == 4 && !this.i) {
            return true;
        }
        Boolean boolValueOf = null;
        if (i == 4) {
            BDXContainerModel bDXContainerModel = this.e;
            if (bDXContainerModel != null && (booleanParamLIZLLL = bDXContainerModel.LIZLLL()) != null) {
                value = booleanParamLIZLLL.getValue();
            } else {
                value = null;
            }
            if (C0KXG.LIZ(value)) {
                onEvent(new IEvent() { // from class: X.0q6X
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
        } else {
            if (i == 4) {
            }
            return super.onKeyDown(i, keyEvent);
        }
        C1542440q8F c1542440q8F = C19567211aF.LIZ.get();
        if (c1542440q8F != null) {
            boolValueOf = Boolean.valueOf(c1542440q8F.LJIIJJI());
        }
        if (C0KXG.LIZ(boolValueOf)) {
            AbstractC1543270q9a abstractC1543270q9a = this.f;
            if (abstractC1543270q9a == null) {
                return true;
            }
            abstractC1543270q9a.LJIIIZ();
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadFail(Uri uri, Throwable e) {
        Boolean boolValueOf;
        SifLoaderBuilder sifLoaderBuilder;
        BulletContainerView bulletContainerView;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
        super.onLoadFail(uri, e);
        if (this.k) {
            C1542440q8F c1542440q8F = C19567211aF.LIZ.get();
            if (c1542440q8F != null) {
                boolValueOf = Boolean.valueOf(c1542440q8F.LJIILIIL());
            } else {
                boolValueOf = null;
            }
            if (C0KXG.LIZ(boolValueOf) && (sifLoaderBuilder = this.a) != null && (bulletContainerView = getBulletContainerView()) != null) {
                String string = uri.toString();
                Intrinsics.checkNotNullExpressionValue(string, "uri.toString()");
                bulletContainerView.loadUri(C1541770q7A.LIZJ(sifLoaderBuilder, string), sifLoaderBuilder.LIZJ, null, getContextProviderFactory(), this);
            }
        }
        this.k = false;
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
        Integer value;
        BDXPageModel bDXPageModel;
        BDXPageModel bDXPageModel2;
        BooleanParam shouldFullScreen;
        BooleanParam transStatusBar;
        UIColorParam statusBarColor;
        Intrinsics.checkNotNullParameter(uri, "uri");
        super.onKitViewCreate(uri, iKitViewService);
        BDXPageModel bDXPageModel3 = this.d;
        KitType kitType = null;
        if (bDXPageModel3 != null && (statusBarColor = bDXPageModel3.getStatusBarColor()) != null) {
            value = statusBarColor.getValue();
        } else {
            value = null;
        }
        if (value == null && (((bDXPageModel = this.d) == null || (transStatusBar = bDXPageModel.getTransStatusBar()) == null || !Intrinsics.areEqual(transStatusBar.getValue(), Boolean.TRUE)) && ((bDXPageModel2 = this.d) == null || (shouldFullScreen = bDXPageModel2.getShouldFullScreen()) == null || !Intrinsics.areEqual(shouldFullScreen.getValue(), Boolean.TRUE)))) {
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f061a60);
            boolean zShouldStatusBarUseDarkFontByDefault = shouldStatusBarUseDarkFontByDefault();
            getWindow().setStatusBarColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            Window window = getWindow();
            if (window != null) {
                try {
                    View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "window.decorView");
                    int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
                    if (!zShouldStatusBarUseDarkFontByDefault) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility & (-8193));
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility | 8192);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 67108864);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
                    if (OSUtils.isMIUI6Later()) {
                        C452130HhQ.LIZIZ(zShouldStatusBarUseDarkFontByDefault, window);
                    }
                    if (OSUtils.isFlymeOS4Later()) {
                        FlymeOSStatusBarFontUtils.setStatusBarDarkIcon(this, zShouldStatusBarUseDarkFontByDefault);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.sif.ut.sta71", "trsestabar", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }
        if (iKitViewService != null) {
            kitType = iKitViewService.getKitType();
        }
        if (kitType == KitType.LYNX) {
            getWindow().setSoftInputMode(48);
        }
        this.k = false;
    }

    @Override // com.bytedance.common.utility.ICustomToast
    public final void showCustomToast(int i, String text) {
        PopupToast popupToast;
        Intrinsics.checkNotNullParameter(text, "text");
        if (checkIfCanShowToast() && (popupToast = this.c) != null) {
            popupToast.showToast(i, text);
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("SifContainerActivity");
        }
        super.onActivityResult(i, i2, intent);
        C0KXK c0kxk = this.g;
        if (c0kxk != null) {
            c0kxk.onActivityResult(i, i2, intent);
        }
        SceneContextTracker.pop(zPush);
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadModelSuccess(Uri uri, IKitViewService iKitViewService, SchemaModelUnion schemaModelUnion) {
        BDXContainerModel bDXContainerModel;
        BDXPageModel bDXPageModel;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(schemaModelUnion, "schemaModelUnion");
        super.onLoadModelSuccess(uri, iKitViewService, schemaModelUnion);
        ISchemaModel iSchemaModel = schemaModelUnion.LIZJ;
        if ((iSchemaModel instanceof BDXPageModel) && (bDXPageModel = (BDXPageModel) iSchemaModel) != null) {
            this.d = bDXPageModel;
        }
        ISchemaModel iSchemaModel2 = schemaModelUnion.LIZIZ;
        if ((iSchemaModel2 instanceof BDXContainerModel) && (bDXContainerModel = (BDXContainerModel) iSchemaModel2) != null) {
            this.e = bDXContainerModel;
        }
    }

    @Override // com.bytedance.common.utility.ICustomToast
    public final void showCustomToast(String text, int i, int i2) {
        PopupToast popupToast;
        Intrinsics.checkNotNullParameter(text, "text");
        if (checkIfCanShowToast() && (popupToast = this.c) != null) {
            popupToast.showToast(text, i, i2);
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity
    public final void loadUri(Uri uri, ContextProviderFactory contextProviderFactory, Bundle bundle) {
        AbsBulletMonitorCallback monitorCallback;
        Intrinsics.checkNotNullParameter(uri, "uri");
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
        BulletContainerView bulletContainerView = getBulletContainerView();
        if (bulletContainerView != null) {
            bulletContainerView.loadUri(uri, bundle, getBulletContext(), contextProviderFactory, this);
        }
    }

    @Override // com.bytedance.common.utility.ICustomToast
    public final void showCustomToast(int i, String text, int i2, int i3) {
        PopupToast popupToast;
        Intrinsics.checkNotNullParameter(text, "text");
        if (checkIfCanShowToast() && (popupToast = this.c) != null) {
            popupToast.showToast(i, text, i2, i3);
        }
    }
}
