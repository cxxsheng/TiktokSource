package com.bytedance.caijing.sdk.infra.base.impl.container;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.bytedance.caijing.sdk.infra.base.impl.container.BulletServiceImpl;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.sdk.xbridge.cn.PlatformType;
import com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.service.JSEventDelegate;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class BulletServiceImpl$getBulletHelper$1$getIBDXBridgeContext$1 implements IBDXBridgeContext {
    public final BulletServiceImpl$getBulletHelper$1$getIBDXBridgeContext$1$bridgeCall$1 LIZ = new BaseBridgeCall<String>() { // from class: com.bytedance.caijing.sdk.infra.base.impl.container.BulletServiceImpl$getBulletHelper$1$getIBDXBridgeContext$1$bridgeCall$1
        public final String LJJIJL = "fakeBridgeCall";
        public final PlatformType LJJIJLIJ = PlatformType.WEB;
        public final String LJJIL = "fakeBridgeCall";

        @Override // com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall
        public final PlatformType LIZJ() {
            return this.LJJIJLIJ;
        }

        @Override // com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall
        public final String LIZLLL() {
            return this.LJJIL;
        }

        @Override // com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall
        public final String getParams() {
            return this.LJJIJL;
        }
    };
    public final String LIZIZ = "bridgeCall.id";
    public final String LIZJ = "";
    public final BulletServiceImpl$getBulletHelper$1$getIBDXBridgeContext$1$jsEventDelegate$1 LIZLLL = new JSEventDelegate() { // from class: com.bytedance.caijing.sdk.infra.base.impl.container.BulletServiceImpl$getBulletHelper$1$getIBDXBridgeContext$1$jsEventDelegate$1
        @Override // com.bytedance.sdk.xbridge.cn.service.JSEventDelegate
        public final void sendJSEvent(String eventName, Map<String, ? extends Object> map) {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
        }
    };
    public final String LJ = "";
    public final PlatformType LJFF = PlatformType.WEB;
    public final /* synthetic */ BulletServiceImpl.C2428291 LJI;

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
    public final View getEngineView() {
        return null;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
    public final void sendEvent(String eventName, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext
    public final BaseBridgeCall<?> getBridgeCall() {
        return this.LIZ;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext
    public final String getCallId() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
    public final String getContainerID() {
        return this.LIZJ;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
    public final JSEventDelegate getJsEventDelegate() {
        return this.LIZLLL;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
    public final String getNamespace() {
        return this.LJ;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
    public final PlatformType getPlatformType() {
        return this.LJFF;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
    public final Activity getOwnerActivity() {
        Context context;
        XCoreBridgeMethod xCoreBridgeMethod = (XCoreBridgeMethod) this.LJI.LIZ(XCoreBridgeMethod.class);
        if (xCoreBridgeMethod != null) {
            context = (Context) xCoreBridgeMethod.provideContext(Context.class);
        } else {
            context = null;
        }
        if (!(context instanceof Activity)) {
            return null;
        }
        return (Activity) context;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.caijing.sdk.infra.base.impl.container.BulletServiceImpl$getBulletHelper$1$getIBDXBridgeContext$1$bridgeCall$1] */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.bytedance.caijing.sdk.infra.base.impl.container.BulletServiceImpl$getBulletHelper$1$getIBDXBridgeContext$1$jsEventDelegate$1] */
    public BulletServiceImpl$getBulletHelper$1$getIBDXBridgeContext$1(BulletServiceImpl.C2428291 c2428291) {
        this.LJI = c2428291;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
    public final <T> T getService(Class<T> clazz) {
        ContextProviderFactory contextProviderFactory;
        T t2;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        XCoreBridgeMethod xCoreBridgeMethod = (XCoreBridgeMethod) this.LJI.LIZ(XCoreBridgeMethod.class);
        if (xCoreBridgeMethod == null || (t2 = (T) xCoreBridgeMethod.provideContext(clazz)) == null) {
            XCoreBridgeMethod xCoreBridgeMethod2 = (XCoreBridgeMethod) this.LJI.LIZ(XCoreBridgeMethod.class);
            if (xCoreBridgeMethod2 != null && (contextProviderFactory = (ContextProviderFactory) xCoreBridgeMethod2.provideContext(ContextProviderFactory.class)) != null) {
                return (T) contextProviderFactory.provideInstance(clazz);
            }
            return null;
        }
        return t2;
    }
}
