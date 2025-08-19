package com.ss.android.ugc.aweme.xiaoyi;

import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.xiaoyi.DonationCenterForServer", f = "DonationCenterForServer.kt", i = {0, 0, 0, 0}, l = {BaseNotice.CREATOR}, m = "getRequestParams", n = {"this", "trigger", "clientInfoMap", "isForceUpdate"}, s = {"L$0", "L$1", "L$2", "L$3"})
/* loaded from: classes36.dex */
public final class DonationCenterForServer$getRequestParams$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ DonationCenterForServer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DonationCenterForServer$getRequestParams$1(DonationCenterForServer donationCenterForServer, Continuation<? super DonationCenterForServer$getRequestParams$1> continuation) {
        super(continuation);
        this.this$0 = donationCenterForServer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(null, null, null, this);
    }
}
