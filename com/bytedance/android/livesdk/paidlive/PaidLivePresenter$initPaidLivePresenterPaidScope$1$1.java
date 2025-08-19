package com.bytedance.android.livesdk.paidlive;

import X.C07V2;
import X.InterfaceC1152904We;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes34.dex */
public /* synthetic */ class PaidLivePresenter$initPaidLivePresenterPaidScope$1$1 extends FunctionReferenceImpl implements Function0<C07V2> {
    public PaidLivePresenter$initPaidLivePresenterPaidScope$1$1(Object obj) {
        super(0, obj, PaidLivePresenter.class, "getPaidLiveBusiness", "getPaidLiveBusiness()Lcom/bytedance/android/livesdkapi/roomplayer/IPaidLiveBusiness;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final C07V2 invoke() {
        InterfaceC1152904We interfaceC1152904WeBusinessManager;
        ILivePlayerClient iLivePlayerClient = ((PaidLivePresenter) this.receiver).h;
        if (iLivePlayerClient != null && (interfaceC1152904WeBusinessManager = iLivePlayerClient.businessManager()) != null) {
            return (C07V2) interfaceC1152904WeBusinessManager.LIZ(C07V2.class);
        }
        return null;
    }
}
