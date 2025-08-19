package com.ss.android.ugc.aweme.lvideo.videotask.common;

import android.app.Activity;
import com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.VideoTaskReason;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.videotask.common.LVTVideoTaskDelegate$lynxReferDataObserver$1$1", f = "LVTVideoTaskDelegate.kt", i = {}, l = {64, 65}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes19.dex */
public final class LVTVideoTaskDelegate$lynxReferDataObserver$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public Object L$0;
    public int label;
    public final /* synthetic */ LVTVideoTaskDelegate this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LVTVideoTaskDelegate$lynxReferDataObserver$1$1(LVTVideoTaskDelegate lVTVideoTaskDelegate, Continuation<? super LVTVideoTaskDelegate$lynxReferDataObserver$1$1> continuation) {
        super(2, continuation);
        this.this$0 = lVTVideoTaskDelegate;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LVTVideoTaskDelegate$lynxReferDataObserver$1$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LVTVideoTaskDelegate lVTVideoTaskDelegate;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    lVTVideoTaskDelegate = (LVTVideoTaskDelegate) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    lVTVideoTaskDelegate.a.LIZ.log("lynx match false", null);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            lVTVideoTaskDelegate = (LVTVideoTaskDelegate) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            this.this$0.d = MapsKt__MapsKt.emptyMap();
            Activity resumedActivity = ActivityStack.getResumedActivity();
            if (resumedActivity != null && (resumedActivity instanceof AbsBulletContainerActivity)) {
                lVTVideoTaskDelegate = this.this$0;
                MutableSharedFlow<Pair<Activity, Boolean>> mutableSharedFlow = lVTVideoTaskDelegate.g;
                Pair<Activity, Boolean> pair = TuplesKt.to(resumedActivity, Boxing.boxBoolean(false));
                this.L$0 = lVTVideoTaskDelegate;
                this.label = 1;
                if (mutableSharedFlow.emit(pair, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        MutableStateFlow<Pair<Boolean, VideoTaskReason>> mutableStateFlow = lVTVideoTaskDelegate.i;
        Pair<Boolean, VideoTaskReason> pair2 = TuplesKt.to(Boxing.boxBoolean(false), VideoTaskReason.LYNX);
        this.L$0 = lVTVideoTaskDelegate;
        this.label = 2;
        if (mutableStateFlow.emit(pair2, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        lVTVideoTaskDelegate.a.LIZ.log("lynx match false", null);
        return Unit.INSTANCE;
    }
}
