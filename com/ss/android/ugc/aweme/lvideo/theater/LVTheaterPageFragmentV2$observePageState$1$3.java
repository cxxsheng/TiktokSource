package com.ss.android.ugc.aweme.lvideo.theater;

import X.C2389009Hp;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.LoadState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.LVTheaterPageFragmentV2$observePageState$1$3", f = "LVTheaterPageFragmentV2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class LVTheaterPageFragmentV2$observePageState$1$3 extends SuspendLambda implements Function2<LoadState, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ LVTheaterPageFragmentV2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LVTheaterPageFragmentV2$observePageState$1$3(LVTheaterPageFragmentV2 lVTheaterPageFragmentV2, Continuation<? super LVTheaterPageFragmentV2$observePageState$1$3> continuation) {
        super(2, continuation);
        this.this$0 = lVTheaterPageFragmentV2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LVTheaterPageFragmentV2$observePageState$1$3 lVTheaterPageFragmentV2$observePageState$1$3 = new LVTheaterPageFragmentV2$observePageState$1$3(this.this$0, continuation);
        lVTheaterPageFragmentV2$observePageState$1$3.L$0 = obj;
        return lVTheaterPageFragmentV2$observePageState$1$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(LoadState loadState, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(loadState, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            int i = C2389009Hp.LIZ[((LoadState) this.L$0).ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        this.this$0.wV().LLLLL();
                    } else {
                        this.this$0.wV().LLLLLLZZ();
                    }
                } else {
                    this.this$0.wV().LLLLLLLLLL();
                }
            } else {
                this.this$0.wV().showLoadMoreLoading();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
