package com.bytedance.android.shopping.anchorv3.comment.helper;

import X.C2333608yR;
import com.bytedance.android.ec.sdk.helper.ECOrderShowOffService;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.shopping.anchorv3.comment.helper.CommentPublishHelper$downloadMedia$1$2$1", f = "CommentPublishHelper.kt", i = {}, l = {302}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class CommentPublishHelper$downloadMedia$1$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C2333608yR $it;
    public Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentPublishHelper$downloadMedia$1$2$1(C2333608yR c2333608yR, Continuation<? super CommentPublishHelper$downloadMedia$1$2$1> continuation) {
        super(2, continuation);
        this.$it = c2333608yR;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CommentPublishHelper$downloadMedia$1$2$1(this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C2333608yR c2333608yR;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                c2333608yR = (C2333608yR) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            c2333608yR = this.$it;
            ECOrderShowOffService eCOrderShowOffService = ECOrderShowOffService.INSTANCE;
            String str = c2333608yR.LIZ;
            this.L$0 = c2333608yR;
            this.label = 1;
            obj = eCOrderShowOffService.downloadResource(str, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        c2333608yR.LIZIZ = (String) obj;
        return Unit.INSTANCE;
    }
}
