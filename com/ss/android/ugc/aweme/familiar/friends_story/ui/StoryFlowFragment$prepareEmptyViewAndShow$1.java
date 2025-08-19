package com.ss.android.ugc.aweme.familiar.friends_story.ui;

import X.C1025580cgb;
import X.C104Q;
import com.ss.android.ugc.aweme.familiar.friends_story.ui.view.StoryFlowEmptyView;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.familiar.story.StoryFlowPageState;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.familiar.friends_story.ui.StoryFlowFragment$prepareEmptyViewAndShow$1", f = "StoryFlowFragment.kt", i = {}, l = {735}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class StoryFlowFragment$prepareEmptyViewAndShow$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $allowPrepareLongTime;
    public int label;
    public final /* synthetic */ StoryFlowFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryFlowFragment$prepareEmptyViewAndShow$1(StoryFlowFragment storyFlowFragment, boolean z, Continuation<? super StoryFlowFragment$prepareEmptyViewAndShow$1> continuation) {
        super(2, continuation);
        this.this$0 = storyFlowFragment;
        this.$allowPrepareLongTime = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StoryFlowFragment$prepareEmptyViewAndShow$1(this.this$0, this.$allowPrepareLongTime, continuation);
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
            C1025580cgb c1025580cgb = (C1025580cgb) this.this$0.A.getValue();
            if (c1025580cgb != null) {
                c1025580cgb.stopPlay();
            }
            this.this$0.HV(StoryFlowPageState.LOADING);
            final StoryFlowEmptyView storyFlowEmptyView = this.this$0.v;
            if (storyFlowEmptyView != null) {
                boolean z = this.$allowPrepareLongTime;
                this.label = 1;
                final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
                cancellableContinuationImpl.initCancellability();
                if (z && !storyFlowEmptyView.k) {
                    storyFlowEmptyView.getRecUserModule().LJIIIIZZ(new C104Q() { // from class: X.0cga
                        @Override // X.C104Q
                        public final void LIZIZ() {
                        }

                        @Override // X.C104Q
                        public final void LIZ(Throwable throwable) {
                            Intrinsics.checkNotNullParameter(throwable, "throwable");
                            LIZJ(true);
                        }

                        @Override // X.C104Q
                        public final void LIZJ(boolean z2) {
                            storyFlowEmptyView.LIZIZ(!z2, FamiliarTabService.INSTANCE.getNewFriendDotHelper().LIZJ());
                            if (cancellableContinuationImpl.isActive()) {
                                storyFlowEmptyView.k = true;
                                CancellableContinuation<Unit> cancellableContinuation = cancellableContinuationImpl;
                                Unit unit = Unit.INSTANCE;
                                Result.m1866constructorimpl(unit);
                                cancellableContinuation.resumeWith(unit);
                            }
                        }
                    }, false, false);
                } else {
                    storyFlowEmptyView.LIZIZ(!storyFlowEmptyView.getRecUserModule().isDataEmpty(), FamiliarTabService.INSTANCE.getNewFriendDotHelper().LIZJ());
                    Unit unit = Unit.INSTANCE;
                    Result.m1866constructorimpl(unit);
                    cancellableContinuationImpl.resumeWith(unit);
                }
                Object result = cancellableContinuationImpl.getResult();
                if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(this);
                }
                if (result != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    result = Unit.INSTANCE;
                }
                if (result == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        this.this$0.HV(StoryFlowPageState.EMPTY);
        return Unit.INSTANCE;
    }
}
