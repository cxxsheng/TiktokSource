package com.bytedance.xbridge.cn.gen;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.annie.xbridge.mix.IStatefulToXBridge;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.bullet.xbridge.idlbridges.LiveSendMessageMethod;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class LiveSendMessageMethod_xbridge_V3 extends IStatefulToXBridge {
    public final String name;

    @Override // com.bytedance.android.annie.xbridge.mix.IStatefulToXBridge, com.bytedance.android.annie.xbridge.mix.BaseA2BBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public String getName() {
        return this.name;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveSendMessageMethod_xbridge_V3(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.name = "live.sendMessage";
    }

    @Override // com.bytedance.android.annie.xbridge.mix.IStatefulToXBridge
    public BaseStatefulMethod<Object, Object> createStatefulMethod(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new LiveSendMessageMethod();
    }
}
