package com.ss.android.ugc.aweme.xiaoyi;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.xiaoyi.DonationCenterImpl", f = "DonationCenter.kt", i = {0}, l = {231}, m = "checkUpdate", n = {"hasUpdate"}, s = {"L$0"})
/* loaded from: classes36.dex */
public final class DonationCenterImpl$checkUpdate$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ DonationCenterImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DonationCenterImpl$checkUpdate$1(DonationCenterImpl donationCenterImpl, Continuation<? super DonationCenterImpl$checkUpdate$1> continuation) {
        super(continuation);
        this.this$0 = donationCenterImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, null, null, this);
    }
}
