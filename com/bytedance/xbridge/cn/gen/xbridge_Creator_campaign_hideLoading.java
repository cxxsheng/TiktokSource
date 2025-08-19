package com.bytedance.xbridge.cn.gen;

import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.params.XDefaultParamModel;
import com.bytedance.ies.xbridge.model.results.XDefaultResultModel;
import com.bytedance.ies.xbridge.ui.base.AbsXHideLoadingMethod;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class xbridge_Creator_campaign_hideLoading {
    public static XBridgeMethod create() {
        return new AbsXHideLoadingMethod() { // from class: X.0p6A
            public final String a = "campaign.hideLoading";
            public final XBridgeMethod.Access b = XBridgeMethod.Access.PRIVATE;

            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
            }

            @Override // com.bytedance.ies.xbridge.ui.base.AbsXHideLoadingMethod, com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod
            public final XBridgeMethod.Access getAccess() {
                return this.b;
            }

            @Override // com.bytedance.ies.xbridge.ui.base.AbsXHideLoadingMethod, com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.ies.xbridge.ui.base.AbsXHideLoadingMethod
            public final void handle(XDefaultParamModel params, AbsXHideLoadingMethod.XHideLoadingCallback callback, XBridgePlatformType type) {
                ContextProviderFactory contextProviderFactory;
                BulletContainerView bulletContainerView;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                XContextProviderFactory contextProviderFactory2 = getContextProviderFactory();
                if (contextProviderFactory2 != null) {
                    contextProviderFactory = (ContextProviderFactory) contextProviderFactory2.provideInstance(ContextProviderFactory.class);
                } else {
                    contextProviderFactory = null;
                }
                IBulletContainer iBulletContainer = (IBulletContainer) provideContext(IBulletContainer.class);
                if (iBulletContainer == null) {
                    if (contextProviderFactory != null) {
                        iBulletContainer = (IBulletContainer) contextProviderFactory.provideInstance(IBulletContainer.class);
                    } else {
                        iBulletContainer = null;
                    }
                }
                if (iBulletContainer instanceof BulletContainerView) {
                    bulletContainerView = (BulletContainerView) iBulletContainer;
                } else {
                    bulletContainerView = null;
                }
                if (bulletContainerView != null) {
                    bulletContainerView.dispatchHideLoading();
                    AbsXHideLoadingMethod.XHideLoadingCallback.DefaultImpls.onSuccess$default(callback, new XDefaultResultModel(), null, 2, null);
                } else {
                    AbsXHideLoadingMethod.XHideLoadingCallback.DefaultImpls.onFailure$default(callback, 0, null, 2, null);
                }
            }
        };
    }
}
