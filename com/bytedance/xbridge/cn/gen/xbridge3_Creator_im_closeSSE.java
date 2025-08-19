package com.bytedance.xbridge.cn.gen;

import X.AbstractC1496490ow8;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.im.business.chat.feature.aistream.SSERequestManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class xbridge3_Creator_im_closeSSE {
    public static final xbridge3_Creator_im_closeSSE INSTANCE = new xbridge3_Creator_im_closeSSE();

    @JvmStatic
    public static final IDLXBridgeMethod create() {
        return new AbstractC1496490ow8() { // from class: X.0p3T
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                InterfaceC1496500ow9 params = (InterfaceC1496500ow9) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (params.getUniqueId().length() == 0) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "uniqueId is empty", null, 4, null);
                    return;
                }
                SSERequestManager sSERequestManager = SSERequestManager.LIZ;
                String uniqueId = params.getUniqueId();
                sSERequestManager.getClass();
                Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
                IMModuleTag iMModuleTag = IMModuleTag.PETAI;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("closeRequest call, uniqueId = ");
                sb.append(uniqueId);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                C1501060p3V c1501060p3V = (C1501060p3V) ((ConcurrentHashMap) SSERequestManager.LIZIZ.getValue()).remove(uniqueId);
                if (c1501060p3V != null) {
                    Disposable disposable = c1501060p3V.LIZJ;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    C1G2P c1g2p = c1501060p3V.LIZLLL;
                    if (c1g2p != null) {
                        c1g2p.close();
                    }
                }
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1496510owA.class), null, 2, null);
            }
        };
    }
}
