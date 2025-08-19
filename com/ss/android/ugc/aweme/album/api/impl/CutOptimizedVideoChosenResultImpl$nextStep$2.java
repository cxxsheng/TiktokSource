package com.ss.android.ugc.aweme.album.api.impl;

import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.api.impl.CutOptimizedVideoChosenResultImpl$nextStep$2", f = "CutOptimizedVideoChosenResultImpl.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1}, l = {143, 153}, m = "invokeSuspend", n = {"$this$launch", "stopwatch", "fps", "start$iv", "stopwatch", "fps", "success", "compressedVideoFileInfos", "videoSegment", "outputPath", "calculateFpsCostTime", "index$iv"}, s = {"L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$2", "L$4", "L$6", "L$7", "J$0", "I$0"})
/* loaded from: classes9.dex */
public final class CutOptimizedVideoChosenResultImpl$nextStep$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<AVMusic> $musicList;
    public int I$0;
    public long J$0;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public Object L$7;
    public Object L$8;
    public int label;
    public final /* synthetic */ CutOptimizedVideoChosenResultImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CutOptimizedVideoChosenResultImpl$nextStep$2(CutOptimizedVideoChosenResultImpl cutOptimizedVideoChosenResultImpl, List<? extends AVMusic> list, Continuation<? super CutOptimizedVideoChosenResultImpl$nextStep$2> continuation) {
        super(2, continuation);
        this.this$0 = cutOptimizedVideoChosenResultImpl;
        this.$musicList = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CutOptimizedVideoChosenResultImpl$nextStep$2 cutOptimizedVideoChosenResultImpl$nextStep$2 = new CutOptimizedVideoChosenResultImpl$nextStep$2(this.this$0, this.$musicList, continuation);
        cutOptimizedVideoChosenResultImpl$nextStep$2.L$0 = obj;
        return cutOptimizedVideoChosenResultImpl$nextStep$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:217:0x007d, code lost:
    
        r10 = r12.g;
        r10 = r12.h;
        r13 = r12.c;
        r10 = r12.LJFF();
        kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r7.add(new com.ss.android.ugc.aweme.shortvideo.edit.model.VideoFileInfo(r10, r10, r13, r10, r12.LIZIZ(), -1, -1, -1, r10, false, 0, 0)));
        r14 = r15;
     */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0471  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0497  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x04a6  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x04c1  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x04c9  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x04db  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x053d  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x054f  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x05b8  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x05bd  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x05fb  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x004b  */
    /* JADX WARN: Type inference failed for: r0v180, types: [T, kotlin.Unit] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00f3 -> B:7:0x003f). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r32) {
        /*
            Method dump skipped, instructions count: 1618
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.api.impl.CutOptimizedVideoChosenResultImpl$nextStep$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
