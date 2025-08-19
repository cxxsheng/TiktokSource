package com.bytedance.xbridge.cn.gen;

import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.ad.bullet.container.IBulletRootContainer;
import com.ss.android.ugc.aweme.bullet.views.BulletCommonTitleBar;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import defpackage.i1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class xbridge3_Creator_searchLandingPageNavigationBarChangeTheme {
    public static IDLXBridgeMethod create() {
        return new i1() { // from class: X.0KCN
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                IBulletRootContainer iBulletRootContainer;
                AbstractC1549270qJG abstractC1549270qJG;
                C0KCI params = (C0KCI) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                String theme = params.getTheme();
                if (StringExtKt.isNotNullOrEmpty(theme)) {
                    ContextProviderFactory contextProviderFactory = (ContextProviderFactory) bridgeContext.getService(ContextProviderFactory.class);
                    BulletCommonTitleBar bulletCommonTitleBar = null;
                    if (contextProviderFactory != null) {
                        iBulletRootContainer = (IBulletRootContainer) contextProviderFactory.provideInstance(IBulletRootContainer.class);
                    } else {
                        iBulletRootContainer = null;
                    }
                    if ((iBulletRootContainer instanceof AbstractC1549270qJG) && (abstractC1549270qJG = (AbstractC1549270qJG) iBulletRootContainer) != null) {
                        bulletCommonTitleBar = abstractC1549270qJG.d;
                    }
                    if (Intrinsics.areEqual(theme, "light")) {
                        if (bulletCommonTitleBar != null) {
                            bulletCommonTitleBar.LJFF();
                        }
                    } else {
                        if (!Intrinsics.areEqual(theme, "dark") || bulletCommonTitleBar == null) {
                            return;
                        }
                        bulletCommonTitleBar.LJ();
                    }
                }
            }
        };
    }
}
