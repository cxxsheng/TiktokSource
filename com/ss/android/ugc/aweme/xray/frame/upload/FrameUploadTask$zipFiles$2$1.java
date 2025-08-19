package com.ss.android.ugc.aweme.xray.frame.upload;

import X.C766040TuZ;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.xray.frame.upload.FrameUploadTask$zipFiles$2$1", f = "FrameUploadTask.kt", i = {}, l = {251}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class FrameUploadTask$zipFiles$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<String> $files;
    public final /* synthetic */ CancellableContinuation<C766040TuZ> $it;
    public final /* synthetic */ Ref.ObjectRef<String> $zipFilePath;
    public Object L$0;
    public int label;
    public final /* synthetic */ FrameUploadTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FrameUploadTask$zipFiles$2$1(Ref.ObjectRef<String> objectRef, List<String> list, FrameUploadTask frameUploadTask, CancellableContinuation<? super C766040TuZ> cancellableContinuation, Continuation<? super FrameUploadTask$zipFiles$2$1> continuation) {
        super(2, continuation);
        this.$zipFilePath = objectRef;
        this.$files = list;
        this.this$0 = frameUploadTask;
        this.$it = cancellableContinuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FrameUploadTask$zipFiles$2$1(this.$zipFilePath, this.$files, this.this$0, this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref.ObjectRef<String> objectRef;
        T t2;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                objectRef = (Ref.ObjectRef) this.L$0;
                ResultKt.throwOnFailure(obj);
                t2 = obj;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            objectRef = this.$zipFilePath;
            FrameZipUtils frameZipUtils = FrameZipUtils.LIZ;
            List<String> list = this.$files;
            this.L$0 = objectRef;
            this.label = 1;
            Object objLIZ = frameZipUtils.LIZ(list, this);
            t2 = objLIZ;
            if (objLIZ == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        objectRef.element = t2;
        FrameUploadTask frameUploadTask = this.this$0;
        CancellableContinuation<C766040TuZ> cancellableContinuation = this.$it;
        C766040TuZ c766040TuZ = new C766040TuZ(this.$zipFilePath.element, null, 2);
        frameUploadTask.getClass();
        FrameUploadTask.LIZIZ(cancellableContinuation, c766040TuZ);
        return Unit.INSTANCE;
    }
}
