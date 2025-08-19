package com.ss.android.ugc.aweme.poi.content.service;

import X.C0KNM;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.poi.content.service.LocalLifeServiceImpl$getImageListByQueue$2$1$1", f = "LocalLifeServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class LocalLifeServiceImpl$getImageListByQueue$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<C0KNM> $imageEditResult;
    public final /* synthetic */ boolean $needClear;
    public final /* synthetic */ String $toCommentId;
    public int label;
    public final /* synthetic */ LocalLifeServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalLifeServiceImpl$getImageListByQueue$2$1$1(LocalLifeServiceImpl localLifeServiceImpl, String str, List<C0KNM> list, boolean z, Continuation<? super LocalLifeServiceImpl$getImageListByQueue$2$1$1> continuation) {
        super(2, continuation);
        this.this$0 = localLifeServiceImpl;
        this.$toCommentId = str;
        this.$imageEditResult = list;
        this.$needClear = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LocalLifeServiceImpl$getImageListByQueue$2$1$1(this.this$0, this.$toCommentId, this.$imageEditResult, this.$needClear, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x006f, code lost:
    
        if (r1 == (-1)) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0077, code lost:
    
        r5.remove(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0089, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Removed duplicated region for block: B:45:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ac A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ae A[Catch: all -> 0x0110, TryCatch #1 {all -> 0x0110, blocks: (B:47:0x00a5, B:51:0x00b3, B:53:0x00b9, B:54:0x00be, B:55:0x00c2, B:57:0x00c8, B:58:0x00fa, B:50:0x00ae), top: B:70:0x00a5 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b9 A[Catch: all -> 0x0110, TryCatch #1 {all -> 0x0110, blocks: (B:47:0x00a5, B:51:0x00b3, B:53:0x00b9, B:54:0x00be, B:55:0x00c2, B:57:0x00c8, B:58:0x00fa, B:50:0x00ae), top: B:70:0x00a5 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00c8 A[Catch: all -> 0x0110, LOOP:0: B:55:0x00c2->B:57:0x00c8, LOOP_END, TryCatch #1 {all -> 0x0110, blocks: (B:47:0x00a5, B:51:0x00b3, B:53:0x00b9, B:54:0x00be, B:55:0x00c2, B:57:0x00c8, B:58:0x00fa, B:50:0x00ae), top: B:70:0x00a5 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00a5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.content.service.LocalLifeServiceImpl$getImageListByQueue$2$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
