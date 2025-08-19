package com.bytedance.kmp.live.ug.livetab.skylight;

import X.C384370EvQ;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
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

@DebugMetadata(c = "com.bytedance.kmp.live.ug.livetab.skylight.LiveTabTimeRefreshViewModel$startTimeRefresh$1", f = "LiveTabTimeRefreshViewModel.kt", i = {}, l = {61, BaseNotice.CREATOR}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class LiveTabTimeRefreshViewModel$startTimeRefresh$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ LiveTabTimeRefreshViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveTabTimeRefreshViewModel$startTimeRefresh$1(LiveTabTimeRefreshViewModel liveTabTimeRefreshViewModel, Continuation<? super LiveTabTimeRefreshViewModel$startTimeRefresh$1> continuation) {
        super(2, continuation);
        this.this$0 = liveTabTimeRefreshViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LiveTabTimeRefreshViewModel$startTimeRefresh$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long j;
        long j2;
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
            LiveTabSkylightViewModel liveTabSkylightViewModel = this.this$0.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start timer refresh with ");
            LiveTabTimeRefreshViewModel liveTabTimeRefreshViewModel = this.this$0;
            LiveTabSkylightEnvironment liveTabSkylightEnvironment = liveTabTimeRefreshViewModel.a.LIZIZ.LIZIZ;
            if (liveTabSkylightEnvironment != null) {
                j = liveTabSkylightEnvironment.LJI;
            } else {
                j = liveTabTimeRefreshViewModel.d;
            }
            sb.append(j);
            String strRelease = StringBuilderCache.release(sb);
            liveTabSkylightViewModel.getClass();
            LiveTabSkylightViewModel.LJIILL(strRelease);
            LiveTabTimeRefreshViewModel liveTabTimeRefreshViewModel2 = this.this$0;
            LiveTabSkylightEnvironment liveTabSkylightEnvironment2 = liveTabTimeRefreshViewModel2.a.LIZIZ.LIZIZ;
            if (liveTabSkylightEnvironment2 != null) {
                j2 = liveTabSkylightEnvironment2.LJI;
            } else {
                j2 = liveTabTimeRefreshViewModel2.d;
            }
            this.label = 1;
            if (DelayKt.delay(j2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        LiveTabSkylightViewModel liveTabSkylightViewModel2 = this.this$0.a;
        C384370EvQ c384370EvQ = new C384370EvQ("TIMER");
        this.label = 2;
        Object objLJIILLIIL = liveTabSkylightViewModel2.LJIILLIIL(c384370EvQ, null, this);
        if (objLJIILLIIL != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            objLJIILLIIL = Unit.INSTANCE;
        }
        if (objLJIILLIIL == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
