package com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.annie_cjh5;

import android.content.Context;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.base.IXPayBaseMethod;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class XPaySendPageStatus extends IXPayBaseMethod {
    public final String h = "ttcjpay.sendPageStatus";

    @Override // com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.base.IXPayBaseMethod
    public final void LIZ(Context context, JSONObject params, IXPayBaseMethod.AnonymousClass2 callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final String getName() {
        return this.h;
    }
}
