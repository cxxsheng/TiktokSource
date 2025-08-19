package com.bytedance.xbridge.cn.gen;

import android.content.Context;
import android.view.View;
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
public class webcast_Creator_openLive_webcast {
    public static BridgeMethod create(final ContextProviderFactory contextProviderFactory) {
        return new IJavaMethod2Annie(contextProviderFactory) { // from class: X.0nBh
            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return "openLive";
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
                View view = null;
                if (iContainerInstance != null) {
                    context = iContainerInstance.context();
                } else {
                    context = null;
                }
                WeakReference weakReference = new WeakReference(context);
                if (iContainerInstance != null) {
                    view = iContainerInstance.view();
                }
                return new C942730aWy(weakReference, new WeakReference(view));
            }
        };
    }
}
