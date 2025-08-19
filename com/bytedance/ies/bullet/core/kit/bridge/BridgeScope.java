package com.bytedance.ies.bullet.core.kit.bridge;

import com.bytedance.ies.bullet.core.kit.bridge.IBridgeScope;
import com.bytedance.ies.bullet.core.kit.bridge.IIDLGenericBridgeMethod;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS607S0200000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class BridgeScope implements IBridgeScope {
    public static final /* synthetic */ int e = 0;
    public final String a;
    public final Map<String, IBridgeScope> b;
    public final Map<String, IGenericBridgeMethod> c;
    public Function1<? super IGenericBridgeMethod, Unit> d;

    @Override // com.bytedance.ies.bullet.core.kit.bridge.IBridgeScope
    public final Map<String, IBridgeScope> Zu() {
        return this.b;
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.IBridgeScope
    public final String getName() {
        return this.a;
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.IBridgeScope
    public final Map<String, IGenericBridgeMethod> tU() {
        return this.c;
    }

    @Override // com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
        Iterator<Map.Entry<String, IBridgeScope>> it = this.b.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().release();
        }
        Iterator<Map.Entry<String, IGenericBridgeMethod>> it2 = this.c.entrySet().iterator();
        while (it2.hasNext()) {
            it2.next().getValue().release();
        }
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.IBridgeScope
    public final void GU(Function2<? super List<? extends IBridgeScope>, ? super IGenericBridgeMethod, Unit> handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        Iterator<Map.Entry<String, IBridgeScope>> it = this.b.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().GU(new ALambdaS607S0200000_31((Function2) handler, (Function2<? super List<? extends IBridgeScope>, ? super IGenericBridgeMethod, Unit>) this, (BridgeScope) 4));
        }
        Iterator<Map.Entry<String, IGenericBridgeMethod>> it2 = this.c.entrySet().iterator();
        while (it2.hasNext()) {
            handler.invoke(CollectionsKt__CollectionsJVMKt.listOf(this), it2.next().getValue());
        }
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.IBridgeScope
    public final void Tf(IBridgeScope otherScope, boolean z) {
        Intrinsics.checkNotNullParameter(otherScope, "otherScope");
        for (Map.Entry<String, IGenericBridgeMethod> entry : otherScope.tU().entrySet()) {
            if (this.c.containsKey(entry.getKey())) {
                if (z) {
                    IGenericBridgeMethod iGenericBridgeMethod = this.c.get(entry.getKey());
                    if (iGenericBridgeMethod != null) {
                        iGenericBridgeMethod.release();
                    }
                    this.c.put(entry.getKey(), entry.getValue());
                } else {
                    entry.getValue().release();
                }
            } else {
                this.c.put(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry<String, IBridgeScope> entry2 : otherScope.Zu().entrySet()) {
            if (this.b.containsKey(entry2.getKey())) {
                IBridgeScope iBridgeScope = this.b.get(entry2.getKey());
                if (iBridgeScope != null) {
                    iBridgeScope.Tf(entry2.getValue(), z);
                }
            } else {
                this.b.put(entry2.getKey(), entry2.getValue());
            }
        }
    }

    public BridgeScope(String str, Map map, Map map2) {
        this.a = str;
        this.b = map;
        this.c = map2;
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.IBridgeScope
    public final void o5(List<String> scopeNames, Object params, IGenericBridgeMethod.ICallback callback, Function1<? super Throwable, Unit> reject) {
        Intrinsics.checkNotNullParameter(scopeNames, "scopeNames");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(reject, "reject");
        int size = scopeNames.size();
        if (size != 0) {
            if (size != 1) {
                String str = (String) CollectionsKt___CollectionsKt.first((List) scopeNames);
                IBridgeScope iBridgeScope = this.b.get(str);
                if (iBridgeScope == null) {
                    reject.invoke(new IBridgeScope.BridgeNotFoundException(str));
                    return;
                } else {
                    this.d = this.d;
                    iBridgeScope.o5(scopeNames.subList(1, scopeNames.size()), params, callback, reject);
                    return;
                }
            }
            String str2 = (String) CollectionsKt___CollectionsKt.first((List) scopeNames);
            IGenericBridgeMethod iGenericBridgeMethod = this.c.get(str2);
            if (iGenericBridgeMethod == null) {
                reject.invoke(new IBridgeScope.BridgeNotFoundException(str2));
                return;
            }
            if (iGenericBridgeMethod instanceof IBridgeMethod) {
                Function1<? super IGenericBridgeMethod, Unit> function1 = this.d;
                if (function1 != null) {
                    function1.invoke(iGenericBridgeMethod);
                }
                ((IBridgeMethod) iGenericBridgeMethod).handle((JSONObject) params, (IBridgeMethod.ICallback) callback);
                return;
            }
            if (!(iGenericBridgeMethod instanceof IIDLGenericBridgeMethod)) {
                return;
            }
            Function1<? super IGenericBridgeMethod, Unit> function12 = this.d;
            if (function12 != null) {
                function12.invoke(iGenericBridgeMethod);
            }
            IIDLGenericBridgeMethod iIDLGenericBridgeMethod = (IIDLGenericBridgeMethod) iGenericBridgeMethod;
            if (iIDLGenericBridgeMethod == null) {
                return;
            }
            BridgeMethodKt.actualHandle(iIDLGenericBridgeMethod, params, (IIDLGenericBridgeMethod.ICallback) callback);
            return;
        }
        reject.invoke(new IBridgeScope.BridgeNotFoundException("[unknown]"));
    }
}
