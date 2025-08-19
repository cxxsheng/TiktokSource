package com.ss.android.ugc.aweme.servicimpl.aicreation.fusion;

import X.InterfaceC419650GQu;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcPromptStruct;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$refreshRecommendPrompts$1", f = "AIGCUgcFusionToolsDataComponent.kt", i = {0, 1}, l = {355, 359}, m = "invokeSuspend", n = {"requestTopPrompts", "requestTopPrompts"}, s = {"L$0", "L$0"})
/* loaded from: classes2.dex */
public final class AIGCUgcFusionToolsDataComponent$refreshRecommendPrompts$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC419650GQu $creativeObject;
    public final /* synthetic */ List<AigcPromptStruct> $forceInsert;
    public Object L$0;
    public int label;
    public final /* synthetic */ AIGCUgcFusionToolsDataComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCUgcFusionToolsDataComponent$refreshRecommendPrompts$1(List<AigcPromptStruct> list, AIGCUgcFusionToolsDataComponent aIGCUgcFusionToolsDataComponent, InterfaceC419650GQu interfaceC419650GQu, Continuation<? super AIGCUgcFusionToolsDataComponent$refreshRecommendPrompts$1> continuation) {
        super(2, continuation);
        this.$forceInsert = list;
        this.this$0 = aIGCUgcFusionToolsDataComponent;
        this.$creativeObject = interfaceC419650GQu;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIGCUgcFusionToolsDataComponent$refreshRecommendPrompts$1(this.$forceInsert, this.this$0, this.$creativeObject, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01d6 A[LOOP:2: B:78:0x01d0->B:80:0x01d6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0203 A[LOOP:3: B:86:0x01fd->B:88:0x0203, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0237 A[LOOP:4: B:90:0x0231->B:92:0x0237, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x025b  */
    /* JADX WARN: Type inference failed for: r0v57, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v60, types: [java.util.List] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 749
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$refreshRecommendPrompts$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
