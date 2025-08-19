package com.ss.android.ugc.aweme.generalpost;

import com.ss.android.ugc.aweme.generalpost.GeneralPostServiceImpl;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.generalpost.GeneralPostServiceImpl$loadExceptionHandler$1$1", f = "GeneralPostServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class GeneralPostServiceImpl$loadExceptionHandler$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Throwable $throwable;
    public int label;
    public final /* synthetic */ GeneralPostServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GeneralPostServiceImpl$loadExceptionHandler$1$1(Throwable th, GeneralPostServiceImpl generalPostServiceImpl, Continuation<? super GeneralPostServiceImpl$loadExceptionHandler$1$1> continuation) {
        super(2, continuation);
        this.$throwable = th;
        this.this$0 = generalPostServiceImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GeneralPostServiceImpl$loadExceptionHandler$1$1(this.$throwable, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Throwable th = this.$throwable;
            String str = "";
            if (th instanceof GeneralPostServiceImpl.ParseSchemaException) {
                GeneralPostServiceImpl generalPostServiceImpl = this.this$0;
                String message = th.getMessage();
                if (message != null) {
                    str = message;
                }
                generalPostServiceImpl.LIZ(str, ((GeneralPostServiceImpl.ParseSchemaException) this.$throwable).getThemeId());
            } else {
                GeneralPostServiceImpl generalPostServiceImpl2 = this.this$0;
                String message2 = th.getMessage();
                if (message2 != null) {
                    str = message2;
                }
                generalPostServiceImpl2.LIZ(str, null);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
