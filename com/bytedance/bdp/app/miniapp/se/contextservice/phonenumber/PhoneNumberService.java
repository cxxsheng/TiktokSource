package com.bytedance.bdp.app.miniapp.se.contextservice.phonenumber;

import X.InterfaceC487260Iwz;
import X.InterfaceC487270Ix0;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class PhoneNumberService extends ContextService<BdpAppContext> {
    public abstract InterfaceC487260Iwz getPhoneNumberManager();

    public abstract void requestBindPhoneNumber(InterfaceC487270Ix0 interfaceC487270Ix0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhoneNumberService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
