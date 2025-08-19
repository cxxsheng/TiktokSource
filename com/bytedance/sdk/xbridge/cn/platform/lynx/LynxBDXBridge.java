package com.bytedance.sdk.xbridge.cn.platform.lynx;

import X.C1508130pEu;
import X.C1520830pZO;
import X.InterfaceC1520640pZ5;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.PlatformType;
import com.bytedance.sdk.xbridge.cn.XBridge;
import com.bytedance.sdk.xbridge.cn.optimize.OptimizeConfigKt;
import com.bytedance.sdk.xbridge.cn.protocol.BDXBridge;
import com.bytedance.sdk.xbridge.cn.protocol.BaseBridgeHandler;
import com.bytedance.sdk.xbridge.cn.protocol.BridgeResultCallback;
import com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall;
import com.bytedance.sdk.xbridge.cn.registry.core.BridgeCallContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.service.JSEventDelegate;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.LynxViewBuilder;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class LynxBDXBridge extends BDXBridge<ReadableMap, Object> implements JSEventDelegate {
    public final String LJIIJJI;
    public String LJIIL;
    public LynxBridgeContext LJIILIIL;
    public final Lazy LJIILJJIL;
    public boolean LJIILL;
    public final HashSet<String> LJIILLIIL;
    public List<C1520830pZO> LJIIZILJ;
    public Boolean LJIJ;
    public volatile List<Function0<Unit>> LJIJI;

    @Override // com.bytedance.sdk.xbridge.cn.protocol.BDXBridge
    public final InterfaceC1520640pZ5<ReadableMap, Object> getBridgeCallInterceptor() {
        return new InterfaceC1520640pZ5<ReadableMap, Object>() { // from class: X.0pZB
            @Override // X.InterfaceC1520640pZ5
            public final boolean LIZ(InterfaceC1520580pYz interfaceC1520580pYz, BaseBridgeCall call, BridgeCallContext bridgeContext) {
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                call.LJJIIJZLJL = this.LIZ.LJIILL;
                InterfaceC1520640pZ5<Object, Object> interfaceC1520640pZ5 = XBridge.INSTANCE.getConfig().LIZJ;
                if (interfaceC1520640pZ5 != null) {
                    Intrinsics.checkNotNull(interfaceC1520580pYz, "null cannot be cast to non-null type com.bytedance.sdk.xbridge.cn.protocol.IBridgeInterceptorCallback<kotlin.Any>");
                    return interfaceC1520640pZ5.LIZ(interfaceC1520580pYz, call, bridgeContext);
                }
                return false;
            }
        };
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.BDXBridge
    public final boolean hasAsyncTask() {
        if (this.LJIJI != null) {
            return true;
        }
        return false;
    }

    public final LynxBridgeContext LIZJ() {
        LynxBridgeContext lynxBridgeContext = this.LJIILIIL;
        if (lynxBridgeContext != null) {
            return lynxBridgeContext;
        }
        Intrinsics.throwUninitializedPropertyAccessException("lynxBridgeContext");
        return null;
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.BDXBridge
    public final BaseBridgeHandler<ReadableMap, Object> getBridgeHandler() {
        return (BaseBridgeHandler) this.LJIILJJIL.getValue();
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.BDXBridge
    public final void onRelease() {
        if (this.LJIILIIL != null) {
            LIZJ().release();
        }
        List<Function0<Unit>> list = this.LJIJI;
        if (list != null) {
            list.clear();
        }
        this.LJIJI = null;
    }

    public final void LJI(LynxViewBuilder lynxViewBuilder) {
        Intrinsics.checkNotNullParameter(lynxViewBuilder, "lynxViewBuilder");
        lynxViewBuilder.registerModule("bridge", XBridgeLynxModule.class, this);
    }

    public final void LIZLLL(LynxView lynxView) {
        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
        this.LJIILIIL = new LynxBridgeContext(this.LJIIJJI, lynxView, this, this.LJIIL, PlatformType.LYNX);
        initialize(LIZJ());
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.BDXBridge
    public final IDLXBridgeMethod.XBridgeThreadType getThreadType(BaseBridgeCall<ReadableMap> call) {
        List<C1520830pZO> list;
        Intrinsics.checkNotNullParameter(call, "call");
        if (!Intrinsics.areEqual(this.LJIJ, Boolean.FALSE) && (list = this.LJIIZILJ) != null) {
            return OptimizeConfigKt.LIZ(list, call);
        }
        return null;
    }

    public final void LJFF(List list, boolean z) {
        this.LJIJ = Boolean.valueOf(z);
        this.LJIIZILJ = list;
    }

    public final void LJ(LynxView lynxView, PlatformType platformType) {
        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
        Intrinsics.checkNotNullParameter(platformType, "platformType");
        this.LJIILIIL = new LynxBridgeContext(this.LJIIJJI, lynxView, this, this.LJIIL, platformType);
        initialize(LIZJ());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxBDXBridge(Context context, String containerID) {
        super(context, containerID);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerID, "containerID");
        this.LJIIJJI = containerID;
        this.LJIIL = "";
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(208));
        this.LJIILLIIL = new HashSet<>();
        this.LJIJ = Boolean.FALSE;
    }

    @Override // com.bytedance.sdk.xbridge.cn.service.JSEventDelegate
    public final void sendJSEvent(String eventName, Map<String, ? extends Object> map) {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        JSONObject jSONObject2 = new JSONObject();
        if (map != null) {
            jSONObject = new JSONObject(map);
        } else {
            jSONObject = new JSONObject();
        }
        jSONObject2.put("data", jSONObject);
        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
        LynxConvertUtils.INSTANCE.getClass();
        javaOnlyArray.pushMap(LynxConvertUtils.LJIIJJI(jSONObject2));
        LIZJ().sendGlobalEvent(eventName, javaOnlyArray);
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.BDXBridge
    public final boolean dealWithNamespace(BaseBridgeCall<ReadableMap> call, BridgeResultCallback<Object> callback) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1508130pEu c1508130pEu = (C1508130pEu) this.LJIILJJIL.getValue();
        String namespace = call.getNamespace();
        c1508130pEu.getClass();
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        c1508130pEu.LIZJ = namespace;
        if (this.LJIILLIIL.contains(call.getNamespace())) {
            BaseBridgeHandler baseBridgeHandler = (BaseBridgeHandler) this.LJIILJJIL.getValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Namespace ");
            sb.append(this.LJIIL);
            sb.append(" unknown.");
            callback.invoke(baseBridgeHandler.LIZ(call, -4, StringBuilderCache.release(sb)));
            return true;
        }
        return false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LynxBDXBridge(Context context, String containerID, String namespace) {
        this(context, containerID);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerID, "containerID");
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        this.LJIIL = namespace;
    }
}
