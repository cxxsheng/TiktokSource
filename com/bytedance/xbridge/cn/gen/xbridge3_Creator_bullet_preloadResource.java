package com.bytedance.xbridge.cn.gen;

import X.AbstractC1122750fDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.preloadv2.PreloadV2;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge3_Creator_bullet_preloadResource {
    public static IDLXBridgeMethod create() {
        return new AbstractC1122750fDK() { // from class: X.0fGg
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                IBulletContainer iBulletContainer;
                BulletContext bulletContext;
                InterfaceC1122780fDN params = (InterfaceC1122780fDN) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                try {
                    String bid = params.getBid();
                    if ((bid == null || bid.length() == 0) && ((iBulletContainer = (IBulletContainer) C1509930pHo.LIZ(bridgeContext.getContainerID()).provideInstance(IBulletContainer.class)) == null || (bulletContext = iBulletContainer.getBulletContext()) == null || (bid = bulletContext.getBid()) == null)) {
                        bid = "default_bid";
                    }
                    String schema = params.getSchema();
                    if (schema != null && schema.length() != 0) {
                        PreloadV2.LIZ.getClass();
                        PreloadV2.LJFF(schema, bid);
                    } else {
                        Map<String, Object> config = params.getConfig();
                        if (config != null) {
                            PreloadV2 preloadV2 = PreloadV2.LIZ;
                            C1530230poY c1530230poY = new C1530230poY(new JSONObject(config));
                            preloadV2.getClass();
                            PreloadV2.LJ(c1530230poY, bid);
                        }
                    }
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1122760fDL.class)), null, 2, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.bul.pre12.js.bul34", "h", "java/lang/Exception", ProfileManager.VERSION);
                    CompletionBlock.DefaultImpls.onFailure$default(callback, -1, e.toString(), null, 4, null);
                }
            }
        };
    }
}
