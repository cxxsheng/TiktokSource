package com.ss.android.ugc.aweme.school.detail.tabs;

import X.C383960Eul;
import X.C858850Xfs;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.school.detail.tabs.SchoolDetailContentFragment$initViewModel$2", f = "SchoolDetailContentFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class SchoolDetailContentFragment$initViewModel$2 extends SuspendLambda implements Function2<C383960Eul<C858850Xfs>, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ SchoolDetailContentFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SchoolDetailContentFragment$initViewModel$2(SchoolDetailContentFragment schoolDetailContentFragment, Continuation<? super SchoolDetailContentFragment$initViewModel$2> continuation) {
        super(2, continuation);
        this.this$0 = schoolDetailContentFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SchoolDetailContentFragment$initViewModel$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C383960Eul<C858850Xfs> c383960Eul, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c383960Eul, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.getClass();
            if (this.this$0.wV().size() == 0) {
                this.this$0.vV(0);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
