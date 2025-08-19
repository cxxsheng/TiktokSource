package com.bytedance.ies.ugc.aweme.classroom.note;

import X.C843700WwX;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.OrientationType;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.note.SwitchNotePageFragmentPresenter$initComponent$2$2", f = "SwitchNotePageFragmentPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class SwitchNotePageFragmentPresenter$initComponent$2$2 extends SuspendLambda implements Function2<OrientationType, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ SwitchNotePageFragmentPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwitchNotePageFragmentPresenter$initComponent$2$2(SwitchNotePageFragmentPresenter switchNotePageFragmentPresenter, Continuation<? super SwitchNotePageFragmentPresenter$initComponent$2$2> continuation) {
        super(2, continuation);
        this.this$0 = switchNotePageFragmentPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SwitchNotePageFragmentPresenter$initComponent$2$2 switchNotePageFragmentPresenter$initComponent$2$2 = new SwitchNotePageFragmentPresenter$initComponent$2$2(this.this$0, continuation);
        switchNotePageFragmentPresenter$initComponent$2$2.L$0 = obj;
        return switchNotePageFragmentPresenter$initComponent$2$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(OrientationType orientationType, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(orientationType, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            int i = C843700WwX.LIZ[((OrientationType) this.L$0).ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        this.this$0.v0(false, OrientationType.HALF_SCREEN, false);
                        this.this$0.v0(false, OrientationType.LANDSCAPE_FULL_SCREEN, false);
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    this.this$0.v0(false, OrientationType.HALF_SCREEN, false);
                }
            } else {
                this.this$0.v0(false, OrientationType.LANDSCAPE_FULL_SCREEN, false);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
