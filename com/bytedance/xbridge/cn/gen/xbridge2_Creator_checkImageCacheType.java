package com.bytedance.xbridge.cn.gen;

import X.AbstractC1492020oov;
import android.net.Uri;
import com.bytedance.ies.bullet.service.base.IPreLoadService;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.facebook.drawee.backends.pipeline.Fresco;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge2_Creator_checkImageCacheType {
    public static IDLXBridgeMethod create() {
        return new AbstractC1492020oov() { // from class: X.0ooy
            public static final void LIZJ(CompletionBlock<InterfaceC1492010oou> completionBlock, int i) {
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1492010oou.class);
                ((InterfaceC1492010oou) xBaseModelCreateXModel).setType(Integer.valueOf(i));
                CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            }

            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                Object cache;
                InterfaceC1492030oow params = (InterfaceC1492030oow) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                IPreLoadService iPreLoadService = (IPreLoadService) StandardServiceManager.INSTANCE.get(IPreLoadService.class);
                if (iPreLoadService != null) {
                    cache = iPreLoadService.getCache(params.getUri(), 1);
                } else {
                    cache = null;
                }
                if (cache != null) {
                    LIZJ(callback, 3);
                    return;
                }
                if (Fresco.getImagePipeline().isInBitmapMemoryCache(Uri.parse(params.getUri()))) {
                    LIZJ(callback, 1);
                } else if (Fresco.getImagePipeline().isInDiskCacheSync(Uri.parse(params.getUri()))) {
                    LIZJ(callback, 2);
                } else {
                    LIZJ(callback, 0);
                }
            }
        };
    }
}
