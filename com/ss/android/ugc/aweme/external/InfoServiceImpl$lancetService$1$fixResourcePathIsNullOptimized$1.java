package com.ss.android.ugc.aweme.external;

import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.ss.android.ugc.aweme.services.IExternalService;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.external.InfoServiceImpl$lancetService$1$fixResourcePathIsNullOptimized$1", f = "InfoServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class InfoServiceImpl$lancetService$1$fixResourcePathIsNullOptimized$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $errorStack;
    public final /* synthetic */ Object $resourceNode;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfoServiceImpl$lancetService$1$fixResourcePathIsNullOptimized$1(Object obj, String str, Continuation<? super InfoServiceImpl$lancetService$1$fixResourcePathIsNullOptimized$1> continuation) {
        super(2, continuation);
        this.$resourceNode = obj;
        this.$errorStack = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfoServiceImpl$lancetService$1$fixResourcePathIsNullOptimized$1(this.$resourceNode, this.$errorStack, continuation);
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
            IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).monitorService().provideMobService().onEventV3("tools_resource_file_empty_check", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("resource_type", String.valueOf(((NLEResourceNode) this.$resourceNode).LJIIIIZZ().swigValue())), TuplesKt.to("resource_id", ((NLEResourceNode) this.$resourceNode).LJFF()), TuplesKt.to("origin_resource_path", ((NLEResourceNode) this.$resourceNode).LJ()), TuplesKt.to("error_stack", this.$errorStack)));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
