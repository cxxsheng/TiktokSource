package com.bytedance.xbridge.cn.gen;

import X.AbstractC20320214Wf;
import bytekn.foundation.logger.Log;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.aggregation.story.util.Story24Helper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public class xbridge3_Creator_NewStoryPopView {
    public static IDLXBridgeMethod create() {
        return new AbstractC20320214Wf() { // from class: X.14Wj
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                InterfaceC20320314Wg params = (InterfaceC20320314Wg) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (Intrinsics.areEqual(params.getDidShow(), Boolean.TRUE)) {
                    String str = Story24Helper.LIZ;
                    String curUserId = AccountProxyService.userService().getCurUserId();
                    Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
                    ((Keva) Story24Helper.LIZIZ.getValue()).storeBoolean(curUserId, true);
                }
                String str2 = Story24Helper.LIZ;
                Log log = Log.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("current eduType = ");
                sb.append(str2);
                log.d("NewStoryPopViewMethod", StringBuilderCache.release(sb));
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC20320414Wh.class);
                ((InterfaceC20320414Wh) xBaseModelCreateXModel).setEduType(str2);
                callback.onSuccess((XBaseResultModel) xBaseModelCreateXModel, "");
            }
        };
    }
}
