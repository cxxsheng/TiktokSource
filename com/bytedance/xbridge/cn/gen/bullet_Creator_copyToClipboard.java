package com.bytedance.xbridge.cn.gen;

import X.AbstractC1221650hmq;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.core.model.context.IContextProvider;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class bullet_Creator_copyToClipboard {
    public static BridgeMethod create(final ContextProviderFactory contextProviderFactory) {
        return new AbstractC1221650hmq(contextProviderFactory) { // from class: X.0pLQ
            public IBridgeMethod.Access c;
            public final String d;

            @Override // X.AbstractC1221650hmq, X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final IBridgeMethod.Access getAccess() {
                return this.c;
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.d;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod
            public final void setAccess(IBridgeMethod.Access access) {
                Intrinsics.checkNotNullParameter(access, "<set-?>");
                this.c = access;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                this.c = IBridgeMethod.Access.PROTECT;
                this.d = "copyToClipboard";
            }

            @Override // X.AbstractC1221650hmq
            public final IJavaMethod createIJavaMethod(ContextProviderFactory providerFactory) {
                Object objProvideInstance;
                Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
                IContextProvider provider = providerFactory.getProvider(Context.class);
                if (provider != null) {
                    objProvideInstance = provider.provideInstance();
                } else {
                    objProvideInstance = null;
                }
                return new C0VTO(new WeakReference(objProvideInstance));
            }
        };
    }
}
