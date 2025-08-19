package com.ss.android.ugc.aweme.profile.bridge;

import X.AbstractC1495520ouZ;
import X.InterfaceC1495530oua;
import X.InterfaceC1495540oub;
import android.content.Context;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class ShareLiveTicketMethod extends AbstractC1495520ouZ implements StatefulMethod {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 417));

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
        InterfaceC1495530oua params = (InterfaceC1495530oua) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        if (this.d.getValue() != null) {
            LiveOuterService.LLLLLLIL().LJJJJJL((Context) this.d.getValue(), Boolean.valueOf(params.getShowPushPanel()), params.getEnterFrom(), params.getTicketGenerate(), params.getExtraParams());
            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1495540oub.class);
            InterfaceC1495540oub interfaceC1495540oub = (InterfaceC1495540oub) xBaseModelCreateXModel;
            interfaceC1495540oub.setCode(1);
            interfaceC1495540oub.setMsg("");
            CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            return;
        }
        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "params is null or context is null", null, 4, null);
    }
}
