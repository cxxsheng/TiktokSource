package com.ss.android.ugc.aweme.memories.publish;

import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import java.util.UUID;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.publish.SourcePreLoader$prepare$1", f = "SourcePreLoader.kt", i = {0, 0, 1, 1, 2, 2}, l = {51, GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL, 70}, m = "invokeSuspend", n = {"currentTime", "isMusicSpecified", "currentTime", "musicId", "currentTime", "it"}, s = {"L$0", "Z$0", "L$0", "L$1", "L$0", "L$3"})
/* loaded from: classes5.dex */
public final class SourcePreLoader$prepare$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ UUID $tag;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public boolean Z$0;
    public int label;
    public final /* synthetic */ SourcePreLoader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SourcePreLoader$prepare$1(SourcePreLoader sourcePreLoader, UUID uuid, Continuation<? super SourcePreLoader$prepare$1> continuation) {
        super(2, continuation);
        this.this$0 = sourcePreLoader;
        this.$tag = uuid;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SourcePreLoader$prepare$1(this.this$0, this.$tag, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 674
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.publish.SourcePreLoader$prepare$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
