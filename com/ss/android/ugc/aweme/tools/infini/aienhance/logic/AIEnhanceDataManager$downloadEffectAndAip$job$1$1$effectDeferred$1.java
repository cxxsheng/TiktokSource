package com.ss.android.ugc.aweme.tools.infini.aienhance.logic;

import X.AbstractC1376490loa;
import X.C1376410loS;
import X.C1376430loU;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.aienhance.logic.AIEnhanceDataManager$downloadEffectAndAip$job$1$1$effectDeferred$1", f = "AIEnhanceDataManager.kt", i = {}, l = {570}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes24.dex */
public final class AIEnhanceDataManager$downloadEffectAndAip$job$1$1$effectDeferred$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AbstractC1376490loa>, Object> {
    public final /* synthetic */ C1376410loS $input;
    public int label;
    public final /* synthetic */ AIEnhanceDataManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIEnhanceDataManager$downloadEffectAndAip$job$1$1$effectDeferred$1(AIEnhanceDataManager aIEnhanceDataManager, C1376410loS c1376410loS, Continuation<? super AIEnhanceDataManager$downloadEffectAndAip$job$1$1$effectDeferred$1> continuation) {
        super(2, continuation);
        this.this$0 = aIEnhanceDataManager;
        this.$input = c1376410loS;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIEnhanceDataManager$downloadEffectAndAip$job$1$1$effectDeferred$1(this.this$0, this.$input, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super AbstractC1376490loa> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            AIEnhanceDataManager aIEnhanceDataManager = this.this$0;
            List<String> effectIds = this.$input.LIZJ.getEffectIds();
            C1376410loS c1376410loS = this.$input;
            C1376430loU c1376430loU = new C1376430loU(effectIds, c1376410loS.LIZLLL, c1376410loS.LJ);
            this.label = 1;
            aIEnhanceDataManager.getClass();
            obj = AIEnhanceDataManager.LIZLLL(c1376430loU, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
