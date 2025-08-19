package com.bytedance.xbridge.cn.gen;

import X.AbstractC1221650hmq;
import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class bullet_Creator_openAdLiveLandingPage {
    public static BridgeMethod create(final ContextProviderFactory contextProviderFactory) {
        return new AbstractC1221650hmq(contextProviderFactory) { // from class: X.0pI4
            public final String c;

            @Override // X.AbstractC1221650hmq, X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.c;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(contextProviderFactory, "provider");
                this.c = "openAdLiveLandingPage";
            }

            @Override // X.AbstractC1221650hmq
            public final IJavaMethod createIJavaMethod(ContextProviderFactory providerFactory) {
                View viewRealView;
                IKitViewService kitView;
                Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
                IESJsBridge iESJsBridge = (IESJsBridge) providerFactory.provideInstance(IESJsBridge.class);
                if (iESJsBridge == null || (viewRealView = iESJsBridge.getWebView()) == null) {
                    IBulletContainer kitContainerApi = getKitContainerApi();
                    if (kitContainerApi != null && (kitView = kitContainerApi.getKitView()) != null) {
                        viewRealView = kitView.realView();
                    } else {
                        viewRealView = null;
                    }
                    if (!(viewRealView instanceof WebView)) {
                        viewRealView = null;
                    }
                }
                Object objProvideInstance = providerFactory.provideInstance(Context.class);
                if (viewRealView == null) {
                    return null;
                }
                C1508560pFb c1508560pFb = new C1508560pFb(new WeakReference(objProvideInstance));
                viewRealView.hashCode();
                return c1508560pFb;
            }
        };
    }
}
