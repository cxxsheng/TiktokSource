package com.bytedance.xbridge.cn.gen;

import X.AbstractC1492750oq6;
import android.content.Context;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.following.qa.QuestionAnswerUtil;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes26.dex */
public class xbridge2_Creator_openQAInput {
    public static IDLXBridgeMethod create() {
        return new AbstractC1492750oq6() { // from class: X.0oq9
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                Long lValueOf;
                InterfaceC1492790oqA params = (InterfaceC1492790oqA) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                Context context = (Context) provideContext(Context.class);
                if (context != null) {
                    String askedUid = params.getAskedUid();
                    if (askedUid != null) {
                        lValueOf = Long.valueOf(Long.parseLong(askedUid));
                    } else {
                        lValueOf = null;
                    }
                    QuestionAnswerUtil.LIZJ(context, Integer.valueOf(Integer.parseInt(params.getSource())), lValueOf, params.getEnterFrom(), params.getPreviousPage(), null);
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1492760oq7.class)), null, 2, null);
                    return;
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, -2, "no context", null, 4, null);
            }
        };
    }
}
