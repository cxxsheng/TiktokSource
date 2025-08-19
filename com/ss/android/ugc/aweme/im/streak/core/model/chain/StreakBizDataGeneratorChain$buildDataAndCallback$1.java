package com.ss.android.ugc.aweme.im.streak.core.model.chain;

import X.C15N7;
import X.C15NA;
import com.bytedance.im.core.model.Conversation;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.streak.core.model.chain.StreakBizDataGeneratorChain$buildDataAndCallback$1", f = "StreakBizDataGeneratorChain.kt", i = {}, l = {80}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes38.dex */
public final class StreakBizDataGeneratorChain$buildDataAndCallback$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C15NA $callback;
    public final /* synthetic */ boolean $callbackOnMain;
    public final /* synthetic */ Conversation $conversation;
    public final /* synthetic */ List<C15N7> $sortedSources;
    public int label;
    public final /* synthetic */ StreakBizDataGeneratorChain this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public StreakBizDataGeneratorChain$buildDataAndCallback$1(List<? extends C15N7> list, Conversation conversation, StreakBizDataGeneratorChain streakBizDataGeneratorChain, C15NA c15na, boolean z, Continuation<? super StreakBizDataGeneratorChain$buildDataAndCallback$1> continuation) {
        super(2, continuation);
        this.$sortedSources = list;
        this.$conversation = conversation;
        this.this$0 = streakBizDataGeneratorChain;
        this.$callback = c15na;
        this.$callbackOnMain = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StreakBizDataGeneratorChain$buildDataAndCallback$1(this.$sortedSources, this.$conversation, this.this$0, this.$callback, this.$callbackOnMain, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0138  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r36) {
        /*
            Method dump skipped, instructions count: 397
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.streak.core.model.chain.StreakBizDataGeneratorChain$buildDataAndCallback$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
