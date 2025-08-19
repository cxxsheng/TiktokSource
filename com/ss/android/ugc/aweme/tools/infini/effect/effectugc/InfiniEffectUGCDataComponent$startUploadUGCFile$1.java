package com.ss.android.ugc.aweme.tools.infini.effect.effectugc;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.effectugc.InfiniEffectUGCDataComponent$startUploadUGCFile$1", f = "InfiniEffectUGCDataComponent.kt", i = {}, l = {187}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class InfiniEffectUGCDataComponent$startUploadUGCFile$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $effectId;
    public final /* synthetic */ String $path;
    public int label;
    public final /* synthetic */ InfiniEffectUGCDataComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniEffectUGCDataComponent$startUploadUGCFile$1(String str, InfiniEffectUGCDataComponent infiniEffectUGCDataComponent, String str2, Continuation<? super InfiniEffectUGCDataComponent$startUploadUGCFile$1> continuation) {
        super(2, continuation);
        this.$path = str;
        this.this$0 = infiniEffectUGCDataComponent;
        this.$effectId = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniEffectUGCDataComponent$startUploadUGCFile$1(this.$path, this.this$0, this.$effectId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00e4  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r16) throws java.security.NoSuchAlgorithmException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 566
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.effectugc.InfiniEffectUGCDataComponent$startUploadUGCFile$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
