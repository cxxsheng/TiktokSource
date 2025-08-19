package com.bytedance.xbridge.cn.gen;

import X.AbstractC1138370fcW;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes19.dex */
public class xbridge2_Creator_luckycatSendRewardInfo {
    public static IDLXBridgeMethod create() {
        return new AbstractC1138370fcW() { // from class: X.0fcV
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC1138380fcX params = (InterfaceC1138380fcX) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("amount=");
                sb.append(params.getRewardAmount());
                ALog.i("luckycatSendRewardInfo", StringBuilderCache.release(sb));
                EventBusWrapper.post(new C1130120fPD(null, null, null, Long.valueOf(params.getRewardAmount().longValue())));
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1138390fcY.class)), null, 2, null);
            }
        };
    }
}
