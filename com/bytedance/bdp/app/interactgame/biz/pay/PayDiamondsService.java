package com.bytedance.bdp.app.interactgame.biz.pay;

import X.C488010IyC;
import X.InterfaceC487990IyA;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class PayDiamondsService extends ContextService<BdpAppContext> {
    public static final C488010IyC Companion = new Object() { // from class: X.0IyC
    };

    public abstract void onPayResult(int i, int i2);

    public abstract void startPay(String str, String str2, String str3, String str4, InterfaceC487990IyA interfaceC487990IyA);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PayDiamondsService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
