package com.ss.android.ugc.aweme.im.business.filepreviewpage.biz;

import X.C1724660us9;
import X.C579600MhX;
import android.content.Context;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileMessageSender$sendFileMessage$1", f = "FileMessageSender.kt", i = {}, l = {57}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class FileMessageSender$sendFileMessage$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ String $conversationId;
    public final /* synthetic */ C579600MhX $file;
    public final /* synthetic */ C1724660us9 $mobParams;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileMessageSender$sendFileMessage$1(Context context, String str, C579600MhX c579600MhX, C1724660us9 c1724660us9, Continuation<? super FileMessageSender$sendFileMessage$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$conversationId = str;
        this.$file = c579600MhX;
        this.$mobParams = c1724660us9;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FileMessageSender$sendFileMessage$1(this.$context, this.$conversationId, this.$file, this.$mobParams, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            FileMessageSender fileMessageSender = FileMessageSender.LIZ;
            Context context = this.$context;
            String str = this.$conversationId;
            C579600MhX c579600MhX = this.$file;
            C1724660us9 c1724660us9 = this.$mobParams;
            this.label = 1;
            if (fileMessageSender.LIZJ(context, str, c579600MhX, c1724660us9, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
