package com.bytedance.ies.ugc.aweme.classroom.note;

import com.bytedance.ies.ugc.aweme.classroom.course.video.note.CloseNotePage;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.note.SwitchNotePageFragmentPresenter$initComponent$1$4", f = "SwitchNotePageFragmentPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class SwitchNotePageFragmentPresenter$initComponent$1$4 extends SuspendLambda implements Function2<CloseNotePage, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ SwitchNotePageFragmentPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwitchNotePageFragmentPresenter$initComponent$1$4(SwitchNotePageFragmentPresenter switchNotePageFragmentPresenter, Continuation<? super SwitchNotePageFragmentPresenter$initComponent$1$4> continuation) {
        super(2, continuation);
        this.this$0 = switchNotePageFragmentPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SwitchNotePageFragmentPresenter$initComponent$1$4 switchNotePageFragmentPresenter$initComponent$1$4 = new SwitchNotePageFragmentPresenter$initComponent$1$4(this.this$0, continuation);
        switchNotePageFragmentPresenter$initComponent$1$4.L$0 = obj;
        return switchNotePageFragmentPresenter$initComponent$1$4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CloseNotePage closeNotePage, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(closeNotePage, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CloseNotePage closeNotePage = (CloseNotePage) this.L$0;
            this.this$0.v0(closeNotePage.getOnlyPopTop(), closeNotePage.getVideoOrientation(), closeNotePage.getAnimWhenClose());
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
