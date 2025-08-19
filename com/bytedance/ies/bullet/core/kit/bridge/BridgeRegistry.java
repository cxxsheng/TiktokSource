package com.bytedance.ies.bullet.core.kit.bridge;

import X.C1506060pBZ;
import X.C1506080pBb;
import X.C1506090pBc;
import X.C1517610pUC;
import X.InterfaceC1506070pBa;
import X.InterfaceC1506120pBf;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.BaseEngineGlobalConfig;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.kit.bridge.IBridgeScope;
import com.bytedance.ies.bullet.core.kit.bridge.IIDLGenericBridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IReleasable;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod;
import com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback;
import com.bytedance.ies.security.lancet.BridgeLancetCompat;
import com.bytedance.ies.security.processor.DouyinProvider;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS968S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class BridgeRegistry implements InterfaceC1506120pBf {
    public static final C1506090pBc j = new Object() { // from class: X.0pBc
    };
    public static final BridgeRegistry$Companion$SCOPE_SPLITER$1 k = new BridgeRegistry$Companion$SCOPE_SPLITER$1();
    public static final BridgeRegistry$Companion$SCOPE_JOINER$1 l = new BridgeRegistry$Companion$SCOPE_JOINER$1();
    public final BulletContext a;
    public final Function1<ContextProviderFactory, List<IGenericBridgeMethod>> b;
    public final ContextProviderFactory c;
    public final Map<String, IBridgeScope> d;
    public final Map<String, IGenericBridgeMethod> e;
    public final Lazy f;
    public boolean g;
    public boolean h;
    public Function1<? super IGenericBridgeMethod, Unit> i;

    @Override // X.InterfaceC1506120pBf
    public final boolean hasReleased() {
        return this.g;
    }

    @Override // com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
        Iterator it = ((LinkedHashMap) this.d).entrySet().iterator();
        while (it.hasNext()) {
            ((IReleasable) ((Map.Entry) it.next()).getValue()).release();
        }
        Iterator it2 = ((LinkedHashMap) this.e).entrySet().iterator();
        while (it2.hasNext()) {
            ((IReleasable) ((Map.Entry) it2.next()).getValue()).release();
        }
        ((LinkedHashMap) this.d).clear();
        ((LinkedHashMap) this.e).clear();
        this.g = true;
    }

    @Override // X.InterfaceC1506120pBf
    public final Map<String, IGenericBridgeMethod> u1() {
        AbsBulletMonitorCallback monitorCallback;
        AbsBulletMonitorCallback monitorCallback2;
        Map<String, IGenericBridgeMethod> map = this.e;
        if (!this.h) {
            BulletContext bulletContext = this.a;
            if (bulletContext != null && (monitorCallback2 = bulletContext.getMonitorCallback()) != null) {
                monitorCallback2.LJIILIIL();
            }
            List<IGenericBridgeMethod> listInvoke = this.b.invoke(this.c);
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = new StringBuilder();
            for (IGenericBridgeMethod iGenericBridgeMethod : listInvoke) {
                sb.append(iGenericBridgeMethod.getName());
                StringsKt.appendln(sb);
                IGenericBridgeMethod iGenericBridgeMethod2 = (IGenericBridgeMethod) ((LinkedHashMap) this.e).get(iGenericBridgeMethod.getName());
                if (iGenericBridgeMethod2 != null) {
                    sb2.append(iGenericBridgeMethod2.getName());
                    StringsKt.appendln(sb2);
                    iGenericBridgeMethod2.release();
                }
                this.e.put(iGenericBridgeMethod.getName(), iGenericBridgeMethod);
            }
            for (C1506080pBb c1506080pBb : (List) this.f.getValue()) {
                InterfaceC1506120pBf interfaceC1506120pBf = c1506080pBb.LIZ;
                boolean z = c1506080pBb.LIZIZ;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry<String, IGenericBridgeMethod> entry : interfaceC1506120pBf.u1().entrySet()) {
                    if (this.e.containsKey(entry.getKey())) {
                        linkedHashMap.put(entry.getKey(), MapsKt__MapsKt.mapOf(TuplesKt.to("has_been_registered", Boolean.TRUE), TuplesKt.to("useOthersOnConflict", Boolean.valueOf(z))));
                        if (z) {
                            IReleasable iReleasable = (IReleasable) ((LinkedHashMap) this.e).get(entry.getKey());
                            if (iReleasable != null) {
                                iReleasable.release();
                            }
                            this.e.put(entry.getKey(), entry.getValue());
                        } else {
                            entry.getValue().release();
                        }
                    } else {
                        linkedHashMap.put(entry.getKey(), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("has_been_registered", Boolean.FALSE)));
                        this.e.put(entry.getKey(), entry.getValue());
                    }
                }
            }
            BulletContext bulletContext2 = this.a;
            if (bulletContext2 != null && (monitorCallback = bulletContext2.getMonitorCallback()) != null) {
                monitorCallback.LJIILJJIL();
            }
            this.h = true;
        }
        return map;
    }

    @Override // X.InterfaceC1506120pBf
    public final void Sc(Function1<? super IGenericBridgeMethod, Unit> bridgePreInvokeHandler) {
        Intrinsics.checkNotNullParameter(bridgePreInvokeHandler, "bridgePreInvokeHandler");
        this.i = bridgePreInvokeHandler;
    }

    @Override // X.InterfaceC1506120pBf
    public final IGenericBridgeMethod ot(String func) {
        Intrinsics.checkNotNullParameter(func, "func");
        return (IGenericBridgeMethod) ((LinkedHashMap) u1()).get(func);
    }

    @Override // X.InterfaceC1506120pBf
    public final void fQ(IGenericBridgeMethod bridge) {
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        if (this.e.containsKey(bridge.getName())) {
            IReleasable iReleasable = (IReleasable) ((LinkedHashMap) this.e).get(bridge.getName());
            if (iReleasable != null) {
                iReleasable.release();
            }
        }
        this.e.put(bridge.getName(), bridge);
    }

    @Override // X.InterfaceC1506120pBf
    public final void Tn(Function2<? super String, ? super IGenericBridgeMethod, Unit> handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        ALambdaS968S0100000_31 aLambdaS968S0100000_31 = new ALambdaS968S0100000_31(handler, (Function2<? super String, ? super IGenericBridgeMethod, Unit>) 5);
        Iterator it = ((LinkedHashMap) this.d).entrySet().iterator();
        while (it.hasNext()) {
            ((IBridgeScope) ((Map.Entry) it.next()).getValue()).GU(aLambdaS968S0100000_31);
        }
        Iterator it2 = ((LinkedHashMap) u1()).entrySet().iterator();
        while (it2.hasNext()) {
            aLambdaS968S0100000_31.invoke(CollectionsKt__CollectionsKt.emptyList(), ((Map.Entry) it2.next()).getValue());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1506120pBf
    public final void ML(BridgeRegistry otherRegistry, boolean z) {
        Intrinsics.checkNotNullParameter(otherRegistry, "otherRegistry");
        for (Map.Entry entry : ((LinkedHashMap) otherRegistry.d).entrySet()) {
            if (this.d.containsKey(entry.getKey())) {
                IBridgeScope iBridgeScope = (IBridgeScope) ((LinkedHashMap) this.d).get(entry.getKey());
                if (iBridgeScope != null) {
                    iBridgeScope.Tf((IBridgeScope) entry.getValue(), z);
                }
            } else {
                this.d.put(entry.getKey(), entry.getValue());
            }
        }
        ((List) this.f.getValue()).add(new C1506080pBb(otherRegistry, z));
    }

    @Override // X.InterfaceC1506120pBf
    public final void PI(String funcName, Object params, IGenericBridgeMethod.ICallback callback, Function1<? super Throwable, Unit> reject) {
        Intrinsics.checkNotNullParameter(funcName, "funcName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(reject, "reject");
        if (this.g) {
            return;
        }
        new Function4<String, Object, IGenericBridgeMethod.ICallback, Function1<? super Throwable, ? extends Unit>, Unit>() { // from class: com.bytedance.ies.bullet.core.kit.bridge.BridgeRegistry$handle$impl$1
            {
                super(4);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(String str, Object params2, IGenericBridgeMethod.ICallback iCallback, Function1<? super Throwable, ? extends Unit> function1) {
                String str2;
                IGenericBridgeMethod iGenericBridgeMethodOt;
                String funcName2 = str;
                IGenericBridgeMethod.ICallback callback2 = iCallback;
                Function1<? super Throwable, ? extends Unit> reject2 = function1;
                Intrinsics.checkNotNullParameter(funcName2, "funcName");
                Intrinsics.checkNotNullParameter(params2, "params");
                Intrinsics.checkNotNullParameter(callback2, "callback");
                Intrinsics.checkNotNullParameter(reject2, "reject");
                BridgeRegistry bridgeRegistry = this.this$0;
                BridgeRegistry.j.getClass();
                List<? extends String> scopeNames = BridgeRegistry.k.invoke(funcName2);
                bridgeRegistry.getClass();
                if (scopeNames != null && !scopeNames.isEmpty()) {
                    str2 = scopeNames.get(0);
                } else {
                    str2 = "";
                }
                C1517610pUC c1517610pUCLIZ = DouyinProvider.LIZIZ().LIZ();
                if (str2.isEmpty() || (iGenericBridgeMethodOt = bridgeRegistry.ot(str2)) == null) {
                    c1517610pUCLIZ.LIZLLL(bridgeRegistry, scopeNames, new JSONObject());
                } else if (iGenericBridgeMethodOt instanceof IBridgeMethod) {
                    try {
                        c1517610pUCLIZ.LIZLLL(bridgeRegistry, scopeNames, (JSONObject) params2);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.bul.co.ki.br.BridgeRegistry", "com_bytedance_ies_bullet_core_kit_bridge_BridgeRegistry_com_bytedance_ies_security_lancet_BridgeLancetCompat_handle", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        c1517610pUCLIZ.LIZLLL(bridgeRegistry, scopeNames, new JSONObject());
                    }
                } else if (iGenericBridgeMethodOt instanceof IIDLGenericBridgeMethod) {
                    BridgeLancetCompat.asyncReport(params2, bridgeRegistry, scopeNames);
                }
                Intrinsics.checkNotNullParameter(scopeNames, "scopeNames");
                if (!bridgeRegistry.g) {
                    int size = scopeNames.size();
                    if (size != 0) {
                        if (size != 1) {
                            String str3 = (String) CollectionsKt___CollectionsKt.first((List) scopeNames);
                            IBridgeScope iBridgeScope = (IBridgeScope) ((LinkedHashMap) bridgeRegistry.d).get(str3);
                            if (iBridgeScope == 0) {
                                reject2.invoke(new IBridgeScope.BridgeNotFoundException(str3));
                            } else {
                                bridgeRegistry.i = bridgeRegistry.i;
                                iBridgeScope.o5(scopeNames.subList(1, scopeNames.size()), params2, callback2, reject2);
                            }
                        } else {
                            String str4 = (String) CollectionsKt___CollectionsKt.first((List) scopeNames);
                            IGenericBridgeMethod iGenericBridgeMethod = (IGenericBridgeMethod) ((LinkedHashMap) bridgeRegistry.u1()).get(str4);
                            if (iGenericBridgeMethod == null) {
                                reject2.invoke(new IBridgeScope.BridgeNotFoundException(str4));
                            } else if (iGenericBridgeMethod instanceof IBridgeMethod) {
                                Function1<? super IGenericBridgeMethod, Unit> function12 = bridgeRegistry.i;
                                if (function12 != null) {
                                    function12.invoke(iGenericBridgeMethod);
                                }
                                ((IBridgeMethod) iGenericBridgeMethod).handle((JSONObject) params2, (IBridgeMethod.ICallback) callback2);
                            } else if (iGenericBridgeMethod instanceof IIDLGenericBridgeMethod) {
                                Function1<? super IGenericBridgeMethod, Unit> function13 = bridgeRegistry.i;
                                if (function13 != null) {
                                    function13.invoke(iGenericBridgeMethod);
                                }
                                IIDLGenericBridgeMethod iIDLGenericBridgeMethod = (IIDLGenericBridgeMethod) iGenericBridgeMethod;
                                if (iIDLGenericBridgeMethod != null) {
                                    BridgeMethodKt.actualHandle(iIDLGenericBridgeMethod, params2, (IIDLGenericBridgeMethod.ICallback) callback2);
                                }
                            }
                        }
                    } else {
                        reject2.invoke(new IBridgeScope.BridgeNotFoundException("[unknown]"));
                    }
                }
                return Unit.INSTANCE;
            }
        }.invoke(funcName, params, callback, reject);
    }

    public BridgeRegistry(BulletContext bulletContext, List scopeProviderFactories, BaseEngineGlobalConfig.AnonymousClass1 bridgeProvider, ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(scopeProviderFactories, "scopeProviderFactories");
        Intrinsics.checkNotNullParameter(bridgeProvider, "bridgeProvider");
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = bulletContext;
        this.b = bridgeProvider;
        this.c = contextProviderFactory;
        this.d = new LinkedHashMap();
        this.e = new LinkedHashMap();
        this.f = LazyKt__LazyJVMKt.lazy((BridgeRegistry$bridgeMergeOps$2) new Function0<List<C1506080pBb>>() { // from class: com.bytedance.ies.bullet.core.kit.bridge.BridgeRegistry$bridgeMergeOps$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ List<C1506080pBb> invoke() {
                return new ArrayList();
            }
        });
        Iterator it = scopeProviderFactories.iterator();
        while (it.hasNext()) {
            InterfaceC1506070pBa interfaceC1506070pBa = (InterfaceC1506070pBa) it.next();
            this.d.put(interfaceC1506070pBa.getName(), C1506060pBZ.LIZ(interfaceC1506070pBa, this.c));
        }
    }
}
