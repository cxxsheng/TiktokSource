package com.bytedance.xbridge.cn.gen;

import X.AbstractC514801sl;
import android.view.View;
import com.bytedance.ies.bullet.preloadv2.PreloadV2;
import com.bytedance.ies.bullet.ui.common.BulletCardView;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes26.dex */
public class xbridge3_Creator_x_reloadView {
    public static IDLXBridgeMethod create() {
        return new AbstractC514801sl() { // from class: X.0pnh
            {
                C1505900pBJ.LIZ(C1529700pnh.class, new C1505910pBK(InterfaceC514901sm.class, InterfaceC514701sk.class));
            }

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel params, CompletionBlock callback) {
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                View engineView = bridgeContext.getEngineView();
                if (engineView == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "can not get engine view", null, 4, null);
                    return;
                }
                while (true) {
                    if (!(engineView instanceof BulletCardView)) {
                        if (engineView == null) {
                            break;
                        }
                        Object parent = engineView.getParent();
                        if (parent instanceof View) {
                            engineView = (View) parent;
                        } else {
                            engineView = null;
                        }
                    } else if (engineView != null) {
                        PreloadV2.LIZ.getClass();
                        PreloadV2.LIZIZ("x.reloadView", true);
                        C1529780pnp.LJ.getClass();
                        C1529780pnp c1529780pnpLIZ = C1529800pnr.LIZ();
                        c1529780pnpLIZ.LIZJ.clear();
                        C1529710pni c1529710pni = c1529780pnpLIZ.LIZIZ;
                        if (c1529710pni != null) {
                            c1529710pni.evictAll();
                        }
                        C1529720pnj c1529720pnj = c1529780pnpLIZ.LIZ;
                        if (c1529720pnj != null) {
                            c1529720pnj.evictAll();
                        }
                        c1529780pnpLIZ.LIZLLL.clear();
                        ((BulletCardView) engineView).reLoadUri();
                        callback.onSuccess((XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC514701sk.class)), "success");
                        return;
                    }
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "can not get bullet view", null, 4, null);
            }
        };
    }
}
