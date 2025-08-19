package com.bytedance.ies.ugc.aweme.classroom.note;

import com.bytedance.ies.ugc.aweme.classroom.ui.view.stikcy.MaxHeightScrollView;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.note.NoteEditInputPresenter$initComponent$6$4", f = "NoteEditInputPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class NoteEditInputPresenter$initComponent$6$4 extends SuspendLambda implements Function2<Unit, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ NoteEditInputPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoteEditInputPresenter$initComponent$6$4(NoteEditInputPresenter noteEditInputPresenter, Continuation<? super NoteEditInputPresenter$initComponent$6$4> continuation) {
        super(2, continuation);
        this.this$0 = noteEditInputPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NoteEditInputPresenter$initComponent$6$4(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Unit unit, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(unit, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MaxHeightScrollView maxHeightScrollView;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            MaxHeightScrollView maxHeightScrollView2 = this.this$0.s;
            if (maxHeightScrollView2 != null && maxHeightScrollView2.canScrollVertically(-1) && (maxHeightScrollView = this.this$0.s) != null) {
                maxHeightScrollView.smoothScrollTo(0, 0);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
