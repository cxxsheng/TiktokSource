package com.ss.android.ugc.aweme.im.sdk.detail;

import X.AbstractC399250FeK;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.detail.viewmodel.GroupSpeakPermissionManageViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.detail.GroupSpeakPermissionManageActivity$initData$1", f = "GroupSpeakPermissionManageActivity.kt", i = {}, l = {163}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class GroupSpeakPermissionManageActivity$initData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ GroupSpeakPermissionManageActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupSpeakPermissionManageActivity$initData$1(GroupSpeakPermissionManageActivity groupSpeakPermissionManageActivity, Continuation<? super GroupSpeakPermissionManageActivity$initData$1> continuation) {
        super(2, continuation);
        this.this$0 = groupSpeakPermissionManageActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GroupSpeakPermissionManageActivity$initData$1(this.this$0, continuation);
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
            MutableSharedFlow<AbstractC399250FeK> mutableSharedFlow = ((GroupSpeakPermissionManageViewModel) this.this$0.h.getValue()).c;
            final GroupSpeakPermissionManageActivity groupSpeakPermissionManageActivity = this.this$0;
            FlowCollector<? super AbstractC399250FeK> flowCollector = new FlowCollector() { // from class: X.0Fem
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    if (obj2 instanceof C399260FeL) {
                        C1745020vOz.LJII(groupSpeakPermissionManageActivity, R.string.__res_0x7f1145f0, 0, 12);
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (mutableSharedFlow.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
