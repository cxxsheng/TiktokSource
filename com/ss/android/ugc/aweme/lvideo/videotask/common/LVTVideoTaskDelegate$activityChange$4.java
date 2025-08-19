package com.ss.android.ugc.aweme.lvideo.videotask.common;

import android.app.Activity;
import androidx.activity.ComponentActivity;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.VideoTaskReason;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.videotask.common.LVTVideoTaskDelegate$activityChange$4", f = "LVTVideoTaskDelegate.kt", i = {}, l = {204, 205}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes19.dex */
public final class LVTVideoTaskDelegate$activityChange$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ ComponentActivity $activity;
    public int label;
    public final /* synthetic */ LVTVideoTaskDelegate this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LVTVideoTaskDelegate$activityChange$4(LVTVideoTaskDelegate lVTVideoTaskDelegate, ComponentActivity componentActivity, Continuation<? super LVTVideoTaskDelegate$activityChange$4> continuation) {
        super(2, continuation);
        this.this$0 = lVTVideoTaskDelegate;
        this.$activity = componentActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LVTVideoTaskDelegate$activityChange$4(this.this$0, this.$activity, continuation);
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
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    this.this$0.a.LIZ.log("not lynx activity or allow list activity emitted", null);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            MutableSharedFlow<Pair<Activity, Boolean>> mutableSharedFlow = this.this$0.g;
            Pair<Activity, Boolean> pair = TuplesKt.to(this.$activity, Boxing.boxBoolean(false));
            this.label = 1;
            if (mutableSharedFlow.emit(pair, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        MutableStateFlow<Pair<Boolean, VideoTaskReason>> mutableStateFlow = this.this$0.i;
        Pair<Boolean, VideoTaskReason> pair2 = TuplesKt.to(Boxing.boxBoolean(false), VideoTaskReason.INIT);
        this.label = 2;
        if (mutableStateFlow.emit(pair2, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        this.this$0.a.LIZ.log("not lynx activity or allow list activity emitted", null);
        return Unit.INSTANCE;
    }
}
