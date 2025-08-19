package com.bytedance.minigame.merge.appbase.service.protocol.interactgame.phonenumber;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class PhoneNumberService extends ContextService<BdpAppContext> {

    public interface BindPhoneListener {
        void onFail(int i);

        void onSuccess();
    }

    public abstract IPhoneNumberManager getPhoneNumberManager();

    public abstract void requestBindPhoneNumber(BindPhoneListener bindPhoneListener);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhoneNumberService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
