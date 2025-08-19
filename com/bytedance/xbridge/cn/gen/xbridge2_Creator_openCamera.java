package com.bytedance.xbridge.cn.gen;

import X.AbstractC1495330ouG;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge2_Creator_openCamera {
    public static IDLXBridgeMethod create() {
        return new AbstractC1495330ouG() { // from class: X.0ouE
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel params, CompletionBlock callback, XBridgePlatformType type) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                ContextProviderFactory contextProviderFactory = (ContextProviderFactory) provideContext(ContextProviderFactory.class);
                if (contextProviderFactory == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "ContextProviderFactory not found", null, 4, null);
                    return;
                }
                InterfaceC687550QrG interfaceC687550QrG = (InterfaceC687550QrG) contextProviderFactory.provideInstance(InterfaceC687550QrG.class);
                if (interfaceC687550QrG == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "CameraApiComponent not found", null, 4, null);
                    return;
                }
                ComponentActivity componentActivity = (ComponentActivity) contextProviderFactory.provideInstance(FragmentActivity.class);
                if (componentActivity == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "FragmentActivity not found", null, 4, null);
                    return;
                }
                if (componentActivity.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
                    interfaceC687550QrG.CO0(null, true);
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1495320ouF.class), null, 2, null);
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("activity state is ");
                    sb.append(componentActivity.getLifecycle().getCurrentState().name());
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, StringBuilderCache.release(sb), null, 4, null);
                }
            }
        };
    }
}
