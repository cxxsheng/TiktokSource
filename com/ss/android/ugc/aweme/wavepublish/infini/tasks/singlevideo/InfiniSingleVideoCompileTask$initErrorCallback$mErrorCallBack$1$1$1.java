package com.ss.android.ugc.aweme.wavepublish.infini.tasks.singlevideo;

import com.ss.android.ugc.tools.utils.FileUtils;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.wavepublish.infini.tasks.singlevideo.InfiniSingleVideoCompileTask$initErrorCallback$mErrorCallBack$1$1$1", f = "InfiniSingleVideoCompileTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class InfiniSingleVideoCompileTask$initErrorCallback$mErrorCallBack$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    public final /* synthetic */ String $filePath;
    public final /* synthetic */ String $targetPath;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniSingleVideoCompileTask$initErrorCallback$mErrorCallBack$1$1$1(String str, String str2, Continuation<? super InfiniSingleVideoCompileTask$initErrorCallback$mErrorCallBack$1$1$1> continuation) {
        super(2, continuation);
        this.$filePath = str;
        this.$targetPath = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniSingleVideoCompileTask$initErrorCallback$mErrorCallBack$1$1$1(this.$filePath, this.$targetPath, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(FileUtils.LJFF(this.$filePath, this.$targetPath));
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
