package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.GroupAIManageViewModel$updateSummarySwitch$1", f = "GroupAIManageViewModel.kt", i = {}, l = {170}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class GroupAIManageViewModel$updateSummarySwitch$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $enable;
    public int label;
    public final /* synthetic */ GroupAIManageViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupAIManageViewModel$updateSummarySwitch$1(GroupAIManageViewModel groupAIManageViewModel, boolean z, Continuation<? super GroupAIManageViewModel$updateSummarySwitch$1> continuation) {
        super(2, continuation);
        this.this$0 = groupAIManageViewModel;
        this.$enable = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GroupAIManageViewModel$updateSummarySwitch$1(this.this$0, this.$enable, continuation);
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
            GroupAIManageViewModel groupAIManageViewModel = this.this$0;
            boolean z = groupAIManageViewModel.h;
            boolean z2 = this.$enable;
            if (z == z2) {
                return Unit.INSTANCE;
            }
            groupAIManageViewModel.h = z2;
            groupAIManageViewModel.c.postValue(Boxing.boxBoolean(z2));
            GroupAIManageViewModel groupAIManageViewModel2 = this.this$0;
            boolean z3 = groupAIManageViewModel2.g;
            boolean z4 = this.$enable;
            this.label = 1;
            if (groupAIManageViewModel2.Zk1(z3, z4, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
