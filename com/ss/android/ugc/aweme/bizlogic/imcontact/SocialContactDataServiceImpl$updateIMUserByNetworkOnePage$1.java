package com.ss.android.ugc.aweme.bizlogic.imcontact;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.bizlogic.imcontact.SocialContactDataServiceImpl", f = "SocialContactDataServiceImpl.kt", i = {0, 0, 1}, l = {109, 136}, m = "updateIMUserByNetworkOnePage-0E7RQCE", n = {"readParam", "reportItems", "readParam"}, s = {"L$0", "L$1", "L$0"})
/* loaded from: classes54.dex */
public final class SocialContactDataServiceImpl$updateIMUserByNetworkOnePage$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ SocialContactDataServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SocialContactDataServiceImpl$updateIMUserByNetworkOnePage$1(SocialContactDataServiceImpl socialContactDataServiceImpl, Continuation<? super SocialContactDataServiceImpl$updateIMUserByNetworkOnePage$1> continuation) {
        super(continuation);
        this.this$0 = socialContactDataServiceImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objLJII = this.this$0.LJII(null, 0, this);
        return objLJII == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objLJII : Result.m1865boximpl(objLJII);
    }
}
