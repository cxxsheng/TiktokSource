package com.bytedance.xbridge.cn.gen;

import X.AbstractC543930LEu;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.openplatform.share.ShareBulletManager;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class xbridge2_Creator_openShareCallback {
    public static IDLXBridgeMethod create() {
        return new AbstractC543930LEu() { // from class: X.0LEt
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC543940LEv params = (InterfaceC543940LEv) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                ShareBulletManager value = ShareBulletManager.LIZIZ.getValue();
                String openShareId = params.getOpenShareId();
                value.getClass();
                Intrinsics.checkNotNullParameter(openShareId, "openShareId");
                C0LEX c0lex = (C0LEX) ((ConcurrentHashMap) value.LIZ.getValue()).get(openShareId);
                if (c0lex == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "not find listener", null, 4, null);
                } else {
                    c0lex.LIZ(params.getType(), params.getData());
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC543950LEw.class), null, 2, null);
                }
            }
        };
    }
}
