package com.bytedance.xbridge.cn.gen;

import X.AbstractC1123770fEy;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class xbridge2_Creator_openImBulletContainer {
    public static final xbridge2_Creator_openImBulletContainer INSTANCE = new xbridge2_Creator_openImBulletContainer();

    @JvmStatic
    public static final IDLXBridgeMethod create() {
        return new AbstractC1123770fEy() { // from class: X.0fEx
            public long d;

            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                Long lValueOf;
                InterfaceC1123780fEz params = (InterfaceC1123780fEz) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                this.d = System.currentTimeMillis();
                String conversationId = params.getConversationId();
                String messageId = params.getMessageId();
                int iIntValue = params.getOpenMode().intValue();
                Number timeout = params.getTimeout();
                if (timeout != null) {
                    lValueOf = Long.valueOf(timeout.longValue());
                } else {
                    lValueOf = null;
                }
                Map<String, Object> imDynamicPatch = params.getImDynamicPatch();
                Intrinsics.checkNotNull(imDynamicPatch, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.Any>");
                C408360Ft1 c408360Ft1 = new C408360Ft1(conversationId, messageId, iIntValue, lValueOf, (HashMap) imDynamicPatch, Intrinsics.areEqual((Object) params.getShouldForbidMsgScroll(), (Object) 1));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("event: ");
                sb.append(c408360Ft1);
                IMLog.i(StringBuilderCache.release(sb));
                EventBusWrapper.post(c408360Ft1);
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1123750fEw.class);
                ((InterfaceC1123750fEw) xBaseModelCreateXModel).setCode(1);
                callback.onSuccess((XBaseResultModel) xBaseModelCreateXModel, "事件已触达");
                C553401yz.LIZ(0, this.a, System.currentTimeMillis() - this.d, String.valueOf(params.toJSON()), null, null);
            }
        };
    }
}
