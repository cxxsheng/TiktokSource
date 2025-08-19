package com.ss.android.ugc.aweme.serviceimpl;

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

@DebugMetadata(c = "com.ss.android.ugc.aweme.serviceimpl.CreativePublishServiceImpl$infiniCompile$2$1", f = "CreativePublishServiceImpl.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 3, 3, 3, 4, 4, 4, 4, 5, 5, 6, 6, 6, 7, 8, 8}, l = {270, 271, 271, 278, 279, 279, 287, 288, 290}, m = "invokeSuspend", n = {"helper", "pack", "task", "helper", "pack", "task", "imagePath", "helper", "imagePath", "helper", "pack", "task", "helper", "pack", "task", "imagePath", "helper", "imagePath", "helper", "pack", "$this$invokeSuspend_u24lambda_u245_u24lambda_u244", "helper", "helper", "pack"}, s = {"L$0", "L$6", "L$7", "L$0", "L$6", "L$7", "L$8", "L$0", "L$6", "L$0", "L$6", "L$7", "L$0", "L$6", "L$7", "L$8", "L$0", "L$6", "L$0", "L$6", "L$7", "L$0", "L$0", "L$6"})
/* loaded from: classes11.dex */
public final class CreativePublishServiceImpl$infiniCompile$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CancellableContinuation<Pair<? extends List<String>, ? extends List<String>>> $cont;
    public final /* synthetic */ CreationData $creationData;
    public final /* synthetic */ List<String> $imgPathList;
    public final /* synthetic */ Ref.IntRef $taskSize;
    public final /* synthetic */ boolean $useDraftDirFilePath;
    public final /* synthetic */ List<String> $videoPathList;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public Object L$7;
    public Object L$8;
    public Object L$9;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CreativePublishServiceImpl$infiniCompile$2$1(CreationData creationData, boolean z, List<String> list, CancellableContinuation<? super Pair<? extends List<String>, ? extends List<String>>> cancellableContinuation, List<String> list2, Ref.IntRef intRef, Continuation<? super CreativePublishServiceImpl$infiniCompile$2$1> continuation) {
        super(2, continuation);
        this.$creationData = creationData;
        this.$useDraftDirFilePath = z;
        this.$videoPathList = list;
        this.$cont = cancellableContinuation;
        this.$imgPathList = list2;
        this.$taskSize = intRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CreativePublishServiceImpl$infiniCompile$2$1(this.$creationData, this.$useDraftDirFilePath, this.$videoPathList, this.$cont, this.$imgPathList, this.$taskSize, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:167:0x0067, code lost:
    
        if (r13 == null) goto L11;
     */
    /* JADX WARN: Path cross not found for [B:165:0x00ae, B:26:0x00c5], limit reached: 168 */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0482  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0574  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x058a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0175 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01c3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x028f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x02db A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x037f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0062  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:112:0x0480 -> B:11:0x0067). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:115:0x0488 -> B:11:0x0067). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:116:0x0495 -> B:11:0x0067). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x0210 -> B:11:0x0067). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x0212 -> B:11:0x0067). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:78:0x0309 -> B:11:0x0067). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:92:0x035b -> B:93:0x035c). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            Method dump skipped, instructions count: 1480
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.serviceimpl.CreativePublishServiceImpl$infiniCompile$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
