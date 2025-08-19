package com.ss.android.ugc.aweme.commerce.sdk.intercepter;

import X.C1027520cjj;
import X.C1292480jd5;
import X.C2269391DlO;
import X.C978530bSi;
import X.RunnableC2270191Dmg;
import Y.AConsumerS136S0100000_49;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.api.mall.IECNativeHomeService;
import com.bytedance.android.shopping.mall.impl.IECNativeMallHomePageServiceImpl;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.vmsdk.jsbridge.JSModule;
import com.bytedance.vmsdk.jsbridge.JSModuleManager;
import com.bytedance.vmsdk.jsbridge.JSModuleWrapper;
import com.bytedance.vmsdk.jsbridge.utils.JavaOnlyMap;
import com.bytedance.vmsdk.worker.JsWorker;
import com.ss.android.ugc.aweme.commerce.sdk.hybrid.vmsdk.TransferApi;
import com.ss.android.ugc.aweme.commerce.sdk.hybrid.vmsdk.TransferModule;
import io.reactivex.Observable;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.ALambdaS521S0200000_49;
import kotlin.jvm.internal.ALambdaS52S0200100_49;
import kotlin.jvm.internal.ALambdaS574S0200000_49;
import kotlin.jvm.internal.ALambdaS624S0200000_49;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class SchemaFromDolphinInNative extends AbstractSchemaFromDolphin {
    public String LJIIL;
    public JSONObject LJIILIIL;
    public final Object LJIIJJI = new Object();
    public final Lazy LJIILJJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(273));

    @Override // com.ss.android.ugc.aweme.commerce.sdk.intercepter.AbstractSchemaFromDolphin
    public final boolean LJIIIIZZ() {
        String dolphinUrl;
        TransferInterceptorConfig transferInterceptorConfigLIZ = C1027520cjj.LIZ();
        if (transferInterceptorConfigLIZ != null) {
            dolphinUrl = transferInterceptorConfigLIZ.getDolphinUrl();
        } else {
            dolphinUrl = null;
        }
        if (dolphinUrl == null || dolphinUrl.length() == 0) {
            return false;
        }
        return super.LJIIIIZZ();
    }

    public final void LJIIJ(C2269391DlO c2269391DlO) {
        LIZLLL().LJIIL = System.currentTimeMillis();
        ECTransferInterceptorEvent eCTransferInterceptorEventLIZLLL = LIZLLL();
        eCTransferInterceptorEventLIZLLL.getClass();
        eCTransferInterceptorEventLIZLLL.LIZJ = "接口错误";
        LJIIL(c2269391DlO);
    }

    public final void LJIIL(C2269391DlO c2269391DlO) {
        synchronized (this.LJIIJJI) {
            if (!LJ().LIZIZ) {
                LJ().LIZIZ = true;
                LIZLLL().LIZIZ = true;
            }
        }
        AbstractSchemaFromDolphin.LJFF(new ALambdaS574S0200000_49(c2269391DlO, this, 17));
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.intercepter.AbstractSchemaFromDolphin
    public final void LJII(final C2269391DlO config) {
        long jLongValue;
        final String dolphinUrl;
        Long androidTimeOut;
        Intrinsics.checkNotNullParameter(config, "config");
        TransferInterceptorConfig transferInterceptorConfigLIZ = C1027520cjj.LIZ();
        if (transferInterceptorConfigLIZ != null && (androidTimeOut = transferInterceptorConfigLIZ.getAndroidTimeOut()) != null) {
            jLongValue = androidTimeOut.longValue();
        } else {
            jLongValue = this.LJIIIZ;
        }
        C978530bSi.LIZ.getClass();
        C978530bSi.LIZIZ.postDelayed(new RunnableC2270191Dmg(this, config), jLongValue);
        TransferInterceptorConfig transferInterceptorConfigLIZ2 = C1027520cjj.LIZ();
        if (transferInterceptorConfigLIZ2 != null && (dolphinUrl = transferInterceptorConfigLIZ2.getDolphinUrl()) != null) {
            final TransferApi transferApi = (TransferApi) ((C1292480jd5) this.LJIILJJIL.getValue()).create(dolphinUrl, TransferApi.class, null);
            Observable.create(new ObservableOnSubscribe() { // from class: X.0G59
                /* JADX WARN: Removed duplicated region for block: B:16:0x0057 A[Catch: all -> 0x0070, TryCatch #0 {all -> 0x0070, blocks: (B:4:0x0013, B:6:0x0028, B:8:0x002e, B:17:0x0067, B:18:0x006c, B:15:0x0049, B:16:0x0057, B:10:0x0036, B:12:0x003c, B:13:0x0042), top: B:25:0x0013, inners: #1 }] */
                @Override // io.reactivex.ObservableOnSubscribe
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void subscribe(io.reactivex.ObservableEmitter<org.json.JSONObject> r9) {
                    /*
                        r8 = this;
                        java.lang.String r4 = "1"
                        java.lang.String r3 = "java/lang/Throwable"
                        java.lang.String r0 = "emitter"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                        com.ss.android.ugc.aweme.commerce.sdk.hybrid.vmsdk.TransferApi r7 = r1
                        java.lang.String r6 = r2
                        com.ss.android.ugc.aweme.commerce.sdk.intercepter.SchemaFromDolphinInNative r5 = r3
                        X.1DlO r0 = r4
                        if (r7 == 0) goto L57
                        r5.getClass()     // Catch: java.lang.Throwable -> L70
                        java.util.Map r2 = kotlin.collections.MapsKt.emptyMap()     // Catch: java.lang.Throwable -> L70
                        android.net.Uri r1 = r0.LIZJ     // Catch: java.lang.Throwable -> L70
                        boolean r0 = r0.LIZLLL     // Catch: java.lang.Throwable -> L70
                        java.util.Map r0 = r5.LJIIJJI(r1, r0)     // Catch: java.lang.Throwable -> L70
                        com.bytedance.retrofit2.Call r0 = r7.fetchGet(r6, r2, r0)     // Catch: java.lang.Throwable -> L70
                        if (r0 == 0) goto L57
                        com.bytedance.retrofit2.SsResponse r0 = r0.execute()     // Catch: java.lang.Throwable -> L70
                        if (r0 == 0) goto L57
                        java.lang.Object r1 = r0.body()     // Catch: java.lang.Throwable -> L70
                        java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L70
                        if (r1 == 0) goto L57
                        boolean r0 = com.bytedance.commerce.base.string.StringUtilKt.isNotNullOrEmpty(r1)     // Catch: java.lang.Throwable -> L48
                        if (r0 == 0) goto L42
                        org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L48
                        r0.<init>(r1)     // Catch: java.lang.Throwable -> L48
                        goto L67
                    L42:
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L48
                        kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L48
                        goto L57
                    L48:
                        r2 = move-exception
                        java.lang.String r1 = "c.s.a.u.aw.com2.sd.int12.sch32"
                        java.lang.String r0 = "tjsonobornu"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r1, r0, r3, r4)     // Catch: java.lang.Throwable -> L70
                        java.lang.Object r0 = kotlin.ResultKt.createFailure(r2)     // Catch: java.lang.Throwable -> L70
                        kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L70
                    L57:
                        java.lang.Throwable r1 = new java.lang.Throwable     // Catch: java.lang.Throwable -> L70
                        java.lang.String r0 = "empty response error !"
                        r1.<init>(r0)     // Catch: java.lang.Throwable -> L70
                        boolean r0 = r9.tryOnError(r1)     // Catch: java.lang.Throwable -> L70
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Throwable -> L70
                        goto L6c
                    L67:
                        r9.onNext(r0)     // Catch: java.lang.Throwable -> L70
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L70
                    L6c:
                        kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L70
                        goto L7f
                    L70:
                        r2 = move-exception
                        java.lang.String r1 = "c.s.a.u.aw.com2.sd.int12.SchemaFromDolphinInNative$fetchSchemaFromDolphin$1$1"
                        java.lang.String r0 = "sub1"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r1, r0, r3, r4)
                        java.lang.Object r0 = kotlin.ResultKt.createFailure(r2)
                        kotlin.Result.m1866constructorimpl(r0)
                    L7f:
                        java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r0)
                        if (r0 == 0) goto L88
                        r9.tryOnError(r0)
                    L88:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C0G59.subscribe(io.reactivex.ObservableEmitter):void");
                }
            }).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new AConsumerS136S0100000_49((Function1) new ALambdaS52S0200100_49(this, System.currentTimeMillis(), config, 0), 79), new AConsumerS136S0100000_49((Function1) new ALambdaS521S0200000_49(this, config, 21), 79));
        } else {
            LJIIJ(config);
        }
        IECNativeHomeService iECNativeHomeServiceLJIILJJIL = IECNativeMallHomePageServiceImpl.LJIILJJIL();
        if (iECNativeHomeServiceLJIILJJIL != null) {
            iECNativeHomeServiceLJIILJJIL.LJI(config.LIZIZ, new ALambdaS624S0200000_49(this, config, 1));
        }
    }

    public final void LJIIIZ(C2269391DlO c2269391DlO) throws JSONException {
        Iterator<String> itKeys;
        Object objOpt;
        TransferModule transferModule;
        JSModuleManager moduleManager;
        JSModuleWrapper module;
        if (this.LJIIL != null && this.LJIILIIL != null) {
            LIZLLL().LJII = System.currentTimeMillis();
            if (this.LIZ == null) {
                this.LIZ = AbstractSchemaFromDolphin.LIZIZ();
            }
            JsWorker jsWorker = this.LIZ;
            JSModule module2 = null;
            if (jsWorker != null && (moduleManager = jsWorker.getModuleManager()) != null && (module = moduleManager.getModule("TransferModule")) != null) {
                module2 = module.getModule();
            }
            if ((module2 instanceof TransferModule) && (transferModule = (TransferModule) module2) != null) {
                transferModule.setEvent(LIZLLL());
                transferModule.setParams(LJ());
            }
            JavaOnlyMap javaOnlyMapLIZ = LIZ(c2269391DlO.LIZJ, LIZLLL(), c2269391DlO.LIZLLL);
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            JSONObject jSONObject = this.LJIILIIL;
            if (jSONObject != null && (itKeys = jSONObject.keys()) != null) {
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    JSONObject jSONObject2 = this.LJIILIIL;
                    if (jSONObject2 != null && (objOpt = jSONObject2.opt(next)) != null) {
                        javaOnlyMap.put(next, objOpt);
                    }
                }
            }
            javaOnlyMapLIZ.put("net_data", javaOnlyMap);
            JsWorker jsWorker2 = this.LIZ;
            if (jsWorker2 != null) {
                jsWorker2.setGlobalProperties(javaOnlyMapLIZ);
            }
            LIZLLL().LJIIIIZZ = System.currentTimeMillis();
            LIZLLL().LJIIJJI = System.currentTimeMillis();
            JsWorker jsWorker3 = this.LIZ;
            if (jsWorker3 != null) {
                jsWorker3.evaluateJavaScript(this.LJIIL);
            }
        }
    }

    public final Map<String, String> LJIIJJI(Uri uri, boolean z) throws JSONException {
        JavaOnlyMap javaOnlyMap;
        Object objOpt;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Object obj = LIZ(uri, LIZLLL(), z).get("query");
        if ((obj instanceof JavaOnlyMap) && (javaOnlyMap = (JavaOnlyMap) obj) != null) {
            Object obj2 = javaOnlyMap.get("page_key");
            if (obj2 == null) {
                obj2 = "";
            }
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
            linkedHashMap.put("request_page", obj2);
            JSONObject jSONObject = javaOnlyMap.toJSONObject();
            if (Intrinsics.areEqual(obj2, "order_detail") && ABManager.getInstance().getIntValue(true, "drainage_not_goto_mall", 31744, 0) != 1 && jSONObject != null) {
                jSONObject.putOpt("type", "popup");
            }
            if (jSONObject.opt("order_id") == null && (objOpt = jSONObject.opt("id")) != null) {
                jSONObject.putOpt("order_id", objOpt);
            }
            linkedHashMap.put("biz_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
        return linkedHashMap;
    }
}
