package com.bytedance.ies.ugc.aweme.hunter.background_js.jsb;

import X.C1520780pZJ;
import X.C1GSN;
import X.InterfaceC1520640pZ5;
import android.content.Context;
import android.view.View;
import com.bytedance.sdk.xbridge.cn.PlatformType;
import com.bytedance.sdk.xbridge.cn.XBridge;
import com.bytedance.sdk.xbridge.cn.protocol.BDXBridge;
import com.bytedance.sdk.xbridge.cn.protocol.BaseBridgeHandler;
import com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall;
import com.bytedance.sdk.xbridge.cn.registry.core.BaseBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.BridgeCallContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.service.JSEventDelegate;
import com.lynx.react.bridge.ReadableMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class BackgroundJSBDXBridge extends BDXBridge<ReadableMap, Object> implements JSEventDelegate {
    public C1GSN LJIIJJI;
    public final Lazy LJIIL;
    public final C1520780pZJ LJIILIIL;

    public final void LIZJ() {
        initialize(this.LJIILIIL);
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.BDXBridge
    public final InterfaceC1520640pZ5<ReadableMap, Object> getBridgeCallInterceptor() {
        return new InterfaceC1520640pZ5<ReadableMap, Object>() { // from class: X.0pZC
            @Override // X.InterfaceC1520640pZ5
            public final boolean LIZ(InterfaceC1520580pYz interfaceC1520580pYz, BaseBridgeCall call, BridgeCallContext bridgeContext) {
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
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
    public final void onRelease() {
        release();
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.BDXBridge
    public final BaseBridgeHandler<ReadableMap, Object> getBridgeHandler() {
        return (BaseBridgeHandler) this.LJIIL.getValue();
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.BDXBridge
    public final IDLXBridgeMethod.XBridgeThreadType getThreadType(BaseBridgeCall<ReadableMap> call) {
        Intrinsics.checkNotNullParameter(call, "call");
        return IDLXBridgeMethod.XBridgeThreadType.ASYNC_THREAD;
    }

    @Override // com.bytedance.sdk.xbridge.cn.service.JSEventDelegate
    public final void sendJSEvent(String eventName, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        C1GSN c1gsn = this.LJIIJJI;
        if (c1gsn != null) {
            c1gsn.LIZIZ(eventName, map);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0pZJ] */
    public BackgroundJSBDXBridge(Context context, String containerID) {
        super(context, containerID);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerID, "containerID");
        this.LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(175));
        this.LJIILIIL = new BaseBDXBridgeContext(containerID, new View(context), context, this) { // from class: X.0pZJ
            public final JSEventDelegate LIZ;
            public final PlatformType LIZIZ;

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
            public final JSEventDelegate getJsEventDelegate() {
                return this.LIZ;
            }

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
            public final PlatformType getPlatformType() {
                return this.LIZIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(containerID, view, "");
                Intrinsics.checkNotNullParameter(containerID, "containerID");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(this, "jsEventDelegate");
                this.LIZ = this;
                this.LIZIZ = PlatformType.WORKER;
            }
        };
    }
}
