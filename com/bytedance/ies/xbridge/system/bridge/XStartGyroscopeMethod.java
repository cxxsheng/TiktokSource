package com.bytedance.ies.xbridge.system.bridge;

import X.AbstractC1495490ouW;
import X.C1495500ouX;
import X.C1498640ozb;
import X.InterfaceC1495470ouU;
import android.content.Context;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.results.XDefaultResultModel;
import com.ss.android.agilelogger.ALog;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class XStartGyroscopeMethod extends AbstractC1495490ouW {
    public final String TAG = "XStartGyroscopeMethod";

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public void release() {
        super.release();
        C1498640ozb.a.LIZIZ();
    }

    @Override // X.AbstractC1495490ouW
    public void handle(C1495500ouX params, InterfaceC1495470ouU callback, XBridgePlatformType type) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        int i = params.LIZ;
        Context context = (Context) provideContext(Context.class);
        if (context == null) {
            ALog.e(this.TAG, "obtaining context, but got a null.");
            callback.onFailure(0, "context is null!!");
        } else {
            C1498640ozb.a.LIZ(context, i);
            callback.LIZ(new XDefaultResultModel());
        }
    }
}
