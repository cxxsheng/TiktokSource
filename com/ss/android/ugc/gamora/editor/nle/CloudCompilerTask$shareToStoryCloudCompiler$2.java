package com.ss.android.ugc.gamora.editor.nle;

import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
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

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.nle.CloudCompilerTask$shareToStoryCloudCompiler$2", f = "CloudCompilerTask.kt", i = {}, l = {IMOptSubThreadExperiment.ALL_OPEN}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class CloudCompilerTask$shareToStoryCloudCompiler$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ NLEModel $nleModel;
    public final /* synthetic */ String $originVideoResourceId;
    public final /* synthetic */ String $videoCacheKey;
    public int label;
    public final /* synthetic */ CloudCompilerTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloudCompilerTask$shareToStoryCloudCompiler$2(CloudCompilerTask cloudCompilerTask, NLEModel nLEModel, String str, String str2, Continuation<? super CloudCompilerTask$shareToStoryCloudCompiler$2> continuation) {
        super(2, continuation);
        this.this$0 = cloudCompilerTask;
        this.$nleModel = nLEModel;
        this.$originVideoResourceId = str;
        this.$videoCacheKey = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CloudCompilerTask$shareToStoryCloudCompiler$2(this.this$0, this.$nleModel, this.$originVideoResourceId, this.$videoCacheKey, continuation);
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
            CloudCompilerTask cloudCompilerTask = this.this$0;
            NLEModel nLEModel = this.$nleModel;
            String str = this.$originVideoResourceId;
            Intrinsics.checkNotNull(str);
            String str2 = this.$videoCacheKey;
            this.label = 1;
            if (cloudCompilerTask.LIZ(nLEModel, str, str2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
