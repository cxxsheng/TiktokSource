package com.bytedance.xbridge.cn.gen;

import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.ad.bullet.container.IBulletRootContainer;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.j1;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class xbridge3_Creator_searchLandingPageNavigationBarConfigShareInfo {
    public static IDLXBridgeMethod create() {
        return new j1() { // from class: X.0KCM
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                AbstractC1549270qJG abstractC1549270qJG;
                C0KCK params = (C0KCK) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Map<String, Object> shareInfo = params.getShareInfo();
                ContextProviderFactory contextProviderFactory = (ContextProviderFactory) bridgeContext.getService(ContextProviderFactory.class);
                IBulletRootContainer iBulletRootContainer = null;
                if (contextProviderFactory != null) {
                    iBulletRootContainer = (IBulletRootContainer) contextProviderFactory.provideInstance(IBulletRootContainer.class);
                }
                if ((iBulletRootContainer instanceof AbstractC1549270qJG) && (abstractC1549270qJG = (AbstractC1549270qJG) iBulletRootContainer) != null) {
                    Object obj = shareInfo.get(MiPushMessage.KEY_TITLE);
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                    String str = (String) obj;
                    Intrinsics.checkNotNullParameter(str, "<set-?>");
                    abstractC1549270qJG.g = str;
                    Object obj2 = shareInfo.get("desc");
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
                    String str2 = (String) obj2;
                    Intrinsics.checkNotNullParameter(str2, "<set-?>");
                    abstractC1549270qJG.h = str2;
                    Object obj3 = shareInfo.get("image");
                    Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
                    String str3 = (String) obj3;
                    Intrinsics.checkNotNullParameter(str3, "<set-?>");
                    abstractC1549270qJG.i = str3;
                }
            }
        };
    }
}
