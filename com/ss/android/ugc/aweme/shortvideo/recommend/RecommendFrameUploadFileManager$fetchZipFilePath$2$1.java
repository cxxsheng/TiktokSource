package com.ss.android.ugc.aweme.shortvideo.recommend;

import X.C0LS5;
import java.util.List;
import kotlin.Result;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.recommend.RecommendFrameUploadFileManager$fetchZipFilePath$2$1", f = "RecommendFrameUploadFileManager.kt", i = {}, l = {76}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class RecommendFrameUploadFileManager$fetchZipFilePath$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CancellableContinuation<C0LS5> $continuation;
    public final /* synthetic */ List<String> $resultFileList;
    public final /* synthetic */ Ref.ObjectRef<String> $zipFilePath;
    public Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RecommendFrameUploadFileManager$fetchZipFilePath$2$1(Ref.ObjectRef<String> objectRef, List<String> list, CancellableContinuation<? super C0LS5> cancellableContinuation, Continuation<? super RecommendFrameUploadFileManager$fetchZipFilePath$2$1> continuation) {
        super(2, continuation);
        this.$zipFilePath = objectRef;
        this.$resultFileList = list;
        this.$continuation = cancellableContinuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecommendFrameUploadFileManager$fetchZipFilePath$2$1(this.$zipFilePath, this.$resultFileList, this.$continuation, continuation);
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
            RecommendFrameCommonHelper recommendFrameCommonHelper = RecommendFrameCommonHelper.LIZ;
            List<String> list = this.$resultFileList;
            this.L$0 = objectRef;
            this.label = 1;
            Object objLJ = recommendFrameCommonHelper.LJ(list, this);
            t2 = objLJ;
            if (objLJ == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        objectRef.element = t2;
        CancellableContinuation<C0LS5> cancellableContinuation = this.$continuation;
        String str = this.$zipFilePath.element;
        if (str == null) {
            str = "";
        }
        C0LS5 c0ls5 = new C0LS5(str, null, 2);
        Result.m1866constructorimpl(c0ls5);
        cancellableContinuation.resumeWith(c0ls5);
        return Unit.INSTANCE;
    }
}
