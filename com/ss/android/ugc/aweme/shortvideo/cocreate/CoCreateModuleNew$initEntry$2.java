package com.ss.android.ugc.aweme.shortvideo.cocreate;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.cocreate.CoCreateModuleNew$initEntry$2", f = "CoCreateModuleNew.kt", i = {0, 1}, l = {104, 105, 123}, m = "invokeSuspend", n = {"settingRequest", "importResult"}, s = {"L$0", "L$0"})
/* loaded from: classes2.dex */
public final class CoCreateModuleNew$initEntry$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Ref.ObjectRef<String> $roomId;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ CoCreateModuleNew this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoCreateModuleNew$initEntry$2(CoCreateModuleNew coCreateModuleNew, Ref.ObjectRef<String> objectRef, Continuation<? super CoCreateModuleNew$initEntry$2> continuation) {
        super(2, continuation);
        this.this$0 = coCreateModuleNew;
        this.$roomId = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CoCreateModuleNew$initEntry$2 coCreateModuleNew$initEntry$2 = new CoCreateModuleNew$initEntry$2(this.this$0, this.$roomId, continuation);
        coCreateModuleNew$initEntry$2.L$0 = obj;
        return coCreateModuleNew$initEntry$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x014f  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 363
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.cocreate.CoCreateModuleNew$initEntry$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
