package com.ss.android.ugc.aweme.bizlogic.imcontact;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.bizlogic.imcontact.SocialContactDataServiceImpl", f = "SocialContactDataServiceImpl.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {79}, m = "updateIMUserByNetwork-gIAlu-s", n = {"this", "readParam", "respList", "failRet", "fullList", "currentUserId", "pageCount", "needLoop", "cursor", "pageSize"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "I$2", "I$3"})
/* loaded from: classes54.dex */
public final class SocialContactDataServiceImpl$updateIMUserByNetwork$1 extends ContinuationImpl {
    public int I$0;
    public int I$1;
    public int I$2;
    public int I$3;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ SocialContactDataServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SocialContactDataServiceImpl$updateIMUserByNetwork$1(SocialContactDataServiceImpl socialContactDataServiceImpl, Continuation<? super SocialContactDataServiceImpl$updateIMUserByNetwork$1> continuation) {
        super(continuation);
        this.this$0 = socialContactDataServiceImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objLJ = this.this$0.LJ(null, this);
        return objLJ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objLJ : Result.m1865boximpl(objLJ);
    }
}
