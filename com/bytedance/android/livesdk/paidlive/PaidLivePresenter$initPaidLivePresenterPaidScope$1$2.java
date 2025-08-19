package com.bytedance.android.livesdk.paidlive;

import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes34.dex */
public /* synthetic */ class PaidLivePresenter$initPaidLivePresenterPaidScope$1$2 extends FunctionReferenceImpl implements Function0<ILivePlayerClient> {
    public PaidLivePresenter$initPaidLivePresenterPaidScope$1$2(Object obj) {
        super(0, obj, PaidLivePresenter.class, "getPaidLiveClient", "getPaidLiveClient()Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerClient;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final ILivePlayerClient invoke() {
        return ((PaidLivePresenter) this.receiver).h;
    }
}
