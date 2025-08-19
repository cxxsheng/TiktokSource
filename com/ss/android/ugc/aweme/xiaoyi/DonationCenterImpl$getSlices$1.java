package com.ss.android.ugc.aweme.xiaoyi;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.xiaoyi.DonationCenterImpl", f = "DonationCenter.kt", i = {0}, l = {268}, m = "getSlices", n = {"slices"}, s = {"L$0"})
/* loaded from: classes36.dex */
public final class DonationCenterImpl$getSlices$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ DonationCenterImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DonationCenterImpl$getSlices$1(DonationCenterImpl donationCenterImpl, Continuation<? super DonationCenterImpl$getSlices$1> continuation) {
        super(continuation);
        this.this$0 = donationCenterImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, false, null, null, this);
    }
}
