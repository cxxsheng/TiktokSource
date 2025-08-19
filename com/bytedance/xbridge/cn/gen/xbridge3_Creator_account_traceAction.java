package com.bytedance.xbridge.cn.gen;

import X.AbstractC805370Vbo;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes13.dex */
public class xbridge3_Creator_account_traceAction {
    public static IDLXBridgeMethod create() {
        return new AbstractC805370Vbo() { // from class: X.0Vbn
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                InterfaceC805380Vbp params = (InterfaceC805380Vbp) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("params is action = ");
                sb.append(params.getAction());
                sb.append(" scene = ");
                sb.append(params.getScene());
                AccountLog.LIZJ("account.traceAction", StringBuilderCache.release(sb));
                String action = params.getAction();
                int iHashCode = action.hashCode();
                if (iHashCode != -30541558) {
                    if (iHashCode != 3540994) {
                        if (iHashCode == 109757538 && action.equals("start")) {
                            if (StringUtilsKt.isNonNullOrEmpty(params.getScene())) {
                                C0VIP.LIZ(params.getScene());
                                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC805390Vbq.class)), null, 2, null);
                                return;
                            } else {
                                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "scene is null or empty", null, 4, null);
                                return;
                            }
                        }
                    } else if (action.equals("stop")) {
                        if (TextUtils.equals(C0VIP.LIZ, params.getScene())) {
                            C0VIP.LIZ = null;
                            C0VIP.LIZIZ = null;
                        }
                        CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC805390Vbq.class)), null, 2, null);
                        return;
                    }
                } else if (action.equals("getTraceId")) {
                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC805390Vbq.class));
                    ((InterfaceC805390Vbq) xBaseModelCreateXModel).setTraceId(C0VIP.LIZIZ);
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("action is invalidate action = ");
                sb2.append(params.getAction());
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, StringBuilderCache.release(sb2), null, 4, null);
            }
        };
    }
}
