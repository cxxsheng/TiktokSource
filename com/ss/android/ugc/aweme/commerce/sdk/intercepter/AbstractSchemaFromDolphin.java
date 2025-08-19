package com.ss.android.ugc.aweme.commerce.sdk.intercepter;

import X.C01ZB;
import X.C1027520cjj;
import X.C1517080pTL;
import X.C2219421Bmz;
import X.C2219431Bn0;
import X.C2260831DUg;
import X.C2269391DlO;
import X.C2270211Dmi;
import X.C789140Uqj;
import X.C978530bSi;
import X.InterfaceC789150Uqk;
import android.app.Activity;
import android.net.Uri;
import android.os.Looper;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vmsdk.jsbridge.JSModuleManager;
import com.bytedance.vmsdk.jsbridge.utils.JavaOnlyMap;
import com.bytedance.vmsdk.worker.InitParams;
import com.bytedance.vmsdk.worker.JsWorker;
import com.ss.android.ugc.aweme.commerce.sdk.hybrid.vmsdk.TransferModule;
import com.ss.android.ugc.aweme.commerce.sdk.intercepter.AbstractSchemaFromDolphin;
import com.ss.android.ugc.aweme.commerce.sdk.intercepter.ECTransferInterceptorLoading;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.Logger;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.ALambdaS521S0200000_49;
import kotlin.jvm.internal.ALambdaS574S0200000_49;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public abstract class AbstractSchemaFromDolphin {
    public JsWorker LIZ;
    public C1517080pTL LIZIZ;
    public ECTransferInterceptorEvent LIZJ;
    public JavaOnlyMap LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final int LJII;
    public final long LJIIIIZZ;
    public final long LJIIIZ;
    public final Lazy LJIIJ;

    public abstract void LJII(C2269391DlO c2269391DlO);

    public final ECTransferInterceptorEvent LIZLLL() {
        ECTransferInterceptorEvent eCTransferInterceptorEvent = this.LIZJ;
        if (eCTransferInterceptorEvent != null) {
            return eCTransferInterceptorEvent;
        }
        Intrinsics.throwUninitializedPropertyAccessException("event");
        return null;
    }

    public final C1517080pTL LJ() {
        C1517080pTL c1517080pTL = this.LIZIZ;
        if (c1517080pTL != null) {
            return c1517080pTL;
        }
        Intrinsics.throwUninitializedPropertyAccessException("params");
        return null;
    }

    public boolean LJIIIIZZ() {
        if (!JsWorker.isIsInitialised() && !JsWorker.initialize()) {
            return false;
        }
        return true;
    }

    public AbstractSchemaFromDolphin() {
        boolean z;
        if (C01ZB.LIZLLL) {
            z = false;
        } else {
            z = C01ZB.LJ;
        }
        this.LJ = z;
        this.LJFF = C01ZB.LIZJ;
        this.LJI = C01ZB.LIZ;
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        this.LJII = appContextManager.getAppId();
        this.LJIIIIZZ = appContextManager.getVersionCode();
        this.LJIIIZ = 2500L;
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(108));
    }

    public static JsWorker LIZIZ() {
        if (!JsWorker.isIsInitialised() && !JsWorker.initialize()) {
            return null;
        }
        InitParams.Builder builder = new InitParams.Builder();
        builder.withEngineType(JsWorker.EngineType.QUICKJS);
        builder.withJSModuleManager(new JSModuleManager(AppContextManager.INSTANCE.getApplicationContext()));
        builder.withCodeCachePath(null);
        builder.withEnableWorkerThread(false);
        builder.withBizName("ec_transfer_interceptor");
        builder.withEnableInspector(false);
        JsWorker jsWorker = new JsWorker(builder.build());
        jsWorker.registerModule("TransferModule", TransferModule.class, null);
        return jsWorker;
    }

    public static void LIZJ(final Function0 function0) {
        if (function0 != null) {
            C978530bSi.LIZ.getClass();
            C978530bSi.LIZIZ.postDelayed(new Runnable() { // from class: X.0Jau
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    function0.invoke();
                }
            }, 500L);
        }
    }

    public static void LJFF(final Function0 method) {
        Intrinsics.checkNotNullParameter(method, "method");
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            method.invoke();
        } else {
            C978530bSi.LIZ.getClass();
            C978530bSi.LIZIZ.post(new Runnable() { // from class: X.0Jav
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    method.invoke();
                }
            });
        }
    }

    public final boolean LJI(final C2269391DlO config) {
        long jLongValue;
        TransferInterceptorConfig transferInterceptorConfigLIZ;
        Long appearLoadingTime;
        Intrinsics.checkNotNullParameter(config, "config");
        if (!LJIIIIZZ()) {
            return false;
        }
        ECTransferInterceptorEvent eCTransferInterceptorEvent = new ECTransferInterceptorEvent();
        eCTransferInterceptorEvent.LIZ = 1;
        eCTransferInterceptorEvent.LJFF = System.currentTimeMillis();
        this.LIZJ = eCTransferInterceptorEvent;
        this.LIZIZ = new C1517080pTL(new ALambdaS521S0200000_49(config, this, 20));
        TransferInterceptorConfig transferInterceptorConfigLIZ2 = C1027520cjj.LIZ();
        if (transferInterceptorConfigLIZ2 != null && (appearLoadingTime = transferInterceptorConfigLIZ2.getAppearLoadingTime()) != null) {
            jLongValue = appearLoadingTime.longValue();
        } else {
            jLongValue = 800;
        }
        if (!config.LIZLLL && (transferInterceptorConfigLIZ = C1027520cjj.LIZ()) != null && Intrinsics.areEqual(transferInterceptorConfigLIZ.getEnableLoadAnim(), Boolean.TRUE)) {
            C978530bSi.LIZ.getClass();
            C978530bSi.LIZIZ.postDelayed(new Runnable() { // from class: X.1DlM
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Activity topActivity;
                    if (!this.a.LJ().LIZIZ && (topActivity = ActivityStack.getTopActivity()) != null) {
                        AbstractSchemaFromDolphin abstractSchemaFromDolphin = this.a;
                        C2269391DlO c2269391DlO = config;
                        if ((topActivity instanceof FragmentActivity) && !Intrinsics.areEqual(topActivity, ActivityStack.getMainActivity())) {
                            ((ECTransferInterceptorLoading) abstractSchemaFromDolphin.LJIIJ.getValue()).setContainerContext(c2269391DlO.LIZ);
                            try {
                                ECTransferInterceptorLoading eCTransferInterceptorLoading = (ECTransferInterceptorLoading) abstractSchemaFromDolphin.LJIIJ.getValue();
                                FragmentManager supportFragmentManager = ((FragmentActivity) topActivity).getSupportFragmentManager();
                                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                                eCTransferInterceptorLoading.show(supportFragmentManager, "loading");
                                Result.m1866constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.int12.AbstractSchemaFromDolphin$startLoading$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                        }
                    }
                }
            }, jLongValue);
        }
        if (!C01ZB.LIZ) {
            C2260831DUg.LIZ.getClass();
            C2260831DUg.LIZ();
            LJII(config);
            return true;
        }
        boolean z = config.LIZLLL;
        final ALambdaS574S0200000_49 aLambdaS574S0200000_49 = new ALambdaS574S0200000_49(this, config, 15);
        final ALambdaS574S0200000_49 aLambdaS574S0200000_492 = new ALambdaS574S0200000_49(config, this, 16);
        IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
        if (iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginInstalled("com.bytedance.android.shopping.lite") && iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginInstalled("m.l.plugin.veffect_engine") && iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginInstalled("m.l.live.plugin")) {
            LiveOuterService.LLLLLLIL().LJJIJLIJ();
            aLambdaS574S0200000_49.invoke();
            return true;
        }
        if (z) {
            aLambdaS574S0200000_492.invoke();
            return true;
        }
        IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin2 = OldPluginService.createIPluginServicebyMonsterPlugin(false);
        C2219431Bn0 c2219431Bn0 = new C2219431Bn0();
        c2219431Bn0.LIZIZ = "com.bytedance.android.shopping.lite";
        c2219431Bn0.LIZJ = true;
        c2219431Bn0.LIZIZ("m.l.plugin.veffect_engine");
        c2219431Bn0.LIZIZ("m.l.live.plugin");
        c2219431Bn0.LIZIZ("m.l.lynx.svs.impl");
        c2219431Bn0.LIZJ = false;
        c2219431Bn0.LJIIIIZZ = new InterfaceC789150Uqk() { // from class: com.ss.android.ugc.aweme.commerce.sdk.intercepter.AbstractSchemaFromDolphin$checkPluginAndLoading$shoppingPluginInstallConfig$1
            @Override // X.InterfaceC789150Uqk
            public final void onFailed(String packageName, boolean z2) {
                Intrinsics.checkNotNullParameter(packageName, "packageName");
            }

            @Override // X.InterfaceC789150Uqk
            public final /* synthetic */ void onFailedInMainThread(String str, boolean z2, int i) {
                C789140Uqj.LIZ(this, str, z2, i);
            }

            @Override // X.InterfaceC789150Uqk
            public final /* synthetic */ void onSuccessInMainThread(String str, boolean z2) {
                C789140Uqj.LIZIZ(this, str, z2);
            }

            @Override // X.InterfaceC789150Uqk
            public final void onSuccess(String packageName, boolean z2) {
                Intrinsics.checkNotNullParameter(packageName, "packageName");
                AbstractSchemaFromDolphin abstractSchemaFromDolphin = this.LIZ;
                ALambdaS880S0100000_49 aLambdaS880S0100000_49 = new ALambdaS880S0100000_49(aLambdaS574S0200000_49, (Function0<Unit>) 134);
                abstractSchemaFromDolphin.getClass();
                AbstractSchemaFromDolphin.LJFF(aLambdaS880S0100000_49);
            }

            @Override // X.InterfaceC789150Uqk
            public final void onFailed(String str, boolean z2, int i) {
                AbstractSchemaFromDolphin abstractSchemaFromDolphin = this.LIZ;
                ALambdaS880S0100000_49 aLambdaS880S0100000_49 = new ALambdaS880S0100000_49(aLambdaS574S0200000_492, (Function0<Unit>) 133);
                abstractSchemaFromDolphin.getClass();
                AbstractSchemaFromDolphin.LJFF(aLambdaS880S0100000_49);
            }
        };
        iPluginServiceCreateIPluginServicebyMonsterPlugin2.install(new C2219421Bmz(c2219431Bn0));
        return true;
    }

    public final JavaOnlyMap LIZ(Uri schema, ECTransferInterceptorEvent event, boolean z) throws JSONException {
        JSONObject jSONObject;
        Object objOpt;
        JavaOnlyMap javaOnlyMap;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(event, "event");
        JavaOnlyMap javaOnlyMap2 = this.LIZLLL;
        if (javaOnlyMap2 != null) {
            return javaOnlyMap2;
        }
        JavaOnlyMap javaOnlyMap3 = new JavaOnlyMap();
        javaOnlyMap3.put("isAndroid", Boolean.TRUE);
        javaOnlyMap3.put("isInAweme", Boolean.valueOf(this.LJ));
        javaOnlyMap3.put("isInLegou", Boolean.valueOf(this.LJFF));
        javaOnlyMap3.put("isInAwemeLite", Boolean.valueOf(this.LJI));
        javaOnlyMap3.put("appId", Integer.valueOf(this.LJII));
        javaOnlyMap3.put("appVersion", Long.valueOf(this.LJIIIIZZ));
        boolean z2 = true;
        if (ABManager.getInstance().getIntValue(true, "drainage_not_goto_mall", 31744, 0) != 1) {
            z2 = false;
        }
        javaOnlyMap3.put("drainageNotGotoMall", Boolean.valueOf(z2));
        C2270211Dmi.LIZ.getClass();
        javaOnlyMap3.put("query", C2270211Dmi.LIZJ(schema, z));
        this.LIZLLL = javaOnlyMap3;
        Object obj = javaOnlyMap3.get("query");
        Object objOpt2 = null;
        if ((obj instanceof JavaOnlyMap) && (javaOnlyMap = (JavaOnlyMap) obj) != null) {
            jSONObject = javaOnlyMap.toJSONObject();
        } else {
            jSONObject = null;
        }
        event.LJIILIIL = jSONObject;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enter from is ");
        JSONObject jSONObject2 = event.LJIILIIL;
        if (jSONObject2 != null) {
            objOpt = jSONObject2.opt("enter_from");
        } else {
            objOpt = null;
        }
        sb.append(objOpt);
        sb.append(", page_key is ");
        JSONObject jSONObject3 = event.LJIILIIL;
        if (jSONObject3 != null) {
            objOpt2 = jSONObject3.opt("page_key");
        }
        sb.append(objOpt2);
        Logger.i("ec_transfer_interceptor", StringBuilderCache.release(sb));
        return javaOnlyMap3;
    }
}
