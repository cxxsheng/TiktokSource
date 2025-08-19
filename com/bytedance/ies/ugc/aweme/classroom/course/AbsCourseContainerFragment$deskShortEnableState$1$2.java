package com.bytedance.ies.ugc.aweme.classroom.course;

import com.bytedance.ies.ugc.aweme.classroom.manager.DeskShortcutManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.course.AbsCourseContainerFragment$deskShortEnableState$1$2", f = "AbsCourseContainerFragment.kt", i = {}, l = {120}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class AbsCourseContainerFragment$deskShortEnableState$1$2 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
    public /* synthetic */ boolean Z$0;
    public int label;

    public AbsCourseContainerFragment$deskShortEnableState$1$2(Continuation<? super AbsCourseContainerFragment$deskShortEnableState$1$2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AbsCourseContainerFragment$deskShortEnableState$1$2 absCourseContainerFragment$deskShortEnableState$1$2 = new AbsCourseContainerFragment$deskShortEnableState$1$2(continuation);
        absCourseContainerFragment$deskShortEnableState$1$2.Z$0 = ((Boolean) obj).booleanValue();
        return absCourseContainerFragment$deskShortEnableState$1$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
        return invoke(bool.booleanValue(), continuation);
    }

    public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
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
            if (!this.Z$0) {
                DeskShortcutManager deskShortcutManager = DeskShortcutManager.LIZ;
                this.label = 1;
                if (deskShortcutManager.LIZ(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
