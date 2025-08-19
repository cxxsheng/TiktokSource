package com.ss.android.ugc.aweme.im.business.filepreviewpage.biz;

import X.AbstractC525080Kbn;
import X.C525060Kbl;
import X.C525090Kbo;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileMessageSender$uploadFile$2", f = "FileMessageSender.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class FileMessageSender$uploadFile$2 extends SuspendLambda implements Function2<AbstractC525080Kbn, Continuation<? super Boolean>, Object> {
    public /* synthetic */ Object L$0;
    public int label;

    public FileMessageSender$uploadFile$2(Continuation<? super FileMessageSender$uploadFile$2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FileMessageSender$uploadFile$2 fileMessageSender$uploadFile$2 = new FileMessageSender$uploadFile$2(continuation);
        fileMessageSender$uploadFile$2.L$0 = obj;
        return fileMessageSender$uploadFile$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(AbstractC525080Kbn abstractC525080Kbn, Continuation<? super Boolean> continuation) {
        return ((BaseContinuationImpl) create(abstractC525080Kbn, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Object obj2 = this.L$0;
            obj2.getClass();
            if (!(obj2 instanceof C525090Kbo) && !(obj2 instanceof C525060Kbl)) {
                z = false;
            } else {
                z = true;
            }
            return Boxing.boxBoolean(z);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
