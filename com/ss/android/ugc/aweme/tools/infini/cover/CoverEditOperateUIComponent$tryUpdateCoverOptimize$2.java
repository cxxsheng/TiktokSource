package com.ss.android.ugc.aweme.tools.infini.cover;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.cover.CoverEditOperateUIComponent$tryUpdateCoverOptimize$2", f = "CoverEditOperateUIComponent.kt", i = {0}, l = {1223, 1231}, m = "invokeSuspend", n = {"itemId"}, s = {"J$0"})
/* loaded from: classes10.dex */
public final class CoverEditOperateUIComponent$tryUpdateCoverOptimize$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    public final /* synthetic */ String $coverPath;
    public long J$0;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ CoverEditOperateUIComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoverEditOperateUIComponent$tryUpdateCoverOptimize$2(CoverEditOperateUIComponent coverEditOperateUIComponent, String str, Continuation<? super CoverEditOperateUIComponent$tryUpdateCoverOptimize$2> continuation) {
        super(2, continuation);
        this.this$0 = coverEditOperateUIComponent;
        this.$coverPath = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CoverEditOperateUIComponent$tryUpdateCoverOptimize$2 coverEditOperateUIComponent$tryUpdateCoverOptimize$2 = new CoverEditOperateUIComponent$tryUpdateCoverOptimize$2(this.this$0, this.$coverPath, continuation);
        coverEditOperateUIComponent$tryUpdateCoverOptimize$2.L$0 = obj;
        return coverEditOperateUIComponent$tryUpdateCoverOptimize$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00fe  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r24) {
        /*
            Method dump skipped, instructions count: 277
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.cover.CoverEditOperateUIComponent$tryUpdateCoverOptimize$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
