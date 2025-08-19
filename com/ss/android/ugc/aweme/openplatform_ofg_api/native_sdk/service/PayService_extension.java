package com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.service;

import X.C1349110l6Q;
import X.InterfaceC19858112g4;
import X.InterfaceC19859512gI;
import android.content.Context;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgToken;
import com.ss.android.ugc.aweme.pay.service.IPayService;
import java.lang.ref.WeakReference;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class PayService_extension {
    public static final PayService_extension INSTANCE = new PayService_extension();

    @JvmStatic
    public static final InterfaceC19859512gI newPayTransaction(IPayService iPayService, WeakReference<Context> weakReference, InterfaceC19858112g4 interfaceC19858112g4, OfgToken ofgToken) {
        Intrinsics.checkNotNullParameter(iPayService, "<this>");
        Intrinsics.checkNotNullParameter(ofgToken, "ofgToken");
        IOpenForGoodNativeService.LIZ.getClass();
        C1349110l6Q.LIZ().LIZ(ofgToken, "native.pay.alipay");
        return iPayService.LIZIZ(weakReference, interfaceC19858112g4);
    }
}
