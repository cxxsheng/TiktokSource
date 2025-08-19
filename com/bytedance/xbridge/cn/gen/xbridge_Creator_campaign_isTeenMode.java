package com.bytedance.xbridge.cn.gen;

import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.ss.android.ugc.aweme.compliance_protection_business.teen_mode.service.TeenModeBusinessServiceImpl;
import com.ss.android.ugc.aweme.compliance_protection_business_api.teen_mode.service.ITeenModeBusinessService;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class xbridge_Creator_campaign_isTeenMode {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0fuH
            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return "campaign.isTeenMode";
            }

            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
            }

            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod
            public final XBridgeMethod.Access getAccess() {
                return XBridgeMethod.Access.PRIVATE;
            }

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

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final void handle(XReadableMap params, XBridgeMethod.Callback callback, XBridgePlatformType type) {
                Boolean boolValueOf;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                ITeenModeBusinessService iTeenModeBusinessServiceLIZLLL = TeenModeBusinessServiceImpl.LIZLLL();
                if (iTeenModeBusinessServiceLIZLLL != null) {
                    boolValueOf = Boolean.valueOf(iTeenModeBusinessServiceLIZLLL.isTeenModeOn());
                } else {
                    boolValueOf = null;
                }
                C1149400fuJ c1149400fuJ = new C1149400fuJ(Intrinsics.areEqual(boolValueOf, Boolean.TRUE) ? 1 : 0);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("teenMode", Integer.valueOf(c1149400fuJ.LIZ));
                XCoreBridgeMethod.onSuccess$default(this, callback, linkedHashMap, null, 4, null);
            }
        };
    }
}
