package com.ss.android.ugc.aweme.im.test;

import X.C376060Ei1;
import X.C376070Ei2;
import X.C376090Ei4;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.test.TestMainActivity$initListener$1$1$allMessagesAndRange$1", f = "TestMainActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class TestMainActivity$initListener$1$1$allMessagesAndRange$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C376070Ei2>, Object> {
    public int label;
    public final /* synthetic */ TestMainActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TestMainActivity$initListener$1$1$allMessagesAndRange$1(TestMainActivity testMainActivity, Continuation<? super TestMainActivity$initListener$1$1$allMessagesAndRange$1> continuation) {
        super(2, continuation);
        this.this$0 = testMainActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TestMainActivity$initListener$1$1$allMessagesAndRange$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C376070Ei2> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C376060Ei1 c376060Ei1LIZ = C376090Ei4.LIZ();
            String str = this.this$0.e;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cid");
                str = null;
            }
            return c376060Ei1LIZ.LIZ(str);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
