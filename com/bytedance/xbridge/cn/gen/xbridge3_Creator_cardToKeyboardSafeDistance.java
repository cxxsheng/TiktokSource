package com.bytedance.xbridge.cn.gen;

import X.AbstractC518570KFg;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes5.dex */
public final class xbridge3_Creator_cardToKeyboardSafeDistance {
    public static final xbridge3_Creator_cardToKeyboardSafeDistance INSTANCE = new xbridge3_Creator_cardToKeyboardSafeDistance();

    @JvmStatic
    public static final IDLXBridgeMethod create() {
        return new AbstractC518570KFg() { // from class: X.0KFi
            public long c;

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final String getName() {
                return "cardToKeyboardSafeDistance";
            }

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                Long longOrNull;
                InterfaceC518600KFj params = (InterfaceC518600KFj) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                this.c = System.currentTimeMillis();
                int iIntValue = params.getDistance().intValue();
                String messageId = params.getMessageId();
                if (messageId != null) {
                    longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(messageId);
                } else {
                    longOrNull = null;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("distance=");
                sb.append(iIntValue);
                sb.append(", messageId=");
                sb.append(longOrNull);
                IMLog.i("cardToKeyboardSafeDistance", StringBuilderCache.release(sb));
                if (iIntValue < 0) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Illegal distance: ");
                    sb2.append(iIntValue);
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, StringBuilderCache.release(sb2), null, 4, null);
                    String strValueOf = String.valueOf(params.toJSON());
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("Illegal distance: ");
                    sb3.append(iIntValue);
                    C553401yz.LIZ(1, "cardToKeyboardSafeDistance", System.currentTimeMillis() - this.c, strValueOf, StringBuilderCache.release(sb3), null);
                    return;
                }
                if (longOrNull != null && longOrNull.longValue() != 0) {
                    C518610KFk.LIZ = new C518620KFl(longOrNull.longValue(), iIntValue);
                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC518560KFf.class);
                    ((InterfaceC518560KFf) xBaseModelCreateXModel).setCode(1);
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                    C553401yz.LIZ(0, "cardToKeyboardSafeDistance", System.currentTimeMillis() - this.c, String.valueOf(params.toJSON()), null, null);
                    return;
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("Illegal messageId: ");
                sb4.append(longOrNull);
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, StringBuilderCache.release(sb4), null, 4, null);
                String strValueOf2 = String.valueOf(params.toJSON());
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("Illegal messageId: ");
                sb5.append(longOrNull);
                C553401yz.LIZ(1, "cardToKeyboardSafeDistance", System.currentTimeMillis() - this.c, strValueOf2, StringBuilderCache.release(sb5), null);
            }
        };
    }
}
