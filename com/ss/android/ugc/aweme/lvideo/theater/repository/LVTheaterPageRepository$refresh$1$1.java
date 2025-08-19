package com.ss.android.ugc.aweme.lvideo.theater.repository;

import X.C09KN;
import com.ss.android.ugc.aweme.feed.model.longvideo.GuideConfig;
import com.ss.android.ugc.aweme.lvideo.theater.model.BlockListResp;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.repository.LVTheaterPageRepository$refresh$1$1", f = "LVTheaterPageRepository.kt", i = {}, l = {113, 114}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class LVTheaterPageRepository$refresh$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ BlockListResp $result;
    public int label;
    public final /* synthetic */ LVTheaterPageRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LVTheaterPageRepository$refresh$1$1(LVTheaterPageRepository lVTheaterPageRepository, BlockListResp blockListResp, Continuation<? super LVTheaterPageRepository$refresh$1$1> continuation) {
        super(2, continuation);
        this.this$0 = lVTheaterPageRepository;
        this.$result = blockListResp;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LVTheaterPageRepository$refresh$1$1(this.this$0, this.$result, continuation);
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
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            MutableSharedFlow<C09KN> mutableSharedFlow = this.this$0.LJ;
            C09KN backgroundTheme = this.$result.getBackgroundTheme();
            this.label = 1;
            if (mutableSharedFlow.emit(backgroundTheme, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        MutableSharedFlow<GuideConfig> mutableSharedFlow2 = this.this$0.LJI;
        GuideConfig guideConfig = this.$result.getGuideConfig();
        this.label = 2;
        if (mutableSharedFlow2.emit(guideConfig, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
