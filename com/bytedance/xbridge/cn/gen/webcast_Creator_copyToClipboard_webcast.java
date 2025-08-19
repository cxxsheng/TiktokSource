package com.bytedance.xbridge.cn.gen;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.annie.xbridge.mix.IJavaMethod2Annie;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.sdk.xbridge.cn.service.IContainerInstance;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class webcast_Creator_copyToClipboard_webcast {
    public static BridgeMethod create(final ContextProviderFactory contextProviderFactory) {
        return new IJavaMethod2Annie(contextProviderFactory) { // from class: X.0nBg
            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return "copyToClipboard";
            }

            @Override // com.bytedance.android.annie.xbridge.mix.IJavaMethod2Annie, com.bytedance.android.annie.xbridge.mix.BaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
            }

            @Override // com.bytedance.android.annie.xbridge.mix.IJavaMethod2Annie
            public final IJavaMethod createIJavaMethod(ContextProviderFactory providerFactory) {
                Context context;
                Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
                IContainerInstance iContainerInstance = (IContainerInstance) providerFactory.provideInstance(IContainerInstance.class);
                if (iContainerInstance != null) {
                    context = iContainerInstance.context();
                } else {
                    context = null;
                }
                return new C1427120n8F(new WeakReference(context));
            }
        };
    }
}
