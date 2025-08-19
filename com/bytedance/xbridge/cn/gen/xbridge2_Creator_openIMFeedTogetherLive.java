package com.bytedance.xbridge.cn.gen;

import X.AbstractC1492080op1;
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
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class xbridge2_Creator_openIMFeedTogetherLive {
    public static final xbridge2_Creator_openIMFeedTogetherLive INSTANCE = new xbridge2_Creator_openIMFeedTogetherLive();

    @JvmStatic
    public static final IDLXBridgeMethod create() {
        return new AbstractC1492080op1() { // from class: X.0op3
            public long d;

            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC1492090op2 params = (InterfaceC1492090op2) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                this.d = System.currentTimeMillis();
                C1492110op4 c1492110op4 = new C1492110op4(params.getAwemeType(), params.getRoomID(), params.getCid());
                StringBuilder sb = StringBuilderCache.get();
                sb.append("event: ");
                sb.append(c1492110op4);
                IMLog.i(StringBuilderCache.release(sb));
                EventBusWrapper.post(c1492110op4);
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1492060ooz.class);
                ((InterfaceC1492060ooz) xBaseModelCreateXModel).setCode(1);
                callback.onSuccess((XBaseResultModel) xBaseModelCreateXModel, "事件已触达");
                C553401yz.LIZ(0, this.a, System.currentTimeMillis() - this.d, String.valueOf(params.toJSON()), null, null);
            }
        };
    }
}
