package com.bytedance.xbridge.cn.gen;

import X.AbstractC1124980fGv;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.poi.virgo.VirgoStrategyType;
import com.ss.android.ugc.aweme.virgo.VirgoServiceImpl;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS150S1100000_25;
import kotlin.jvm.internal.ALambdaS93S1300000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class xbridge2_Creator_localLife_addStrategyObserver {
    public static IDLXBridgeMethod create() {
        return new AbstractC1124980fGv() { // from class: X.0fGu
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                IBulletContainer iBulletContainer;
                Object obj;
                ContextProviderFactory contextProviderFactory;
                InterfaceC1125000fGx params = (InterfaceC1125000fGx) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                String key = params.getKey();
                if (key.length() == 0) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "key is empty", null, 4, null);
                    return;
                }
                XContextProviderFactory contextProviderFactory2 = getContextProviderFactory();
                if (contextProviderFactory2 != null && (contextProviderFactory = (ContextProviderFactory) contextProviderFactory2.provideInstance(ContextProviderFactory.class)) != null) {
                    iBulletContainer = (IBulletContainer) contextProviderFactory.provideInstance(IBulletContainer.class);
                } else {
                    iBulletContainer = null;
                }
                Map<String, Object> mapLIZIZ = VirgoServiceImpl.LJIIIIZZ().LIZIZ(key, VirgoStrategyType.Smart);
                if (mapLIZIZ != null) {
                    obj = mapLIZIZ.get(key);
                } else {
                    obj = null;
                }
                if (obj instanceof Map) {
                    Map<String, ? extends Object> map = (Map) obj;
                    if (map.get("rule") != null) {
                        VirgoServiceImpl.LJIIIIZZ().LJII(key, new ALambdaS150S1100000_25(key, iBulletContainer, 10));
                        C1GSV.LIZJ(key, MapsKt__MapsKt.toMutableMap(map), true);
                        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1124990fGw.class);
                        ((InterfaceC1124990fGw) xBaseModelCreateXModel).setValue(map);
                        CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                        return;
                    }
                    AwemeAdRankUtilsKt.runOnUIThread(new ALambdaS93S1300000_25(key, (String) callback, (CompletionBlock<InterfaceC1124990fGw>) iBulletContainer, (IBulletContainer) map, (Map<String, String>) 2));
                    return;
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "strategy is empty", null, 4, null);
            }
        };
    }
}
