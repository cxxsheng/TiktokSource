package com.bytedance.xbridge.cn.gen;

import X.AbstractC1558420qY1;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class bullet_Creator_getFeedRoomInfo {
    public static BridgeMethod create(final ContextProviderFactory contextProviderFactory) {
        return new AbstractC1558420qY1(contextProviderFactory) { // from class: X.0qu0
            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return "getFeedRoomInfo";
            }

            @Override // X.AbstractC1558420qY1, X.AbstractC1221650hmq, X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(contextProviderFactory, "provider");
            }
        };
    }
}
