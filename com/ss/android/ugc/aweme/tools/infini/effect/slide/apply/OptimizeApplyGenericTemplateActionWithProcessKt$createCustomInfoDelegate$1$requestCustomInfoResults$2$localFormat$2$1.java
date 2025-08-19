package com.ss.android.ugc.aweme.tools.infini.effect.slide.apply;

import com.bytedance.creationkit.jni.NPCustomInfoResource;
import com.bytedance.creationkit.jni.NPCustomRequestInfo;
import com.bytedance.creationkit.jni.NPCustomSlotInfo;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.slide.apply.OptimizeApplyGenericTemplateActionWithProcessKt$createCustomInfoDelegate$1$requestCustomInfoResults$2$localFormat$2$1", f = "OptimizeApplyGenericTemplateActionWithProcess.kt", i = {0, 0, 0}, l = {924}, m = "invokeSuspend", n = {"resource", "type", "startTime"}, s = {"L$0", "L$1", "J$0"})
/* loaded from: classes5.dex */
public final class OptimizeApplyGenericTemplateActionWithProcessKt$createCustomInfoDelegate$1$requestCustomInfoResults$2$localFormat$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super NPCustomInfoResource>, Object> {
    public final /* synthetic */ NPCustomSlotInfo $customInfo;
    public final /* synthetic */ NPCustomRequestInfo $requestInfo;
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public final /* synthetic */ OptimizeApplyGenericTemplateActionWithProcessKt$createCustomInfoDelegate$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OptimizeApplyGenericTemplateActionWithProcessKt$createCustomInfoDelegate$1$requestCustomInfoResults$2$localFormat$2$1(OptimizeApplyGenericTemplateActionWithProcessKt$createCustomInfoDelegate$1 optimizeApplyGenericTemplateActionWithProcessKt$createCustomInfoDelegate$1, NPCustomRequestInfo nPCustomRequestInfo, NPCustomSlotInfo nPCustomSlotInfo, Continuation<? super OptimizeApplyGenericTemplateActionWithProcessKt$createCustomInfoDelegate$1$requestCustomInfoResults$2$localFormat$2$1> continuation) {
        super(2, continuation);
        this.this$0 = optimizeApplyGenericTemplateActionWithProcessKt$createCustomInfoDelegate$1;
        this.$requestInfo = nPCustomRequestInfo;
        this.$customInfo = nPCustomSlotInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OptimizeApplyGenericTemplateActionWithProcessKt$createCustomInfoDelegate$1$requestCustomInfoResults$2$localFormat$2$1(this.this$0, this.$requestInfo, this.$customInfo, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super NPCustomInfoResource> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0117  */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v8, types: [T, com.bytedance.creationkit.jni.NPCustomInfoResource] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 297
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.slide.apply.OptimizeApplyGenericTemplateActionWithProcessKt$createCustomInfoDelegate$1$requestCustomInfoResults$2$localFormat$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
