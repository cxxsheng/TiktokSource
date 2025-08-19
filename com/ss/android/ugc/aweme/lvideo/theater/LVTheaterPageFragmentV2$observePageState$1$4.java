package com.ss.android.ugc.aweme.lvideo.theater;

import X.C2397409Kv;
import X.InterfaceC2383809Fp;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.LVTheaterPageFragmentV2$observePageState$1$4", f = "LVTheaterPageFragmentV2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class LVTheaterPageFragmentV2$observePageState$1$4 extends SuspendLambda implements Function2<List<? extends InterfaceC2383809Fp>, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ LVTheaterPageFragmentV2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LVTheaterPageFragmentV2$observePageState$1$4(LVTheaterPageFragmentV2 lVTheaterPageFragmentV2, Continuation<? super LVTheaterPageFragmentV2$observePageState$1$4> continuation) {
        super(2, continuation);
        this.this$0 = lVTheaterPageFragmentV2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LVTheaterPageFragmentV2$observePageState$1$4 lVTheaterPageFragmentV2$observePageState$1$4 = new LVTheaterPageFragmentV2$observePageState$1$4(this.this$0, continuation);
        lVTheaterPageFragmentV2$observePageState$1$4.L$0 = obj;
        return lVTheaterPageFragmentV2$observePageState$1$4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(List<? extends InterfaceC2383809Fp> list, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(list, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            List<T> items = (List) this.L$0;
            C2397409Kv c2397409KvWV = this.this$0.wV();
            c2397409KvWV.getClass();
            Intrinsics.checkNotNullParameter(items, "items");
            c2397409KvWV.mItems = items;
            c2397409KvWV.notifyDataSetChanged();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
