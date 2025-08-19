package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant;

import X.C394590FSk;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS481S0200000_8;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.GroupAIManageViewModel$refreshContent$2$loadAIDoubleTask$1", f = "GroupAIManageViewModel.kt", i = {}, l = {131}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class GroupAIManageViewModel$refreshContent$2$loadAIDoubleTask$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends C394590FSk>>, Object> {
    public int label;
    public final /* synthetic */ GroupAIManageViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupAIManageViewModel$refreshContent$2$loadAIDoubleTask$1(GroupAIManageViewModel groupAIManageViewModel, Continuation<? super GroupAIManageViewModel$refreshContent$2$loadAIDoubleTask$1> continuation) {
        super(2, continuation);
        this.this$0 = groupAIManageViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GroupAIManageViewModel$refreshContent$2$loadAIDoubleTask$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends C394590FSk>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<C394590FSk>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<C394590FSk>> continuation) {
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
            this.label = 1;
            groupAIManageViewModel.getClass();
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
            cancellableContinuationImpl.initCancellability();
            ConversationExtKt.LJJII(groupAIManageViewModel.e, Boxing.boxBoolean(true), new ALambdaS481S0200000_8((CancellableContinuation) cancellableContinuationImpl, (CancellableContinuation<? super List<C394590FSk>>) groupAIManageViewModel, (GroupAIManageViewModel) 70));
            obj = cancellableContinuationImpl.getResult();
            if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
