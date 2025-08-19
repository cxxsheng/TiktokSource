package com.ss.android.ugc.aweme.tools.infini.mob;

import X.InterfaceC429180GlV;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.mob.InfiniHandleDataAndMobComponent$copyOriginalToDraft$2", f = "InfiniHandleDataAndMobComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class InfiniHandleDataAndMobComponent$copyOriginalToDraft$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC429180GlV $draftPathService;
    public int label;
    public final /* synthetic */ InfiniHandleDataAndMobComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniHandleDataAndMobComponent$copyOriginalToDraft$2(InfiniHandleDataAndMobComponent infiniHandleDataAndMobComponent, InterfaceC429180GlV interfaceC429180GlV, Continuation<? super InfiniHandleDataAndMobComponent$copyOriginalToDraft$2> continuation) {
        super(2, continuation);
        this.this$0 = infiniHandleDataAndMobComponent;
        this.$draftPathService = interfaceC429180GlV;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniHandleDataAndMobComponent$copyOriginalToDraft$2(this.this$0, this.$draftPathService, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x015c A[Catch: all -> 0x022e, TryCatch #2 {all -> 0x022e, blocks: (B:27:0x011b, B:29:0x0125, B:31:0x012f, B:39:0x014f, B:41:0x015c, B:42:0x0164, B:44:0x0176, B:46:0x017a, B:48:0x0181, B:38:0x0149), top: B:99:0x011b }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0176 A[Catch: all -> 0x022e, TryCatch #2 {all -> 0x022e, blocks: (B:27:0x011b, B:29:0x0125, B:31:0x012f, B:39:0x014f, B:41:0x015c, B:42:0x0164, B:44:0x0176, B:46:0x017a, B:48:0x0181, B:38:0x0149), top: B:99:0x011b }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0206 A[Catch: all -> 0x0230, TryCatch #3 {all -> 0x0230, blocks: (B:55:0x01f8, B:56:0x0206, B:50:0x01d0), top: B:101:0x01f8, inners: #8 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r27) {
        /*
            Method dump skipped, instructions count: 709
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.mob.InfiniHandleDataAndMobComponent$copyOriginalToDraft$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
