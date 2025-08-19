package com.bytedance.xbridge.cn.gen;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class bullet_Creator_startFoldButton {
    public static BridgeMethod create(final ContextProviderFactory contextProviderFactory) {
        return new BaseBridgeMethod(contextProviderFactory) { // from class: X.0pGu
            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return "startFoldButton";
            }

            @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
            }

            @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod
            public final void handle(JSONObject params, BaseBridgeMethod.IReturn iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                params.optInt("animate_delay");
                InterfaceC1509380pGv interfaceC1509380pGv = (InterfaceC1509380pGv) getContextProviderFactory().provideInstance(InterfaceC1509380pGv.class);
                if (interfaceC1509380pGv != null) {
                    interfaceC1509380pGv.LIZ();
                }
                iReturn.onSuccess(null);
            }
        };
    }
}
