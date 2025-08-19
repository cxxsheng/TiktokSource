package com.ss.android.ugc.aweme.publish;

import X.C531260Kll;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.publish.InfiniEditSceneSaveLocalTask$infiniCompile$2$1", f = "InfiniEditSceneSaveLocalTask.kt", i = {1}, l = {159, 166}, m = "invokeSuspend", n = {"pack"}, s = {"L$6"})
/* loaded from: classes11.dex */
public final class InfiniEditSceneSaveLocalTask$infiniCompile$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CancellableContinuation<Pair<? extends List<C531260Kll>, ? extends List<C531260Kll>>> $cont;
    public final /* synthetic */ CreationData $creationData;
    public final /* synthetic */ List<C531260Kll> $imgPathList;
    public final /* synthetic */ Ref.IntRef $taskSize;
    public final /* synthetic */ List<C531260Kll> $videoPathList;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public int label;
    public final /* synthetic */ InfiniEditSceneSaveLocalTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public InfiniEditSceneSaveLocalTask$infiniCompile$2$1(CreationData creationData, List<C531260Kll> list, InfiniEditSceneSaveLocalTask infiniEditSceneSaveLocalTask, CancellableContinuation<? super Pair<? extends List<C531260Kll>, ? extends List<C531260Kll>>> cancellableContinuation, List<C531260Kll> list2, Ref.IntRef intRef, Continuation<? super InfiniEditSceneSaveLocalTask$infiniCompile$2$1> continuation) {
        super(2, continuation);
        this.$creationData = creationData;
        this.$videoPathList = list;
        this.this$0 = infiniEditSceneSaveLocalTask;
        this.$cont = cancellableContinuation;
        this.$imgPathList = list2;
        this.$taskSize = intRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniEditSceneSaveLocalTask$infiniCompile$2$1(this.$creationData, this.$videoPathList, this.this$0, this.$cont, this.$imgPathList, this.$taskSize, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:102:0x02d8, B:89:0x026d], limit reached: 147 */
    /* JADX WARN: Path cross not found for [B:104:0x02f9, B:110:0x030f], limit reached: 147 */
    /* JADX WARN: Path cross not found for [B:112:0x0315, B:116:0x032c], limit reached: 147 */
    /* JADX WARN: Path cross not found for [B:116:0x032c, B:71:0x0239], limit reached: 147 */
    /* JADX WARN: Path cross not found for [B:116:0x032c, B:73:0x023f], limit reached: 147 */
    /* JADX WARN: Path cross not found for [B:122:0x034b, B:141:0x03c0], limit reached: 147 */
    /* JADX WARN: Path cross not found for [B:75:0x0245, B:86:0x0265], limit reached: 147 */
    /* JADX WARN: Path cross not found for [B:87:0x0267, B:102:0x02d8], limit reached: 147 */
    /* JADX WARN: Removed duplicated region for block: B:117:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0037  */
    /* JADX WARN: Type inference failed for: r0v128 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v27, types: [T, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00f7 -> B:7:0x002f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x013a -> B:23:0x0081). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x013c -> B:23:0x0081). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 996
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.publish.InfiniEditSceneSaveLocalTask$infiniCompile$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
