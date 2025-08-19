package com.ss.android.ugc.aweme.mate.apply;

import X.C19334810dr;
import X.C383960Eul;
import X.InterfaceC391130FFc;
import com.bytedance.ies.ezlist.paging.EzPagingLoadType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.RelationLog;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.mate.apply.MateApplyFragment$observerLoadStatus$2", f = "MateApplyFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class MateApplyFragment$observerLoadStatus$2 extends SuspendLambda implements Function2<C383960Eul<InterfaceC391130FFc>, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ MateApplyFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateApplyFragment$observerLoadStatus$2(MateApplyFragment mateApplyFragment, Continuation<? super MateApplyFragment$observerLoadStatus$2> continuation) {
        super(2, continuation);
        this.this$0 = mateApplyFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MateApplyFragment$observerLoadStatus$2 mateApplyFragment$observerLoadStatus$2 = new MateApplyFragment$observerLoadStatus$2(this.this$0, continuation);
        mateApplyFragment$observerLoadStatus$2.L$0 = obj;
        return mateApplyFragment$observerLoadStatus$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C383960Eul<InterfaceC391130FFc> c383960Eul, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c383960Eul, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C383960Eul c383960Eul = (C383960Eul) this.L$0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("observeLoadError, loadType: ");
            sb.append(c383960Eul.LIZJ);
            sb.append(", error: ");
            sb.append(c383960Eul.LIZIZ);
            RelationLog.LIZ("Social_Friends_MateApplyFragment", StringBuilderCache.release(sb));
            if (c383960Eul.LIZJ == EzPagingLoadType.REFRESH) {
                this.this$0.zV().LJFF(new C19334810dr(false, 0, false, 0));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
