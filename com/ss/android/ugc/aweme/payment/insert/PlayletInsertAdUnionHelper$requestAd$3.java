package com.ss.android.ugc.aweme.payment.insert;

import X.C20028713Ic;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.insert.PlayletInsertAdUnionHelper$requestAd$3", f = "PlayletInsertAdUnionHelper.kt", i = {0, 2}, l = {82, 110, 113, 139}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
/* loaded from: classes36.dex */
public final class PlayletInsertAdUnionHelper$requestAd$3 extends SuspendLambda implements Function2<FlowCollector<? super Aweme>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Aweme $currentAweme;
    public final /* synthetic */ C20028713Ic $param;
    public final /* synthetic */ Ref.LongRef $productId;
    public final /* synthetic */ Ref.IntRef $retryTime;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayletInsertAdUnionHelper$requestAd$3(C20028713Ic c20028713Ic, Ref.LongRef longRef, Ref.IntRef intRef, Aweme aweme, Continuation<? super PlayletInsertAdUnionHelper$requestAd$3> continuation) {
        super(2, continuation);
        this.$param = c20028713Ic;
        this.$productId = longRef;
        this.$retryTime = intRef;
        this.$currentAweme = aweme;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PlayletInsertAdUnionHelper$requestAd$3 playletInsertAdUnionHelper$requestAd$3 = new PlayletInsertAdUnionHelper$requestAd$3(this.$param, this.$productId, this.$retryTime, this.$currentAweme, continuation);
        playletInsertAdUnionHelper$requestAd$3.L$0 = obj;
        return playletInsertAdUnionHelper$requestAd$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super Aweme> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0191 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x021e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0224  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r28) {
        /*
            Method dump skipped, instructions count: 556
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.insert.PlayletInsertAdUnionHelper$requestAd$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
