package com.ss.android.ugc.aweme.payment.insert;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.insert.PlayletInnerInsertAdComponent$startInsertProgress$1", f = "PlayletInnerInsertAdComponent.kt", i = {1, 2}, l = {202, 216, 222, 234}, m = "invokeSuspend", n = {"mobJson", "predictResult"}, s = {"L$0", "L$0"})
/* loaded from: classes28.dex */
public final class PlayletInnerInsertAdComponent$startInsertProgress$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Aweme $anchorAweme;
    public final /* synthetic */ int $anchorIndex;
    public final /* synthetic */ int $targetProgress;
    public Object L$0;
    public int label;
    public final /* synthetic */ PlayletInnerInsertAdComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayletInnerInsertAdComponent$startInsertProgress$1(PlayletInnerInsertAdComponent playletInnerInsertAdComponent, int i, Aweme aweme, int i2, Continuation<? super PlayletInnerInsertAdComponent$startInsertProgress$1> continuation) {
        super(2, continuation);
        this.this$0 = playletInnerInsertAdComponent;
        this.$anchorIndex = i;
        this.$anchorAweme = aweme;
        this.$targetProgress = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayletInnerInsertAdComponent$startInsertProgress$1(this.this$0, this.$anchorIndex, this.$anchorAweme, this.$targetProgress, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x0164, code lost:
    
        if (r1 != null) goto L51;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x010b  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r30) {
        /*
            Method dump skipped, instructions count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.insert.PlayletInnerInsertAdComponent$startInsertProgress$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
