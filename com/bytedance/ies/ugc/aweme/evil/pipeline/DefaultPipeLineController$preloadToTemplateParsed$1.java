package com.bytedance.ies.ugc.aweme.evil.pipeline;

import X.C1868540ycD;
import X.C1869080yd5;
import X.C1869100yd7;
import com.bytedance.ies.ugc.aweme.evil.engine.EvilEngine;
import com.bytedance.ies.ugc.aweme.evil.pipeline.task.PreCreateNodeView;
import com.bytedance.ies.ugc.aweme.evil.pipeline.task.ProtoTreeTaskKt;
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

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.evil.pipeline.DefaultPipeLineController$preloadToTemplateParsed$1", f = "DefaultPipeLineController.kt", i = {}, l = {234}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes32.dex */
public final class DefaultPipeLineController$preloadToTemplateParsed$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ byte[] $bytes;
    public final /* synthetic */ EvilEngine $engine;
    public final /* synthetic */ C1868540ycD $loadConfig;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultPipeLineController$preloadToTemplateParsed$1(C1868540ycD c1868540ycD, byte[] bArr, EvilEngine evilEngine, Continuation continuation) {
        super(2, continuation);
        this.$loadConfig = c1868540ycD;
        this.$bytes = bArr;
        this.$engine = evilEngine;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        return new DefaultPipeLineController$preloadToTemplateParsed$1(this.$loadConfig, this.$bytes, this.$engine, completion);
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
            C1869100yd7 c1869100yd7LIZ = C1869080yd5.LIZ(this.$loadConfig, this.$bytes);
            C1868540ycD c1868540ycD = this.$loadConfig;
            PreCreateNodeView preCreateNodeView = new PreCreateNodeView(this.$engine, null);
            this.label = 1;
            if (ProtoTreeTaskKt.LIZ(c1868540ycD, c1869100yd7LIZ, preCreateNodeView, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
