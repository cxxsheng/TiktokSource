package com.bytedance.ies.xbridge.system.bridge;

import X.AbstractC1495430ouQ;
import X.C1495440ouR;
import X.C1498640ozb;
import X.InterfaceC1495450ouS;
import android.content.Context;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.results.XDefaultResultModel;
import com.ss.android.agilelogger.ALog;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class XStopGyroscopeMethod extends AbstractC1495430ouQ {
    public final String TAG = "XStopGyroscopeMethod";

    @Override // X.AbstractC1495430ouQ
    public void handle(C1495440ouR params, InterfaceC1495450ouS callback, XBridgePlatformType type) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        if (provideContext(Context.class) == null) {
            ALog.e(this.TAG, "obtaining context, but got a null.");
            callback.onFailure(0, "context is null!!");
        } else {
            C1498640ozb.a.LIZIZ();
            callback.LIZ(new XDefaultResultModel());
        }
    }
}
