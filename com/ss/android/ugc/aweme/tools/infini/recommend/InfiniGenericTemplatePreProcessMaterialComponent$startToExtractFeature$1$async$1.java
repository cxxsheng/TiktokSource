package com.ss.android.ugc.aweme.tools.infini.recommend;

import X.C1390270mAo;
import com.bytedance.creationkit.domainservice.model.ILAImageBuffer;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.recommend.InfiniGenericTemplatePreProcessMaterialComponent$startToExtractFeature$1$async$1", f = "InfiniGenericTemplatePreProcessMaterialComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class InfiniGenericTemplatePreProcessMaterialComponent$startToExtractFeature$1$async$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Map<String, List<? extends ILAImageBuffer>>>, Object> {
    public int label;
    public final /* synthetic */ C1390270mAo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniGenericTemplatePreProcessMaterialComponent$startToExtractFeature$1$async$1(C1390270mAo c1390270mAo, Continuation<? super InfiniGenericTemplatePreProcessMaterialComponent$startToExtractFeature$1$async$1> continuation) {
        super(2, continuation);
        this.this$0 = c1390270mAo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniGenericTemplatePreProcessMaterialComponent$startToExtractFeature$1$async$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Map<String, List<? extends ILAImageBuffer>>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Map<String, List<ILAImageBuffer>>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Map<String, List<ILAImageBuffer>>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return this.this$0.s0();
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
