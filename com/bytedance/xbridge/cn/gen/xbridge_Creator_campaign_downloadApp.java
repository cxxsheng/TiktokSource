package com.bytedance.xbridge.cn.gen;

import X.C1EIK;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class xbridge_Creator_campaign_downloadApp {
    public static XBridgeMethod create() {
        return new C1EIK() { // from class: X.0fuT
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod
            public final <T> T provideContext(Class<T> clz) {
                ContextProviderFactory contextProviderFactory;
                T t2;
                Intrinsics.checkNotNullParameter(clz, "clz");
                XContextProviderFactory contextProviderFactory2 = getContextProviderFactory();
                if (contextProviderFactory2 != null && (contextProviderFactory = (ContextProviderFactory) contextProviderFactory2.provideInstance(ContextProviderFactory.class)) != null && (t2 = (T) contextProviderFactory.provideInstance(clz)) != null) {
                    return t2;
                }
                XContextProviderFactory contextProviderFactory3 = getContextProviderFactory();
                if (contextProviderFactory3 == null) {
                    return null;
                }
                return (T) contextProviderFactory3.provideInstance(clz);
            }
        };
    }
}
