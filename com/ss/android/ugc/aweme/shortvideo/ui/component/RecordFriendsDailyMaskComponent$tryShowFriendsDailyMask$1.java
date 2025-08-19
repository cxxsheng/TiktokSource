package com.ss.android.ugc.aweme.shortvideo.ui.component;

import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.ui.component.RecordFriendsDailyMaskComponent$tryShowFriendsDailyMask$1", f = "RecordFriendsDailyMaskComponent.kt", i = {}, l = {IMOptSubThreadExperiment.ALL_OPEN}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class RecordFriendsDailyMaskComponent$tryShowFriendsDailyMask$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ RecordFriendsDailyMaskComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordFriendsDailyMaskComponent$tryShowFriendsDailyMask$1(RecordFriendsDailyMaskComponent recordFriendsDailyMaskComponent, Continuation<? super RecordFriendsDailyMaskComponent$tryShowFriendsDailyMask$1> continuation) {
        super(2, continuation);
        this.this$0 = recordFriendsDailyMaskComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecordFriendsDailyMaskComponent$tryShowFriendsDailyMask$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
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
            long jLIZJ = this.this$0.e.LIZJ();
            this.label = 1;
            if (DelayKt.delay(jLIZJ, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        this.this$0.uf();
        return Unit.INSTANCE;
    }
}
