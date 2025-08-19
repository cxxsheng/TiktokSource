package com.ss.android.ugc.aweme.feed.plato.business.mlvideo.playermode.component;

import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeService;
import com.ss.android.ugc.aweme.feed.plato.business.mlvideo.playermode.FeedVideoPlayerCtrlModeManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.plato.business.mlvideo.playermode.component.FeedVideoPlayerCtrlCleanModeComponent$countDown$1", f = "FeedVideoPlayerCtrlCleanModeComponent.kt", i = {}, l = {216, 217}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class FeedVideoPlayerCtrlCleanModeComponent$countDown$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $countDownTime;
    public int label;
    public final /* synthetic */ FeedVideoPlayerCtrlCleanModeComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedVideoPlayerCtrlCleanModeComponent$countDown$1(long j, FeedVideoPlayerCtrlCleanModeComponent feedVideoPlayerCtrlCleanModeComponent, Continuation<? super FeedVideoPlayerCtrlCleanModeComponent$countDown$1> continuation) {
        super(2, continuation);
        this.$countDownTime = j;
        this.this$0 = feedVideoPlayerCtrlCleanModeComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FeedVideoPlayerCtrlCleanModeComponent$countDown$1(this.$countDownTime, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.plato.business.mlvideo.playermode.component.FeedVideoPlayerCtrlCleanModeComponent$countDown$1$1", f = "FeedVideoPlayerCtrlCleanModeComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feed.plato.business.mlvideo.playermode.component.FeedVideoPlayerCtrlCleanModeComponent$countDown$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ FeedVideoPlayerCtrlCleanModeComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FeedVideoPlayerCtrlCleanModeComponent feedVideoPlayerCtrlCleanModeComponent, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = feedVideoPlayerCtrlCleanModeComponent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (CleanModeService.INSTANCE.isCleanModeOn(this.this$0.a.getFragmentP(), this.this$0.a.getFeedParamP().getEventType())) {
                    FeedVideoPlayerCtrlModeManager.LIZIZ(FeedVideoPlayerCtrlModeManager.ExitPlayerCtrlModeType.AUTO, this.this$0.a);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            long j = this.$countDownTime;
            this.label = 1;
            if (DelayKt.delay(j, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        MainCoroutineDispatcher main = Dispatchers.getMain();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
        this.label = 2;
        if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
